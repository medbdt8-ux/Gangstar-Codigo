package io.odeeo.internal.g;

import androidx.annotation.Nullable;
import io.odeeo.internal.g.f;

/* JADX INFO: loaded from: classes10.dex */
public interface d<I, O, E extends f> {
    @Nullable
    I dequeueInputBuffer() throws f;

    @Nullable
    O dequeueOutputBuffer() throws f;

    void flush();

    String getName();

    void queueInputBuffer(I i10) throws f;

    void release();
}
