package io.odeeo.internal.c0;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface y {

    public interface a {
        y createProgressiveMediaExtractor();
    }

    void disableSeekingOnMp3Streams();

    long getCurrentInputPosition();

    void init(io.odeeo.internal.r0.g gVar, Uri uri, Map<String, List<String>> map, long j10, long j11, io.odeeo.internal.i.j jVar) throws IOException;

    int read(io.odeeo.internal.i.u uVar) throws IOException;

    void release();

    void seek(long j10, long j11);
}
