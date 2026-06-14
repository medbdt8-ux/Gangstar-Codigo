package io.bidmachine.media3.ui;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface u0 {

    public interface a {
        void onScrubMove(u0 u0Var, long j10);

        void onScrubStart(u0 u0Var, long j10);

        void onScrubStop(u0 u0Var, long j10, boolean z10);
    }

    void addListener(a aVar);

    long getPreferredUpdateDelay();

    void removeListener(a aVar);

    void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i10);

    void setBufferedPosition(long j10);

    void setDuration(long j10);

    void setEnabled(boolean z10);

    void setKeyCountIncrement(int i10);

    void setKeyTimeIncrement(long j10);

    void setPosition(long j10);
}
