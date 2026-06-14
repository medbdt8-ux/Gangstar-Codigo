package io.odeeo.internal.e0;

import io.odeeo.internal.r0.m;

/* JADX INFO: loaded from: classes10.dex */
public interface c {
    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    m getDataSpec();

    boolean isEnded();

    boolean next();

    void reset();
}
