package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class z0 extends Timeline {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f60805r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final MediaItem f60806s = new MediaItem.b().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f60807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f60808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f60809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f60810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f60811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f60812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f60813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f60814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f60815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f60816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f60817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MediaItem f60818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MediaItem.LiveConfiguration f60819q;

    @Deprecated
    public z0(long j10, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, obj2);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getIndexOfPeriod(Object obj) {
        return f60805r.equals(obj) ? 0 : -1;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
        Assertions.checkIndex(i10, 0, 1);
        return period.set(null, z10 ? f60805r : null, 0, this.f60810h, -this.f60812j);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getPeriodCount() {
        return 1;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public Object getUidOfPeriod(int i10) {
        Assertions.checkIndex(i10, 0, 1);
        return f60805r;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // io.bidmachine.media3.common.Timeline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.bidmachine.media3.common.Timeline.Window getWindow(int r25, io.bidmachine.media3.common.Timeline.Window r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            io.bidmachine.media3.common.util.Assertions.checkIndex(r3, r1, r2)
            long r1 = r0.f60813k
            boolean r14 = r0.f60815m
            if (r14 == 0) goto L2e
            boolean r3 = r0.f60816n
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.f60811i
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L27
        L24:
            r16 = r5
            goto L30
        L27:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L24
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = io.bidmachine.media3.common.Timeline.Window.f57655q
            io.bidmachine.media3.common.MediaItem r5 = r0.f60818p
            java.lang.Object r6 = r0.f60817o
            long r7 = r0.f60807e
            long r9 = r0.f60808f
            long r11 = r0.f60809g
            boolean r13 = r0.f60814l
            io.bidmachine.media3.common.MediaItem$LiveConfiguration r15 = r0.f60819q
            long r1 = r0.f60811i
            r18 = r1
            r21 = 0
            long r1 = r0.f60812j
            r22 = r1
            r20 = 0
            r3 = r26
            io.bidmachine.media3.common.Timeline$Window r1 = r3.set(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.source.z0.getWindow(int, io.bidmachine.media3.common.Timeline$Window, long):io.bidmachine.media3.common.Timeline$Window");
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getWindowCount() {
        return 1;
    }

    public z0(long j10, boolean z10, boolean z11, boolean z12, @Nullable Object obj, MediaItem mediaItem) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, mediaItem);
    }

    @Deprecated
    public z0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, z12, obj, obj2);
    }

    public z0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @Nullable Object obj, MediaItem mediaItem) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, mediaItem, z12 ? mediaItem.f57365d : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public z0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        MediaItem mediaItem = f60806s;
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, mediaItem.buildUpon().setTag(obj2).build(), z12 ? mediaItem.f57365d : null);
    }

    @Deprecated
    public z0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, mediaItem, liveConfiguration);
    }

    public z0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
        this.f60807e = j10;
        this.f60808f = j11;
        this.f60809g = j12;
        this.f60810h = j13;
        this.f60811i = j14;
        this.f60812j = j15;
        this.f60813k = j16;
        this.f60814l = z10;
        this.f60815m = z11;
        this.f60816n = z12;
        this.f60817o = obj;
        this.f60818p = (MediaItem) Assertions.checkNotNull(mediaItem);
        this.f60819q = liveConfiguration;
    }
}
