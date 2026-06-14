package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.w0.e2;
import io.odeeo.internal.w0.f2;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class x extends f<Integer> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final io.odeeo.internal.d.z f70689u = new z.c().setMediaId("MergingMediaSource").build();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f70690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f70691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t[] f70692l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y0[] f70693m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<t> f70694n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f70695o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Map<Object, Long> f70696p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e2<Object, d> f70697q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f70698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long[][] f70699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public b f70700t;

    public static final class a extends l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f70701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long[] f70702e;

        public a(y0 y0Var, Map<Object, Long> map) {
            super(y0Var);
            int windowCount = y0Var.getWindowCount();
            this.f70702e = new long[y0Var.getWindowCount()];
            y0.d dVar = new y0.d();
            for (int i10 = 0; i10 < windowCount; i10++) {
                this.f70702e[i10] = y0Var.getWindow(i10, dVar).f71380n;
            }
            int periodCount = y0Var.getPeriodCount();
            this.f70701d = new long[periodCount];
            y0.b bVar = new y0.b();
            for (int i11 = 0; i11 < periodCount; i11++) {
                y0Var.getPeriod(i11, bVar, true);
                long jLongValue = ((Long) io.odeeo.internal.s0.a.checkNotNull(map.get(bVar.f71353b))).longValue();
                long[] jArr = this.f70701d;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f71355d : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = bVar.f71355d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f70702e;
                    int i12 = bVar.f71354c;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
            super.getPeriod(i10, bVar, z10);
            bVar.f71355d = this.f70701d[i10];
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public io.odeeo.internal.d.y0.d getWindow(int r5, io.odeeo.internal.d.y0.d r6, long r7) {
            /*
                r4 = this;
                super.getWindow(r5, r6, r7)
                long[] r7 = r4.f70702e
                r0 = r7[r5]
                r6.f71380n = r0
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r5 == 0) goto L1e
                long r2 = r6.f71379m
                int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r5 != 0) goto L19
                goto L1e
            L19:
                long r7 = java.lang.Math.min(r2, r0)
                goto L20
            L1e:
                long r7 = r6.f71379m
            L20:
                r6.f71379m = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.x.a.getWindow(int, io.odeeo.internal.d.y0$d, long):io.odeeo.internal.d.y0$d");
        }
    }

    public static final class b extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70703a;

        public b(int i10) {
            this.f70703a = i10;
        }
    }

    public x(t... tVarArr) {
        this(false, tVarArr);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public r createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        int length = this.f70692l.length;
        r[] rVarArr = new r[length];
        int indexOfPeriod = this.f70693m[0].getIndexOfPeriod(aVar.f70664a);
        for (int i10 = 0; i10 < length; i10++) {
            rVarArr[i10] = this.f70692l[i10].createPeriod(aVar.copyWithPeriodUid(this.f70693m[i10].getUidOfPeriod(indexOfPeriod)), bVar, j10 - this.f70699s[indexOfPeriod][i10]);
        }
        w wVar = new w(this.f70695o, this.f70699s[indexOfPeriod], rVarArr);
        if (!this.f70691k) {
            return wVar;
        }
        d dVar = new d(wVar, true, 0L, ((Long) io.odeeo.internal.s0.a.checkNotNull(this.f70696p.get(aVar.f70664a))).longValue());
        this.f70697q.put(aVar.f70664a, dVar);
        return dVar;
    }

    public final void d() {
        y0.b bVar = new y0.b();
        for (int i10 = 0; i10 < this.f70698r; i10++) {
            long j10 = -this.f70693m[0].getPeriod(i10, bVar).getPositionInWindowUs();
            int i11 = 1;
            while (true) {
                y0[] y0VarArr = this.f70693m;
                if (i11 < y0VarArr.length) {
                    this.f70699s[i10][i11] = j10 - (-y0VarArr[i11].getPeriod(i10, bVar).getPositionInWindowUs());
                    i11++;
                }
            }
        }
    }

    public final void e() {
        y0[] y0VarArr;
        y0.b bVar = new y0.b();
        for (int i10 = 0; i10 < this.f70698r; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                y0VarArr = this.f70693m;
                if (i11 >= y0VarArr.length) {
                    break;
                }
                long durationUs = y0VarArr[i11].getPeriod(i10, bVar).getDurationUs();
                if (durationUs != -9223372036854775807L) {
                    long j11 = durationUs + this.f70699s[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object uidOfPeriod = y0VarArr[0].getUidOfPeriod(i10);
            this.f70696p.put(uidOfPeriod, Long.valueOf(j10));
            Iterator<d> it = this.f70697q.get(uidOfPeriod).iterator();
            while (it.hasNext()) {
                it.next().updateClipping(0L, j10);
            }
        }
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public io.odeeo.internal.d.z getMediaItem() {
        t[] tVarArr = this.f70692l;
        return tVarArr.length > 0 ? tVarArr[0].getMediaItem() : f70689u;
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        b bVar = this.f70700t;
        if (bVar != null) {
            throw bVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void prepareSourceInternal(@Nullable io.odeeo.internal.r0.b0 b0Var) {
        super.prepareSourceInternal(b0Var);
        for (int i10 = 0; i10 < this.f70692l.length; i10++) {
            a(Integer.valueOf(i10), this.f70692l[i10]);
        }
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void releasePeriod(r rVar) {
        if (this.f70691k) {
            d dVar = (d) rVar;
            Iterator<Map.Entry<Object, d>> it = this.f70697q.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, d> next = it.next();
                if (next.getValue().equals(dVar)) {
                    this.f70697q.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            rVar = dVar.f70494a;
        }
        w wVar = (w) rVar;
        int i10 = 0;
        while (true) {
            t[] tVarArr = this.f70692l;
            if (i10 >= tVarArr.length) {
                return;
            }
            tVarArr[i10].releasePeriod(wVar.getChildPeriod(i10));
            i10++;
        }
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        Arrays.fill(this.f70693m, (Object) null);
        this.f70698r = -1;
        this.f70700t = null;
        this.f70694n.clear();
        Collections.addAll(this.f70694n, this.f70692l);
    }

    public x(boolean z10, t... tVarArr) {
        this(z10, false, tVarArr);
    }

    @Override // io.odeeo.internal.c0.f
    public void a(Integer num, t tVar, y0 y0Var) {
        if (this.f70700t != null) {
            return;
        }
        if (this.f70698r == -1) {
            this.f70698r = y0Var.getPeriodCount();
        } else if (y0Var.getPeriodCount() != this.f70698r) {
            this.f70700t = new b(0);
            return;
        }
        if (this.f70699s.length == 0) {
            this.f70699s = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f70698r, this.f70693m.length);
        }
        this.f70694n.remove(tVar);
        this.f70693m[num.intValue()] = y0Var;
        if (this.f70694n.isEmpty()) {
            if (this.f70690j) {
                d();
            }
            y0 aVar = this.f70693m[0];
            if (this.f70691k) {
                e();
                aVar = new a(aVar, this.f70696p);
            }
            a(aVar);
        }
    }

    public x(boolean z10, boolean z11, t... tVarArr) {
        this(z10, z11, new i(), tVarArr);
    }

    public x(boolean z10, boolean z11, h hVar, t... tVarArr) {
        this.f70690j = z10;
        this.f70691k = z11;
        this.f70692l = tVarArr;
        this.f70695o = hVar;
        this.f70694n = new ArrayList<>(Arrays.asList(tVarArr));
        this.f70698r = -1;
        this.f70693m = new y0[tVarArr.length];
        this.f70699s = new long[0][];
        this.f70696p = new HashMap();
        this.f70697q = f2.hashKeys().arrayListValues().build();
    }

    @Override // io.odeeo.internal.c0.f
    @Nullable
    public t.a a(Integer num, t.a aVar) {
        if (num.intValue() == 0) {
            return aVar;
        }
        return null;
    }
}
