package v8;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Ordering f82872c = Ordering.natural().onResultOf(new com.google.common.base.d() { // from class: v8.e
        @Override // com.google.common.base.d
        public final Object apply(Object obj) {
            return f.b((d) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableList f82873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f82874b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(java.util.List<v8.d> r18) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.f.<init>(java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable b(d dVar) {
        return Long.valueOf(c(dVar.f82869b));
    }

    private static long c(long j10) {
        if (j10 == -9223372036854775807L) {
            return 0L;
        }
        return j10;
    }

    @Override // v8.h
    public long getEventTime(int i10) {
        Assertions.checkArgument(i10 < this.f82873a.size());
        return this.f82874b[i10];
    }

    @Override // v8.h
    public int getEventTimeCount() {
        return this.f82873a.size();
    }

    @Override // v8.h
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f82874b, j10, false, false);
        if (iBinarySearchCeil < this.f82873a.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v8.h
    public ImmutableList<Cue> getCues(long j10) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.f82874b, j10, true, false);
        return iBinarySearchFloor == -1 ? ImmutableList.of() : (ImmutableList) this.f82873a.get(iBinarySearchFloor);
    }
}
