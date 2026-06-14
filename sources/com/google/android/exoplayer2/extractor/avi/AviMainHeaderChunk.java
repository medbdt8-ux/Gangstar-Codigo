package com.google.android.exoplayer2.extractor.avi;

import androidx.media3.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: loaded from: classes5.dex */
final class AviMainHeaderChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21995d;

    private AviMainHeaderChunk(int i10, int i11, int i12, int i13) {
        this.f21992a = i10;
        this.f21993b = i11;
        this.f21994c = i12;
        this.f21995d = i13;
    }

    public static AviMainHeaderChunk parseFrom(q qVar) {
        int littleEndianInt = qVar.readLittleEndianInt();
        qVar.skipBytes(8);
        int littleEndianInt2 = qVar.readLittleEndianInt();
        int littleEndianInt3 = qVar.readLittleEndianInt();
        qVar.skipBytes(4);
        int littleEndianInt4 = qVar.readLittleEndianInt();
        qVar.skipBytes(12);
        return new AviMainHeaderChunk(littleEndianInt, littleEndianInt2, littleEndianInt3, littleEndianInt4);
    }

    @Override // com.google.android.exoplayer2.extractor.avi.a
    public int getType() {
        return AviExtractor.FOURCC_avih;
    }

    public boolean hasIndex() {
        return (this.f21993b & 16) == 16;
    }
}
