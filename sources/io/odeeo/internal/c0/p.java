package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.y0;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends f<Void> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f70644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f70645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y0.d f70646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y0.b f70647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f70648n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public o f70649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f70650p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f70651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f70652r;

    public static final class a extends l {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Object f70653f = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Object f70654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Object f70655e;

        public a(y0 y0Var, @Nullable Object obj, @Nullable Object obj2) {
            super(y0Var);
            this.f70654d = obj;
            this.f70655e = obj2;
        }

        public static a createWithPlaceholderTimeline(io.odeeo.internal.d.z zVar) {
            return new a(new b(zVar), y0.d.f71363r, f70653f);
        }

        public static a createWithRealTimeline(y0 y0Var, @Nullable Object obj, @Nullable Object obj2) {
            return new a(y0Var, obj, obj2);
        }

        public a cloneWithUpdatedTimeline(y0 y0Var) {
            return new a(y0Var, this.f70654d, this.f70655e);
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public int getIndexOfPeriod(Object obj) {
            Object obj2;
            y0 y0Var = this.f70615c;
            if (f70653f.equals(obj) && (obj2 = this.f70655e) != null) {
                obj = obj2;
            }
            return y0Var.getIndexOfPeriod(obj);
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
            this.f70615c.getPeriod(i10, bVar, z10);
            if (io.odeeo.internal.s0.g0.areEqual(bVar.f71353b, this.f70655e) && z10) {
                bVar.f71353b = f70653f;
            }
            return bVar;
        }

        public y0 getTimeline() {
            return this.f70615c;
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public Object getUidOfPeriod(int i10) {
            Object uidOfPeriod = this.f70615c.getUidOfPeriod(i10);
            return io.odeeo.internal.s0.g0.areEqual(uidOfPeriod, this.f70655e) ? f70653f : uidOfPeriod;
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public y0.d getWindow(int i10, y0.d dVar, long j10) {
            this.f70615c.getWindow(i10, dVar, j10);
            if (io.odeeo.internal.s0.g0.areEqual(dVar.f71367a, this.f70654d)) {
                dVar.f71367a = y0.d.f71363r;
            }
            return dVar;
        }
    }

    @VisibleForTesting
    public static final class b extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.d.z f70656c;

        public b(io.odeeo.internal.d.z zVar) {
            this.f70656c = zVar;
        }

        @Override // io.odeeo.internal.d.y0
        public int getIndexOfPeriod(Object obj) {
            return obj == a.f70653f ? 0 : -1;
        }

        @Override // io.odeeo.internal.d.y0
        public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
            bVar.set(z10 ? 0 : null, z10 ? a.f70653f : null, 0, -9223372036854775807L, 0L, io.odeeo.internal.d0.a.f71482g, true);
            return bVar;
        }

        @Override // io.odeeo.internal.d.y0
        public int getPeriodCount() {
            return 1;
        }

        @Override // io.odeeo.internal.d.y0
        public Object getUidOfPeriod(int i10) {
            return a.f70653f;
        }

        @Override // io.odeeo.internal.d.y0
        public y0.d getWindow(int i10, y0.d dVar, long j10) {
            dVar.set(y0.d.f71363r, this.f70656c, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.f71378l = true;
            return dVar;
        }

        @Override // io.odeeo.internal.d.y0
        public int getWindowCount() {
            return 1;
        }
    }

    public p(t tVar, boolean z10) {
        this.f70644j = tVar;
        this.f70645k = z10 && tVar.isSingleWindow();
        this.f70646l = new y0.d();
        this.f70647m = new y0.b();
        y0 initialTimeline = tVar.getInitialTimeline();
        if (initialTimeline == null) {
            this.f70648n = a.createWithPlaceholderTimeline(tVar.getMediaItem());
        } else {
            this.f70648n = a.createWithRealTimeline(initialTimeline, null, null);
            this.f70652r = true;
        }
    }

    public final Object c(Object obj) {
        return (this.f70648n.f70655e == null || !obj.equals(a.f70653f)) ? obj : this.f70648n.f70655e;
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public io.odeeo.internal.d.z getMediaItem() {
        return this.f70644j.getMediaItem();
    }

    public y0 getTimeline() {
        return this.f70648n;
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void prepareSourceInternal(@Nullable io.odeeo.internal.r0.b0 b0Var) {
        super.prepareSourceInternal(b0Var);
        if (this.f70645k) {
            return;
        }
        this.f70650p = true;
        a((Object) null, this.f70644j);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void releasePeriod(r rVar) {
        ((o) rVar).releasePeriod();
        if (rVar == this.f70649o) {
            this.f70649o = null;
        }
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void releaseSourceInternal() {
        this.f70651q = false;
        this.f70650p = false;
        super.releaseSourceInternal();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // io.odeeo.internal.c0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.Void r13, io.odeeo.internal.c0.t r14, io.odeeo.internal.d.y0 r15) {
        /*
            r12 = this;
            boolean r13 = r12.f70651q
            if (r13 == 0) goto L19
            io.odeeo.internal.c0.p$a r13 = r12.f70648n
            io.odeeo.internal.c0.p$a r13 = r13.cloneWithUpdatedTimeline(r15)
            r12.f70648n = r13
            io.odeeo.internal.c0.o r13 = r12.f70649o
            if (r13 == 0) goto Lae
            long r13 = r13.getPreparePositionOverrideUs()
            r12.a(r13)
            goto Lae
        L19:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L36
            boolean r13 = r12.f70652r
            if (r13 == 0) goto L2a
            io.odeeo.internal.c0.p$a r13 = r12.f70648n
            io.odeeo.internal.c0.p$a r13 = r13.cloneWithUpdatedTimeline(r15)
            goto L32
        L2a:
            java.lang.Object r13 = io.odeeo.internal.d.y0.d.f71363r
            java.lang.Object r14 = io.odeeo.internal.c0.p.a.f70653f
            io.odeeo.internal.c0.p$a r13 = io.odeeo.internal.c0.p.a.createWithRealTimeline(r15, r13, r14)
        L32:
            r12.f70648n = r13
            goto Lae
        L36:
            io.odeeo.internal.d.y0$d r13 = r12.f70646l
            r14 = 0
            r15.getWindow(r14, r13)
            io.odeeo.internal.d.y0$d r13 = r12.f70646l
            long r0 = r13.getDefaultPositionUs()
            io.odeeo.internal.d.y0$d r13 = r12.f70646l
            java.lang.Object r13 = r13.f71367a
            io.odeeo.internal.c0.o r2 = r12.f70649o
            if (r2 == 0) goto L74
            long r2 = r2.getPreparePositionUs()
            io.odeeo.internal.c0.p$a r4 = r12.f70648n
            io.odeeo.internal.c0.o r5 = r12.f70649o
            io.odeeo.internal.c0.t$a r5 = r5.f70635a
            java.lang.Object r5 = r5.f70664a
            io.odeeo.internal.d.y0$b r6 = r12.f70647m
            r4.getPeriodByUid(r5, r6)
            io.odeeo.internal.d.y0$b r4 = r12.f70647m
            long r4 = r4.getPositionInWindowUs()
            long r4 = r4 + r2
            io.odeeo.internal.c0.p$a r2 = r12.f70648n
            io.odeeo.internal.d.y0$d r3 = r12.f70646l
            io.odeeo.internal.d.y0$d r14 = r2.getWindow(r14, r3)
            long r2 = r14.getDefaultPositionUs()
            int r14 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r14 == 0) goto L74
            r10 = r4
            goto L75
        L74:
            r10 = r0
        L75:
            io.odeeo.internal.d.y0$d r7 = r12.f70646l
            io.odeeo.internal.d.y0$b r8 = r12.f70647m
            r9 = 0
            r6 = r15
            android.util.Pair r14 = r6.getPeriodPosition(r7, r8, r9, r10)
            java.lang.Object r0 = r14.first
            java.lang.Object r14 = r14.second
            java.lang.Long r14 = (java.lang.Long) r14
            long r1 = r14.longValue()
            boolean r14 = r12.f70652r
            if (r14 == 0) goto L94
            io.odeeo.internal.c0.p$a r13 = r12.f70648n
            io.odeeo.internal.c0.p$a r13 = r13.cloneWithUpdatedTimeline(r15)
            goto L98
        L94:
            io.odeeo.internal.c0.p$a r13 = io.odeeo.internal.c0.p.a.createWithRealTimeline(r15, r13, r0)
        L98:
            r12.f70648n = r13
            io.odeeo.internal.c0.o r13 = r12.f70649o
            if (r13 == 0) goto Lae
            r12.a(r1)
            io.odeeo.internal.c0.t$a r13 = r13.f70635a
            java.lang.Object r14 = r13.f70664a
            java.lang.Object r14 = r12.c(r14)
            io.odeeo.internal.c0.t$a r13 = r13.copyWithPeriodUid(r14)
            goto Laf
        Lae:
            r13 = 0
        Laf:
            r14 = 1
            r12.f70652r = r14
            r12.f70651q = r14
            io.odeeo.internal.c0.p$a r14 = r12.f70648n
            r12.a(r14)
            if (r13 == 0) goto Lc6
            io.odeeo.internal.c0.o r14 = r12.f70649o
            java.lang.Object r14 = io.odeeo.internal.s0.a.checkNotNull(r14)
            io.odeeo.internal.c0.o r14 = (io.odeeo.internal.c0.o) r14
            r14.createPeriod(r13)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.p.a(java.lang.Void, io.odeeo.internal.c0.t, io.odeeo.internal.d.y0):void");
    }

    public final Object b(Object obj) {
        return (this.f70648n.f70655e == null || !this.f70648n.f70655e.equals(obj)) ? obj : a.f70653f;
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public o createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        o oVar = new o(aVar, bVar, j10);
        oVar.setMediaSource(this.f70644j);
        if (this.f70651q) {
            oVar.createPeriod(aVar.copyWithPeriodUid(c(aVar.f70664a)));
        } else {
            this.f70649o = oVar;
            if (!this.f70650p) {
                this.f70650p = true;
                a((Object) null, this.f70644j);
            }
        }
        return oVar;
    }

    @Override // io.odeeo.internal.c0.f
    @Nullable
    public t.a a(Void r12, t.a aVar) {
        return aVar.copyWithPeriodUid(b(aVar.f70664a));
    }

    public final void a(long j10) {
        o oVar = this.f70649o;
        int indexOfPeriod = this.f70648n.getIndexOfPeriod(oVar.f70635a.f70664a);
        if (indexOfPeriod == -1) {
            return;
        }
        long j11 = this.f70648n.getPeriod(indexOfPeriod, this.f70647m).f71355d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        oVar.overridePreparePositionUs(j10);
    }
}
