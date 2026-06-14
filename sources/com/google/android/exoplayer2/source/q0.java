package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface q0 {
    boolean isReady();

    void maybeThrowError() throws IOException;

    int readData(d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i10);

    int skipData(long j10);
}
