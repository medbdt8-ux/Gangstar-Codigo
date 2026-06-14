package io.odeeo.internal.u0;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.d0;
import io.odeeo.internal.s0.m;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements io.odeeo.internal.t0.j, a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SurfaceTexture f75345k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public byte[] f75348n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f75336a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f75337b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f75338c = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f75339e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0<Long> f75340f = new d0<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0<e> f75341g = new d0<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f75342h = new float[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f75343i = new float[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile int f75346l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f75347m = -1;

    public void drawFrame(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        m.checkGlError();
        if (this.f75336a.compareAndSet(true, false)) {
            ((SurfaceTexture) io.odeeo.internal.s0.a.checkNotNull(this.f75345k)).updateTexImage();
            m.checkGlError();
            if (this.f75337b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f75342h, 0);
            }
            long timestamp = this.f75345k.getTimestamp();
            Long lPoll = this.f75340f.poll(timestamp);
            if (lPoll != null) {
                this.f75339e.pollRotationMatrix(this.f75342h, lPoll.longValue());
            }
            e eVarPollFloor = this.f75341g.pollFloor(timestamp);
            if (eVarPollFloor != null) {
                this.f75338c.setProjection(eVarPollFloor);
            }
        }
        Matrix.multiplyMM(this.f75343i, 0, fArr, 0, this.f75342h, 0);
        this.f75338c.a(this.f75344j, this.f75343i, z10);
    }

    public SurfaceTexture init() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        m.checkGlError();
        this.f75338c.a();
        m.checkGlError();
        this.f75344j = m.createExternalTexture();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f75344j);
        this.f75345k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: cc.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f5265a.a(surfaceTexture2);
            }
        });
        return this.f75345k;
    }

    @Override // io.odeeo.internal.u0.a
    public void onCameraMotion(long j10, float[] fArr) {
        this.f75339e.setRotation(j10, fArr);
    }

    @Override // io.odeeo.internal.u0.a
    public void onCameraMotionReset() {
        this.f75340f.clear();
        this.f75339e.reset();
        this.f75337b.set(true);
    }

    @Override // io.odeeo.internal.t0.j
    public void onVideoFrameAboutToBeRendered(long j10, long j11, t tVar, @Nullable MediaFormat mediaFormat) {
        this.f75340f.add(j11, Long.valueOf(j10));
        a(tVar.f71258v, tVar.f71259w, j11);
    }

    public void setDefaultStereoMode(int i10) {
        this.f75346l = i10;
    }

    public void shutdown() {
        this.f75338c.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SurfaceTexture surfaceTexture) {
        this.f75336a.set(true);
    }

    public final void a(@Nullable byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f75348n;
        int i11 = this.f75347m;
        this.f75348n = bArr;
        if (i10 == -1) {
            i10 = this.f75346l;
        }
        this.f75347m = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f75348n)) {
            return;
        }
        byte[] bArr3 = this.f75348n;
        e eVarDecode = bArr3 != null ? f.decode(bArr3, this.f75347m) : null;
        if (eVarDecode == null || !g.isSupported(eVarDecode)) {
            eVarDecode = e.createEquirectangular(this.f75347m);
        }
        this.f75341g.add(j10, eVarDecode);
    }
}
