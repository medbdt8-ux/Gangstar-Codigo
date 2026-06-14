package io.odeeo.internal.d;

/* JADX INFO: loaded from: classes10.dex */
public interface y {
    io.odeeo.internal.r0.b getAllocator();

    long getBackBufferDurationUs();

    void onPrepared();

    void onReleased();

    void onStopped();

    void onTracksSelected(p0[] p0VarArr, io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.d[] dVarArr);

    boolean retainBackBufferFromKeyframe();

    boolean shouldContinueLoading(long j10, long j11, float f10);

    boolean shouldStartPlayback(long j10, float f10, boolean z10, long j11);
}
