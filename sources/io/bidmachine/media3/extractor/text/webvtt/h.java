package io.bidmachine.media3.extractor.text.webvtt;

import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class h implements v8.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f62452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f62453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f62454c;

    public h(List<d> list) {
        this.f62452a = Collections.unmodifiableList(new ArrayList(list));
        this.f62453b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f62453b;
            jArr[i11] = dVar.f62448b;
            jArr[i11 + 1] = dVar.f62449c;
        }
        long[] jArr2 = this.f62453b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f62454c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(d dVar, d dVar2) {
        return Long.compare(dVar.f62448b, dVar2.f62448b);
    }

    @Override // v8.h
    public List<Cue> getCues(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f62452a.size(); i10++) {
            long[] jArr = this.f62453b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = (d) this.f62452a.get(i10);
                Cue cue = dVar.f62447a;
                if (cue.f57922e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(cue);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: io.bidmachine.media3.extractor.text.webvtt.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return h.b((d) obj, (d) obj2);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((d) arrayList2.get(i12)).f62447a.buildUpon().setLine((-1) - i12, 1).build());
        }
        return arrayList;
    }

    @Override // v8.h
    public long getEventTime(int i10) {
        Assertions.checkArgument(i10 >= 0);
        Assertions.checkArgument(i10 < this.f62454c.length);
        return this.f62454c[i10];
    }

    @Override // v8.h
    public int getEventTimeCount() {
        return this.f62454c.length;
    }

    @Override // v8.h
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f62454c, j10, false, false);
        if (iBinarySearchCeil < this.f62454c.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
