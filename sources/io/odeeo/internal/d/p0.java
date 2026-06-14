package io.odeeo.internal.d;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.m0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface p0 extends m0.b {

    public interface a {
        void onSleep(long j10);

        void onWakeup();
    }

    void disable();

    void enable(r0 r0Var, t[] tVarArr, io.odeeo.internal.c0.d0 d0Var, long j10, boolean z10, boolean z11, long j11, long j12) throws n;

    q0 getCapabilities();

    @Nullable
    io.odeeo.internal.s0.r getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    @Nullable
    io.odeeo.internal.c0.d0 getStream();

    int getTrackType();

    @Override // io.odeeo.internal.d.m0.b
    /* synthetic */ void handleMessage(int i10, @Nullable Object obj) throws n;

    boolean hasReadStreamToEnd();

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError() throws IOException;

    void render(long j10, long j11) throws n;

    void replaceStream(t[] tVarArr, io.odeeo.internal.c0.d0 d0Var, long j10, long j11) throws n;

    void reset();

    void resetPosition(long j10) throws n;

    void setCurrentStreamFinal();

    void setIndex(int i10);

    default void setPlaybackSpeed(float f10, float f11) throws n {
    }

    void start() throws n;

    void stop();
}
