package io.bidmachine.media3.exoplayer;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes9.dex */
public interface g5 {

    public interface a {
        void onSelectedOutputSuitabilityChanged(boolean z10);
    }

    void disable();

    void enable(a aVar, Context context, Looper looper, Looper looper2, io.bidmachine.media3.common.util.f fVar);

    boolean isSelectedOutputSuitableForPlayback();
}
