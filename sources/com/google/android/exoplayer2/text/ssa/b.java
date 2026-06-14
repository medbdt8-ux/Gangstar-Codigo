package com.google.android.exoplayer2.text.ssa;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f24093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f24094b;

    public b(List<List<z2.b>> list, List<Long> list2) {
        this.f24093a = list;
        this.f24094b = list2;
    }

    @Override // z2.i
    public List<z2.b> getCues(long j10) {
        int iBinarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) this.f24094b, Long.valueOf(j10), true, false);
        return iBinarySearchFloor == -1 ? Collections.emptyList() : (List) this.f24093a.get(iBinarySearchFloor);
    }

    @Override // z2.i
    public long getEventTime(int i10) {
        Assertions.checkArgument(i10 >= 0);
        Assertions.checkArgument(i10 < this.f24094b.size());
        return ((Long) this.f24094b.get(i10)).longValue();
    }

    @Override // z2.i
    public int getEventTimeCount() {
        return this.f24094b.size();
    }

    @Override // z2.i
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil((List<? extends Comparable<? super Long>>) this.f24094b, Long.valueOf(j10), false, false);
        if (iBinarySearchCeil < this.f24094b.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
