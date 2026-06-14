package io.odeeo.internal.x0;

import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.work.WorkRequest;
import com.applovin.shadow.okhttp3.internal.connection.RealConnection;
import com.ironsource.mediationsdk.l;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.v0.u;
import io.odeeo.internal.y0.g;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f76287a = {19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f76288b = {1, 10, 100, 1000, WorkRequest.MIN_BACKOFF_MILLIS, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS, 100000000000L, MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long[] f76289c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f76290d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f76291e = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, 265, 206, 169, 143, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 111, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f76292f = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, 419, MBSupportMuteAdType.INTERSTITIAL_VIDEO, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 169, 139, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[][] f76293g = {new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76294a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f76294a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76294a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76294a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76294a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76294a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76294a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f76294a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f76294a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: io.odeeo.internal.x0.b$b, reason: collision with other inner class name */
    public static abstract class EnumC1048b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC1048b f76295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final EnumC1048b f76296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ EnumC1048b[] f76297c;

        /* JADX INFO: renamed from: io.odeeo.internal.x0.b$b$a */
        public enum a extends EnumC1048b {
            public a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // io.odeeo.internal.x0.b.EnumC1048b
            public long a(long j10, long j11, long j12) {
                return (j10 * j11) % j12;
            }

            @Override // io.odeeo.internal.x0.b.EnumC1048b
            public long a(long j10, long j11) {
                return (j10 * j10) % j11;
            }
        }

        static {
            a aVar = new a("SMALL", 0);
            f76295a = aVar;
            C1049b c1049b = new C1049b(l.f38099b, 1);
            f76296b = c1049b;
            f76297c = new EnumC1048b[]{aVar, c1049b};
        }

        public EnumC1048b(String str, int i10) {
        }

        public static boolean b(long j10, long j11) {
            return (j11 <= 3037000499L ? f76295a : f76296b).c(j10, j11);
        }

        public static EnumC1048b valueOf(String str) {
            return (EnumC1048b) Enum.valueOf(EnumC1048b.class, str);
        }

        public static EnumC1048b[] values() {
            return (EnumC1048b[]) f76297c.clone();
        }

        public abstract long a(long j10, long j11);

        public abstract long a(long j10, long j11, long j12);

        public final boolean c(long j10, long j11) {
            long j12 = j11 - 1;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j12);
            long j13 = j12 >> iNumberOfTrailingZeros;
            long j14 = j10 % j11;
            if (j14 == 0) {
                return true;
            }
            long jB = b(j14, j13, j11);
            if (jB == 1) {
                return true;
            }
            int i10 = 0;
            while (jB != j12) {
                i10++;
                if (i10 == iNumberOfTrailingZeros) {
                    return false;
                }
                jB = a(jB, j11);
            }
            return true;
        }

        public /* synthetic */ EnumC1048b(String str, int i10, a aVar) {
            this(str, i10);
        }

        public final long b(long j10, long j11, long j12) {
            long jA = 1;
            while (j11 != 0) {
                if ((j11 & 1) != 0) {
                    jA = a(jA, j10, j12);
                }
                j10 = a(j10, j12);
                j11 >>= 1;
            }
            return jA;
        }

        /* JADX INFO: renamed from: io.odeeo.internal.x0.b$b$b, reason: collision with other inner class name */
        public enum C1049b extends EnumC1048b {
            public C1049b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // io.odeeo.internal.x0.b.EnumC1048b
            public long a(long j10, long j11, long j12) {
                long j13 = j10 >>> 32;
                long j14 = j11 >>> 32;
                long j15 = j10 & 4294967295L;
                long j16 = j11 & 4294967295L;
                long jD = d(j13 * j14, j12) + (j13 * j16);
                if (jD < 0) {
                    jD = g.remainder(jD, j12);
                }
                return c(d(jD + (j14 * j15), j12), g.remainder(j15 * j16, j12), j12);
            }

            public final long c(long j10, long j11, long j12) {
                long j13 = j10 + j11;
                return j10 >= j12 - j11 ? j13 - j12 : j13;
            }

            public final long d(long j10, long j11) {
                int i10 = 32;
                do {
                    int iMin = Math.min(i10, Long.numberOfLeadingZeros(j10));
                    j10 = g.remainder(j10 << iMin, j11);
                    i10 -= iMin;
                } while (i10 > 0);
                return j10;
            }

            @Override // io.odeeo.internal.x0.b.EnumC1048b
            public long a(long j10, long j11) {
                long j12 = j10 >>> 32;
                long j13 = j10 & 4294967295L;
                long jD = d(j12 * j12, j11);
                long jRemainder = j12 * j13 * 2;
                if (jRemainder < 0) {
                    jRemainder = g.remainder(jRemainder, j11);
                }
                return c(d(jD + jRemainder, j11), g.remainder(j13 * j13, j11), j11);
            }
        }
    }

    public static int a(long j10, long j11) {
        return (int) ((~(~(j10 - j11))) >>> 63);
    }

    public static int b(long j10) {
        byte b10 = f76287a[Long.numberOfLeadingZeros(j10)];
        return b10 - a(j10, f76288b[b10]);
    }

    public static long binomial(int i10, int i11) {
        c.a("n", i10);
        c.a("k", i11);
        u.checkArgument(i11 <= i10, "k (%s) > n (%s)", i11, i10);
        if (i11 > (i10 >> 1)) {
            i11 = i10 - i11;
        }
        long jA = 1;
        if (i11 == 0) {
            return 1L;
        }
        if (i11 == 1) {
            return i10;
        }
        long[] jArr = f76290d;
        if (i10 < jArr.length) {
            return jArr[i10] / (jArr[i11] * jArr[i10 - i11]);
        }
        int[] iArr = f76291e;
        if (i11 >= iArr.length || i10 > iArr[i11]) {
            return Long.MAX_VALUE;
        }
        int[] iArr2 = f76292f;
        if (i11 < iArr2.length && i10 <= iArr2[i11]) {
            int i12 = i10 - 1;
            long j10 = i10;
            for (int i13 = 2; i13 <= i11; i13++) {
                j10 = (j10 * ((long) i12)) / ((long) i13);
                i12--;
            }
            return j10;
        }
        long j11 = i10;
        int iLog2 = log2(j11, RoundingMode.CEILING);
        int i14 = i10 - 1;
        int i15 = iLog2;
        int i16 = 2;
        long j12 = j11;
        long j13 = 1;
        while (i16 <= i11) {
            i15 += iLog2;
            if (i15 < 63) {
                j12 *= (long) i14;
                j13 *= (long) i16;
            } else {
                jA = a(jA, j12, j13);
                j12 = i14;
                j13 = i16;
                i15 = iLog2;
            }
            i16++;
            i14--;
        }
        return a(jA, j12, j13);
    }

    public static long ceilingPowerOfTwo(long j10) {
        c.b("x", j10);
        if (j10 <= 4611686018427387904L) {
            return 1 << (-Long.numberOfLeadingZeros(j10 - 1));
        }
        throw new ArithmeticException("ceilingPowerOfTwo(" + j10 + ") is not representable as a long");
    }

    public static long checkedAdd(long j10, long j11) {
        long j12 = j10 + j11;
        c.a(((j10 ^ j11) < 0) | ((j10 ^ j12) >= 0), "checkedAdd", j10, j11);
        return j12;
    }

    public static long checkedMultiply(long j10, long j11) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j11);
        if (iNumberOfLeadingZeros > 65) {
            return j10 * j11;
        }
        c.a(iNumberOfLeadingZeros >= 64, "checkedMultiply", j10, j11);
        c.a((j10 >= 0) | (j11 != Long.MIN_VALUE), "checkedMultiply", j10, j11);
        long j12 = j10 * j11;
        c.a(j10 == 0 || j12 / j10 == j11, "checkedMultiply", j10, j11);
        return j12;
    }

    public static long checkedPow(long j10, int i10) {
        c.a("exponent", i10);
        long jCheckedMultiply = 1;
        if ((j10 >= -2) && (j10 <= 2)) {
            int i11 = (int) j10;
            if (i11 == -2) {
                c.a(i10 < 64, "checkedPow", j10, i10);
                return (i10 & 1) == 0 ? 1 << i10 : (-1) << i10;
            }
            if (i11 == -1) {
                return (i10 & 1) == 0 ? 1L : -1L;
            }
            if (i11 == 0) {
                return i10 == 0 ? 1L : 0L;
            }
            if (i11 == 1) {
                return 1L;
            }
            if (i11 != 2) {
                throw new AssertionError();
            }
            c.a(i10 < 63, "checkedPow", j10, i10);
            return 1 << i10;
        }
        long j11 = j10;
        int i12 = i10;
        while (i12 != 0) {
            if (i12 == 1) {
                return checkedMultiply(jCheckedMultiply, j11);
            }
            if ((i12 & 1) != 0) {
                jCheckedMultiply = checkedMultiply(jCheckedMultiply, j11);
            }
            long j12 = jCheckedMultiply;
            int i13 = i12 >> 1;
            if (i13 > 0) {
                c.a(-3037000499L <= j11 && j11 <= 3037000499L, "checkedPow", j11, i13);
                j11 *= j11;
            }
            i12 = i13;
            jCheckedMultiply = j12;
        }
        return jCheckedMultiply;
    }

    public static long checkedSubtract(long j10, long j11) {
        long j12 = j10 - j11;
        c.a(((j10 ^ j11) >= 0) | ((j10 ^ j12) >= 0), "checkedSubtract", j10, j11);
        return j12;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long divide(long r9, long r11, java.math.RoundingMode r13) {
        /*
            io.odeeo.internal.v0.u.checkNotNull(r13)
            long r0 = r9 / r11
            long r2 = r11 * r0
            long r2 = r9 - r2
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L10
            return r0
        L10:
            long r9 = r9 ^ r11
            r7 = 63
            long r9 = r9 >> r7
            int r9 = (int) r9
            r10 = 1
            r9 = r9 | r10
            int[] r7 = io.odeeo.internal.x0.b.a.f76294a
            int r8 = r13.ordinal()
            r7 = r7[r8]
            r8 = 0
            switch(r7) {
                case 1: goto L5a;
                case 2: goto L61;
                case 3: goto L57;
                case 4: goto L62;
                case 5: goto L54;
                case 6: goto L29;
                case 7: goto L29;
                case 8: goto L29;
                default: goto L23;
            }
        L23:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L29:
            long r2 = java.lang.Math.abs(r2)
            long r11 = java.lang.Math.abs(r11)
            long r11 = r11 - r2
            long r2 = r2 - r11
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 != 0) goto L51
            java.math.RoundingMode r11 = java.math.RoundingMode.HALF_UP
            if (r13 != r11) goto L3d
            r11 = r10
            goto L3e
        L3d:
            r11 = r8
        L3e:
            java.math.RoundingMode r12 = java.math.RoundingMode.HALF_EVEN
            if (r13 != r12) goto L44
            r12 = r10
            goto L45
        L44:
            r12 = r8
        L45:
            r2 = 1
            long r2 = r2 & r0
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 == 0) goto L4d
            goto L4e
        L4d:
            r10 = r8
        L4e:
            r10 = r10 & r12
            r10 = r10 | r11
            goto L62
        L51:
            if (r11 <= 0) goto L61
            goto L62
        L54:
            if (r9 <= 0) goto L61
            goto L62
        L57:
            if (r9 >= 0) goto L61
            goto L62
        L5a:
            if (r6 != 0) goto L5d
            goto L5e
        L5d:
            r10 = r8
        L5e:
            io.odeeo.internal.x0.c.a(r10)
        L61:
            r10 = r8
        L62:
            if (r10 == 0) goto L66
            long r9 = (long) r9
            long r0 = r0 + r9
        L66:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.x0.b.divide(long, long, java.math.RoundingMode):long");
    }

    public static long factorial(int i10) {
        c.a("n", i10);
        long[] jArr = f76290d;
        if (i10 < jArr.length) {
            return jArr[i10];
        }
        return Long.MAX_VALUE;
    }

    public static long floorPowerOfTwo(long j10) {
        c.b("x", j10);
        return 1 << (63 - Long.numberOfLeadingZeros(j10));
    }

    public static long gcd(long j10, long j11) {
        c.a("a", j10);
        c.a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, j11);
        if (j10 == 0) {
            return j11;
        }
        if (j11 == 0) {
            return j10;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j10);
        long jNumberOfTrailingZeros = j10 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j11);
        long j12 = j11 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j12) {
            long j13 = jNumberOfTrailingZeros - j12;
            long j14 = (j13 >> 63) & j13;
            long j15 = (j13 - j14) - j14;
            j12 += j14;
            jNumberOfTrailingZeros = j15 >> Long.numberOfTrailingZeros(j15);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static boolean isPowerOfTwo(long j10) {
        return (j10 > 0) & ((j10 & (j10 - 1)) == 0);
    }

    public static boolean isPrime(long j10) {
        if (j10 < 2) {
            c.a("n", j10);
            return false;
        }
        if (j10 == 2 || j10 == 3 || j10 == 5 || j10 == 7 || j10 == 11 || j10 == 13) {
            return true;
        }
        if (((1 << ((int) (j10 % 30))) & (-545925251)) != 0 || j10 % 7 == 0 || j10 % 11 == 0 || j10 % 13 == 0) {
            return false;
        }
        if (j10 < 289) {
            return true;
        }
        for (long[] jArr : f76293g) {
            if (j10 <= jArr[0]) {
                for (int i10 = 1; i10 < jArr.length; i10++) {
                    if (!EnumC1048b.b(jArr[i10], j10)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new AssertionError();
    }

    public static int log10(long j10, RoundingMode roundingMode) {
        int iA;
        c.b("x", j10);
        int iB = b(j10);
        long j11 = f76288b[iB];
        switch (a.f76294a[roundingMode.ordinal()]) {
            case 1:
                c.a(j10 == j11);
            case 2:
            case 3:
                return iB;
            case 4:
            case 5:
                iA = a(j11, j10);
                return iB + iA;
            case 6:
            case 7:
            case 8:
                iA = a(f76289c[iB], j10);
                return iB + iA;
            default:
                throw new AssertionError();
        }
    }

    public static int log2(long j10, RoundingMode roundingMode) {
        c.b("x", j10);
        switch (a.f76294a[roundingMode.ordinal()]) {
            case 1:
                c.a(isPowerOfTwo(j10));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 64 - Long.numberOfLeadingZeros(j10 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j10);
                return (63 - iNumberOfLeadingZeros) + a((-5402926248376769404) >>> iNumberOfLeadingZeros, j10);
            default:
                throw new AssertionError("impossible");
        }
        return 63 - Long.numberOfLeadingZeros(j10);
    }

    public static long mean(long j10, long j11) {
        return (j10 & j11) + ((j10 ^ j11) >> 1);
    }

    public static int mod(long j10, int i10) {
        return (int) mod(j10, i10);
    }

    public static long pow(long j10, int i10) {
        c.a("exponent", i10);
        if (-2 > j10 || j10 > 2) {
            long j11 = 1;
            while (i10 != 0) {
                if (i10 == 1) {
                    return j11 * j10;
                }
                j11 *= (i10 & 1) == 0 ? 1L : j10;
                j10 *= j10;
                i10 >>= 1;
            }
            return j11;
        }
        int i11 = (int) j10;
        if (i11 == -2) {
            if (i10 < 64) {
                return (i10 & 1) == 0 ? 1 << i10 : -(1 << i10);
            }
            return 0L;
        }
        if (i11 == -1) {
            return (i10 & 1) == 0 ? 1L : -1L;
        }
        if (i11 == 0) {
            return i10 == 0 ? 1L : 0L;
        }
        if (i11 == 1) {
            return 1L;
        }
        if (i11 != 2) {
            throw new AssertionError();
        }
        if (i10 < 64) {
            return 1 << i10;
        }
        return 0L;
    }

    public static long saturatedAdd(long j10, long j11) {
        long j12 = j10 + j11;
        return (((j11 ^ j10) > 0L ? 1 : ((j11 ^ j10) == 0L ? 0 : -1)) < 0) | ((j10 ^ j12) >= 0) ? j12 : ((j12 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    public static long saturatedMultiply(long j10, long j11) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j11);
        if (iNumberOfLeadingZeros > 65) {
            return j10 * j11;
        }
        long j12 = ((j10 ^ j11) >>> 63) + Long.MAX_VALUE;
        if ((iNumberOfLeadingZeros < 64) || ((j11 == Long.MIN_VALUE) & (j10 < 0))) {
            return j12;
        }
        long j13 = j10 * j11;
        return (j10 == 0 || j13 / j10 == j11) ? j13 : j12;
    }

    public static long saturatedPow(long j10, int i10) {
        c.a("exponent", i10);
        long jSaturatedMultiply = 1;
        if (!(j10 >= -2) || !(j10 <= 2)) {
            long j11 = ((j10 >>> 63) & ((long) (i10 & 1))) + Long.MAX_VALUE;
            while (i10 != 0) {
                if (i10 == 1) {
                    return saturatedMultiply(jSaturatedMultiply, j10);
                }
                if ((i10 & 1) != 0) {
                    jSaturatedMultiply = saturatedMultiply(jSaturatedMultiply, j10);
                }
                i10 >>= 1;
                if (i10 > 0) {
                    if ((-3037000499L > j10) || (j10 > 3037000499L)) {
                        return j11;
                    }
                    j10 *= j10;
                }
            }
            return jSaturatedMultiply;
        }
        int i11 = (int) j10;
        if (i11 == -2) {
            return i10 >= 64 ? ((long) (i10 & 1)) + Long.MAX_VALUE : (i10 & 1) == 0 ? 1 << i10 : (-1) << i10;
        }
        if (i11 == -1) {
            return (i10 & 1) == 0 ? 1L : -1L;
        }
        if (i11 == 0) {
            return i10 == 0 ? 1L : 0L;
        }
        if (i11 == 1) {
            return 1L;
        }
        if (i11 != 2) {
            throw new AssertionError();
        }
        if (i10 >= 63) {
            return Long.MAX_VALUE;
        }
        return 1 << i10;
    }

    public static long saturatedSubtract(long j10, long j11) {
        long j12 = j10 - j11;
        return (((j11 ^ j10) > 0L ? 1 : ((j11 ^ j10) == 0L ? 0 : -1)) >= 0) | ((j10 ^ j12) >= 0) ? j12 : ((j12 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    public static long sqrt(long j10, RoundingMode roundingMode) {
        c.a("x", j10);
        if (a(j10)) {
            return io.odeeo.internal.x0.a.sqrt((int) j10, roundingMode);
        }
        long jSqrt = (long) Math.sqrt(j10);
        long j11 = jSqrt * jSqrt;
        switch (a.f76294a[roundingMode.ordinal()]) {
            case 1:
                c.a(j11 == j10);
                return jSqrt;
            case 2:
            case 3:
                return j10 < j11 ? jSqrt - 1 : jSqrt;
            case 4:
            case 5:
                return j10 > j11 ? jSqrt + 1 : jSqrt;
            case 6:
            case 7:
            case 8:
                long j12 = jSqrt - ((long) (j10 < j11 ? 1 : 0));
                return j12 + ((long) a((j12 * j12) + j12, j10));
            default:
                throw new AssertionError();
        }
    }

    public static boolean a(long j10) {
        return ((long) ((int) j10)) == j10;
    }

    public static long mod(long j10, long j11) {
        if (j11 <= 0) {
            throw new ArithmeticException("Modulus must be positive");
        }
        long j12 = j10 % j11;
        return j12 >= 0 ? j12 : j12 + j11;
    }

    public static long a(long j10, long j11, long j12) {
        if (j10 == 1) {
            return j11 / j12;
        }
        long jGcd = gcd(j10, j12);
        return (j10 / jGcd) * (j11 / (j12 / jGcd));
    }
}
