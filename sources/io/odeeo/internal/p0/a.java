package io.odeeo.internal.p0;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.work.WorkRequest;
import com.ironsource.U2;
import io.odeeo.internal.c0.k0;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.p0.d;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.w0.e2;
import io.odeeo.internal.w0.f2;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.v1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class a extends io.odeeo.internal.p0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.odeeo.internal.r0.d f73794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f73795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f73796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f73797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f73798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f73799m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f73800n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f73801o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h1<C0997a> f73802p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final io.odeeo.internal.s0.d f73803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f73804r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f73805s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f73806t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f73807u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.e0.b f73808v;

    /* JADX INFO: renamed from: io.odeeo.internal.p0.a$a, reason: collision with other inner class name */
    public static final class C0997a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f73809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f73810b;

        public C0997a(long j10, long j11) {
            this.f73809a = j10;
            this.f73810b = j11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0997a)) {
                return false;
            }
            C0997a c0997a = (C0997a) obj;
            return this.f73809a == c0997a.f73809a && this.f73810b == c0997a.f73810b;
        }

        public int hashCode() {
            return (((int) this.f73809a) * 31) + ((int) this.f73810b);
        }
    }

    public static class b implements d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f73813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f73814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f73815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f73816f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f73817g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final io.odeeo.internal.s0.d f73818h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        public a a(k0 k0Var, int[] iArr, int i10, io.odeeo.internal.r0.d dVar, h1<C0997a> h1Var) {
            return new a(k0Var, iArr, i10, dVar, this.f73811a, this.f73812b, this.f73813c, this.f73814d, this.f73815e, this.f73816f, this.f73817g, h1Var, this.f73818h);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.odeeo.internal.p0.d.b
        public final d[] createTrackSelections(d.a[] aVarArr, io.odeeo.internal.r0.d dVar, t.a aVar, y0 y0Var) {
            h1 h1VarB = a.b(aVarArr);
            d[] dVarArr = new d[aVarArr.length];
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                d.a aVar2 = aVarArr[i10];
                if (aVar2 != null) {
                    int[] iArr = aVar2.f73871b;
                    if (iArr.length != 0) {
                        dVarArr[i10] = iArr.length == 1 ? new e(aVar2.f73870a, iArr[0], aVar2.f73872c) : a(aVar2.f73870a, iArr, aVar2.f73872c, dVar, (h1) h1VarB.get(i10));
                    }
                }
            }
            return dVarArr;
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f10, 0.75f, io.odeeo.internal.s0.d.f74864a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10) {
            this(i10, i11, i12, i13, i14, f10, 0.75f, io.odeeo.internal.s0.d.f74864a);
        }

        public b(int i10, int i11, int i12, float f10, float f11, io.odeeo.internal.s0.d dVar) {
            this(i10, i11, i12, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f10, f11, dVar);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, io.odeeo.internal.s0.d dVar) {
            this.f73811a = i10;
            this.f73812b = i11;
            this.f73813c = i12;
            this.f73814d = i13;
            this.f73815e = i14;
            this.f73816f = f10;
            this.f73817g = f11;
            this.f73818h = dVar;
        }
    }

    public a(k0 k0Var, int[] iArr, io.odeeo.internal.r0.d dVar) {
        this(k0Var, iArr, 0, dVar, WorkRequest.MIN_BACKOFF_MILLIS, U2.f35850h, U2.f35850h, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0.7f, 0.75f, h1.of(), io.odeeo.internal.s0.d.f74864a);
    }

    public boolean a(io.odeeo.internal.d.t tVar, int i10, long j10) {
        return ((long) i10) <= j10;
    }

    public final long b(long j10) {
        long bitrateEstimate = (long) (this.f73794h.getBitrateEstimate() * this.f73800n);
        long timeToFirstByteEstimateUs = this.f73794h.getTimeToFirstByteEstimateUs();
        if (timeToFirstByteEstimateUs == -9223372036854775807L || j10 == -9223372036854775807L) {
            return (long) (bitrateEstimate / this.f73804r);
        }
        float f10 = j10;
        return (long) ((bitrateEstimate * Math.max((f10 / this.f73804r) - timeToFirstByteEstimateUs, 0.0f)) / f10);
    }

    public final long c(long j10) {
        return (j10 == -9223372036854775807L || j10 > this.f73795i) ? this.f73795i : (long) (j10 * this.f73801o);
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    @CallSuper
    public void disable() {
        this.f73808v = null;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    @CallSuper
    public void enable() {
        this.f73807u = -9223372036854775807L;
        this.f73808v = null;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public int evaluateQueueSize(long j10, List<? extends io.odeeo.internal.e0.b> list) {
        int i10;
        int i11;
        long jElapsedRealtime = this.f73803q.elapsedRealtime();
        if (!a(jElapsedRealtime, list)) {
            return list.size();
        }
        this.f73807u = jElapsedRealtime;
        this.f73808v = list.isEmpty() ? null : (io.odeeo.internal.e0.b) v1.getLast(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long playoutDurationForMediaDuration = g0.getPlayoutDurationForMediaDuration(list.get(size - 1).f71591g - j10, this.f73804r);
        long jA = a();
        if (playoutDurationForMediaDuration < jA) {
            return size;
        }
        io.odeeo.internal.d.t format = getFormat(a(jElapsedRealtime, a(list)));
        for (int i12 = 0; i12 < size; i12++) {
            io.odeeo.internal.e0.b bVar = list.get(i12);
            io.odeeo.internal.d.t tVar = bVar.f71588d;
            if (g0.getPlayoutDurationForMediaDuration(bVar.f71591g - j10, this.f73804r) >= jA && tVar.f71244h < format.f71244h && (i10 = tVar.f71254r) != -1 && i10 <= this.f73799m && (i11 = tVar.f71253q) != -1 && i11 <= this.f73798l && i10 < format.f71254r) {
                return i12;
            }
        }
        return size;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public int getSelectedIndex() {
        return this.f73805s;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    @Nullable
    public Object getSelectionData() {
        return null;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public int getSelectionReason() {
        return this.f73806t;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public void onPlaybackSpeed(float f10) {
        this.f73804r = f10;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public void updateSelectedTrack(long j10, long j11, long j12, List<? extends io.odeeo.internal.e0.b> list, io.odeeo.internal.e0.c[] cVarArr) {
        long jElapsedRealtime = this.f73803q.elapsedRealtime();
        long jA = a(cVarArr, list);
        int i10 = this.f73806t;
        if (i10 == 0) {
            this.f73806t = 1;
            this.f73805s = a(jElapsedRealtime, jA);
            return;
        }
        int i11 = this.f73805s;
        int iIndexOf = list.isEmpty() ? -1 : indexOf(((io.odeeo.internal.e0.b) v1.getLast(list)).f71588d);
        if (iIndexOf != -1) {
            i10 = ((io.odeeo.internal.e0.b) v1.getLast(list)).f71589e;
            i11 = iIndexOf;
        }
        int iA = a(jElapsedRealtime, jA);
        if (!isBlacklisted(i11, jElapsedRealtime)) {
            io.odeeo.internal.d.t format = getFormat(i11);
            io.odeeo.internal.d.t format2 = getFormat(iA);
            if ((format2.f71244h > format.f71244h && j11 < c(j12)) || (format2.f71244h < format.f71244h && j11 >= this.f73796j)) {
                iA = i11;
            }
        }
        if (iA != i11) {
            i10 = 3;
        }
        this.f73806t = i10;
        this.f73805s = iA;
    }

    public a(k0 k0Var, int[] iArr, int i10, io.odeeo.internal.r0.d dVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List<C0997a> list, io.odeeo.internal.s0.d dVar2) {
        io.odeeo.internal.r0.d dVar3;
        long j13;
        super(k0Var, iArr, i10);
        if (j12 < j10) {
            p.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            dVar3 = dVar;
            j13 = j10;
        } else {
            dVar3 = dVar;
            j13 = j12;
        }
        this.f73794h = dVar3;
        this.f73795i = j10 * 1000;
        this.f73796j = j11 * 1000;
        this.f73797k = j13 * 1000;
        this.f73798l = i11;
        this.f73799m = i12;
        this.f73800n = f10;
        this.f73801o = f11;
        this.f73802p = h1.copyOf((Collection) list);
        this.f73803q = dVar2;
        this.f73804r = 1.0f;
        this.f73806t = 0;
        this.f73807u = -9223372036854775807L;
    }

    public boolean a(long j10, List<? extends io.odeeo.internal.e0.b> list) {
        long j11 = this.f73807u;
        return j11 == -9223372036854775807L || j10 - j11 >= 1000 || !(list.isEmpty() || ((io.odeeo.internal.e0.b) v1.getLast(list)).equals(this.f73808v));
    }

    public static long[][] c(d.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            d.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f73871b.length];
                int i11 = 0;
                while (true) {
                    if (i11 >= aVar.f73871b.length) {
                        break;
                    }
                    jArr[i10][i11] = aVar.f73870a.getFormat(r5[i11]).f71244h;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    public long a() {
        return this.f73797k;
    }

    public final int a(long j10, long j11) {
        long jA = a(j11);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f73820b; i11++) {
            if (j10 == Long.MIN_VALUE || !isBlacklisted(i11, j10)) {
                io.odeeo.internal.d.t format = getFormat(i11);
                if (a(format, format.f71244h, jA)) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    public static h1<h1<C0997a>> b(d.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (d.a aVar : aVarArr) {
            if (aVar != null && aVar.f73871b.length > 1) {
                h1.a aVarBuilder = h1.builder();
                aVarBuilder.add(new C0997a(0L, 0L));
                arrayList.add(aVarBuilder);
            } else {
                arrayList.add(null);
            }
        }
        long[][] jArrC = c(aVarArr);
        int[] iArr = new int[jArrC.length];
        long[] jArr = new long[jArrC.length];
        for (int i10 = 0; i10 < jArrC.length; i10++) {
            long[] jArr2 = jArrC[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        a(arrayList, jArr);
        h1<Integer> h1VarA = a(jArrC);
        for (int i11 = 0; i11 < h1VarA.size(); i11++) {
            int iIntValue = h1VarA.get(i11).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrC[iIntValue][i12];
            a(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        a(arrayList, jArr);
        h1.a aVarBuilder2 = h1.builder();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            h1.a aVar2 = (h1.a) arrayList.get(i14);
            aVarBuilder2.add(aVar2 == null ? h1.of() : aVar2.build());
        }
        return aVarBuilder2.build();
    }

    public final long a(io.odeeo.internal.e0.c[] cVarArr, List<? extends io.odeeo.internal.e0.b> list) {
        int i10 = this.f73805s;
        if (i10 < cVarArr.length && cVarArr[i10].next()) {
            io.odeeo.internal.e0.c cVar = cVarArr[this.f73805s];
            return cVar.getChunkEndTimeUs() - cVar.getChunkStartTimeUs();
        }
        for (io.odeeo.internal.e0.c cVar2 : cVarArr) {
            if (cVar2.next()) {
                return cVar2.getChunkEndTimeUs() - cVar2.getChunkStartTimeUs();
            }
        }
        return a(list);
    }

    public final long a(List<? extends io.odeeo.internal.e0.b> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        io.odeeo.internal.e0.b bVar = (io.odeeo.internal.e0.b) v1.getLast(list);
        long j10 = bVar.f71591g;
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = bVar.f71592h;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    public final long a(long j10) {
        long jB = b(j10);
        if (this.f73802p.isEmpty()) {
            return jB;
        }
        int i10 = 1;
        while (i10 < this.f73802p.size() - 1 && this.f73802p.get(i10).f73809a < jB) {
            i10++;
        }
        C0997a c0997a = this.f73802p.get(i10 - 1);
        C0997a c0997a2 = this.f73802p.get(i10);
        long j11 = c0997a.f73809a;
        float f10 = (jB - j11) / (c0997a2.f73809a - j11);
        return c0997a.f73810b + ((long) (f10 * (c0997a2.f73810b - r2)));
    }

    public static h1<Integer> a(long[][] jArr) {
        e2 e2VarBuild = f2.treeKeys().arrayListValues().build();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    e2VarBuild.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return h1.copyOf(e2VarBuild.values());
    }

    public static void a(List<h1.a<C0997a>> list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            h1.a<C0997a> aVar = list.get(i10);
            if (aVar != null) {
                aVar.add(new C0997a(j10, jArr[i10]));
            }
        }
    }
}
