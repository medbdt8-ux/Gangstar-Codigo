package io.odeeo.internal.d0;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d0.c;
import io.odeeo.internal.r0.m;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface b {

    public interface a {
        default void onAdClicked() {
        }

        default void onAdLoadError(c.a aVar, m mVar) {
        }

        default void onAdPlaybackState(io.odeeo.internal.d0.a aVar) {
        }

        default void onAdTapped() {
        }
    }

    void handlePrepareComplete(c cVar, int i10, int i11);

    void handlePrepareError(c cVar, int i10, int i11, IOException iOException);

    void release();

    void setPlayer(@Nullable l0 l0Var);

    void setSupportedContentTypes(int... iArr);

    void start(c cVar, m mVar, Object obj, io.odeeo.internal.q0.a aVar, a aVar2);

    void stop(c cVar, a aVar);
}
