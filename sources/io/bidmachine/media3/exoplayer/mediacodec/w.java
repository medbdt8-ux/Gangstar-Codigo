package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: loaded from: classes9.dex */
class w implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f60121a;

    public w(MediaCodec mediaCodec) {
        this.f60121a = mediaCodec;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void flush() {
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void maybeThrowException() {
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f60121a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void queueSecureInputBuffer(int i10, int i11, q7.c cVar, long j10, int i12) {
        this.f60121a.queueSecureInputBuffer(i10, i11, cVar.getFrameworkCryptoInfo(), j10, i12);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void setParameters(Bundle bundle) {
        this.f60121a.setParameters(bundle);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void shutdown() {
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void start() {
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void waitUntilQueueingComplete() {
    }
}
