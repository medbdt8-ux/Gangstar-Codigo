package io.bidmachine.media3.extractor.ogg;

import androidx.annotation.Nullable;
import io.bidmachine.media3.extractor.h;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
interface f {
    @Nullable
    h createSeekMap();

    long read(e8.f fVar) throws IOException;

    void startSeek(long j10);
}
