package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public class f implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final r0[] f23734a;

    public f(r0[] r0VarArr) {
        this.f23734a = r0VarArr;
    }

    @Override // com.google.android.exoplayer2.source.r0
    public boolean continueLoading(long j10) {
        boolean zContinueLoading;
        boolean z10 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            zContinueLoading = false;
            for (r0 r0Var : this.f23734a) {
                long nextLoadPositionUs2 = r0Var.getNextLoadPositionUs();
                boolean z11 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j10;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z11) {
                    zContinueLoading |= r0Var.continueLoading(j10);
                }
            }
            z10 |= zContinueLoading;
        } while (zContinueLoading);
        return z10;
    }

    @Override // com.google.android.exoplayer2.source.r0
    public final long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (r0 r0Var : this.f23734a) {
            long bufferedPositionUs = r0Var.getBufferedPositionUs();
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.r0
    public final long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (r0 r0Var : this.f23734a) {
            long nextLoadPositionUs = r0Var.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.r0
    public boolean isLoading() {
        for (r0 r0Var : this.f23734a) {
            if (r0Var.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.r0
    public final void reevaluateBuffer(long j10) {
        for (r0 r0Var : this.f23734a) {
            r0Var.reevaluateBuffer(j10);
        }
    }
}
