package com.google.android.exoplayer2.video.spherical;

import android.opengl.GLES20;
import android.util.Log;
import com.google.android.exoplayer2.util.GlProgram;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.video.spherical.Projection;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class ProjectionRenderer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f25550j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float[] f25551k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f25552l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f25553m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f25554n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f25556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f25557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GlProgram f25558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f25562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f25563i;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f25565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f25566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f25567d;

        public a(Projection.b bVar) {
            this.f25564a = bVar.getVertexCount();
            this.f25565b = GlUtil.createBuffer(bVar.f25548c);
            this.f25566c = GlUtil.createBuffer(bVar.f25549d);
            int i10 = bVar.f25547b;
            if (i10 == 1) {
                this.f25567d = 5;
            } else if (i10 != 2) {
                this.f25567d = 4;
            } else {
                this.f25567d = 6;
            }
        }
    }

    ProjectionRenderer() {
    }

    public static boolean isSupported(Projection projection) {
        Projection.a aVar = projection.f25541a;
        Projection.a aVar2 = projection.f25542b;
        return aVar.getSubMeshCount() == 1 && aVar.getSubMesh(0).f25546a == 0 && aVar2.getSubMeshCount() == 1 && aVar2.getSubMesh(0).f25546a == 0;
    }

    public void draw(int i10, float[] fArr, boolean z10) {
        a aVar = z10 ? this.f25557c : this.f25556b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f25555a;
        GLES20.glUniformMatrix3fv(this.f25560f, 1, false, i11 == 1 ? z10 ? f25552l : f25551k : i11 == 2 ? z10 ? f25554n : f25553m : f25550j, 0);
        GLES20.glUniformMatrix4fv(this.f25559e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f25563i, 0);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e10) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e10);
        }
        GLES20.glVertexAttribPointer(this.f25561g, 3, 5126, false, 12, (Buffer) aVar.f25565b);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e11) {
            Log.e("ProjectionRenderer", "Failed to load position data", e11);
        }
        GLES20.glVertexAttribPointer(this.f25562h, 2, 5126, false, 8, (Buffer) aVar.f25566c);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e12) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e12);
        }
        GLES20.glDrawArrays(aVar.f25567d, 0, aVar.f25564a);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e13) {
            Log.e("ProjectionRenderer", "Failed to render", e13);
        }
    }

    public void init() {
        try {
            GlProgram glProgram = new GlProgram("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f25558d = glProgram;
            this.f25559e = glProgram.getUniformLocation("uMvpMatrix");
            this.f25560f = this.f25558d.getUniformLocation("uTexMatrix");
            this.f25561g = this.f25558d.getAttributeArrayLocationAndEnable("aPosition");
            this.f25562h = this.f25558d.getAttributeArrayLocationAndEnable("aTexCoords");
            this.f25563i = this.f25558d.getUniformLocation("uTexture");
        } catch (GlUtil.GlException e10) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }

    public void setProjection(Projection projection) {
        if (isSupported(projection)) {
            this.f25555a = projection.f25543c;
            a aVar = new a(projection.f25541a.getSubMesh(0));
            this.f25556b = aVar;
            if (!projection.f25544d) {
                aVar = new a(projection.f25542b.getSubMesh(0));
            }
            this.f25557c = aVar;
        }
    }

    public void shutdown() {
        GlProgram glProgram = this.f25558d;
        if (glProgram != null) {
            try {
                glProgram.delete();
            } catch (GlUtil.GlException e10) {
                Log.e("ProjectionRenderer", "Failed to delete the shader program", e10);
            }
        }
    }
}
