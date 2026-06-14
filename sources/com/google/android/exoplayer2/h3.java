package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.d3;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface h3 extends d3.b {

    public interface a {
        void onSleep();

        void onWakeup();
    }

    void disable();

    void enable(i3 i3Var, Format[] formatArr, com.google.android.exoplayer2.source.q0 q0Var, long j10, boolean z10, boolean z11, long j11, long j12) throws ExoPlaybackException;

    RendererCapabilities getCapabilities();

    @Nullable
    com.google.android.exoplayer2.util.n getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    @Nullable
    com.google.android.exoplayer2.source.q0 getStream();

    int getTrackType();

    @Override // com.google.android.exoplayer2.d3.b
    /* synthetic */ void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException;

    boolean hasReadStreamToEnd();

    void init(int i10, i2.u1 u1Var);

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError() throws IOException;

    void render(long j10, long j11) throws ExoPlaybackException;

    void replaceStream(Format[] formatArr, com.google.android.exoplayer2.source.q0 q0Var, long j10, long j11) throws ExoPlaybackException;

    void reset();

    void resetPosition(long j10) throws ExoPlaybackException;

    void setCurrentStreamFinal();

    default void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
    }

    void start() throws ExoPlaybackException;

    void stop();
}
