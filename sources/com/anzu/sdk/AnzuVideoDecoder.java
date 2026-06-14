package com.anzu.sdk;

import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import android.view.Surface;
import androidx.work.Data;
import androidx.work.WorkRequest;
import com.facebook.internal.security.CertificateUtil;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class AnzuVideoDecoder {
    private static final int DECODER_MAX_RECOVERY_RETRY = 3;
    private MediaFormat audioTrackFormat;
    int audioTrackIndex;
    MediaCodec.BufferInfo info;
    private ByteBuffer mPixelBuf;
    private long pauseStartTime;
    String videoMimeFormat;
    private MediaFormat videoTrackFormat;
    int videoTrackIndex;
    private MediaExtractor videoExtractor = null;
    private MediaExtractor audioExtractor = null;
    private int videoWidth = 0;
    private int videoHeight = 0;
    private double clipDuration = 0.0d;
    private MediaCodec videoDecoder = null;
    private MediaCodec audioDecoder = null;
    private boolean decodesAudio = false;
    private CodecOutputSurface codecOutputSurface = null;
    private long nativeInstance = 0;
    private boolean decoderThreadShouldRun = false;
    private final Object mThreadDoneEvent = new Object();
    private final Object timeSynch = new Object();
    private boolean isPaused = false;
    private boolean isPlaying = false;
    private final Object pauseSynch = new Object();
    private long accumulatedPauseTime = 0;
    private boolean didError = false;
    private final Object videoDecoderLock = new Object();
    private final Object audioDecoderLock = new Object();
    final int TIMEOUT_USEC = 10000;
    int audioFrameSize = 2;
    ByteBuffer directAudioBuffer = null;
    ByteBuffer[] audioOutputBuffers = null;
    ByteBuffer[] audioInputBuffers = null;
    ByteBuffer[] videoInputBuffers = null;
    boolean inputDone = false;
    boolean outputDone = false;
    long videoBufferPresentationTime = 0;

    private static class CodecOutputSurface implements SurfaceTexture.OnFrameAvailableListener {
        private boolean mFrameAvailable;
        int mHeight;
        private Surface mSurface;
        private SurfaceTexture mSurfaceTexture;
        private STextureRender mTextureRender;
        int mWidth;
        private EGLDisplay mEGLDisplay = EGL14.EGL_NO_DISPLAY;
        private EGLContext mEGLContext = EGL14.EGL_NO_CONTEXT;
        private EGLSurface mEGLSurface = EGL14.EGL_NO_SURFACE;
        private Object mFrameSyncObject = new Object();

        public CodecOutputSurface(int i10, int i11) {
            if (i10 <= 0 || i11 <= 0) {
                throw new IllegalArgumentException();
            }
            this.mWidth = i10;
            this.mHeight = i11;
            eglSetup();
            makeCurrent();
            setup();
        }

        private void checkEglError(String str) throws RuntimeException {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12288) {
                return;
            }
            throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
        }

        private void eglSetup() throws RuntimeException {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            this.mEGLDisplay = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException("unable to get EGL14 display");
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                this.mEGLDisplay = null;
                throw new RuntimeException("unable to initialize EGL14");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(this.mEGLDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
            }
            this.mEGLContext = EGL14.eglCreateContext(this.mEGLDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            checkEglError("eglCreateContext");
            if (this.mEGLContext == null) {
                throw new RuntimeException("null context");
            }
            this.mEGLSurface = EGL14.eglCreatePbufferSurface(this.mEGLDisplay, eGLConfigArr[0], new int[]{12375, this.mWidth, 12374, this.mHeight, 12344}, 0);
            checkEglError("eglCreatePbufferSurface");
            if (this.mEGLSurface == null) {
                throw new RuntimeException("surface was null");
            }
        }

        private void setup() {
            STextureRender sTextureRender = new STextureRender();
            this.mTextureRender = sTextureRender;
            sTextureRender.surfaceCreated();
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.mTextureRender.getTextureId());
            this.mSurfaceTexture = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(this);
            this.mSurface = new Surface(this.mSurfaceTexture);
        }

        public void GetRGBA8888(ByteBuffer byteBuffer) {
            byteBuffer.rewind();
            GLES20.glReadPixels(0, 0, this.mWidth, this.mHeight, 6408, 5121, byteBuffer);
        }

        public boolean awaitNewImage() throws InterruptedException, RuntimeException {
            synchronized (this.mFrameSyncObject) {
                while (!this.mFrameAvailable) {
                    try {
                        this.mFrameSyncObject.wait(2500L);
                        if (!this.mFrameAvailable) {
                            throw new RuntimeException("frame wait timed out");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.mFrameAvailable = false;
            }
            try {
                this.mTextureRender.checkGlError("before updateTexImage");
                this.mSurfaceTexture.updateTexImage();
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        public void drawImage(boolean z10) {
            this.mTextureRender.drawFrame(this.mSurfaceTexture, z10);
        }

        public Surface getSurface() {
            return this.mSurface;
        }

        public void makeCurrent() throws RuntimeException {
            EGLDisplay eGLDisplay = this.mEGLDisplay;
            EGLSurface eGLSurface = this.mEGLSurface;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.mEGLContext)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            synchronized (this.mFrameSyncObject) {
                this.mFrameAvailable = true;
                this.mFrameSyncObject.notifyAll();
            }
        }

        public void release() {
            EGLDisplay eGLDisplay = this.mEGLDisplay;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                EGL14.eglDestroySurface(eGLDisplay, this.mEGLSurface);
                EGL14.eglDestroyContext(this.mEGLDisplay, this.mEGLContext);
                EGL14.eglTerminate(this.mEGLDisplay);
            }
            this.mEGLDisplay = EGL14.EGL_NO_DISPLAY;
            this.mEGLContext = EGL14.EGL_NO_CONTEXT;
            this.mEGLSurface = EGL14.EGL_NO_SURFACE;
            this.mSurface.release();
            this.mTextureRender = null;
            this.mSurface = null;
            this.mSurfaceTexture = null;
        }
    }

    private static class STextureRender {
        private static final int FLOAT_SIZE_BYTES = 4;
        private static final String FRAGMENT_SHADER = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        private static final int TRIANGLE_VERTICES_DATA_POS_OFFSET = 0;
        private static final int TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 20;
        private static final int TRIANGLE_VERTICES_DATA_UV_OFFSET = 3;
        private static final String VERTEX_SHADER = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        private int mProgram;
        private FloatBuffer mTriangleVertices;
        private final float[] mTriangleVerticesData;
        private int maPositionHandle;
        private int maTextureHandle;
        private int muMVPMatrixHandle;
        private int muSTMatrixHandle;
        private float[] mMVPMatrix = new float[16];
        private float[] mSTMatrix = new float[16];
        private int mTextureID = -12345;

        public STextureRender() {
            float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
            this.mTriangleVerticesData = fArr;
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.mTriangleVertices = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(fArr).position(0);
            Matrix.setIdentityM(this.mSTMatrix, 0);
        }

        public static void checkLocation(int i10, String str) throws RuntimeException {
            if (i10 >= 0) {
                return;
            }
            throw new RuntimeException("Unable to locate '" + str + "' in program");
        }

        private int createProgram(String str, String str2) {
            int iLoadShader;
            int iLoadShader2 = loadShader(35633, str);
            if (iLoadShader2 == 0 || (iLoadShader = loadShader(35632, str2)) == 0) {
                return 0;
            }
            int iGlCreateProgram = GLES20.glCreateProgram();
            if (iGlCreateProgram == 0) {
                Log.println(4, "ANZU", "Could not create program");
            }
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
            checkGlError("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
            checkGlError("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 1) {
                return iGlCreateProgram;
            }
            Log.println(4, "ANZU", "Could not link program: ");
            Log.println(4, "ANZU", GLES20.glGetProgramInfoLog(iGlCreateProgram));
            GLES20.glDeleteProgram(iGlCreateProgram);
            return 0;
        }

        private int loadShader(int i10, String str) {
            int iGlCreateShader = GLES20.glCreateShader(i10);
            checkGlError("glCreateShader type=" + i10);
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] != 0) {
                return iGlCreateShader;
            }
            Log.println(4, "ANZU", "Could not compile shader " + i10 + CertificateUtil.DELIMITER);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" ");
            sb2.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
            Log.println(4, "ANZU", sb2.toString());
            GLES20.glDeleteShader(iGlCreateShader);
            return 0;
        }

        public void changeFragmentShader(String str) {
            if (str == null) {
                str = FRAGMENT_SHADER;
            }
            GLES20.glDeleteProgram(this.mProgram);
            this.mProgram = createProgram(VERTEX_SHADER, str);
        }

        public void checkGlError(String str) throws RuntimeException {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                return;
            }
            Log.println(4, "ANZU", str + ": glError " + iGlGetError);
            throw new RuntimeException(str + ": glError " + iGlGetError);
        }

        public void drawFrame(SurfaceTexture surfaceTexture, boolean z10) {
            checkGlError("onDrawFrame start");
            surfaceTexture.getTransformMatrix(this.mSTMatrix);
            if (z10) {
                float[] fArr = this.mSTMatrix;
                fArr[5] = -fArr[5];
                fArr[13] = 1.0f - fArr[13];
            }
            GLES20.glClearColor(0.0f, 1.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            GLES20.glUseProgram(this.mProgram);
            checkGlError("glUseProgram");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, this.mTextureID);
            this.mTriangleVertices.position(0);
            GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, 20, (Buffer) this.mTriangleVertices);
            checkGlError("glVertexAttribPointer maPosition");
            GLES20.glEnableVertexAttribArray(this.maPositionHandle);
            checkGlError("glEnableVertexAttribArray maPositionHandle");
            this.mTriangleVertices.position(3);
            GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, 20, (Buffer) this.mTriangleVertices);
            checkGlError("glVertexAttribPointer maTextureHandle");
            GLES20.glEnableVertexAttribArray(this.maTextureHandle);
            checkGlError("glEnableVertexAttribArray maTextureHandle");
            Matrix.setIdentityM(this.mMVPMatrix, 0);
            GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle, 1, false, this.mMVPMatrix, 0);
            GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
            GLES20.glDrawArrays(5, 0, 4);
            checkGlError("glDrawArrays");
            GLES20.glBindTexture(36197, 0);
        }

        public int getTextureId() {
            return this.mTextureID;
        }

        public void surfaceCreated() {
            int iCreateProgram = createProgram(VERTEX_SHADER, FRAGMENT_SHADER);
            this.mProgram = iCreateProgram;
            if (iCreateProgram == 0) {
                throw new RuntimeException("failed creating program");
            }
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(iCreateProgram, "aPosition");
            this.maPositionHandle = iGlGetAttribLocation;
            checkLocation(iGlGetAttribLocation, "aPosition");
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
            this.maTextureHandle = iGlGetAttribLocation2;
            checkLocation(iGlGetAttribLocation2, "aTextureCoord");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
            this.muMVPMatrixHandle = iGlGetUniformLocation;
            checkLocation(iGlGetUniformLocation, "uMVPMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
            this.muSTMatrixHandle = iGlGetUniformLocation2;
            checkLocation(iGlGetUniformLocation2, "uSTMatrix");
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i10 = iArr[0];
            this.mTextureID = i10;
            GLES20.glBindTexture(36197, i10);
            checkGlError("glBindTexture mTextureID");
            GLES20.glTexParameterf(36197, 10241, 9728.0f);
            GLES20.glTexParameterf(36197, Data.MAX_DATA_BYTES, 9729.0f);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            checkGlError("glTexParameter");
        }
    }

    private String AsAssetFile(String str) {
        int iIndexOf = str.indexOf("!/assets/");
        return iIndexOf != -1 ? str.substring(iIndexOf + 9) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean BufferLockUnlock(long j10, boolean z10);

    /* JADX INFO: Access modifiers changed from: private */
    public void DoError() {
        this.isPlaying = false;
        OnPlaybackError(this.nativeInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native float GetAudioBufferFullness(long j10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void OnPlaybackComplete(long j10);

    private static native void OnPlaybackError(long j10);

    private void Pause() {
        synchronized (this.pauseSynch) {
            try {
                if (!this.isPaused) {
                    this.pauseStartTime = System.currentTimeMillis();
                    this.isPaused = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void Resume() {
        synchronized (this.pauseSynch) {
            try {
                if (this.isPaused) {
                    this.accumulatedPauseTime += System.currentTimeMillis() - this.pauseStartTime;
                    this.isPaused = false;
                    this.pauseSynch.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static native void SetAudioBufferFormat(long j10, int i10, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean ShouldLoop(long j10);

    private void Stop() {
        try {
            if (this.videoDecoder != null) {
                Resume();
                synchronized (this.mThreadDoneEvent) {
                    if (this.decoderThreadShouldRun) {
                        synchronized (this.videoDecoderLock) {
                            synchronized (this.audioDecoderLock) {
                                this.decoderThreadShouldRun = false;
                            }
                        }
                        try {
                            this.mThreadDoneEvent.wait(WorkRequest.MIN_BACKOFF_MILLIS);
                        } catch (Exception unused) {
                        }
                    }
                }
                synchronized (this.videoDecoderLock) {
                    try {
                        MediaCodec mediaCodec = this.videoDecoder;
                        if (mediaCodec != null) {
                            if (this.isPlaying) {
                                mediaCodec.stop();
                            }
                            this.videoDecoder.release();
                            this.videoExtractor.release();
                            this.videoDecoder = null;
                        }
                    } finally {
                    }
                }
                synchronized (this.audioDecoderLock) {
                    try {
                        MediaCodec mediaCodec2 = this.audioDecoder;
                        if (mediaCodec2 != null) {
                            if (this.isPlaying) {
                                mediaCodec2.stop();
                            }
                            this.audioDecoder.release();
                            this.audioExtractor.release();
                            this.audioDecoder = null;
                        }
                    } finally {
                    }
                }
                CodecOutputSurface codecOutputSurface = this.codecOutputSurface;
                if (codecOutputSurface != null) {
                    codecOutputSurface.release();
                    this.codecOutputSurface = null;
                }
                this.isPlaying = false;
                this.nativeInstance = 0L;
            }
        } catch (Exception unused2) {
        }
    }

    private void SynchronousDecodeThread() {
        this.decoderThreadShouldRun = true;
        new Thread() { // from class: com.anzu.sdk.AnzuVideoDecoder.1
            /* JADX WARN: Removed duplicated region for block: B:112:0x030b A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:115:0x0313 A[Catch: all -> 0x0123, TRY_LEAVE, TryCatch #1 {, blocks: (B:48:0x010b, B:51:0x0117, B:58:0x014c, B:61:0x0156, B:65:0x0188, B:67:0x0190, B:69:0x019d, B:70:0x01a6, B:72:0x01ae, B:74:0x01ba, B:76:0x01c2, B:78:0x01df, B:81:0x01f7, B:110:0x0303, B:113:0x030d, B:115:0x0313, B:117:0x0319, B:130:0x0361, B:133:0x036e, B:134:0x0385, B:136:0x038e, B:137:0x039b, B:140:0x03a8, B:143:0x03b2, B:145:0x03d2, B:147:0x03da, B:149:0x03e2, B:150:0x03e8, B:155:0x0427, B:157:0x0433, B:159:0x0449, B:161:0x0468, B:181:0x04b1, B:175:0x047c, B:153:0x03f3, B:120:0x032d, B:82:0x01fd, B:85:0x021b, B:86:0x0237, B:88:0x023f, B:93:0x0250, B:97:0x0270, B:98:0x0283, B:100:0x02b0, B:106:0x02c1, B:108:0x02ed, B:64:0x0162, B:56:0x0127), top: B:216:0x010b, inners: #2, #9, #10, #17, #19, #20 }] */
            /* JADX WARN: Removed duplicated region for block: B:130:0x0361 A[Catch: all -> 0x0123, TryCatch #1 {, blocks: (B:48:0x010b, B:51:0x0117, B:58:0x014c, B:61:0x0156, B:65:0x0188, B:67:0x0190, B:69:0x019d, B:70:0x01a6, B:72:0x01ae, B:74:0x01ba, B:76:0x01c2, B:78:0x01df, B:81:0x01f7, B:110:0x0303, B:113:0x030d, B:115:0x0313, B:117:0x0319, B:130:0x0361, B:133:0x036e, B:134:0x0385, B:136:0x038e, B:137:0x039b, B:140:0x03a8, B:143:0x03b2, B:145:0x03d2, B:147:0x03da, B:149:0x03e2, B:150:0x03e8, B:155:0x0427, B:157:0x0433, B:159:0x0449, B:161:0x0468, B:181:0x04b1, B:175:0x047c, B:153:0x03f3, B:120:0x032d, B:82:0x01fd, B:85:0x021b, B:86:0x0237, B:88:0x023f, B:93:0x0250, B:97:0x0270, B:98:0x0283, B:100:0x02b0, B:106:0x02c1, B:108:0x02ed, B:64:0x0162, B:56:0x0127), top: B:216:0x010b, inners: #2, #9, #10, #17, #19, #20 }] */
            /* JADX WARN: Removed duplicated region for block: B:131:0x036b  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x03b0 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:179:0x04aa  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x04c3  */
            /* JADX WARN: Removed duplicated region for block: B:253:0x04dc A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0190 A[Catch: all -> 0x0123, TryCatch #1 {, blocks: (B:48:0x010b, B:51:0x0117, B:58:0x014c, B:61:0x0156, B:65:0x0188, B:67:0x0190, B:69:0x019d, B:70:0x01a6, B:72:0x01ae, B:74:0x01ba, B:76:0x01c2, B:78:0x01df, B:81:0x01f7, B:110:0x0303, B:113:0x030d, B:115:0x0313, B:117:0x0319, B:130:0x0361, B:133:0x036e, B:134:0x0385, B:136:0x038e, B:137:0x039b, B:140:0x03a8, B:143:0x03b2, B:145:0x03d2, B:147:0x03da, B:149:0x03e2, B:150:0x03e8, B:155:0x0427, B:157:0x0433, B:159:0x0449, B:161:0x0468, B:181:0x04b1, B:175:0x047c, B:153:0x03f3, B:120:0x032d, B:82:0x01fd, B:85:0x021b, B:86:0x0237, B:88:0x023f, B:93:0x0250, B:97:0x0270, B:98:0x0283, B:100:0x02b0, B:106:0x02c1, B:108:0x02ed, B:64:0x0162, B:56:0x0127), top: B:216:0x010b, inners: #2, #9, #10, #17, #19, #20 }] */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 1278
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.anzu.sdk.AnzuVideoDecoder.AnonymousClass1.run():void");
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void UpdateRGBA8888Buffer(long j10);

    private static native int WriteAudioBuffer(long j10, ByteBuffer byteBuffer, int i10);

    private void deselectAllTracks(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i10 = 0; i10 < trackCount; i10++) {
            mediaExtractor.unselectTrack(i10);
        }
    }

    private static String findDecoderFor(String str) {
        String name = null;
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            if (!mediaCodecInfo.isEncoder()) {
                for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        name = mediaCodecInfo.getName();
                    }
                }
            }
        }
        return name;
    }

    private int selectAudioTrack() {
        return selectTrackOfType(this.audioExtractor, "audio");
    }

    private int selectTrackOfType(MediaExtractor mediaExtractor, String str) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i10 = 0; i10 < trackCount; i10++) {
            if (mediaExtractor.getTrackFormat(i10).getString("mime").startsWith(str + "/")) {
                return i10;
            }
        }
        return -1;
    }

    private int selectVideoTrack() {
        int trackCount = this.videoExtractor.getTrackCount();
        int i10 = -1;
        for (int i11 = 0; i11 < trackCount; i11++) {
            MediaFormat trackFormat = this.videoExtractor.getTrackFormat(i11);
            if (trackFormat.getString("mime").startsWith("video/")) {
                String string = trackFormat.toString();
                if (string.contains("profile=64")) {
                    Anzu.Log(" This video is encoded with H.264 AVC High 4:4:4 profile (AVCProfileHigh444). This profile's decoding isn't supported accross Android implementations, so Anzu video decoder will skip playing this video.");
                    return -1;
                }
                if (string.contains("profile=32")) {
                    Anzu.Log(" This video is encoded with H.264 AVC High 4:2:2 profile (AVCProfileHigh422). This profile's decoding isn't supported accross Android implementations, so Anzu video decoder will skip playing this video.");
                    return -1;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    public boolean CanPlayWebm() {
        return (findDecoderFor("video/x-vnd.on2.vp8") == null || findDecoderFor("video/x-vnd.on2.vp9") == null || findDecoderFor("audio/vorbis") == null || findDecoderFor("audio/opus") == null) ? false : true;
    }

    boolean FeedVideoBuffers() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean FillAudioBuffers() {
        /*
            r12 = this;
            java.lang.Object r0 = r12.audioDecoderLock
            monitor-enter(r0)
            android.media.MediaCodec r1 = r12.audioDecoder     // Catch: java.lang.Throwable -> L61
            r2 = 0
            if (r1 == 0) goto Lc0
            r3 = 10000(0x2710, double:4.9407E-320)
            int r6 = r1.dequeueInputBuffer(r3)     // Catch: java.lang.Throwable -> L61
            if (r6 < 0) goto Lc0
            android.media.MediaCodec r1 = r12.audioDecoder     // Catch: java.lang.Throwable -> L61
            java.nio.ByteBuffer r1 = r1.getInputBuffer(r6)     // Catch: java.lang.Throwable -> L61
            android.media.MediaExtractor r5 = r12.audioExtractor     // Catch: java.lang.Throwable -> L61
            int r8 = r5.readSampleData(r1, r2)     // Catch: java.lang.Throwable -> L61
            if (r8 <= 0) goto Lc0
            android.media.MediaExtractor r1 = r12.audioExtractor     // Catch: java.lang.Throwable -> L61
            long r9 = r1.getSampleTime()     // Catch: java.lang.Throwable -> L61
            android.media.MediaCodec r5 = r12.audioDecoder     // Catch: java.lang.Throwable -> L61
            r7 = 0
            r11 = 0
            r5.queueInputBuffer(r6, r7, r8, r9, r11)     // Catch: java.lang.Throwable -> L61
            android.media.MediaExtractor r1 = r12.audioExtractor     // Catch: java.lang.Throwable -> L61
            r1.advance()     // Catch: java.lang.Throwable -> L61
            android.media.MediaCodec r1 = r12.audioDecoder     // Catch: java.lang.Throwable -> L61
            android.media.MediaCodec$BufferInfo r5 = r12.info     // Catch: java.lang.Throwable -> L61
            int r1 = r1.dequeueOutputBuffer(r5, r3)     // Catch: java.lang.Throwable -> L61
            r3 = -1
            if (r1 != r3) goto L3d
            goto Lc0
        L3d:
            r3 = -3
            if (r1 != r3) goto L42
            goto Lc0
        L42:
            r3 = -2
            if (r1 != r3) goto L63
            android.media.MediaCodec r1 = r12.audioDecoder     // Catch: java.lang.Throwable -> L61
            android.media.MediaFormat r1 = r1.getOutputFormat()     // Catch: java.lang.Throwable -> L61
            java.lang.String r3 = "channel-count"
            int r3 = r1.getInteger(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = "sample-rate"
            int r1 = r1.getInteger(r4)     // Catch: java.lang.Throwable -> L61
            int r4 = r3 * 2
            r12.audioFrameSize = r4     // Catch: java.lang.Throwable -> L61
            long r4 = r12.nativeInstance     // Catch: java.lang.Throwable -> L61
            SetAudioBufferFormat(r4, r2, r1, r3)     // Catch: java.lang.Throwable -> L61
            goto Lc0
        L61:
            r1 = move-exception
            goto Lc2
        L63:
            if (r1 >= 0) goto L66
            goto Lc0
        L66:
            android.media.MediaCodec$BufferInfo r3 = r12.info     // Catch: java.lang.Throwable -> L61
            int r3 = r3.flags     // Catch: java.lang.Throwable -> L61
            r3 = r3 & 4
            if (r3 != 0) goto Lc0
            android.media.MediaCodec r3 = r12.audioDecoder     // Catch: java.lang.Throwable -> L61
            java.nio.ByteBuffer r3 = r3.getOutputBuffer(r1)     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto Lb9
            android.media.MediaCodec$BufferInfo r4 = r12.info     // Catch: java.lang.Throwable -> L61
            int r4 = r4.size     // Catch: java.lang.Throwable -> L61
            int r5 = r12.audioFrameSize     // Catch: java.lang.Throwable -> L61
            int r4 = r4 / r5
            if (r4 <= 0) goto Lb9
            java.nio.ByteBuffer r5 = r12.directAudioBuffer     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto L8d
            int r5 = r5.remaining()     // Catch: java.lang.Throwable -> L61
            int r6 = r3.capacity()     // Catch: java.lang.Throwable -> L61
            if (r5 >= r6) goto L97
        L8d:
            int r5 = r3.capacity()     // Catch: java.lang.Throwable -> L61
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocateDirect(r5)     // Catch: java.lang.Throwable -> L61
            r12.directAudioBuffer = r5     // Catch: java.lang.Throwable -> L61
        L97:
            java.nio.ByteBuffer r5 = r12.directAudioBuffer     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto Lb9
            r5.put(r3)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            java.nio.ByteBuffer r3 = r12.directAudioBuffer     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            r3.rewind()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            long r5 = r12.nativeInstance     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            java.nio.ByteBuffer r3 = r12.directAudioBuffer     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            WriteAudioBuffer(r5, r3, r4)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            java.nio.ByteBuffer r3 = r12.directAudioBuffer     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            r3.clear()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> Lb1
            r3 = 1
            goto Lba
        Lb1:
            java.lang.String r3 = "ANZU"
            java.lang.String r4 = "exception: insufficient buffer capacity"
            r5 = 6
            android.util.Log.println(r5, r3, r4)     // Catch: java.lang.Throwable -> L61
        Lb9:
            r3 = r2
        Lba:
            android.media.MediaCodec r4 = r12.audioDecoder     // Catch: java.lang.Throwable -> L61
            r4.releaseOutputBuffer(r1, r2)     // Catch: java.lang.Throwable -> L61
            r2 = r3
        Lc0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            return r2
        Lc2:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anzu.sdk.AnzuVideoDecoder.FillAudioBuffers():boolean");
    }

    public double GetDuration() {
        return this.clipDuration;
    }

    public int GetHeight() {
        return this.videoHeight;
    }

    public double GetPlaybackPosition() {
        return this.videoBufferPresentationTime / 1000000.0d;
    }

    public int GetWidth() {
        return this.videoWidth;
    }

    public boolean HasAudio() {
        return this.decodesAudio;
    }

    public ByteBuffer Play(long j10, String str, boolean z10, int i10, int i11, int i12) {
        boolean z11;
        FileDescriptor fd2;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        FileDescriptor fd3;
        synchronized (this.videoDecoderLock) {
            try {
                this.info = new MediaCodec.BufferInfo();
                this.nativeInstance = j10;
                z11 = false;
                this.isPaused = false;
                this.accumulatedPauseTime = 0L;
                String strAsAssetFile = AsAssetFile(str);
                AssetFileDescriptor assetFileDescriptor = null;
                assetFileDescriptor = null;
                assetFileDescriptor = null;
                assetFileDescriptor = null;
                assetFileDescriptor = null;
                if (strAsAssetFile.length() > 0) {
                    assetFileDescriptorOpenFd = Anzu.GetContext().getAssets().openFd(strAsAssetFile);
                    fd2 = assetFileDescriptorOpenFd != null ? assetFileDescriptorOpenFd.getFileDescriptor() : null;
                } else {
                    fd2 = new FileInputStream(new File(str)).getFD();
                    assetFileDescriptorOpenFd = null;
                }
                FileDescriptor fileDescriptor = fd2;
                if (fileDescriptor != null) {
                    MediaExtractor mediaExtractor = new MediaExtractor();
                    this.videoExtractor = mediaExtractor;
                    if (assetFileDescriptorOpenFd != null) {
                        mediaExtractor.setDataSource(fileDescriptor, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                    } else {
                        mediaExtractor.setDataSource(fileDescriptor);
                    }
                    deselectAllTracks(this.videoExtractor);
                    int iSelectVideoTrack = selectVideoTrack();
                    this.videoTrackIndex = iSelectVideoTrack;
                    this.audioTrackIndex = -1;
                    if (iSelectVideoTrack >= 0) {
                        this.videoExtractor.selectTrack(iSelectVideoTrack);
                        MediaFormat trackFormat = this.videoExtractor.getTrackFormat(this.videoTrackIndex);
                        this.videoTrackFormat = trackFormat;
                        this.videoWidth = trackFormat.getInteger("width");
                        this.videoHeight = this.videoTrackFormat.getInteger("height");
                        this.clipDuration = this.videoTrackFormat.getLong("durationUs") / 1000000.0d;
                        String string = this.videoTrackFormat.getString("mime");
                        this.videoMimeFormat = string;
                        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
                        this.videoDecoder = mediaCodecCreateDecoderByType;
                        if (mediaCodecCreateDecoderByType != null) {
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.videoWidth * this.videoHeight * 4);
                            this.mPixelBuf = byteBufferAllocateDirect;
                            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                        } else {
                            Log.println(6, "ANZU", "failed creating decoder for " + str + " mime format: " + this.videoMimeFormat);
                        }
                    }
                    if (this.videoDecoder != null && this.videoTrackIndex >= 0) {
                        if (i11 != 0) {
                            this.audioExtractor = new MediaExtractor();
                            if (strAsAssetFile.length() > 0) {
                                AssetFileDescriptor assetFileDescriptorOpenFd2 = Anzu.GetContext().getAssets().openFd(strAsAssetFile);
                                fd3 = assetFileDescriptorOpenFd2 != null ? assetFileDescriptorOpenFd2.getFileDescriptor() : null;
                                assetFileDescriptor = assetFileDescriptorOpenFd2;
                            } else {
                                fd3 = new FileInputStream(new File(str)).getFD();
                            }
                            if (assetFileDescriptor != null) {
                                this.audioExtractor.setDataSource(fd3, assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                            } else {
                                this.audioExtractor.setDataSource(fd3);
                            }
                            deselectAllTracks(this.audioExtractor);
                            this.audioTrackIndex = selectAudioTrack();
                            synchronized (this.audioDecoderLock) {
                                try {
                                    int i13 = this.audioTrackIndex;
                                    if (i13 >= 0) {
                                        this.audioExtractor.selectTrack(i13);
                                        MediaFormat trackFormat2 = this.audioExtractor.getTrackFormat(this.audioTrackIndex);
                                        this.audioTrackFormat = trackFormat2;
                                        String string2 = trackFormat2.getString("mime");
                                        this.audioFrameSize = i12 * 2;
                                        MediaCodec mediaCodecCreateDecoderByType2 = MediaCodec.createDecoderByType(string2);
                                        this.audioDecoder = mediaCodecCreateDecoderByType2;
                                        if (mediaCodecCreateDecoderByType2 != null) {
                                            this.decodesAudio = true;
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        if (this.videoTrackIndex >= 0) {
                            SynchronousDecodeThread();
                            z11 = true;
                        }
                    }
                }
                if (assetFileDescriptorOpenFd != null) {
                    assetFileDescriptorOpenFd.close();
                }
                if (assetFileDescriptor != null) {
                    assetFileDescriptor.close();
                }
            } catch (Exception e10) {
                Log.println(6, "ANZU", "exception opening " + str + ": " + e10.getLocalizedMessage());
            } finally {
            }
        }
        if (!z11) {
            DoError();
        }
        return this.mPixelBuf;
    }
}
