package io.odeeo.internal.c0;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;

/* JADX INFO: loaded from: classes10.dex */
public final class g0 extends y0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f70535p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final io.odeeo.internal.d.z f70536q = new z.c().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f70537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f70538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f70539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f70540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f70541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f70542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f70543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f70544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f70545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final Object f70547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.d.z f70548n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final z.g f70549o;

    @Deprecated
    public g0(long j10, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, obj2);
    }

    @Override // io.odeeo.internal.d.y0
    public int getIndexOfPeriod(Object obj) {
        return f70535p.equals(obj) ? 0 : -1;
    }

    @Override // io.odeeo.internal.d.y0
    public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
        io.odeeo.internal.s0.a.checkIndex(i10, 0, 1);
        return bVar.set(null, z10 ? f70535p : null, 0, this.f70540f, -this.f70542h);
    }

    @Override // io.odeeo.internal.d.y0
    public int getPeriodCount() {
        return 1;
    }

    @Override // io.odeeo.internal.d.y0
    public Object getUidOfPeriod(int i10) {
        io.odeeo.internal.s0.a.checkIndex(i10, 0, 1);
        return f70535p;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // io.odeeo.internal.d.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.odeeo.internal.d.y0.d getWindow(int r25, io.odeeo.internal.d.y0.d r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            io.odeeo.internal.s0.a.checkIndex(r3, r1, r2)
            long r1 = r0.f70543i
            boolean r14 = r0.f70545k
            if (r14 == 0) goto L2e
            boolean r3 = r0.f70546l
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.f70541g
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L25
            goto L2b
        L25:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
        L2b:
            r16 = r5
            goto L30
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = io.odeeo.internal.d.y0.d.f71363r
            io.odeeo.internal.d.z r5 = r0.f70548n
            java.lang.Object r6 = r0.f70547m
            long r7 = r0.f70537c
            long r9 = r0.f70538d
            long r11 = r0.f70539e
            boolean r13 = r0.f70544j
            io.odeeo.internal.d.z$g r15 = r0.f70549o
            long r1 = r0.f70541g
            r18 = r1
            long r1 = r0.f70542h
            r22 = r1
            r20 = 0
            r21 = 0
            r3 = r26
            io.odeeo.internal.d.y0$d r1 = r3.set(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.g0.getWindow(int, io.odeeo.internal.d.y0$d, long):io.odeeo.internal.d.y0$d");
    }

    @Override // io.odeeo.internal.d.y0
    public int getWindowCount() {
        return 1;
    }

    public g0(long j10, boolean z10, boolean z11, boolean z12, @Nullable Object obj, io.odeeo.internal.d.z zVar) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, zVar);
    }

    @Deprecated
    public g0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, z12, obj, obj2);
    }

    public g0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @Nullable Object obj, io.odeeo.internal.d.z zVar) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, zVar, z12 ? zVar.f71389d : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public g0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @Nullable Object obj, @Nullable Object obj2) {
        io.odeeo.internal.d.z zVar = f70536q;
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, zVar.buildUpon().setTag(obj2).build(), z12 ? zVar.f71389d : null);
    }

    @Deprecated
    public g0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, @Nullable Object obj, io.odeeo.internal.d.z zVar, @Nullable z.g gVar) {
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, zVar, gVar);
    }

    public g0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @Nullable Object obj, io.odeeo.internal.d.z zVar, @Nullable z.g gVar) {
        this.f70537c = j10;
        this.f70538d = j11;
        this.f70539e = j12;
        this.f70540f = j13;
        this.f70541g = j14;
        this.f70542h = j15;
        this.f70543i = j16;
        this.f70544j = z10;
        this.f70545k = z11;
        this.f70546l = z12;
        this.f70547m = obj;
        this.f70548n = (io.odeeo.internal.d.z) io.odeeo.internal.s0.a.checkNotNull(zVar);
        this.f70549o = gVar;
    }
}
