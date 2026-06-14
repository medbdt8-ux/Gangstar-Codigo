package io.odeeo.internal.x0;

import androidx.compose.material.MenuKt;
import androidx.media3.common.PlaybackException;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.odeeo.internal.v0.u;
import io.odeeo.internal.y0.d;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f76281a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f76282b = {1, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 10000000, 100000000, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f76283c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f76284d = {1, 1, 2, 6, 24, MenuKt.InTransitionDuration, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int[] f76285e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* JADX INFO: renamed from: io.odeeo.internal.x0.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C1047a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76286a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f76286a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76286a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76286a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76286a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76286a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f76286a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f76286a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f76286a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static int a(int i10, int i11) {
        return (~(~(i10 - i11))) >>> 31;
    }

    public static int b(int i10) {
        return (int) Math.sqrt(i10);
    }

    public static int binomial(int i10, int i11) {
        c.a("n", i10);
        c.a("k", i11);
        int i12 = 0;
        u.checkArgument(i11 <= i10, "k (%s) > n (%s)", i11, i10);
        if (i11 > (i10 >> 1)) {
            i11 = i10 - i11;
        }
        int[] iArr = f76285e;
        if (i11 >= iArr.length || i10 > iArr[i11]) {
            return Integer.MAX_VALUE;
        }
        if (i11 == 0) {
            return 1;
        }
        if (i11 == 1) {
            return i10;
        }
        long j10 = 1;
        while (i12 < i11) {
            long j11 = j10 * ((long) (i10 - i12));
            i12++;
            j10 = j11 / ((long) i12);
        }
        return (int) j10;
    }

    public static int ceilingPowerOfTwo(int i10) {
        c.b("x", i10);
        if (i10 <= 1073741824) {
            return 1 << (-Integer.numberOfLeadingZeros(i10 - 1));
        }
        throw new ArithmeticException("ceilingPowerOfTwo(" + i10 + ") not representable as an int");
    }

    public static int checkedAdd(int i10, int i11) {
        long j10 = ((long) i10) + ((long) i11);
        int i12 = (int) j10;
        c.a(j10 == ((long) i12), "checkedAdd", i10, i11);
        return i12;
    }

    public static int checkedMultiply(int i10, int i11) {
        long j10 = ((long) i10) * ((long) i11);
        int i12 = (int) j10;
        c.a(j10 == ((long) i12), "checkedMultiply", i10, i11);
        return i12;
    }

    public static int checkedPow(int i10, int i11) {
        c.a("exponent", i11);
        if (i10 == -2) {
            c.a(i11 < 32, "checkedPow", i10, i11);
            return (i11 & 1) == 0 ? 1 << i11 : (-1) << i11;
        }
        if (i10 == -1) {
            return (i11 & 1) == 0 ? 1 : -1;
        }
        if (i10 == 0) {
            return i11 == 0 ? 1 : 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            c.a(i11 < 31, "checkedPow", i10, i11);
            return 1 << i11;
        }
        int iCheckedMultiply = 1;
        while (i11 != 0) {
            if (i11 == 1) {
                return checkedMultiply(iCheckedMultiply, i10);
            }
            if ((i11 & 1) != 0) {
                iCheckedMultiply = checkedMultiply(iCheckedMultiply, i10);
            }
            i11 >>= 1;
            if (i11 > 0) {
                c.a((-46340 <= i10) & (i10 <= 46340), "checkedPow", i10, i11);
                i10 *= i10;
            }
        }
        return iCheckedMultiply;
    }

    public static int checkedSubtract(int i10, int i11) {
        long j10 = ((long) i10) - ((long) i11);
        int i12 = (int) j10;
        c.a(j10 == ((long) i12), "checkedSubtract", i10, i11);
        return i12;
    }

    public static int divide(int i10, int i11, RoundingMode roundingMode) {
        u.checkNotNull(roundingMode);
        if (i11 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i12 = i10 / i11;
        int i13 = i10 - (i11 * i12);
        if (i13 == 0) {
            return i12;
        }
        int i14 = ((i10 ^ i11) >> 31) | 1;
        switch (C1047a.f76286a[roundingMode.ordinal()]) {
            case 1:
                c.a(i13 == 0);
                return i12;
            case 2:
                return i12;
            case 3:
                if (i14 >= 0) {
                    return i12;
                }
                break;
            case 4:
                break;
            case 5:
                if (i14 <= 0) {
                    return i12;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i13);
                int iAbs2 = iAbs - (Math.abs(i11) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i12 & 1) != 0))) {
                            return i12;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i12;
                }
            default:
                throw new AssertionError();
        }
        return i12 + i14;
    }

    public static int factorial(int i10) {
        c.a("n", i10);
        int[] iArr = f76284d;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return Integer.MAX_VALUE;
    }

    public static int floorPowerOfTwo(int i10) {
        c.b("x", i10);
        return Integer.highestOneBit(i10);
    }

    public static int gcd(int i10, int i11) {
        c.a("a", i10);
        c.a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, i11);
        if (i10 == 0) {
            return i11;
        }
        if (i11 == 0) {
            return i10;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i10);
        int iNumberOfTrailingZeros2 = i10 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(i11);
        int i12 = i11 >> iNumberOfTrailingZeros3;
        while (iNumberOfTrailingZeros2 != i12) {
            int i13 = iNumberOfTrailingZeros2 - i12;
            int i14 = (i13 >> 31) & i13;
            int i15 = (i13 - i14) - i14;
            i12 += i14;
            iNumberOfTrailingZeros2 = i15 >> Integer.numberOfTrailingZeros(i15);
        }
        return iNumberOfTrailingZeros2 << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros3);
    }

    public static boolean isPowerOfTwo(int i10) {
        return (i10 > 0) & ((i10 & (i10 + (-1))) == 0);
    }

    public static boolean isPrime(int i10) {
        return b.isPrime(i10);
    }

    public static int log10(int i10, RoundingMode roundingMode) {
        int iA;
        c.b("x", i10);
        int iA2 = a(i10);
        int i11 = f76282b[iA2];
        switch (C1047a.f76286a[roundingMode.ordinal()]) {
            case 1:
                c.a(i10 == i11);
            case 2:
            case 3:
                return iA2;
            case 4:
            case 5:
                iA = a(i11, i10);
                return iA2 + iA;
            case 6:
            case 7:
            case 8:
                iA = a(f76283c[iA2], i10);
                return iA2 + iA;
            default:
                throw new AssertionError();
        }
    }

    public static int log2(int i10, RoundingMode roundingMode) {
        c.b("x", i10);
        switch (C1047a.f76286a[roundingMode.ordinal()]) {
            case 1:
                c.a(isPowerOfTwo(i10));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i10 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10);
                return (31 - iNumberOfLeadingZeros) + a((-1257966797) >>> iNumberOfLeadingZeros, i10);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    public static int mean(int i10, int i11) {
        return (i10 & i11) + ((i10 ^ i11) >> 1);
    }

    public static int mod(int i10, int i11) {
        if (i11 > 0) {
            int i12 = i10 % i11;
            return i12 >= 0 ? i12 : i12 + i11;
        }
        throw new ArithmeticException("Modulus " + i11 + " must be > 0");
    }

    public static int pow(int i10, int i11) {
        c.a("exponent", i11);
        if (i10 == -2) {
            if (i11 < 32) {
                return (i11 & 1) == 0 ? 1 << i11 : -(1 << i11);
            }
            return 0;
        }
        if (i10 == -1) {
            return (i11 & 1) == 0 ? 1 : -1;
        }
        if (i10 == 0) {
            return i11 == 0 ? 1 : 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            if (i11 < 32) {
                return 1 << i11;
            }
            return 0;
        }
        int i12 = 1;
        while (i11 != 0) {
            if (i11 == 1) {
                return i10 * i12;
            }
            i12 *= (i11 & 1) == 0 ? 1 : i10;
            i10 *= i10;
            i11 >>= 1;
        }
        return i12;
    }

    public static int saturatedAdd(int i10, int i11) {
        return d.saturatedCast(((long) i10) + ((long) i11));
    }

    public static int saturatedMultiply(int i10, int i11) {
        return d.saturatedCast(((long) i10) * ((long) i11));
    }

    public static int saturatedPow(int i10, int i11) {
        c.a("exponent", i11);
        if (i10 == -2) {
            return i11 >= 32 ? (i11 & 1) + Integer.MAX_VALUE : (i11 & 1) == 0 ? 1 << i11 : (-1) << i11;
        }
        if (i10 == -1) {
            return (i11 & 1) == 0 ? 1 : -1;
        }
        if (i10 == 0) {
            return i11 == 0 ? 1 : 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            if (i11 >= 31) {
                return Integer.MAX_VALUE;
            }
            return 1 << i11;
        }
        int i12 = ((i10 >>> 31) & i11 & 1) + Integer.MAX_VALUE;
        int iSaturatedMultiply = 1;
        while (i11 != 0) {
            if (i11 == 1) {
                return saturatedMultiply(iSaturatedMultiply, i10);
            }
            if ((i11 & 1) != 0) {
                iSaturatedMultiply = saturatedMultiply(iSaturatedMultiply, i10);
            }
            i11 >>= 1;
            if (i11 > 0) {
                if ((-46340 > i10) || (i10 > 46340)) {
                    return i12;
                }
                i10 *= i10;
            }
        }
        return iSaturatedMultiply;
    }

    public static int saturatedSubtract(int i10, int i11) {
        return d.saturatedCast(((long) i10) - ((long) i11));
    }

    public static int sqrt(int i10, RoundingMode roundingMode) {
        int iA;
        c.a("x", i10);
        int iB = b(i10);
        switch (C1047a.f76286a[roundingMode.ordinal()]) {
            case 1:
                c.a(iB * iB == i10);
            case 2:
            case 3:
                return iB;
            case 4:
            case 5:
                iA = a(iB * iB, i10);
                return iB + iA;
            case 6:
            case 7:
            case 8:
                iA = a((iB * iB) + iB, i10);
                return iB + iA;
            default:
                throw new AssertionError();
        }
    }

    public static int a(int i10) {
        byte b10 = f76281a[Integer.numberOfLeadingZeros(i10)];
        return b10 - a(i10, f76282b[b10]);
    }
}
