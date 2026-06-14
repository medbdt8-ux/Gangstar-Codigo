package io.odeeo.internal.c0;

/* JADX INFO: loaded from: classes10.dex */
public interface e0 {

    public interface a<T extends e0> {
        void onContinueLoadingRequested(T t10);
    }

    boolean continueLoading(long j10);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j10);
}
