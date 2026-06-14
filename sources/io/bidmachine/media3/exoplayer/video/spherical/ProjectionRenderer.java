package io.bidmachine.media3.exoplayer.video.spherical;

import android.opengl.GLES20;
import android.util.Log;
import io.bidmachine.media3.common.util.GlProgram;
import io.bidmachine.media3.common.util.GlUtil;
import io.bidmachine.media3.exoplayer.video.spherical.Projection;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes9.dex */
final class ProjectionRenderer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f61320j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float[] f61321k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f61322l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f61323m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f61324n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f61325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f61326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f61327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GlProgram f61328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f61332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f61333i;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f61335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f61336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f61337d;

        public a(Projection.b bVar) {
            this.f61334a = bVar.getVertexCount();
            this.f61335b = GlUtil.createBuffer(bVar.f61318c);
            this.f61336c = GlUtil.createBuffer(bVar.f61319d);
            int i10 = bVar.f61317b;
            if (i10 == 1) {
                this.f61337d = 5;
            } else if (i10 != 2) {
                this.f61337d = 4;
            } else {
                this.f61337d = 6;
            }
        }
    }

    ProjectionRenderer() {
    }

    public static boolean isSupported(Projection projection) {
        Projection.a aVar = projection.f61311a;
        Projection.a aVar2 = projection.f61312b;
        return aVar.getSubMeshCount() == 1 && aVar.getSubMesh(0).f61316a == 0 && aVar2.getSubMeshCount() == 1 && aVar2.getSubMesh(0).f61316a == 0;
    }

    public void draw(int i10, float[] fArr, boolean z10) {
        a aVar = z10 ? this.f61327c : this.f61326b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f61325a;
        GLES20.glUniformMatrix3fv(this.f61330f, 1, false, i11 == 1 ? z10 ? f61322l : f61321k : i11 == 2 ? z10 ? f61324n : f61323m : f61320j, 0);
        GLES20.glUniformMatrix4fv(this.f61329e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f61333i, 0);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e10) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e10);
        }
        GLES20.glVertexAttribPointer(this.f61331g, 3, 5126, false, 12, (Buffer) aVar.f61335b);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e11) {
            Log.e("ProjectionRenderer", "Failed to load position data", e11);
        }
        GLES20.glVertexAttribPointer(this.f61332h, 2, 5126, false, 8, (Buffer) aVar.f61336c);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e12) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e12);
        }
        GLES20.glDrawArrays(aVar.f61337d, 0, aVar.f61334a);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e13) {
            Log.e("ProjectionRenderer", "Failed to render", e13);
        }
    }

    public void init() {
        try {
            GlProgram glProgram = new GlProgram("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f61328d = glProgram;
            this.f61329e = glProgram.getUniformLocation("uMvpMatrix");
            this.f61330f = this.f61328d.getUniformLocation("uTexMatrix");
            this.f61331g = this.f61328d.getAttributeArrayLocationAndEnable("aPosition");
            this.f61332h = this.f61328d.getAttributeArrayLocationAndEnable("aTexCoords");
            this.f61333i = this.f61328d.getUniformLocation("uTexture");
        } catch (GlUtil.GlException e10) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }

    public void setProjection(Projection projection) {
        if (isSupported(projection)) {
            this.f61325a = projection.f61313c;
            a aVar = new a(projection.f61311a.getSubMesh(0));
            this.f61326b = aVar;
            if (!projection.f61314d) {
                aVar = new a(projection.f61312b.getSubMesh(0));
            }
            this.f61327c = aVar;
        }
    }

    public void shutdown() {
        GlProgram glProgram = this.f61328d;
        if (glProgram != null) {
            try {
                glProgram.delete();
            } catch (GlUtil.GlException e10) {
                Log.e("ProjectionRenderer", "Failed to delete the shader program", e10);
            }
        }
    }
}
