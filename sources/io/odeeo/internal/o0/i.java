package io.odeeo.internal.o0;

import io.odeeo.internal.o0.e;
import io.odeeo.internal.s0.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements io.odeeo.internal.f0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<e> f73586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f73587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f73588c;

    public i(List<e> list) {
        this.f73586a = Collections.unmodifiableList(new ArrayList(list));
        this.f73587b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f73587b;
            jArr[i11] = eVar.f73557b;
            jArr[i11 + 1] = eVar.f73558c;
        }
        long[] jArr2 = this.f73587b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f73588c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // io.odeeo.internal.f0.f
    public List<io.odeeo.internal.f0.a> getCues(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f73586a.size(); i10++) {
            long[] jArr = this.f73587b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                e eVar = this.f73586a.get(i10);
                io.odeeo.internal.f0.a aVar = eVar.f73556a;
                if (aVar.f71881e == -3.4028235E38f) {
                    arrayList2.add(eVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: rb.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((e) obj).f73557b, ((e) obj2).f73557b);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((e) arrayList2.get(i12)).f73556a.buildUpon().setLine((-1) - i12, 1).build());
        }
        return arrayList;
    }

    @Override // io.odeeo.internal.f0.f
    public long getEventTime(int i10) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0);
        io.odeeo.internal.s0.a.checkArgument(i10 < this.f73588c.length);
        return this.f73588c[i10];
    }

    @Override // io.odeeo.internal.f0.f
    public int getEventTimeCount() {
        return this.f73588c.length;
    }

    @Override // io.odeeo.internal.f0.f
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = g0.binarySearchCeil(this.f73588c, j10, false, false);
        if (iBinarySearchCeil < this.f73588c.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
