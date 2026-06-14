package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public interface r0 {

    public interface a {
        void onContinueLoadingRequested(r0 r0Var);
    }

    boolean continueLoading(long j10);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j10);
}
