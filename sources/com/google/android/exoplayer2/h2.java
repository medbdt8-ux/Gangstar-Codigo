package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes5.dex */
public interface h2 {
    f3.b getAllocator();

    long getBackBufferDurationUs();

    void onPrepared();

    void onReleased();

    void onStopped();

    void onTracksSelected(h3[] h3VarArr, com.google.android.exoplayer2.source.b1 b1Var, com.google.android.exoplayer2.trackselection.q[] qVarArr);

    boolean retainBackBufferFromKeyframe();

    boolean shouldContinueLoading(long j10, long j11, float f10);

    boolean shouldStartPlayback(long j10, float f10, boolean z10, long j11);
}
