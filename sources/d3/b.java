package d3;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z2.b[] f54226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f54227b;

    public b(z2.b[] bVarArr, long[] jArr) {
        this.f54226a = bVarArr;
        this.f54227b = jArr;
    }

    @Override // z2.i
    public List<z2.b> getCues(long j10) {
        z2.b bVar;
        int iBinarySearchFloor = Util.binarySearchFloor(this.f54227b, j10, true, false);
        return (iBinarySearchFloor == -1 || (bVar = this.f54226a[iBinarySearchFloor]) == z2.b.f83460s) ? Collections.emptyList() : Collections.singletonList(bVar);
    }

    @Override // z2.i
    public long getEventTime(int i10) {
        Assertions.checkArgument(i10 >= 0);
        Assertions.checkArgument(i10 < this.f54227b.length);
        return this.f54227b[i10];
    }

    @Override // z2.i
    public int getEventTimeCount() {
        return this.f54227b.length;
    }

    @Override // z2.i
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f54227b, j10, false, false);
        if (iBinarySearchCeil < this.f54227b.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
