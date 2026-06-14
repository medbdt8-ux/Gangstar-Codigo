package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class i implements z2.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f24220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f24221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f24222c;

    public i(List<e> list) {
        this.f24220a = Collections.unmodifiableList(new ArrayList(list));
        this.f24221b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f24221b;
            jArr[i11] = eVar.f24216b;
            jArr[i11 + 1] = eVar.f24217c;
        }
        long[] jArr2 = this.f24221b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f24222c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(e eVar, e eVar2) {
        return Long.compare(eVar.f24216b, eVar2.f24216b);
    }

    @Override // z2.i
    public List<z2.b> getCues(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f24220a.size(); i10++) {
            long[] jArr = this.f24221b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                e eVar = (e) this.f24220a.get(i10);
                z2.b bVar = eVar.f24215a;
                if (bVar.f83466f == -3.4028235E38f) {
                    arrayList2.add(eVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.google.android.exoplayer2.text.webvtt.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return i.b((e) obj, (e) obj2);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((e) arrayList2.get(i12)).f24215a.buildUpon().setLine((-1) - i12, 1).build());
        }
        return arrayList;
    }

    @Override // z2.i
    public long getEventTime(int i10) {
        Assertions.checkArgument(i10 >= 0);
        Assertions.checkArgument(i10 < this.f24222c.length);
        return this.f24222c[i10];
    }

    @Override // z2.i
    public int getEventTimeCount() {
        return this.f24222c.length;
    }

    @Override // z2.i
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f24222c, j10, false, false);
        if (iBinarySearchCeil < this.f24222c.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
