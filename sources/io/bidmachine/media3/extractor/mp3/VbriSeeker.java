package io.bidmachine.media3.extractor.mp3;

import androidx.annotation.Nullable;
import e8.o;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.MpegAudioUtil;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
final class VbriSeeker implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f61857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f61858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f61859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f61860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f61861e;

    private VbriSeeker(long[] jArr, long[] jArr2, long j10, long j11, int i10) {
        this.f61857a = jArr;
        this.f61858b = jArr2;
        this.f61859c = j10;
        this.f61860d = j11;
        this.f61861e = i10;
    }

    @Nullable
    public static VbriSeeker create(long j10, long j11, MpegAudioUtil.a aVar, v vVar) {
        int unsignedByte;
        vVar.skipBytes(6);
        long jMax = j11 + ((long) aVar.f61571c) + ((long) vVar.readInt());
        int i10 = vVar.readInt();
        if (i10 <= 0) {
            return null;
        }
        long jSampleCountToDurationUs = Util.sampleCountToDurationUs((((long) i10) * ((long) aVar.f61575g)) - 1, aVar.f61572d);
        int unsignedShort = vVar.readUnsignedShort();
        int unsignedShort2 = vVar.readUnsignedShort();
        int unsignedShort3 = vVar.readUnsignedShort();
        vVar.skipBytes(2);
        long j12 = j11 + ((long) aVar.f61571c);
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        int i11 = 0;
        while (i11 < unsignedShort) {
            long j13 = jSampleCountToDurationUs;
            jArr[i11] = (((long) i11) * jSampleCountToDurationUs) / ((long) unsignedShort);
            jArr2[i11] = j12;
            if (unsignedShort3 == 1) {
                unsignedByte = vVar.readUnsignedByte();
            } else if (unsignedShort3 == 2) {
                unsignedByte = vVar.readUnsignedShort();
            } else if (unsignedShort3 == 3) {
                unsignedByte = vVar.readUnsignedInt24();
            } else {
                if (unsignedShort3 != 4) {
                    return null;
                }
                unsignedByte = vVar.readUnsignedIntToInt();
            }
            j12 += ((long) unsignedByte) * ((long) unsignedShort2);
            i11++;
            jSampleCountToDurationUs = j13;
        }
        long j14 = jSampleCountToDurationUs;
        if (j10 != -1 && j10 != jMax) {
            Log.w("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + jMax);
        }
        if (jMax != j12) {
            Log.w("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j12 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j12);
        }
        return new VbriSeeker(jArr, jArr2, j14, jMax, aVar.f61574f);
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public int getAverageBitrate() {
        return this.f61861e;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getDataEndPosition() {
        return this.f61860d;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61859c;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.f61857a, j10, true, true);
        o oVar = new o(this.f61857a[iBinarySearchFloor], this.f61858b[iBinarySearchFloor]);
        if (oVar.f54619a >= j10 || iBinarySearchFloor == this.f61857a.length - 1) {
            return new h.a(oVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new h.a(oVar, new o(this.f61857a[i10], this.f61858b[i10]));
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getTimeUs(long j10) {
        return this.f61857a[Util.binarySearchFloor(this.f61858b, j10, true, true)];
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return true;
    }
}
