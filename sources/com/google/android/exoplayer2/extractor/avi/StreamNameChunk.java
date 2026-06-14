package com.google.android.exoplayer2.extractor.avi;

import androidx.media3.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: loaded from: classes5.dex */
final class StreamNameChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22005a;

    private StreamNameChunk(String str) {
        this.f22005a = str;
    }

    public static StreamNameChunk parseFrom(q qVar) {
        return new StreamNameChunk(qVar.readString(qVar.bytesLeft()));
    }

    @Override // com.google.android.exoplayer2.extractor.avi.a
    public int getType() {
        return AviExtractor.FOURCC_strn;
    }
}
