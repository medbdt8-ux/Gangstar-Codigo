package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
final class XingSeeker implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f22219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f22223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f22224f;

    private XingSeeker(long j10, int i10, long j11) {
        this(j10, i10, j11, -1L, null);
    }

    private long a(int i10) {
        return (this.f22221c * ((long) i10)) / 100;
    }

    @Nullable
    public static XingSeeker create(long j10, long j11, MpegAudioUtil.a aVar, q qVar) {
        int unsignedIntToInt;
        int i10 = aVar.f21536g;
        int i11 = aVar.f21533d;
        int i12 = qVar.readInt();
        if ((i12 & 1) != 1 || (unsignedIntToInt = qVar.readUnsignedIntToInt()) == 0) {
            return null;
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(unsignedIntToInt, ((long) i10) * 1000000, i11);
        if ((i12 & 6) != 6) {
            return new XingSeeker(j11, aVar.f21532c, jScaleLargeTimestamp);
        }
        long unsignedInt = qVar.readUnsignedInt();
        long[] jArr = new long[100];
        for (int i13 = 0; i13 < 100; i13++) {
            jArr[i13] = qVar.readUnsignedByte();
        }
        if (j10 != -1) {
            long j12 = j11 + unsignedInt;
            if (j10 != j12) {
                Log.w("XingSeeker", "XING data size mismatch: " + j10 + ", " + j12);
            }
        }
        return new XingSeeker(j11, aVar.f21532c, jScaleLargeTimestamp, unsignedInt, jArr);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getDataEndPosition() {
        return this.f22223e;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22221c;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        if (!isSeekable()) {
            return new g.a(new o(0L, this.f22219a + ((long) this.f22220b)));
        }
        long jConstrainValue = Util.constrainValue(j10, 0L, this.f22221c);
        double d10 = (jConstrainValue * 100.0d) / this.f22221c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                double d12 = ((long[]) Assertions.checkStateNotNull(this.f22224f))[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : r3[i10 + 1]) - d12));
            }
        }
        return new g.a(new o(jConstrainValue, this.f22219a + Util.constrainValue(Math.round((d11 / 256.0d) * this.f22222d), this.f22220b, this.f22222d - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getTimeUs(long j10) {
        long j11 = j10 - this.f22219a;
        if (!isSeekable() || j11 <= this.f22220b) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.checkStateNotNull(this.f22224f);
        double d10 = (j11 * 256.0d) / this.f22222d;
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, (long) d10, true, true);
        long jA = a(iBinarySearchFloor);
        long j12 = jArr[iBinarySearchFloor];
        int i10 = iBinarySearchFloor + 1;
        long jA2 = a(i10);
        return jA + Math.round((j12 == (iBinarySearchFloor == 99 ? 256L : jArr[i10]) ? 0.0d : (d10 - j12) / (r0 - j12)) * (jA2 - jA));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return this.f22224f != null;
    }

    private XingSeeker(long j10, int i10, long j11, long j12, long[] jArr) {
        this.f22219a = j10;
        this.f22220b = i10;
        this.f22221c = j11;
        this.f22224f = jArr;
        this.f22222d = j12;
        this.f22223e = j12 != -1 ? j10 + j12 : -1L;
    }
}
