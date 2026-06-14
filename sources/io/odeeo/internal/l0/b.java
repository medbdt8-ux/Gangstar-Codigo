package io.odeeo.internal.l0;

import io.odeeo.internal.f0.f;
import io.odeeo.internal.s0.g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.f0.a[] f72969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f72970b;

    public b(io.odeeo.internal.f0.a[] aVarArr, long[] jArr) {
        this.f72969a = aVarArr;
        this.f72970b = jArr;
    }

    @Override // io.odeeo.internal.f0.f
    public List<io.odeeo.internal.f0.a> getCues(long j10) {
        io.odeeo.internal.f0.a aVar;
        int iBinarySearchFloor = g0.binarySearchFloor(this.f72970b, j10, true, false);
        return (iBinarySearchFloor == -1 || (aVar = this.f72969a[iBinarySearchFloor]) == io.odeeo.internal.f0.a.f71875r) ? Collections.emptyList() : Collections.singletonList(aVar);
    }

    @Override // io.odeeo.internal.f0.f
    public long getEventTime(int i10) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0);
        io.odeeo.internal.s0.a.checkArgument(i10 < this.f72970b.length);
        return this.f72970b[i10];
    }

    @Override // io.odeeo.internal.f0.f
    public int getEventTimeCount() {
        return this.f72970b.length;
    }

    @Override // io.odeeo.internal.f0.f
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = g0.binarySearchCeil(this.f72970b, j10, false, false);
        if (iBinarySearchCeil < this.f72970b.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
