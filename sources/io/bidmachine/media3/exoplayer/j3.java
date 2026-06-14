package io.bidmachine.media3.exoplayer;

import io.bidmachine.media3.common.MediaItem;

/* JADX INFO: loaded from: classes9.dex */
public interface j3 {
    float getAdjustedPlaybackSpeed(long j10, long j11);

    long getTargetLiveOffsetUs();

    void notifyRebuffer();

    void setLiveConfiguration(MediaItem.LiveConfiguration liveConfiguration);

    void setTargetLiveOffsetOverrideUs(long j10);
}
