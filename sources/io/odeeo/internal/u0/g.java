package io.odeeo.internal.u0;

import android.opengl.GLES20;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.m;
import io.odeeo.internal.u0.e;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f75316j = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f75317k = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f75318l = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float[] f75319m = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float[] f75320n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final float[] f75321o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final float[] f75322p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public a f75324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public a f75325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m.d f75326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f75327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f75329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f75330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f75331i;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final FloatBuffer f75333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final FloatBuffer f75334c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f75335d;

        public a(e.b bVar) {
            this.f75332a = bVar.getVertexCount();
            this.f75333b = m.createBuffer(bVar.f75314c);
            this.f75334c = m.createBuffer(bVar.f75315d);
            int i10 = bVar.f75313b;
            if (i10 == 1) {
                this.f75335d = 5;
            } else if (i10 != 2) {
                this.f75335d = 4;
            } else {
                this.f75335d = 6;
            }
        }
    }

    public static boolean isSupported(e eVar) {
        e.a aVar = eVar.f75307a;
        e.a aVar2 = eVar.f75308b;
        return aVar.getSubMeshCount() == 1 && aVar.getSubMesh(0).f75312a == 0 && aVar2.getSubMeshCount() == 1 && aVar2.getSubMesh(0).f75312a == 0;
    }

    public void a() {
        m.d dVar = new m.d(f75316j, f75317k);
        this.f75326d = dVar;
        this.f75327e = dVar.getUniformLocation("uMvpMatrix");
        this.f75328f = this.f75326d.getUniformLocation("uTexMatrix");
        this.f75329g = this.f75326d.getAttribLocation("aPosition");
        this.f75330h = this.f75326d.getAttribLocation("aTexCoords");
        this.f75331i = this.f75326d.getUniformLocation("uTexture");
    }

    public void b() {
        m.d dVar = this.f75326d;
        if (dVar != null) {
            dVar.delete();
        }
    }

    public void setProjection(e eVar) {
        if (isSupported(eVar)) {
            this.f75323a = eVar.f75309c;
            a aVar = new a(eVar.f75307a.getSubMesh(0));
            this.f75324b = aVar;
            if (!eVar.f75310d) {
                aVar = new a(eVar.f75308b.getSubMesh(0));
            }
            this.f75325c = aVar;
        }
    }

    public void a(int i10, float[] fArr, boolean z10) {
        float[] fArr2;
        a aVar = z10 ? this.f75325c : this.f75324b;
        if (aVar == null) {
            return;
        }
        ((m.d) io.odeeo.internal.s0.a.checkNotNull(this.f75326d)).use();
        m.checkGlError();
        GLES20.glEnableVertexAttribArray(this.f75329g);
        GLES20.glEnableVertexAttribArray(this.f75330h);
        m.checkGlError();
        int i11 = this.f75323a;
        if (i11 == 1) {
            fArr2 = z10 ? f75320n : f75319m;
        } else if (i11 == 2) {
            fArr2 = z10 ? f75322p : f75321o;
        } else {
            fArr2 = f75318l;
        }
        GLES20.glUniformMatrix3fv(this.f75328f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f75327e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f75331i, 0);
        m.checkGlError();
        GLES20.glVertexAttribPointer(this.f75329g, 3, 5126, false, 12, (Buffer) aVar.f75333b);
        m.checkGlError();
        GLES20.glVertexAttribPointer(this.f75330h, 2, 5126, false, 8, (Buffer) aVar.f75334c);
        m.checkGlError();
        GLES20.glDrawArrays(aVar.f75335d, 0, aVar.f75332a);
        m.checkGlError();
        GLES20.glDisableVertexAttribArray(this.f75329g);
        GLES20.glDisableVertexAttribArray(this.f75330h);
    }
}
