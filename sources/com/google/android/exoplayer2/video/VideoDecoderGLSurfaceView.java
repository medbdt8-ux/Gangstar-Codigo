package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlProgram;
import com.google.android.exoplayer2.util.GlUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f25445b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f25446a;

    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final float[] f25447l = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final float[] f25448m = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final float[] f25449n = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String[] f25450o = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final FloatBuffer f25451p = GlUtil.createBuffer(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GLSurfaceView f25452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f25453b = new int[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f25454c = new int[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f25455e = new int[3];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f25456f = new int[3];

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final AtomicReference f25457g = new AtomicReference();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final FloatBuffer[] f25458h = new FloatBuffer[3];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private GlProgram f25459i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f25460j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private k2.i f25461k;

        public a(GLSurfaceView gLSurfaceView) {
            this.f25452a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.f25455e;
                this.f25456f[i10] = -1;
                iArr[i10] = -1;
            }
        }

        private void a() {
            try {
                GLES20.glGenTextures(3, this.f25453b, 0);
                for (int i10 = 0; i10 < 3; i10++) {
                    GLES20.glUniform1i(this.f25459i.getUniformLocation(f25450o[i10]), i10);
                    GLES20.glActiveTexture(33984 + i10);
                    GlUtil.bindTexture(3553, this.f25453b[i10]);
                }
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e10);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            k2.i iVar = (k2.i) this.f25457g.getAndSet(null);
            if (iVar == null && this.f25461k == null) {
                return;
            }
            if (iVar != null) {
                k2.i iVar2 = this.f25461k;
                if (iVar2 != null) {
                    iVar2.release();
                }
                this.f25461k = iVar;
            }
            k2.i iVar3 = (k2.i) Assertions.checkNotNull(this.f25461k);
            float[] fArr = f25448m;
            int i10 = iVar3.f77415k;
            if (i10 == 1) {
                fArr = f25447l;
            } else if (i10 == 3) {
                fArr = f25449n;
            }
            GLES20.glUniformMatrix3fv(this.f25460j, 1, false, fArr, 0);
            int[] iArr = (int[]) Assertions.checkNotNull(iVar3.f77414j);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) Assertions.checkNotNull(iVar3.f77413i);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iVar3.f77412h;
                if (i11 != 0) {
                    i12 = (i12 + 1) / 2;
                }
                int i13 = i12;
                GLES20.glActiveTexture(33984 + i11);
                GLES20.glBindTexture(3553, this.f25453b[i11]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i11], i13, 0, 6409, 5121, byteBufferArr[i11]);
            }
            int i14 = iVar3.f77411g;
            int i15 = (i14 + 1) / 2;
            int[] iArr2 = {i14, i15, i15};
            for (int i16 = 0; i16 < 3; i16++) {
                if (this.f25455e[i16] != iArr2[i16] || this.f25456f[i16] != iArr[i16]) {
                    Assertions.checkState(iArr[i16] != 0);
                    float f10 = iArr2[i16] / iArr[i16];
                    this.f25458h[i16] = GlUtil.createBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f10, 0.0f, f10, 1.0f});
                    GLES20.glVertexAttribPointer(this.f25454c[i16], 2, 5126, false, 0, (Buffer) this.f25458h[i16]);
                    this.f25455e[i16] = iArr2[i16];
                    this.f25456f[i16] = iArr[i16];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to draw a frame", e10);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                GlProgram glProgram = new GlProgram("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f25459i = glProgram;
                GLES20.glVertexAttribPointer(glProgram.getAttributeArrayLocationAndEnable("in_pos"), 2, 5126, false, 0, (Buffer) f25451p);
                this.f25454c[0] = this.f25459i.getAttributeArrayLocationAndEnable("in_tc_y");
                this.f25454c[1] = this.f25459i.getAttributeArrayLocationAndEnable("in_tc_u");
                this.f25454c[2] = this.f25459i.getAttributeArrayLocationAndEnable("in_tc_v");
                this.f25460j = this.f25459i.getUniformLocation("mColorConversion");
                GlUtil.checkGlError();
                a();
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e10);
            }
        }

        public void setOutputBuffer(k2.i iVar) {
            k2.i iVar2 = (k2.i) this.f25457g.getAndSet(iVar);
            if (iVar2 != null) {
                iVar2.release();
            }
            this.f25452a.requestRender();
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    @Deprecated
    public c getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    @Override // com.google.android.exoplayer2.video.c
    public void setOutputBuffer(k2.i iVar) {
        this.f25446a.setOutputBuffer(iVar);
    }

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f25446a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }
}
