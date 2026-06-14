package io.bidmachine.media3.exoplayer.hls;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface i {
    void init(e8.g gVar);

    boolean isPackedAudioExtractor();

    boolean isReusable();

    void onTruncatedSegmentParsed();

    boolean read(e8.f fVar) throws IOException;

    i recreate();
}
