package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface l0 {

    public interface a {
        l0 createProgressiveMediaExtractor(b2 b2Var);
    }

    void disableSeekingOnMp3Streams();

    long getCurrentInputPosition();

    void init(io.bidmachine.media3.common.f fVar, Uri uri, Map<String, List<String>> map, long j10, long j11, e8.g gVar) throws IOException;

    int read(e8.n nVar) throws IOException;

    void release();

    void seek(long j10, long j11);
}
