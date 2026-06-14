package com.google.android.exoplayer2.extractor.avi;

import androidx.media3.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: loaded from: classes5.dex */
final class AviStreamHeaderChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22001f;

    private AviStreamHeaderChunk(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f21996a = i10;
        this.f21997b = i11;
        this.f21998c = i12;
        this.f21999d = i13;
        this.f22000e = i14;
        this.f22001f = i15;
    }

    public static AviStreamHeaderChunk parseFrom(q qVar) {
        int littleEndianInt = qVar.readLittleEndianInt();
        qVar.skipBytes(12);
        int littleEndianInt2 = qVar.readLittleEndianInt();
        int littleEndianInt3 = qVar.readLittleEndianInt();
        int littleEndianInt4 = qVar.readLittleEndianInt();
        qVar.skipBytes(4);
        int littleEndianInt5 = qVar.readLittleEndianInt();
        int littleEndianInt6 = qVar.readLittleEndianInt();
        qVar.skipBytes(8);
        return new AviStreamHeaderChunk(littleEndianInt, littleEndianInt2, littleEndianInt3, littleEndianInt4, littleEndianInt5, littleEndianInt6);
    }

    public long getDurationUs() {
        return Util.scaleLargeTimestamp(this.f22000e, ((long) this.f21998c) * 1000000, this.f21999d);
    }

    public float getFrameRate() {
        return this.f21999d / this.f21998c;
    }

    public int getTrackType() {
        int i10 = this.f21996a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        Log.w("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f21996a));
        return -1;
    }

    @Override // com.google.android.exoplayer2.extractor.avi.a
    public int getType() {
        return AviExtractor.FOURCC_strh;
    }
}
