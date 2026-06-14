package io.odeeo.internal.d;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k implements io.odeeo.internal.s0.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.a0 f71053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f71054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public p0 f71055c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.s0.r f71056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f71057f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f71058g;

    public interface a {
        void onPlaybackParametersChanged(k0 k0Var);
    }

    public k(a aVar, io.odeeo.internal.s0.d dVar) {
        this.f71054b = aVar;
        this.f71053a = new io.odeeo.internal.s0.a0(dVar);
    }

    public final boolean a(boolean z10) {
        p0 p0Var = this.f71055c;
        return p0Var == null || p0Var.isEnded() || (!this.f71055c.isReady() && (z10 || this.f71055c.hasReadStreamToEnd()));
    }

    public final void b(boolean z10) {
        if (a(z10)) {
            this.f71057f = true;
            if (this.f71058g) {
                this.f71053a.start();
                return;
            }
            return;
        }
        io.odeeo.internal.s0.r rVar = (io.odeeo.internal.s0.r) io.odeeo.internal.s0.a.checkNotNull(this.f71056e);
        long positionUs = rVar.getPositionUs();
        if (this.f71057f) {
            if (positionUs < this.f71053a.getPositionUs()) {
                this.f71053a.stop();
                return;
            } else {
                this.f71057f = false;
                if (this.f71058g) {
                    this.f71053a.start();
                }
            }
        }
        this.f71053a.resetPosition(positionUs);
        k0 playbackParameters = rVar.getPlaybackParameters();
        if (playbackParameters.equals(this.f71053a.getPlaybackParameters())) {
            return;
        }
        this.f71053a.setPlaybackParameters(playbackParameters);
        this.f71054b.onPlaybackParametersChanged(playbackParameters);
    }

    @Override // io.odeeo.internal.s0.r
    public k0 getPlaybackParameters() {
        io.odeeo.internal.s0.r rVar = this.f71056e;
        return rVar != null ? rVar.getPlaybackParameters() : this.f71053a.getPlaybackParameters();
    }

    @Override // io.odeeo.internal.s0.r
    public long getPositionUs() {
        return this.f71057f ? this.f71053a.getPositionUs() : ((io.odeeo.internal.s0.r) io.odeeo.internal.s0.a.checkNotNull(this.f71056e)).getPositionUs();
    }

    public void onRendererDisabled(p0 p0Var) {
        if (p0Var == this.f71055c) {
            this.f71056e = null;
            this.f71055c = null;
            this.f71057f = true;
        }
    }

    public void onRendererEnabled(p0 p0Var) throws n {
        io.odeeo.internal.s0.r rVar;
        io.odeeo.internal.s0.r mediaClock = p0Var.getMediaClock();
        if (mediaClock == null || mediaClock == (rVar = this.f71056e)) {
            return;
        }
        if (rVar != null) {
            throw n.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f71056e = mediaClock;
        this.f71055c = p0Var;
        mediaClock.setPlaybackParameters(this.f71053a.getPlaybackParameters());
    }

    public void resetPosition(long j10) {
        this.f71053a.resetPosition(j10);
    }

    @Override // io.odeeo.internal.s0.r
    public void setPlaybackParameters(k0 k0Var) {
        io.odeeo.internal.s0.r rVar = this.f71056e;
        if (rVar != null) {
            rVar.setPlaybackParameters(k0Var);
            k0Var = this.f71056e.getPlaybackParameters();
        }
        this.f71053a.setPlaybackParameters(k0Var);
    }

    public void start() {
        this.f71058g = true;
        this.f71053a.start();
    }

    public void stop() {
        this.f71058g = false;
        this.f71053a.stop();
    }

    public long syncAndGetPositionUs(boolean z10) {
        b(z10);
        return getPositionUs();
    }
}
