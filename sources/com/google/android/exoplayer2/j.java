package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
final class j implements com.google.android.exoplayer2.util.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.u f22960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f22961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h3 f22962c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.exoplayer2.util.n f22963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22964f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22965g;

    public interface a {
        void onPlaybackParametersChanged(z2 z2Var);
    }

    public j(a aVar, com.google.android.exoplayer2.util.b bVar) {
        this.f22961b = aVar;
        this.f22960a = new com.google.android.exoplayer2.util.u(bVar);
    }

    private boolean a(boolean z10) {
        h3 h3Var = this.f22962c;
        return h3Var == null || h3Var.isEnded() || (!this.f22962c.isReady() && (z10 || this.f22962c.hasReadStreamToEnd()));
    }

    private void b(boolean z10) {
        if (a(z10)) {
            this.f22964f = true;
            if (this.f22965g) {
                this.f22960a.start();
                return;
            }
            return;
        }
        com.google.android.exoplayer2.util.n nVar = (com.google.android.exoplayer2.util.n) Assertions.checkNotNull(this.f22963e);
        long positionUs = nVar.getPositionUs();
        if (this.f22964f) {
            if (positionUs < this.f22960a.getPositionUs()) {
                this.f22960a.stop();
                return;
            } else {
                this.f22964f = false;
                if (this.f22965g) {
                    this.f22960a.start();
                }
            }
        }
        this.f22960a.resetPosition(positionUs);
        z2 playbackParameters = nVar.getPlaybackParameters();
        if (playbackParameters.equals(this.f22960a.getPlaybackParameters())) {
            return;
        }
        this.f22960a.setPlaybackParameters(playbackParameters);
        this.f22961b.onPlaybackParametersChanged(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.util.n
    public z2 getPlaybackParameters() {
        com.google.android.exoplayer2.util.n nVar = this.f22963e;
        return nVar != null ? nVar.getPlaybackParameters() : this.f22960a.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.util.n
    public long getPositionUs() {
        return this.f22964f ? this.f22960a.getPositionUs() : ((com.google.android.exoplayer2.util.n) Assertions.checkNotNull(this.f22963e)).getPositionUs();
    }

    public void onRendererDisabled(h3 h3Var) {
        if (h3Var == this.f22962c) {
            this.f22963e = null;
            this.f22962c = null;
            this.f22964f = true;
        }
    }

    public void onRendererEnabled(h3 h3Var) throws ExoPlaybackException {
        com.google.android.exoplayer2.util.n nVar;
        com.google.android.exoplayer2.util.n mediaClock = h3Var.getMediaClock();
        if (mediaClock == null || mediaClock == (nVar = this.f22963e)) {
            return;
        }
        if (nVar != null) {
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f22963e = mediaClock;
        this.f22962c = h3Var;
        mediaClock.setPlaybackParameters(this.f22960a.getPlaybackParameters());
    }

    public void resetPosition(long j10) {
        this.f22960a.resetPosition(j10);
    }

    @Override // com.google.android.exoplayer2.util.n
    public void setPlaybackParameters(z2 z2Var) {
        com.google.android.exoplayer2.util.n nVar = this.f22963e;
        if (nVar != null) {
            nVar.setPlaybackParameters(z2Var);
            z2Var = this.f22963e.getPlaybackParameters();
        }
        this.f22960a.setPlaybackParameters(z2Var);
    }

    public void start() {
        this.f22965g = true;
        this.f22960a.start();
    }

    public void stop() {
        this.f22965g = false;
        this.f22960a.stop();
    }

    public long syncAndGetPositionUs(boolean z10) {
        b(z10);
        return getPositionUs();
    }
}
