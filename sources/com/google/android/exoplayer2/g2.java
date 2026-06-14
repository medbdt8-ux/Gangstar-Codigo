package com.google.android.exoplayer2;

import com.google.android.exoplayer2.MediaItem;

/* JADX INFO: loaded from: classes5.dex */
public interface g2 {
    float getAdjustedPlaybackSpeed(long j10, long j11);

    long getTargetLiveOffsetUs();

    void notifyRebuffer();

    void setLiveConfiguration(MediaItem.g gVar);

    void setTargetLiveOffsetOverrideUs(long j10);
}
