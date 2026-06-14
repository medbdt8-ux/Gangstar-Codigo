package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class ClippingMediaSource extends k1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f60416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f60417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f60418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f60419p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f60420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f60421r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ArrayList f60422s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Timeline.Window f60423t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f60424u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private IllegalClippingException f60425v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f60426w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f60427x;

    public static final class IllegalClippingException extends IOException {
        public final int reason;

        public IllegalClippingException(int i10) {
            this(i10, -9223372036854775807L, -9223372036854775807L);
        }

        private static String a(int i10, long j10, long j11) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 == 1) {
                return "not seekable to start";
            }
            if (i10 != 2) {
                return "unknown";
            }
            Assertions.checkState((j10 == -9223372036854775807L || j11 == -9223372036854775807L) ? false : true);
            return "start exceeds end. Start time: " + j10 + ", End time: " + j11;
        }

        public IllegalClippingException(int i10, long j10, long j11) {
            super("Illegal clipping: " + a(i10, j10, j11));
            this.reason = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z f60428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f60429b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f60432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f60433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f60434g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f60435h;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f60431d = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f60430c = Long.MIN_VALUE;

        public b(z zVar) {
            this.f60428a = (z) Assertions.checkNotNull(zVar);
        }

        public ClippingMediaSource build() {
            this.f60435h = true;
            return new ClippingMediaSource(this);
        }

        public b setAllowDynamicClippingUpdates(boolean z10) {
            Assertions.checkState(!this.f60435h);
            this.f60432e = z10;
            return this;
        }

        public b setAllowUnseekableMedia(boolean z10) {
            Assertions.checkState(!this.f60435h);
            this.f60434g = z10;
            return this;
        }

        public b setEnableInitialDiscontinuity(boolean z10) {
            Assertions.checkState(!this.f60435h);
            this.f60431d = z10;
            return this;
        }

        public b setEndPositionMs(long j10) {
            return setEndPositionUs(Util.msToUs(j10));
        }

        public b setEndPositionUs(long j10) {
            Assertions.checkState(!this.f60435h);
            this.f60430c = j10;
            return this;
        }

        public b setRelativeToDefaultPosition(boolean z10) {
            Assertions.checkState(!this.f60435h);
            this.f60433f = z10;
            return this;
        }

        public b setStartPositionMs(long j10) {
            return setStartPositionUs(Util.msToUs(j10));
        }

        public b setStartPositionUs(long j10) {
            Assertions.checkArgument(j10 >= 0);
            Assertions.checkState(!this.f60435h);
            this.f60429b = j10;
            return this;
        }
    }

    private static final class c extends u {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f60436f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f60437g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f60438h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f60439i;

        public c(Timeline timeline, long j10, long j11, boolean z10) throws IllegalClippingException {
            super(timeline);
            if (j11 != Long.MIN_VALUE && j11 < j10) {
                throw new IllegalClippingException(2, j10, j11);
            }
            boolean z11 = false;
            if (timeline.getPeriodCount() != 1) {
                throw new IllegalClippingException(0);
            }
            Timeline.Window window = timeline.getWindow(0, new Timeline.Window());
            long jMax = Math.max(0L, j10);
            if (!z10 && !window.f57675k && jMax != 0 && !window.f57672h) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? window.f57677m : Math.max(0L, j11);
            long j12 = window.f57677m;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f60436f = jMax;
            this.f60437g = jMax2;
            this.f60438h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (window.f57673i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z11 = true;
            }
            this.f60439i = z11;
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
            this.f60763e.getPeriod(0, period, z10);
            long positionInWindowUs = period.getPositionInWindowUs() - this.f60436f;
            long j10 = this.f60438h;
            return period.set(period.f57648a, period.f57649b, 0, j10 == -9223372036854775807L ? -9223372036854775807L : j10 - positionInWindowUs, positionInWindowUs);
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
            this.f60763e.getWindow(0, window, 0L);
            long j11 = window.f57680p;
            long j12 = this.f60436f;
            window.f57680p = j11 + j12;
            window.f57677m = this.f60438h;
            window.f57673i = this.f60439i;
            long j13 = window.f57676l;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                window.f57676l = jMax;
                long j14 = this.f60437g;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                window.f57676l = jMax - this.f60436f;
            }
            long jUsToMs = Util.usToMs(this.f60436f);
            long j15 = window.f57669e;
            if (j15 != -9223372036854775807L) {
                window.f57669e = j15 + jUsToMs;
            }
            long j16 = window.f57670f;
            if (j16 != -9223372036854775807L) {
                window.f57670f = j16 + jUsToMs;
            }
            return window;
        }
    }

    private void A(Timeline timeline) {
        long j10;
        long j11;
        timeline.getWindow(0, this.f60423t);
        long positionInFirstPeriodUs = this.f60423t.getPositionInFirstPeriodUs();
        if (this.f60424u == null || this.f60422s.isEmpty() || this.f60419p) {
            long j12 = this.f60416m;
            long j13 = this.f60417n;
            if (this.f60420q) {
                long defaultPositionUs = this.f60423t.getDefaultPositionUs();
                j12 += defaultPositionUs;
                j13 += defaultPositionUs;
            }
            this.f60426w = positionInFirstPeriodUs + j12;
            this.f60427x = this.f60417n != Long.MIN_VALUE ? positionInFirstPeriodUs + j13 : Long.MIN_VALUE;
            int size = this.f60422s.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((d) this.f60422s.get(i10)).updateClipping(this.f60426w, this.f60427x);
            }
            j10 = j12;
            j11 = j13;
        } else {
            long j14 = this.f60426w - positionInFirstPeriodUs;
            j11 = this.f60417n != Long.MIN_VALUE ? this.f60427x - positionInFirstPeriodUs : Long.MIN_VALUE;
            j10 = j14;
        }
        try {
            c cVar = new c(timeline, j10, j11, this.f60421r);
            this.f60424u = cVar;
            j(cVar);
        } catch (IllegalClippingException e10) {
            this.f60425v = e10;
            for (int i11 = 0; i11 < this.f60422s.size(); i11++) {
                ((d) this.f60422s.get(i11)).setClippingError(this.f60425v);
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1, io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        return getMediaItem().f57367f.equals(mediaItem.f57367f) && this.f60642k.canUpdateMediaItem(mediaItem);
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1, io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        d dVar = new d(this.f60642k.createPeriod(bVar, bVar2, j10), this.f60418o, this.f60426w, this.f60427x);
        this.f60422s.add(dVar);
        return dVar;
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalClippingException illegalClippingException = this.f60425v;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1, io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        Assertions.checkState(this.f60422s.remove(yVar));
        this.f60642k.releasePeriod(((d) yVar).f60574a);
        if (!this.f60422s.isEmpty() || this.f60419p) {
            return;
        }
        A(((c) Assertions.checkNotNull(this.f60424u)).f60763e);
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.f60425v = null;
        this.f60424u = null;
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1
    protected void x(Timeline timeline) {
        if (this.f60425v != null) {
            return;
        }
        A(timeline);
    }

    @Deprecated
    public ClippingMediaSource(z zVar, long j10, long j11) {
        this(new b(zVar).setStartPositionUs(j10).setEndPositionUs(j11));
    }

    @Deprecated
    public ClippingMediaSource(z zVar, long j10) {
        this(new b(zVar).setEndPositionUs(j10).setRelativeToDefaultPosition(true));
    }

    @Deprecated
    public ClippingMediaSource(z zVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        this(new b(zVar).setStartPositionUs(j10).setEndPositionUs(j11).setEnableInitialDiscontinuity(z10).setAllowDynamicClippingUpdates(z11).setRelativeToDefaultPosition(z12));
    }

    private ClippingMediaSource(b bVar) {
        super(bVar.f60428a);
        this.f60416m = bVar.f60429b;
        this.f60417n = bVar.f60430c;
        this.f60418o = bVar.f60431d;
        this.f60419p = bVar.f60432e;
        this.f60420q = bVar.f60433f;
        this.f60421r = bVar.f60434g;
        this.f60422s = new ArrayList();
        this.f60423t = new Timeline.Window();
    }
}
