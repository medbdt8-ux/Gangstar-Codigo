package com.google.android.exoplayer2.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.util.Util;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
final class MlltSeeker implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f22212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f22213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22214c;

    private MlltSeeker(long[] jArr, long[] jArr2, long j10) {
        this.f22212a = jArr;
        this.f22213b = jArr2;
        this.f22214c = j10 == -9223372036854775807L ? Util.msToUs(jArr2[jArr2.length - 1]) : j10;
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

    public static MlltSeeker create(long j10, MlltFrame mlltFrame, long j11) {
        int length = mlltFrame.f23199f.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (mlltFrame.f23197c + mlltFrame.f23199f[i12]);
            j12 += (long) (mlltFrame.f23198e + mlltFrame.f23200g[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new MlltSeeker(jArr, jArr2, j11);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22214c;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        Pair pairA = a(Util.usToMs(Util.constrainValue(j10, 0L, this.f22214c)), this.f22213b, this.f22212a);
        return new g.a(new o(Util.msToUs(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue()));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getTimeUs(long j10) {
        return Util.msToUs(((Long) a(j10, this.f22212a, this.f22213b).second).longValue());
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return true;
    }
}
