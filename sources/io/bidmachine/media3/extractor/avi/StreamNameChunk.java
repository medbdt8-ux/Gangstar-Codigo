package io.bidmachine.media3.extractor.avi;

import androidx.media3.extractor.avi.AviExtractor;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
final class StreamNameChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61613a;

    private StreamNameChunk(String str) {
        this.f61613a = str;
    }

    public static StreamNameChunk parseFrom(v vVar) {
        return new StreamNameChunk(vVar.readString(vVar.bytesLeft()));
    }

    @Override // io.bidmachine.media3.extractor.avi.a
    public int getType() {
        return AviExtractor.FOURCC_strn;
    }
}
