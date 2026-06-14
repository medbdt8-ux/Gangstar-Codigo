package io.odeeo.internal.s0;

import io.odeeo.internal.d.k0;

/* JADX INFO: loaded from: classes10.dex */
public final class a0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f74853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f74854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f74855c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f74856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k0 f74857f = k0.f71059d;

    public a0(d dVar) {
        this.f74853a = dVar;
    }

    @Override // io.odeeo.internal.s0.r
    public k0 getPlaybackParameters() {
        return this.f74857f;
    }

    @Override // io.odeeo.internal.s0.r
    public long getPositionUs() {
        long j10 = this.f74855c;
        if (!this.f74854b) {
            return j10;
        }
        long jElapsedRealtime = this.f74853a.elapsedRealtime() - this.f74856e;
        k0 k0Var = this.f74857f;
        return j10 + (k0Var.f71061a == 1.0f ? g0.msToUs(jElapsedRealtime) : k0Var.getMediaTimeUsForPlayoutTimeMs(jElapsedRealtime));
    }

    public void resetPosition(long j10) {
        this.f74855c = j10;
        if (this.f74854b) {
            this.f74856e = this.f74853a.elapsedRealtime();
        }
    }

    @Override // io.odeeo.internal.s0.r
    public void setPlaybackParameters(k0 k0Var) {
        if (this.f74854b) {
            resetPosition(getPositionUs());
        }
        this.f74857f = k0Var;
    }

    public void start() {
        if (this.f74854b) {
            return;
        }
        this.f74856e = this.f74853a.elapsedRealtime();
        this.f74854b = true;
    }

    public void stop() {
        if (this.f74854b) {
            resetPosition(getPositionUs());
            this.f74854b = false;
        }
    }
}
