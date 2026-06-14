package io.odeeo.internal.c0;

/* JADX INFO: loaded from: classes10.dex */
public class g implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0[] f70534a;

    public g(e0[] e0VarArr) {
        this.f70534a = e0VarArr;
    }

    @Override // io.odeeo.internal.c0.e0
    public boolean continueLoading(long j10) {
        boolean zContinueLoading;
        boolean z10 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            zContinueLoading = false;
            for (e0 e0Var : this.f70534a) {
                long nextLoadPositionUs2 = e0Var.getNextLoadPositionUs();
                boolean z11 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j10;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z11) {
                    zContinueLoading |= e0Var.continueLoading(j10);
                }
            }
            z10 |= zContinueLoading;
        } while (zContinueLoading);
        return z10;
    }

    @Override // io.odeeo.internal.c0.e0
    public final long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (e0 e0Var : this.f70534a) {
            long bufferedPositionUs = e0Var.getBufferedPositionUs();
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // io.odeeo.internal.c0.e0
    public final long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (e0 e0Var : this.f70534a) {
            long nextLoadPositionUs = e0Var.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // io.odeeo.internal.c0.e0
    public boolean isLoading() {
        for (e0 e0Var : this.f70534a) {
            if (e0Var.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.odeeo.internal.c0.e0
    public final void reevaluateBuffer(long j10) {
        for (e0 e0Var : this.f70534a) {
            e0Var.reevaluateBuffer(j10);
        }
    }
}
