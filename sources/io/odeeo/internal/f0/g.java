package io.odeeo.internal.f0;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface g extends io.odeeo.internal.g.d<k, l, h> {
    @Override // io.odeeo.internal.g.d
    @Nullable
    /* synthetic */ k dequeueInputBuffer() throws io.odeeo.internal.g.f;

    @Override // io.odeeo.internal.g.d
    @Nullable
    /* synthetic */ l dequeueOutputBuffer() throws io.odeeo.internal.g.f;

    @Override // io.odeeo.internal.g.d
    /* synthetic */ void flush();

    @Override // io.odeeo.internal.g.d
    /* synthetic */ String getName();

    @Override // io.odeeo.internal.g.d
    /* synthetic */ void queueInputBuffer(k kVar) throws io.odeeo.internal.g.f;

    @Override // io.odeeo.internal.g.d
    /* synthetic */ void release();

    void setPositionUs(long j10);
}
