package b3;

import java.util.List;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4892a;

    public b(List<z2.b> list) {
        this.f4892a = list;
    }

    @Override // z2.i
    public List<z2.b> getCues(long j10) {
        return this.f4892a;
    }

    @Override // z2.i
    public long getEventTime(int i10) {
        return 0L;
    }

    @Override // z2.i
    public int getEventTimeCount() {
        return 1;
    }

    @Override // z2.i
    public int getNextEventTimeIndex(long j10) {
        return -1;
    }
}
