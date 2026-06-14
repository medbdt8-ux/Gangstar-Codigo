package io.odeeo.internal.s0;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.Data;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f74911a = false;

    @RequiresApi(17)
    public static final class a {
        @DoNotInline
        private static EGLConfig a(EGLDisplay eGLDisplay) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(eGLDisplay, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                m.b("eglChooseConfig failed.");
            }
            return eGLConfigArr[0];
        }

        @DoNotInline
        public static EGLContext createEglContext(EGLDisplay eGLDisplay) throws f {
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, a(eGLDisplay), EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            if (eGLContextEglCreateContext != null) {
                m.checkGlError();
                return eGLContextEglCreateContext;
            }
            EGL14.eglTerminate(eGLDisplay);
            throw new f();
        }

        @DoNotInline
        public static EGLDisplay createEglDisplay() {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            m.b(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0)) {
                m.b("Error in eglInitialize.");
            }
            m.checkGlError();
            return eGLDisplayEglGetDisplay;
        }

        @DoNotInline
        public static void destroyEglContext(@Nullable EGLDisplay eGLDisplay, @Nullable EGLContext eGLContext) {
            if (eGLDisplay == null) {
                return;
            }
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            int iEglGetError = EGL14.eglGetError();
            m.b(iEglGetError == 12288, "Error releasing context: " + iEglGetError);
            if (eGLContext != null) {
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                int iEglGetError2 = EGL14.eglGetError();
                m.b(iEglGetError2 == 12288, "Error destroying context: " + iEglGetError2);
            }
            EGL14.eglReleaseThread();
            int iEglGetError3 = EGL14.eglGetError();
            m.b(iEglGetError3 == 12288, "Error releasing thread: " + iEglGetError3);
            EGL14.eglTerminate(eGLDisplay);
            int iEglGetError4 = EGL14.eglGetError();
            m.b(iEglGetError4 == 12288, "Error terminating display: " + iEglGetError4);
        }

        @DoNotInline
        public static void focusSurface(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(36006, iArr, 0);
            if (iArr[0] != 0) {
                GLES20.glBindFramebuffer(36160, 0);
            }
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            GLES20.glViewport(0, 0, i10, i11);
        }

        @DoNotInline
        public static EGLSurface getEglSurface(EGLDisplay eGLDisplay, Object obj) {
            return EGL14.eglCreateWindowSurface(eGLDisplay, a(eGLDisplay), obj, new int[]{12344}, 0);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f74912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f74914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Buffer f74915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74916e;

        public b(String str, int i10, int i11) {
            this.f74912a = str;
            this.f74913b = i10;
            this.f74914c = i11;
        }

        public void bind() {
            Buffer buffer = (Buffer) io.odeeo.internal.s0.a.checkNotNull(this.f74915d, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.f74914c, this.f74916e, 5126, false, 0, buffer);
            GLES20.glEnableVertexAttribArray(this.f74913b);
            m.checkGlError();
        }

        public void setBuffer(float[] fArr, int i10) {
            this.f74915d = m.createBuffer(fArr);
            this.f74916e = i10;
        }
    }

    public static final class c extends RuntimeException {
        public c(String str) {
            super(str);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f74918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f74920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f74921d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74923f;

        public e(String str, int i10, int i11) {
            this.f74918a = str;
            this.f74919b = i10;
            this.f74920c = i11;
        }

        public void bind() {
            int i10 = this.f74920c;
            if (i10 == 5126) {
                GLES20.glUniform1fv(this.f74919b, 1, this.f74921d, 0);
                m.checkGlError();
                return;
            }
            if (i10 == 35676) {
                GLES20.glUniformMatrix4fv(this.f74919b, 1, false, this.f74921d, 0);
                m.checkGlError();
                return;
            }
            if (this.f74922e == 0) {
                throw new IllegalStateException("Call setSamplerTexId before bind.");
            }
            GLES20.glActiveTexture(this.f74923f + 33984);
            int i11 = this.f74920c;
            if (i11 == 36198) {
                GLES20.glBindTexture(36197, this.f74922e);
            } else {
                if (i11 != 35678) {
                    throw new IllegalStateException("Unexpected uniform type: " + this.f74920c);
                }
                GLES20.glBindTexture(3553, this.f74922e);
            }
            GLES20.glUniform1i(this.f74919b, this.f74923f);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            m.checkGlError();
        }

        public void setFloat(float f10) {
            this.f74921d[0] = f10;
        }

        public void setFloats(float[] fArr) {
            System.arraycopy(fArr, 0, this.f74921d, 0, fArr.length);
        }

        public void setSamplerTexId(int i10, int i11) {
            this.f74922e = i10;
            this.f74923f = i11;
        }
    }

    public static final class f extends Exception {
    }

    public static void b(String str) {
        p.e("GlUtil", str);
        if (f74911a) {
            throw new c(str);
        }
    }

    public static void checkGlError() {
        int i10 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            p.e("GlUtil", "glError " + GLU.gluErrorString(iGlGetError));
            i10 = iGlGetError;
        }
        if (i10 != 0) {
            b("glError " + GLU.gluErrorString(i10));
        }
    }

    public static FloatBuffer createBuffer(float[] fArr) {
        return (FloatBuffer) createBuffer(fArr.length).put(fArr).flip();
    }

    @RequiresApi(17)
    public static EGLContext createEglContext(EGLDisplay eGLDisplay) throws f {
        return a.createEglContext(eGLDisplay);
    }

    @RequiresApi(17)
    public static EGLDisplay createEglDisplay() {
        return a.createEglDisplay();
    }

    public static int createExternalTexture() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        checkGlError();
        return iArr[0];
    }

    public static void deleteTexture(int i10) {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        checkGlError();
    }

    @RequiresApi(17)
    public static void destroyEglContext(@Nullable EGLDisplay eGLDisplay, @Nullable EGLContext eGLContext) {
        a.destroyEglContext(eGLDisplay, eGLContext);
    }

    @RequiresApi(17)
    public static void focusSurface(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i10, int i11) {
        a.focusSurface(eGLDisplay, eGLContext, eGLSurface, i10, i11);
    }

    @RequiresApi(17)
    public static EGLSurface getEglSurface(EGLDisplay eGLDisplay, Object obj) {
        return a.getEglSurface(eGLDisplay, obj);
    }

    public static boolean isProtectedContentExtensionSupported(Context context) {
        String strEglQueryString;
        int i10 = g0.f74881a;
        if (i10 < 24) {
            return false;
        }
        if (i10 >= 26 || !("samsung".equals(g0.f74883c) || "XT1650".equals(g0.f74884d))) {
            return (i10 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    public static boolean isSurfacelessContextExtensionSupported() {
        String strEglQueryString;
        return g0.f74881a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    public static String loadAsset(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            return g0.fromUtf8Bytes(g0.toByteArray(inputStreamOpen));
        } finally {
            g0.closeQuietly(inputStreamOpen);
        }
    }

    public static FloatBuffer createBuffer(int i10) {
        return ByteBuffer.allocateDirect(i10 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static void b(boolean z10, String str) {
        if (z10) {
            return;
        }
        b(str);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74917a;

        public d(String str, String str2) {
            this.f74917a = GLES20.glCreateProgram();
            m.checkGlError();
            a(35633, str);
            a(35632, str2);
        }

        public final b a(int i10) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(this.f74917a, 35722, iArr, 0);
            int i11 = iArr[0];
            byte[] bArr = new byte[i11];
            int[] iArr2 = new int[1];
            int i12 = this.f74917a;
            GLES20.glGetActiveAttrib(i12, i10, i11, iArr2, 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, m.b(bArr));
            return new b(str, i10, getAttribLocation(str));
        }

        public final e b(int i10) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(this.f74917a, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i11 = iArr[0];
            byte[] bArr = new byte[i11];
            int i12 = this.f74917a;
            GLES20.glGetActiveUniform(i12, i10, i11, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, m.b(bArr));
            return new e(str, getUniformLocation(str), iArr2[0]);
        }

        public void delete() {
            GLES20.glDeleteProgram(this.f74917a);
        }

        public int getAttribLocation(String str) {
            return GLES20.glGetAttribLocation(this.f74917a, str);
        }

        public b[] getAttributes() {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(this.f74917a, 35721, iArr, 0);
            int i10 = iArr[0];
            if (i10 != 2) {
                throw new IllegalStateException("Expected two attributes.");
            }
            b[] bVarArr = new b[i10];
            for (int i11 = 0; i11 < iArr[0]; i11++) {
                bVarArr[i11] = a(i11);
            }
            return bVarArr;
        }

        public int getUniformLocation(String str) {
            return GLES20.glGetUniformLocation(this.f74917a, str);
        }

        public e[] getUniforms() {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(this.f74917a, 35718, iArr, 0);
            e[] eVarArr = new e[iArr[0]];
            for (int i10 = 0; i10 < iArr[0]; i10++) {
                eVarArr[i10] = b(i10);
            }
            return eVarArr;
        }

        public void use() {
            GLES20.glLinkProgram(this.f74917a);
            int[] iArr = {0};
            GLES20.glGetProgramiv(this.f74917a, 35714, iArr, 0);
            if (iArr[0] != 1) {
                m.b("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(this.f74917a));
            }
            m.checkGlError();
            GLES20.glUseProgram(this.f74917a);
        }

        public d(Context context, String str, String str2) throws IOException {
            this(m.loadAsset(context, str), m.loadAsset(context, str2));
        }

        public d(String[] strArr, String[] strArr2) {
            this(TextUtils.join("\n", strArr), TextUtils.join("\n", strArr2));
        }

        public final void a(int i10, String str) {
            int iGlCreateShader = GLES20.glCreateShader(i10);
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = {0};
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] != 1) {
                m.b(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
            }
            GLES20.glAttachShader(this.f74917a, iGlCreateShader);
            GLES20.glDeleteShader(iGlCreateShader);
            m.checkGlError();
        }
    }

    public static int b(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }
}
