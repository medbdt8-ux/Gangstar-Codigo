package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.GlProgram;
import io.bidmachine.media3.common.util.GlUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f61157b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f61158a;

    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final float[] f61159l = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final float[] f61160m = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final float[] f61161n = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String[] f61162o = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final FloatBuffer f61163p = GlUtil.createBuffer(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GLSurfaceView f61164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f61165b = new int[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f61166c = new int[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f61167e = new int[3];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f61168f = new int[3];

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final AtomicReference f61169g = new AtomicReference();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final FloatBuffer[] f61170h = new FloatBuffer[3];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private GlProgram f61171i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f61172j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private q7.g f61173k;

        public a(GLSurfaceView gLSurfaceView) {
            this.f61164a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.f61167e;
                this.f61168f[i10] = -1;
                iArr[i10] = -1;
            }
        }

        private void a() {
            try {
                GLES20.glGenTextures(3, this.f61165b, 0);
                for (int i10 = 0; i10 < 3; i10++) {
                    GLES20.glUniform1i(this.f61171i.getUniformLocation(f61162o[i10]), i10);
                    GLES20.glActiveTexture(33984 + i10);
                    GlUtil.bindTexture(3553, this.f61165b[i10], 9729);
                }
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e10);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            q7.g gVar = (q7.g) this.f61169g.getAndSet(null);
            if (gVar == null && this.f61173k == null) {
                return;
            }
            if (gVar != null) {
                q7.g gVar2 = this.f61173k;
                if (gVar2 != null) {
                    gVar2.release();
                }
                this.f61173k = gVar;
            }
            q7.g gVar3 = (q7.g) Assertions.checkNotNull(this.f61173k);
            float[] fArr = f61160m;
            int i10 = gVar3.f81953l;
            if (i10 == 1) {
                fArr = f61159l;
            } else if (i10 == 3) {
                fArr = f61161n;
            }
            GLES20.glUniformMatrix3fv(this.f61172j, 1, false, fArr, 0);
            int[] iArr = (int[]) Assertions.checkNotNull(gVar3.f81952k);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) Assertions.checkNotNull(gVar3.f81951j);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = gVar3.f81950i;
                if (i11 != 0) {
                    i12 = (i12 + 1) / 2;
                }
                int i13 = i12;
                GLES20.glActiveTexture(33984 + i11);
                GLES20.glBindTexture(3553, this.f61165b[i11]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i11], i13, 0, 6409, 5121, byteBufferArr[i11]);
            }
            int i14 = gVar3.f81949h;
            int i15 = (i14 + 1) / 2;
            int[] iArr2 = {i14, i15, i15};
            for (int i16 = 0; i16 < 3; i16++) {
                if (this.f61167e[i16] != iArr2[i16] || this.f61168f[i16] != iArr[i16]) {
                    Assertions.checkState(iArr[i16] != 0);
                    float f10 = iArr2[i16] / iArr[i16];
                    this.f61170h[i16] = GlUtil.createBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f10, 0.0f, f10, 1.0f});
                    GLES20.glVertexAttribPointer(this.f61166c[i16], 2, 5126, false, 0, (Buffer) this.f61170h[i16]);
                    this.f61167e[i16] = iArr2[i16];
                    this.f61168f[i16] = iArr[i16];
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
                this.f61171i = glProgram;
                GLES20.glVertexAttribPointer(glProgram.getAttributeArrayLocationAndEnable("in_pos"), 2, 5126, false, 0, (Buffer) f61163p);
                this.f61166c[0] = this.f61171i.getAttributeArrayLocationAndEnable("in_tc_y");
                this.f61166c[1] = this.f61171i.getAttributeArrayLocationAndEnable("in_tc_u");
                this.f61166c[2] = this.f61171i.getAttributeArrayLocationAndEnable("in_tc_v");
                this.f61172j = this.f61171i.getUniformLocation("mColorConversion");
                GlUtil.checkGlError();
                a();
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e10);
            }
        }

        public void setOutputBuffer(q7.g gVar) {
            q7.g gVar2 = (q7.g) this.f61169g.getAndSet(gVar);
            if (gVar2 != null) {
                gVar2.release();
            }
            this.f61164a.requestRender();
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    @Deprecated
    public r getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.video.r
    public void setOutputBuffer(q7.g gVar) {
        this.f61158a.setOutputBuffer(gVar);
    }

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f61158a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }
}
