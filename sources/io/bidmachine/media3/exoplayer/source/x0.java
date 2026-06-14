package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.exoplayer.l3;

/* JADX INFO: loaded from: classes9.dex */
public interface x0 {

    public interface a {
        void onContinueLoadingRequested(x0 x0Var);
    }

    boolean continueLoading(l3 l3Var);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j10);
}
