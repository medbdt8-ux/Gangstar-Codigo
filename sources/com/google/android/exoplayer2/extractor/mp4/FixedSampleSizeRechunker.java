package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class FixedSampleSizeRechunker {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f22285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f22286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f22288d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f22289e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f22290f;

        private b(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
            this.f22285a = jArr;
            this.f22286b = iArr;
            this.f22287c = i10;
            this.f22288d = jArr2;
            this.f22289e = iArr2;
            this.f22290f = j10;
        }
    }

    public static b rechunk(int i10, long[] jArr, int[] iArr, long j10) {
        int i11 = 8192 / i10;
        int iCeilDivide = 0;
        for (int i12 : iArr) {
            iCeilDivide += Util.ceilDivide(i12, i11);
        }
        long[] jArr2 = new long[iCeilDivide];
        int[] iArr2 = new int[iCeilDivide];
        long[] jArr3 = new long[iCeilDivide];
        int[] iArr3 = new int[iCeilDivide];
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            long j11 = jArr[i15];
            while (i16 > 0) {
                int iMin = Math.min(i11, i16);
                jArr2[i14] = j11;
                int i17 = i10 * iMin;
                iArr2[i14] = i17;
                iMax = Math.max(iMax, i17);
                jArr3[i14] = ((long) i13) * j10;
                iArr3[i14] = 1;
                j11 += (long) iArr2[i14];
                i13 += iMin;
                i16 -= iMin;
                i14++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j10 * ((long) i13));
    }
}
