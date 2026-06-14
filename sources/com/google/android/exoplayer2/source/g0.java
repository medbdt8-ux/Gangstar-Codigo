package com.google.android.exoplayer2.source;

import android.net.Uri;
import i2.u1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface g0 {

    public interface a {
        g0 createProgressiveMediaExtractor(u1 u1Var);
    }

    void disableSeekingOnMp3Streams();

    long getCurrentInputPosition();

    void init(f3.d dVar, Uri uri, Map<String, List<String>> map, long j10, long j11, l2.h hVar) throws IOException;

    int read(l2.n nVar) throws IOException;

    void release();

    void seek(long j10, long j11);
}
