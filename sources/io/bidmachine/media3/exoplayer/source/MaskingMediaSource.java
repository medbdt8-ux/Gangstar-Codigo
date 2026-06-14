package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.AdPlaybackState;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class MaskingMediaSource extends k1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f60448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Timeline.Window f60449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Timeline.Period f60450o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MaskingTimeline f60451p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private w f60452q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f60453r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f60454s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f60455t;

    private static final class MaskingTimeline extends u {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f60456h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f60457f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Object f60458g;

        private MaskingTimeline(Timeline timeline, Object obj, Object obj2) {
            super(timeline);
            this.f60457f = obj;
            this.f60458g = obj2;
        }

        public static MaskingTimeline createWithPlaceholderTimeline(MediaItem mediaItem) {
            return new MaskingTimeline(new a(mediaItem), Timeline.Window.f57655q, f60456h);
        }

        public static MaskingTimeline createWithRealTimeline(Timeline timeline, @Nullable Object obj, @Nullable Object obj2) {
            return new MaskingTimeline(timeline, obj, obj2);
        }

        public MaskingTimeline cloneWithUpdatedTimeline(Timeline timeline) {
            return new MaskingTimeline(timeline, this.f60457f, this.f60458g);
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public int getIndexOfPeriod(Object obj) {
            Object obj2;
            Timeline timeline = this.f60763e;
            if (f60456h.equals(obj) && (obj2 = this.f60458g) != null) {
                obj = obj2;
            }
            return timeline.getIndexOfPeriod(obj);
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
            this.f60763e.getPeriod(i10, period, z10);
            if (Objects.equals(period.f57649b, this.f60458g) && z10) {
                period.f57649b = f60456h;
            }
            return period;
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Object getUidOfPeriod(int i10) {
            Object uidOfPeriod = this.f60763e.getUidOfPeriod(i10);
            return Objects.equals(uidOfPeriod, this.f60458g) ? f60456h : uidOfPeriod;
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
            this.f60763e.getWindow(i10, window, j10);
            if (Objects.equals(window.f57665a, this.f60457f)) {
                window.f57665a = Timeline.Window.f57655q;
            }
            return window;
        }
    }

    public static final class a extends Timeline {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MediaItem f60459e;

        public a(MediaItem mediaItem) {
            this.f60459e = mediaItem;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getIndexOfPeriod(Object obj) {
            return obj == MaskingTimeline.f60456h ? 0 : -1;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
            period.set(z10 ? 0 : null, z10 ? MaskingTimeline.f60456h : null, 0, -9223372036854775807L, 0L, AdPlaybackState.f57168g, true);
            return period;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getPeriodCount() {
            return 1;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Object getUidOfPeriod(int i10) {
            return MaskingTimeline.f60456h;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
            window.set(Timeline.Window.f57655q, this.f60459e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            window.f57675k = true;
            return window;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getWindowCount() {
            return 1;
        }
    }

    public MaskingMediaSource(z zVar, boolean z10) {
        super(zVar);
        this.f60448m = z10 && zVar.isSingleWindow();
        this.f60449n = new Timeline.Window();
        this.f60450o = new Timeline.Period();
        Timeline initialTimeline = zVar.getInitialTimeline();
        if (initialTimeline == null) {
            this.f60451p = MaskingTimeline.createWithPlaceholderTimeline(zVar.getMediaItem());
        } else {
            this.f60451p = MaskingTimeline.createWithRealTimeline(initialTimeline, null, null);
            this.f60455t = true;
        }
    }

    private Object A(Object obj) {
        return (this.f60451p.f60458g == null || !this.f60451p.f60458g.equals(obj)) ? obj : MaskingTimeline.f60456h;
    }

    private Object B(Object obj) {
        return (this.f60451p.f60458g == null || !obj.equals(MaskingTimeline.f60456h)) ? obj : this.f60451p.f60458g;
    }

    private boolean C(long j10) {
        w wVar = this.f60452q;
        int indexOfPeriod = this.f60451p.getIndexOfPeriod(wVar.f60780a.f60800a);
        if (indexOfPeriod == -1) {
            return false;
        }
        long j11 = this.f60451p.getPeriod(indexOfPeriod, this.f60450o).f57651d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        wVar.overridePreparePositionUs(j10);
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1, io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        return this.f60642k.canUpdateMediaItem(mediaItem);
    }

    public Timeline getTimeline() {
        return this.f60451p;
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1
    public void prepareSourceInternal() {
        if (this.f60448m) {
            return;
        }
        this.f60453r = true;
        z();
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1
    protected z.b r(z.b bVar) {
        return bVar.copyWithPeriodUid(A(bVar.f60800a));
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1, io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        ((w) yVar).releasePeriod();
        if (yVar == this.f60452q) {
            this.f60452q = null;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a
    public void releaseSourceInternal() {
        this.f60454s = false;
        this.f60453r = false;
        super.releaseSourceInternal();
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1, io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void updateMediaItem(MediaItem mediaItem) {
        if (this.f60455t) {
            this.f60451p = this.f60451p.cloneWithUpdatedTimeline(new g1(this.f60451p.f60763e, mediaItem));
        } else {
            this.f60451p = MaskingTimeline.createWithPlaceholderTimeline(mediaItem);
        }
        this.f60642k.updateMediaItem(mediaItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // io.bidmachine.media3.exoplayer.source.k1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void x(io.bidmachine.media3.common.Timeline r15) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.source.MaskingMediaSource.x(io.bidmachine.media3.common.Timeline):void");
    }

    @Override // io.bidmachine.media3.exoplayer.source.k1, io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public w createPeriod(z.b bVar, c8.b bVar2, long j10) {
        w wVar = new w(bVar, bVar2, j10);
        wVar.setMediaSource(this.f60642k);
        if (this.f60454s) {
            wVar.createPeriod(bVar.copyWithPeriodUid(B(bVar.f60800a)));
        } else {
            this.f60452q = wVar;
            if (!this.f60453r) {
                this.f60453r = true;
                z();
            }
        }
        return wVar;
    }
}
