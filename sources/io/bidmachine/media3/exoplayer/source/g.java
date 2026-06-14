package io.bidmachine.media3.exoplayer.source;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.l3;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableList f60612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f60613b;

    private static final class a implements x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x0 f60614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImmutableList f60615b;

        public a(x0 x0Var, List<Integer> list) {
            this.f60614a = x0Var;
            this.f60615b = ImmutableList.copyOf((Collection) list);
        }

        @Override // io.bidmachine.media3.exoplayer.source.x0
        public boolean continueLoading(l3 l3Var) {
            return this.f60614a.continueLoading(l3Var);
        }

        @Override // io.bidmachine.media3.exoplayer.source.x0
        public long getBufferedPositionUs() {
            return this.f60614a.getBufferedPositionUs();
        }

        @Override // io.bidmachine.media3.exoplayer.source.x0
        public long getNextLoadPositionUs() {
            return this.f60614a.getNextLoadPositionUs();
        }

        public ImmutableList<Integer> getTrackTypes() {
            return this.f60615b;
        }

        @Override // io.bidmachine.media3.exoplayer.source.x0
        public boolean isLoading() {
            return this.f60614a.isLoading();
        }

        @Override // io.bidmachine.media3.exoplayer.source.x0
        public void reevaluateBuffer(long j10) {
            this.f60614a.reevaluateBuffer(j10);
        }
    }

    @Deprecated
    public g(x0[] x0VarArr) {
        this(ImmutableList.copyOf(x0VarArr), Collections.nCopies(x0VarArr.length, ImmutableList.of(-1)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        boolean zContinueLoading;
        boolean z10 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            zContinueLoading = false;
            for (int i10 = 0; i10 < this.f60612a.size(); i10++) {
                long nextLoadPositionUs2 = ((a) this.f60612a.get(i10)).getNextLoadPositionUs();
                boolean z11 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= l3Var.f59956a;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z11) {
                    zContinueLoading |= ((a) this.f60612a.get(i10)).continueLoading(l3Var);
                }
            }
            z10 |= zContinueLoading;
        } while (zContinueLoading);
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f60612a.size(); i10++) {
            a aVar = (a) this.f60612a.get(i10);
            long bufferedPositionUs = aVar.getBufferedPositionUs();
            if ((aVar.getTrackTypes().contains(1) || aVar.getTrackTypes().contains(2) || aVar.getTrackTypes().contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, bufferedPositionUs);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f60613b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f60613b;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f60612a.size(); i10++) {
            long nextLoadPositionUs = ((a) this.f60612a.get(i10)).getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        for (int i10 = 0; i10 < this.f60612a.size(); i10++) {
            if (((a) this.f60612a.get(i10)).isLoading()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        for (int i10 = 0; i10 < this.f60612a.size(); i10++) {
            ((a) this.f60612a.get(i10)).reevaluateBuffer(j10);
        }
    }

    public g(List<? extends x0> list, List<List<Integer>> list2) {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        Assertions.checkArgument(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarBuilder.add((Object) new a(list.get(i10), list2.get(i10)));
        }
        this.f60612a = aVarBuilder.build();
        this.f60613b = -9223372036854775807L;
    }
}
