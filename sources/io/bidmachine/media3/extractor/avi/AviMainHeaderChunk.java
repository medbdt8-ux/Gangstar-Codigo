package io.bidmachine.media3.extractor.avi;

import androidx.media3.extractor.avi.AviExtractor;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
final class AviMainHeaderChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61602d;

    private AviMainHeaderChunk(int i10, int i11, int i12, int i13) {
        this.f61599a = i10;
        this.f61600b = i11;
        this.f61601c = i12;
        this.f61602d = i13;
    }

    public static AviMainHeaderChunk parseFrom(v vVar) {
        int littleEndianInt = vVar.readLittleEndianInt();
        vVar.skipBytes(8);
        int littleEndianInt2 = vVar.readLittleEndianInt();
        int littleEndianInt3 = vVar.readLittleEndianInt();
        vVar.skipBytes(4);
        int littleEndianInt4 = vVar.readLittleEndianInt();
        vVar.skipBytes(12);
        return new AviMainHeaderChunk(littleEndianInt, littleEndianInt2, littleEndianInt3, littleEndianInt4);
    }

    @Override // io.bidmachine.media3.extractor.avi.a
    public int getType() {
        return AviExtractor.FOURCC_avih;
    }

    public boolean hasIndex() {
        return (this.f61600b & 16) == 16;
    }
}
