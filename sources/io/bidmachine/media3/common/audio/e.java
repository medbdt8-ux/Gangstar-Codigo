package io.bidmachine.media3.common.audio;

import io.bidmachine.media3.common.PlaybackParameters;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    PlaybackParameters applyPlaybackParameters(PlaybackParameters playbackParameters);

    boolean applySkipSilenceEnabled(boolean z10);

    AudioProcessor[] getAudioProcessors();

    long getMediaDuration(long j10);

    long getSkippedOutputFrameCount();
}
