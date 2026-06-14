package io.bidmachine.media3.extractor.avi;

import androidx.media3.extractor.avi.AviExtractor;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
final class AviStreamHeaderChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f61609g;

    private AviStreamHeaderChunk(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f61603a = i10;
        this.f61604b = i11;
        this.f61605c = i12;
        this.f61606d = i13;
        this.f61607e = i14;
        this.f61608f = i15;
        this.f61609g = i16;
    }

    public static AviStreamHeaderChunk parseFrom(v vVar) {
        int littleEndianInt = vVar.readLittleEndianInt();
        vVar.skipBytes(12);
        int littleEndianInt2 = vVar.readLittleEndianInt();
        int littleEndianInt3 = vVar.readLittleEndianInt();
        int littleEndianInt4 = vVar.readLittleEndianInt();
        vVar.skipBytes(4);
        int littleEndianInt5 = vVar.readLittleEndianInt();
        int littleEndianInt6 = vVar.readLittleEndianInt();
        vVar.skipBytes(4);
        return new AviStreamHeaderChunk(littleEndianInt, littleEndianInt2, littleEndianInt3, littleEndianInt4, littleEndianInt5, littleEndianInt6, vVar.readLittleEndianInt());
    }

    public long getDurationUs() {
        return Util.scaleLargeTimestamp(this.f61607e, ((long) this.f61605c) * 1000000, this.f61606d);
    }

    public float getFrameRate() {
        return this.f61606d / this.f61605c;
    }

    public int getTrackType() {
        int i10 = this.f61603a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        Log.w("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f61603a));
        return -1;
    }

    @Override // io.bidmachine.media3.extractor.avi.a
    public int getType() {
        return AviExtractor.FOURCC_strh;
    }
}
