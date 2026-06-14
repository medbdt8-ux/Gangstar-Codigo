package io.bidmachine.media3.exoplayer.mediacodec;

import android.os.Bundle;

/* JADX INFO: loaded from: classes9.dex */
interface l {
    void flush();

    void maybeThrowException();

    void queueInputBuffer(int i10, int i11, int i12, long j10, int i13);

    void queueSecureInputBuffer(int i10, int i11, q7.c cVar, long j10, int i12);

    void setParameters(Bundle bundle);

    void shutdown();

    void start();

    void waitUntilQueueingComplete() throws InterruptedException;
}
