package io.odeeo.internal.o;

import android.util.Pair;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.z.j;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f73498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f73499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f73500c;

    public c(long[] jArr, long[] jArr2, long j10) {
        this.f73498a = jArr;
        this.f73499b = jArr2;
        this.f73500c = j10 == -9223372036854775807L ? g0.msToUs(jArr2[jArr2.length - 1]) : j10;
    }

    public static Pair<Long, Long> a(long j10, long[] jArr, long[] jArr2) {
        int iBinarySearchFloor = g0.binarySearchFloor(jArr, j10, true, true);
        long j11 = jArr[iBinarySearchFloor];
        long j12 = jArr2[iBinarySearchFloor];
        int i10 = iBinarySearchFloor + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((jArr[i10] == j11 ? 0.0d : (j10 - j11) / (r6 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    public static c create(long j10, j jVar, long j11) {
        int length = jVar.f76426e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (jVar.f76424c + jVar.f76426e[i12]);
            j12 += (long) (jVar.f76425d + jVar.f76427f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new c(jArr, jArr2, j11);
    }

    @Override // io.odeeo.internal.o.e
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f73500c;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        Pair<Long, Long> pairA = a(g0.usToMs(g0.constrainValue(j10, 0L, this.f73500c)), this.f73499b, this.f73498a);
        return new v.a(new w(g0.msToUs(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue()));
    }

    @Override // io.odeeo.internal.o.e
    public long getTimeUs(long j10) {
        return g0.msToUs(((Long) a(j10, this.f73498a, this.f73499b).second).longValue());
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public boolean isSeekable() {
        return true;
    }
}
