package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.z2;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    z2 applyPlaybackParameters(z2 z2Var);

    boolean applySkipSilenceEnabled(boolean z10);

    AudioProcessor[] getAudioProcessors();

    long getMediaDuration(long j10);

    long getSkippedOutputFrameCount();
}
