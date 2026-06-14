package io.odeeo.internal.k0;

import io.odeeo.internal.f0.f;
import io.odeeo.internal.s0.g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<List<io.odeeo.internal.f0.a>> f72780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Long> f72781b;

    public d(List<List<io.odeeo.internal.f0.a>> list, List<Long> list2) {
        this.f72780a = list;
        this.f72781b = list2;
    }

    @Override // io.odeeo.internal.f0.f
    public List<io.odeeo.internal.f0.a> getCues(long j10) {
        int iBinarySearchFloor = g0.binarySearchFloor((List<? extends Comparable<? super Long>>) this.f72781b, Long.valueOf(j10), true, false);
        return iBinarySearchFloor == -1 ? Collections.emptyList() : this.f72780a.get(iBinarySearchFloor);
    }

    @Override // io.odeeo.internal.f0.f
    public long getEventTime(int i10) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0);
        io.odeeo.internal.s0.a.checkArgument(i10 < this.f72781b.size());
        return this.f72781b.get(i10).longValue();
    }

    @Override // io.odeeo.internal.f0.f
    public int getEventTimeCount() {
        return this.f72781b.size();
    }

    @Override // io.odeeo.internal.f0.f
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = g0.binarySearchCeil((List<? extends Comparable<? super Long>>) this.f72781b, Long.valueOf(j10), false, false);
        if (iBinarySearchCeil < this.f72781b.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
