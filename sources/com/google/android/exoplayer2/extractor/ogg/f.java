package com.google.android.exoplayer2.extractor.ogg;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
interface f {
    @Nullable
    com.google.android.exoplayer2.extractor.g createSeekMap();

    long read(l2.g gVar) throws IOException;

    void startSeek(long j10);
}
