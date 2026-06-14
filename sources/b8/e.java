package b8;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Ordering f4945b = Ordering.natural().onResultOf(new com.google.common.base.d() { // from class: b8.c
        @Override // com.google.common.base.d
        public final Object apply(Object obj) {
            return e.c((v8.d) obj);
        }
    }).compound(Ordering.natural().reverse().onResultOf(new com.google.common.base.d() { // from class: b8.d
        @Override // com.google.common.base.d
        public final Object apply(Object obj) {
            return e.d((v8.d) obj);
        }
    }));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4946a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long c(v8.d dVar) {
        return Long.valueOf(dVar.f82869b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long d(v8.d dVar) {
        return Long.valueOf(dVar.f82870c);
    }

    @Override // b8.a
    public boolean addCues(v8.d dVar, long j10) {
        Assertions.checkArgument(dVar.f82869b != -9223372036854775807L);
        Assertions.checkArgument(dVar.f82870c != -9223372036854775807L);
        boolean z10 = dVar.f82869b <= j10 && j10 < dVar.f82871d;
        for (int size = this.f4946a.size() - 1; size >= 0; size--) {
            if (dVar.f82869b >= ((v8.d) this.f4946a.get(size)).f82869b) {
                this.f4946a.add(size + 1, dVar);
                return z10;
            }
        }
        this.f4946a.add(0, dVar);
        return z10;
    }

    @Override // b8.a
    public void clear() {
        this.f4946a.clear();
    }

    @Override // b8.a
    public void discardCuesBeforeTimeUs(long j10) {
        int i10 = 0;
        while (i10 < this.f4946a.size()) {
            long j11 = ((v8.d) this.f4946a.get(i10)).f82869b;
            if (j10 > j11 && j10 > ((v8.d) this.f4946a.get(i10)).f82871d) {
                this.f4946a.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b8.a
    public ImmutableList<Cue> getCuesAtTimeUs(long j10) {
        if (!this.f4946a.isEmpty()) {
            if (j10 >= ((v8.d) this.f4946a.get(0)).f82869b) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f4946a.size(); i10++) {
                    v8.d dVar = (v8.d) this.f4946a.get(i10);
                    if (j10 >= dVar.f82869b && j10 < dVar.f82871d) {
                        arrayList.add(dVar);
                    }
                    if (j10 < dVar.f82869b) {
                        break;
                    }
                }
                ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(f4945b, arrayList);
                ImmutableList.a aVarBuilder = ImmutableList.builder();
                for (int i11 = 0; i11 < immutableListSortedCopyOf.size(); i11++) {
                    aVarBuilder.addAll((Iterable<Object>) ((v8.d) immutableListSortedCopyOf.get(i11)).f82868a);
                }
                return aVarBuilder.build();
            }
        }
        return ImmutableList.of();
    }

    @Override // b8.a
    public long getNextCueChangeTimeUs(long j10) {
        int i10 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            if (i10 >= this.f4946a.size()) {
                break;
            }
            long j11 = ((v8.d) this.f4946a.get(i10)).f82869b;
            long j12 = ((v8.d) this.f4946a.get(i10)).f82871d;
            if (j10 < j11) {
                jMin = jMin == -9223372036854775807L ? j11 : Math.min(jMin, j11);
            } else {
                if (j10 < j12) {
                    jMin = jMin == -9223372036854775807L ? j12 : Math.min(jMin, j12);
                }
                i10++;
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // b8.a
    public long getPreviousCueChangeTimeUs(long j10) {
        if (this.f4946a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < ((v8.d) this.f4946a.get(0)).f82869b) {
            return -9223372036854775807L;
        }
        long jMax = ((v8.d) this.f4946a.get(0)).f82869b;
        for (int i10 = 0; i10 < this.f4946a.size(); i10++) {
            long j11 = ((v8.d) this.f4946a.get(i10)).f82869b;
            long j12 = ((v8.d) this.f4946a.get(i10)).f82871d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }
}
