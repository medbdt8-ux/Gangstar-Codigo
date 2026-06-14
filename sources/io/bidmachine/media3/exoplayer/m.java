package io.bidmachine.media3.exoplayer;

import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
final class m implements m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p4 f59967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f59968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j4 f59969c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m3 f59970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f59971f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f59972g;

    public interface a {
        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);
    }

    public m(a aVar, io.bidmachine.media3.common.util.f fVar) {
        this.f59968b = aVar;
        this.f59967a = new p4(fVar);
    }

    private boolean a(boolean z10) {
        j4 j4Var = this.f59969c;
        return j4Var == null || j4Var.isEnded() || (z10 && this.f59969c.getState() != 2) || (!this.f59969c.isReady() && (z10 || this.f59969c.hasReadStreamToEnd()));
    }

    private void b(boolean z10) {
        if (a(z10)) {
            this.f59971f = true;
            if (this.f59972g) {
                this.f59967a.start();
                return;
            }
            return;
        }
        m3 m3Var = (m3) Assertions.checkNotNull(this.f59970e);
        long positionUs = m3Var.getPositionUs();
        if (this.f59971f) {
            if (positionUs < this.f59967a.getPositionUs()) {
                this.f59967a.stop();
                return;
            } else {
                this.f59971f = false;
                if (this.f59972g) {
                    this.f59967a.start();
                }
            }
        }
        this.f59967a.resetPosition(positionUs);
        PlaybackParameters playbackParameters = m3Var.getPlaybackParameters();
        if (playbackParameters.equals(this.f59967a.getPlaybackParameters())) {
            return;
        }
        this.f59967a.setPlaybackParameters(playbackParameters);
        this.f59968b.onPlaybackParametersChanged(playbackParameters);
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public PlaybackParameters getPlaybackParameters() {
        m3 m3Var = this.f59970e;
        return m3Var != null ? m3Var.getPlaybackParameters() : this.f59967a.getPlaybackParameters();
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public long getPositionUs() {
        return this.f59971f ? this.f59967a.getPositionUs() : ((m3) Assertions.checkNotNull(this.f59970e)).getPositionUs();
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public boolean hasSkippedSilenceSinceLastCall() {
        return this.f59971f ? this.f59967a.hasSkippedSilenceSinceLastCall() : ((m3) Assertions.checkNotNull(this.f59970e)).hasSkippedSilenceSinceLastCall();
    }

    public void onRendererDisabled(j4 j4Var) {
        if (j4Var == this.f59969c) {
            this.f59970e = null;
            this.f59969c = null;
            this.f59971f = true;
        }
    }

    public void onRendererEnabled(j4 j4Var) throws ExoPlaybackException {
        m3 m3Var;
        m3 mediaClock = j4Var.getMediaClock();
        if (mediaClock == null || mediaClock == (m3Var = this.f59970e)) {
            return;
        }
        if (m3Var != null) {
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f59970e = mediaClock;
        this.f59969c = j4Var;
        mediaClock.setPlaybackParameters(this.f59967a.getPlaybackParameters());
    }

    public void resetPosition(long j10) {
        this.f59967a.resetPosition(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        m3 m3Var = this.f59970e;
        if (m3Var != null) {
            m3Var.setPlaybackParameters(playbackParameters);
            playbackParameters = this.f59970e.getPlaybackParameters();
        }
        this.f59967a.setPlaybackParameters(playbackParameters);
    }

    public void start() {
        this.f59972g = true;
        this.f59967a.start();
    }

    public void stop() {
        this.f59972g = false;
        this.f59967a.stop();
    }

    public long syncAndGetPositionUs(boolean z10) {
        b(z10);
        return getPositionUs();
    }
}
