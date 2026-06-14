package io.bidmachine.media3.exoplayer;

import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class p4 implements m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.f f60351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f60352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f60353c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f60354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PlaybackParameters f60355f = PlaybackParameters.f57591d;

    public p4(io.bidmachine.media3.common.util.f fVar) {
        this.f60351a = fVar;
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public PlaybackParameters getPlaybackParameters() {
        return this.f60355f;
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public long getPositionUs() {
        long j10 = this.f60353c;
        if (!this.f60352b) {
            return j10;
        }
        long jElapsedRealtime = this.f60351a.elapsedRealtime() - this.f60354e;
        PlaybackParameters playbackParameters = this.f60355f;
        return j10 + (playbackParameters.f57594a == 1.0f ? Util.msToUs(jElapsedRealtime) : playbackParameters.getMediaTimeUsForPlayoutTimeMs(jElapsedRealtime));
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public /* bridge */ /* synthetic */ boolean hasSkippedSilenceSinceLastCall() {
        return super.hasSkippedSilenceSinceLastCall();
    }

    public void resetPosition(long j10) {
        this.f60353c = j10;
        if (this.f60352b) {
            this.f60354e = this.f60351a.elapsedRealtime();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (this.f60352b) {
            resetPosition(getPositionUs());
        }
        this.f60355f = playbackParameters;
    }

    public void start() {
        if (this.f60352b) {
            return;
        }
        this.f60354e = this.f60351a.elapsedRealtime();
        this.f60352b = true;
    }

    public void stop() {
        if (this.f60352b) {
            resetPosition(getPositionUs());
            this.f60352b = false;
        }
    }
}
