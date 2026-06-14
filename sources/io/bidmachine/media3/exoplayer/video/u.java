package io.bidmachine.media3.exoplayer.video;

import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.video.t;

/* JADX INFO: loaded from: classes9.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f61412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f61413b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f61422k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t.a f61414c = new t.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.a0 f61415d = new io.bidmachine.media3.common.util.a0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.a0 f61416e = new io.bidmachine.media3.common.util.a0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.q f61417f = new io.bidmachine.media3.common.util.q();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f61418g = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VideoSize f61421j = VideoSize.f57785e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f61419h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f61420i = -9223372036854775807L;

    interface a {
        void dropFrame();

        void onVideoSizeChanged(VideoSize videoSize);

        void renderFrame(long j10, long j11, boolean z10);
    }

    public u(a aVar, t tVar) {
        this.f61412a = aVar;
        this.f61413b = tVar;
    }

    private void a() {
        this.f61417f.remove();
        this.f61412a.dropFrame();
    }

    private static Object b(io.bidmachine.media3.common.util.a0 a0Var) {
        Assertions.checkArgument(a0Var.size() > 0);
        while (a0Var.size() > 1) {
            a0Var.pollFirst();
        }
        return Assertions.checkNotNull(a0Var.pollFirst());
    }

    private boolean c(long j10) {
        Long l10 = (Long) this.f61416e.pollFloor(j10);
        if (l10 == null || l10.longValue() == this.f61422k) {
            return false;
        }
        this.f61422k = l10.longValue();
        return true;
    }

    private boolean d(long j10) {
        VideoSize videoSize = (VideoSize) this.f61415d.pollFloor(j10);
        if (videoSize == null || videoSize.equals(VideoSize.f57785e) || videoSize.equals(this.f61421j)) {
            return false;
        }
        this.f61421j = videoSize;
        return true;
    }

    private void e(boolean z10) {
        long jRemove = this.f61417f.remove();
        if (d(jRemove)) {
            this.f61412a.onVideoSizeChanged(this.f61421j);
        }
        this.f61412a.renderFrame(z10 ? -1L : this.f61414c.getReleaseTimeNs(), jRemove, this.f61413b.onFrameReleasedIsFirstFrame());
    }

    public void flush() {
        this.f61417f.clear();
        this.f61418g = -9223372036854775807L;
        this.f61419h = -9223372036854775807L;
        this.f61420i = -9223372036854775807L;
        if (this.f61416e.size() > 0) {
            Long l10 = (Long) b(this.f61416e);
            l10.longValue();
            this.f61416e.add(0L, l10);
        }
        if (this.f61415d.size() > 0) {
            this.f61415d.add(0L, (VideoSize) b(this.f61415d));
        }
    }

    public boolean isEnded() {
        long j10 = this.f61420i;
        return j10 != -9223372036854775807L && this.f61419h == j10;
    }

    public void onFrameAvailableForRendering(long j10) {
        this.f61417f.add(j10);
        this.f61418g = j10;
        this.f61420i = -9223372036854775807L;
    }

    public void onStreamStartPositionChanged(long j10) {
        io.bidmachine.media3.common.util.a0 a0Var = this.f61416e;
        long j11 = this.f61418g;
        a0Var.add(j11 == -9223372036854775807L ? 0L : j11 + 1, Long.valueOf(j10));
    }

    public void onVideoSizeChanged(int i10, int i11) {
        io.bidmachine.media3.common.util.a0 a0Var = this.f61415d;
        long j10 = this.f61418g;
        a0Var.add(j10 == -9223372036854775807L ? 0L : j10 + 1, new VideoSize(i10, i11));
    }

    public void render(long j10, long j11) throws ExoPlaybackException {
        while (!this.f61417f.isEmpty()) {
            long jElement = this.f61417f.element();
            if (c(jElement)) {
                this.f61413b.onProcessedStreamChange();
            }
            int frameReleaseAction = this.f61413b.getFrameReleaseAction(jElement, j10, j11, this.f61422k, false, false, this.f61414c);
            if (frameReleaseAction == 0 || frameReleaseAction == 1) {
                this.f61419h = jElement;
                e(frameReleaseAction == 0);
            } else if (frameReleaseAction == 2 || frameReleaseAction == 3) {
                this.f61419h = jElement;
                a();
            } else {
                if (frameReleaseAction != 4) {
                    if (frameReleaseAction != 5) {
                        throw new IllegalStateException(String.valueOf(frameReleaseAction));
                    }
                    return;
                }
                this.f61419h = jElement;
            }
        }
    }

    public void signalEndOfInput() {
        this.f61420i = this.f61418g;
    }
}
