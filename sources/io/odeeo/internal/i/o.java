package io.odeeo.internal.i;

import io.odeeo.internal.i.p;
import io.odeeo.internal.i.v;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class o implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f72540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f72541b;

    public o(p pVar, long j10) {
        this.f72540a = pVar;
        this.f72541b = j10;
    }

    public final w a(long j10, long j11) {
        return new w((j10 * 1000000) / ((long) this.f72540a.f72546e), this.f72541b + j11);
    }

    @Override // io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f72540a.getDurationUs();
    }

    @Override // io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f72540a.f72552k);
        p pVar = this.f72540a;
        p.a aVar = pVar.f72552k;
        long[] jArr = aVar.f72554a;
        long[] jArr2 = aVar.f72555b;
        int iBinarySearchFloor = g0.binarySearchFloor(jArr, pVar.getSampleNumber(j10), true, false);
        w wVarA = a(iBinarySearchFloor == -1 ? 0L : jArr[iBinarySearchFloor], iBinarySearchFloor != -1 ? jArr2[iBinarySearchFloor] : 0L);
        if (wVarA.f72571a == j10 || iBinarySearchFloor == jArr.length - 1) {
            return new v.a(wVarA);
        }
        int i10 = iBinarySearchFloor + 1;
        return new v.a(wVarA, a(jArr[i10], jArr2[i10]));
    }

    @Override // io.odeeo.internal.i.v
    public boolean isSeekable() {
        return true;
    }
}
