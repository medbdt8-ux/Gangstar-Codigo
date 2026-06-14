package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ts.g0;

/* JADX INFO: loaded from: classes5.dex */
public interface l {
    void consume(com.google.android.exoplayer2.util.q qVar) throws ParserException;

    void createTracks(l2.h hVar, g0.d dVar);

    void packetFinished();

    void packetStarted(long j10, int i10);

    void seek();
}
