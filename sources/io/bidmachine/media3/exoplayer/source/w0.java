package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface w0 {
    boolean isReady();

    void maybeThrowError() throws IOException;

    int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10);

    int skipData(long j10);
}
