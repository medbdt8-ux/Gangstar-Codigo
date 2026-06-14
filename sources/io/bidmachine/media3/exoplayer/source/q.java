package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements w0 {
    @Override // io.bidmachine.media3.exoplayer.source.w0
    public boolean isReady() {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public void maybeThrowError() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        decoderInputBuffer.setFlags(4);
        return -4;
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int skipData(long j10) {
        return 0;
    }
}
