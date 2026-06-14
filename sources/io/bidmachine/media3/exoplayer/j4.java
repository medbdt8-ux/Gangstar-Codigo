package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.h4;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface j4 extends h4.b {

    public interface a {
        void onSleep();

        void onWakeup();
    }

    void disable();

    void enable(l4 l4Var, Format[] formatArr, io.bidmachine.media3.exoplayer.source.w0 w0Var, long j10, boolean z10, boolean z11, long j11, long j12, z.b bVar) throws ExoPlaybackException;

    default void enableMayRenderStartOfStream() {
    }

    RendererCapabilities getCapabilities();

    default long getDurationToProgressUs(long j10, long j11) {
        return WorkRequest.MIN_BACKOFF_MILLIS;
    }

    @Nullable
    m3 getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    @Nullable
    io.bidmachine.media3.exoplayer.source.w0 getStream();

    int getTrackType();

    @Override // io.bidmachine.media3.exoplayer.h4.b
    /* synthetic */ void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException;

    boolean hasReadStreamToEnd();

    void init(int i10, r7.b2 b2Var, io.bidmachine.media3.common.util.f fVar);

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError() throws IOException;

    default void release() {
    }

    void render(long j10, long j11) throws ExoPlaybackException;

    void replaceStream(Format[] formatArr, io.bidmachine.media3.exoplayer.source.w0 w0Var, long j10, long j11, z.b bVar) throws ExoPlaybackException;

    void reset();

    void resetPosition(long j10) throws ExoPlaybackException;

    void setCurrentStreamFinal();

    default void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
    }

    void setTimeline(Timeline timeline);

    void start() throws ExoPlaybackException;

    void stop();
}
