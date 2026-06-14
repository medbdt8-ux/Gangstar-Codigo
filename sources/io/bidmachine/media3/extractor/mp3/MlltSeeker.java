package io.bidmachine.media3.extractor.mp3;

import android.util.Pair;
import androidx.media3.common.C;
import e8.o;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.h;
import q8.k;

/* JADX INFO: loaded from: classes9.dex */
final class MlltSeeker implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f61854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f61855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f61856c;

    private MlltSeeker(long[] jArr, long[] jArr2, long j10) {
        this.f61854a = jArr;
        this.f61855b = jArr2;
        this.f61856c = j10 == -9223372036854775807L ? Util.msToUs(jArr2[jArr2.length - 1]) : j10;
    }

    private static Pair a(long j10, long[] jArr, long[] jArr2) {
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, j10, true, true);
        long j11 = jArr[iBinarySearchFloor];
        long j12 = jArr2[iBinarySearchFloor];
        int i10 = iBinarySearchFloor + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((jArr[i10] == j11 ? 0.0d : (j10 - j11) / (r6 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    public static MlltSeeker create(long j10, k kVar, long j11) {
        int length = kVar.f81991e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (kVar.f81989c + kVar.f81991e[i12]);
            j12 += (long) (kVar.f81990d + kVar.f81992f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new MlltSeeker(jArr, jArr2, j11);
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public int getAverageBitrate() {
        return C.RATE_UNSET_INT;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61856c;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        Pair pairA = a(Util.usToMs(Util.constrainValue(j10, 0L, this.f61856c)), this.f61855b, this.f61854a);
        return new h.a(new o(Util.msToUs(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue()));
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getTimeUs(long j10) {
        return Util.msToUs(((Long) a(j10, this.f61854a, this.f61855b).second).longValue());
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return true;
    }
}
