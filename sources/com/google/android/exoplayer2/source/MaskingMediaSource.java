package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class MaskingMediaSource extends c1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f23603m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s3.d f23604n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final s3.b f23605o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MaskingTimeline f23606p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private s f23607q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f23608r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f23609s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f23610t;

    private static final class MaskingTimeline extends q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Object f23611g = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f23612e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f23613f;

        private MaskingTimeline(s3 s3Var, Object obj, Object obj2) {
            super(s3Var);
            this.f23612e = obj;
            this.f23613f = obj2;
        }

        public static MaskingTimeline createWithPlaceholderTimeline(MediaItem mediaItem) {
            return new MaskingTimeline(new a(mediaItem), s3.d.f23558s, f23611g);
        }

        public static MaskingTimeline createWithRealTimeline(s3 s3Var, @Nullable Object obj, @Nullable Object obj2) {
            return new MaskingTimeline(s3Var, obj, obj2);
        }

        public MaskingTimeline cloneWithUpdatedTimeline(s3 s3Var) {
            return new MaskingTimeline(s3Var, this.f23612e, this.f23613f);
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public int getIndexOfPeriod(Object obj) {
            Object obj2;
            s3 s3Var = this.f23863c;
            if (f23611g.equals(obj) && (obj2 = this.f23613f) != null) {
                obj = obj2;
            }
            return s3Var.getIndexOfPeriod(obj);
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
            this.f23863c.getPeriod(i10, bVar, z10);
            if (Util.areEqual(bVar.f23548b, this.f23613f) && z10) {
                bVar.f23548b = f23611g;
            }
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public Object getUidOfPeriod(int i10) {
            Object uidOfPeriod = this.f23863c.getUidOfPeriod(i10);
            return Util.areEqual(uidOfPeriod, this.f23613f) ? f23611g : uidOfPeriod;
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public s3.d getWindow(int i10, s3.d dVar, long j10) {
            this.f23863c.getWindow(i10, dVar, j10);
            if (Util.areEqual(dVar.f23562a, this.f23612e)) {
                dVar.f23562a = s3.d.f23558s;
            }
            return dVar;
        }
    }

    public static final class a extends s3 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MediaItem f23614c;

        public a(MediaItem mediaItem) {
            this.f23614c = mediaItem;
        }

        @Override // com.google.android.exoplayer2.s3
        public int getIndexOfPeriod(Object obj) {
            return obj == MaskingTimeline.f23611g ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.s3
        public s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
            bVar.set(z10 ? 0 : null, z10 ? MaskingTimeline.f23611g : null, 0, -9223372036854775807L, 0L, AdPlaybackState.f23671h, true);
            return bVar;
        }

        @Override // com.google.android.exoplayer2.s3
        public int getPeriodCount() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.s3
        public Object getUidOfPeriod(int i10) {
            return MaskingTimeline.f23611g;
        }

        @Override // com.google.android.exoplayer2.s3
        public s3.d getWindow(int i10, s3.d dVar, long j10) {
            dVar.set(s3.d.f23558s, this.f23614c, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.f23573m = true;
            return dVar;
        }

        @Override // com.google.android.exoplayer2.s3
        public int getWindowCount() {
            return 1;
        }
    }

    public MaskingMediaSource(w wVar, boolean z10) {
        super(wVar);
        this.f23603m = z10 && wVar.isSingleWindow();
        this.f23604n = new s3.d();
        this.f23605o = new s3.b();
        s3 initialTimeline = wVar.getInitialTimeline();
        if (initialTimeline == null) {
            this.f23606p = MaskingTimeline.createWithPlaceholderTimeline(wVar.getMediaItem());
        } else {
            this.f23606p = MaskingTimeline.createWithRealTimeline(initialTimeline, null, null);
            this.f23610t = true;
        }
    }

    private Object A(Object obj) {
        return (this.f23606p.f23613f == null || !this.f23606p.f23613f.equals(obj)) ? obj : MaskingTimeline.f23611g;
    }

    private Object B(Object obj) {
        return (this.f23606p.f23613f == null || !obj.equals(MaskingTimeline.f23611g)) ? obj : this.f23606p.f23613f;
    }

    private void C(long j10) {
        s sVar = this.f23607q;
        int indexOfPeriod = this.f23606p.getIndexOfPeriod(sVar.f23869a.f23924a);
        if (indexOfPeriod == -1) {
            return;
        }
        long j11 = this.f23606p.getPeriod(indexOfPeriod, this.f23605o).f23550e;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        sVar.overridePreparePositionUs(j10);
    }

    public s3 getTimeline() {
        return this.f23606p;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // com.google.android.exoplayer2.source.c1
    public void prepareSourceInternal() {
        if (this.f23603m) {
            return;
        }
        this.f23608r = true;
        z();
    }

    @Override // com.google.android.exoplayer2.source.c1
    protected w.b r(w.b bVar) {
        return bVar.copyWithPeriodUid(A(bVar.f23924a));
    }

    @Override // com.google.android.exoplayer2.source.c1, com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void releasePeriod(u uVar) {
        ((s) uVar).releasePeriod();
        if (uVar == this.f23607q) {
            this.f23607q = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a
    public void releaseSourceInternal() {
        this.f23609s = false;
        this.f23608r = false;
        super.releaseSourceInternal();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void x(com.google.android.exoplayer2.s3 r15) {
        /*
            r14 = this;
            boolean r0 = r14.f23609s
            if (r0 == 0) goto L19
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = r14.f23606p
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r15 = r0.cloneWithUpdatedTimeline(r15)
            r14.f23606p = r15
            com.google.android.exoplayer2.source.s r15 = r14.f23607q
            if (r15 == 0) goto Lae
            long r0 = r15.getPreparePositionOverrideUs()
            r14.C(r0)
            goto Lae
        L19:
            boolean r0 = r15.isEmpty()
            if (r0 == 0) goto L36
            boolean r0 = r14.f23610t
            if (r0 == 0) goto L2a
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = r14.f23606p
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r15 = r0.cloneWithUpdatedTimeline(r15)
            goto L32
        L2a:
            java.lang.Object r0 = com.google.android.exoplayer2.s3.d.f23558s
            java.lang.Object r1 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.f23611g
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r15 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.createWithRealTimeline(r15, r0, r1)
        L32:
            r14.f23606p = r15
            goto Lae
        L36:
            com.google.android.exoplayer2.s3$d r0 = r14.f23604n
            r1 = 0
            r15.getWindow(r1, r0)
            com.google.android.exoplayer2.s3$d r0 = r14.f23604n
            long r2 = r0.getDefaultPositionUs()
            com.google.android.exoplayer2.s3$d r0 = r14.f23604n
            java.lang.Object r0 = r0.f23562a
            com.google.android.exoplayer2.source.s r4 = r14.f23607q
            if (r4 == 0) goto L74
            long r4 = r4.getPreparePositionUs()
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r6 = r14.f23606p
            com.google.android.exoplayer2.source.s r7 = r14.f23607q
            com.google.android.exoplayer2.source.w$b r7 = r7.f23869a
            java.lang.Object r7 = r7.f23924a
            com.google.android.exoplayer2.s3$b r8 = r14.f23605o
            r6.getPeriodByUid(r7, r8)
            com.google.android.exoplayer2.s3$b r6 = r14.f23605o
            long r6 = r6.getPositionInWindowUs()
            long r6 = r6 + r4
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r4 = r14.f23606p
            com.google.android.exoplayer2.s3$d r5 = r14.f23604n
            com.google.android.exoplayer2.s3$d r1 = r4.getWindow(r1, r5)
            long r4 = r1.getDefaultPositionUs()
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L74
            r12 = r6
            goto L75
        L74:
            r12 = r2
        L75:
            com.google.android.exoplayer2.s3$d r9 = r14.f23604n
            com.google.android.exoplayer2.s3$b r10 = r14.f23605o
            r11 = 0
            r8 = r15
            android.util.Pair r1 = r8.getPeriodPositionUs(r9, r10, r11, r12)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            boolean r1 = r14.f23610t
            if (r1 == 0) goto L94
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = r14.f23606p
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r15 = r0.cloneWithUpdatedTimeline(r15)
            goto L98
        L94:
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r15 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.createWithRealTimeline(r15, r0, r2)
        L98:
            r14.f23606p = r15
            com.google.android.exoplayer2.source.s r15 = r14.f23607q
            if (r15 == 0) goto Lae
            r14.C(r3)
            com.google.android.exoplayer2.source.w$b r15 = r15.f23869a
            java.lang.Object r0 = r15.f23924a
            java.lang.Object r0 = r14.B(r0)
            com.google.android.exoplayer2.source.w$b r15 = r15.copyWithPeriodUid(r0)
            goto Laf
        Lae:
            r15 = 0
        Laf:
            r0 = 1
            r14.f23610t = r0
            r14.f23609s = r0
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r0 = r14.f23606p
            r14.j(r0)
            if (r15 == 0) goto Lc6
            com.google.android.exoplayer2.source.s r0 = r14.f23607q
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.s r0 = (com.google.android.exoplayer2.source.s) r0
            r0.createPeriod(r15)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.MaskingMediaSource.x(com.google.android.exoplayer2.s3):void");
    }

    @Override // com.google.android.exoplayer2.source.c1, com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public s createPeriod(w.b bVar, f3.b bVar2, long j10) {
        s sVar = new s(bVar, bVar2, j10);
        sVar.setMediaSource(this.f23715k);
        if (this.f23609s) {
            sVar.createPeriod(bVar.copyWithPeriodUid(B(bVar.f23924a)));
        } else {
            this.f23607q = sVar;
            if (!this.f23608r) {
                this.f23608r = true;
                z();
            }
        }
        return sVar;
    }
}
