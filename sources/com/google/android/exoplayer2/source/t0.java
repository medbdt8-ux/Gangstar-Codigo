package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends s3 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f23888q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final MediaItem f23889r = new MediaItem.c().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f23890c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f23891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f23892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f23893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f23894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f23895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f23896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f23897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f23898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f23899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f23900n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MediaItem f23901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MediaItem.g f23902p;

    @Deprecated
    public t0(long j10, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, obj2);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getIndexOfPeriod(Object obj) {
        return f23888q.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.s3
    public s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
        Assertions.checkIndex(i10, 0, 1);
        return bVar.set(null, z10 ? f23888q : null, 0, this.f23893g, -this.f23895i);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getPeriodCount() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.s3
    public Object getUidOfPeriod(int i10) {
        Assertions.checkIndex(i10, 0, 1);
        return f23888q;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.s3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.exoplayer2.s3.d getWindow(int r25, com.google.android.exoplayer2.s3.d r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            com.google.android.exoplayer2.util.Assertions.checkIndex(r3, r1, r2)
            long r1 = r0.f23896j
            boolean r14 = r0.f23898l
            if (r14 == 0) goto L2e
            boolean r3 = r0.f23899m
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.f23894h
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
            java.lang.Object r4 = com.google.android.exoplayer2.s3.d.f23558s
            com.google.android.exoplayer2.MediaItem r5 = r0.f23901o
            java.lang.Object r6 = r0.f23900n
            long r7 = r0.f23890c
            long r9 = r0.f23891e
            long r11 = r0.f23892f
            boolean r13 = r0.f23897k
            com.google.android.exoplayer2.MediaItem$g r15 = r0.f23902p
            long r1 = r0.f23894h
            r18 = r1
            r21 = 0
            long r1 = r0.f23895i
            r22 = r1
            r20 = 0
            r3 = r26
            com.google.android.exoplayer2.s3$d r1 = r3.set(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.t0.getWindow(int, com.google.android.exoplayer2.s3$d, long):com.google.android.exoplayer2.s3$d");
    }

    @Override // com.google.android.exoplayer2.s3
    public int getWindowCount() {
        return 1;
    }

    public t0(long j10, boolean z10, boolean z11, boolean z12, @Nullable Object obj, MediaItem mediaItem) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, mediaItem);
    }

    @Deprecated
    public t0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, z12, obj, obj2);
    }

    public t0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @Nullable Object obj, MediaItem mediaItem) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, mediaItem, z12 ? mediaItem.f21143e : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public t0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        MediaItem mediaItem = f23889r;
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, mediaItem.buildUpon().setTag(obj2).build(), z12 ? mediaItem.f21143e : null);
    }

    @Deprecated
    public t0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.g gVar) {
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, mediaItem, gVar);
    }

    public t0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.g gVar) {
        this.f23890c = j10;
        this.f23891e = j11;
        this.f23892f = j12;
        this.f23893g = j13;
        this.f23894h = j14;
        this.f23895i = j15;
        this.f23896j = j16;
        this.f23897k = z10;
        this.f23898l = z11;
        this.f23899m = z12;
        this.f23900n = obj;
        this.f23901o = (MediaItem) Assertions.checkNotNull(mediaItem);
        this.f23902p = gVar;
    }
}
