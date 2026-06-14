package io.bidmachine.media3.exoplayer;

import io.bidmachine.media3.common.PlaybackParameters;

/* JADX INFO: loaded from: classes9.dex */
public interface m3 {
    PlaybackParameters getPlaybackParameters();

    long getPositionUs();

    default boolean hasSkippedSilenceSinceLastCall() {
        return false;
    }

    void setPlaybackParameters(PlaybackParameters playbackParameters);
}
