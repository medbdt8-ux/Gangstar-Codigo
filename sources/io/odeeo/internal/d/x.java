package io.odeeo.internal.d;

import io.odeeo.internal.d.z;

/* JADX INFO: loaded from: classes10.dex */
public interface x {
    float getAdjustedPlaybackSpeed(long j10, long j11);

    long getTargetLiveOffsetUs();

    void notifyRebuffer();

    void setLiveConfiguration(z.g gVar);

    void setTargetLiveOffsetOverrideUs(long j10);
}
