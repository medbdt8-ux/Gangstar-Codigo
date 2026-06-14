package com.google.common.math;

import com.google.common.base.Preconditions;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class BigIntegerMath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final BigInteger f27852a = new BigInteger("16a09e667f3bcc908b2fb1366ea957d3e3adec17512775099da2f590b0667322a", 16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f27853b = Math.log(10.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f27854c = Math.log(2.0d);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f27855a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f27855a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27855a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27855a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27855a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27855a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27855a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27855a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f27855a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private static class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f27856a = new b();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public BigInteger a(BigInteger bigInteger, BigInteger bigInteger2) {
            return bigInteger.subtract(bigInteger2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public double c(BigInteger bigInteger) {
            return com.google.common.math.a.a(bigInteger);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int d(BigInteger bigInteger) {
            return bigInteger.signum();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public BigInteger e(double d10, RoundingMode roundingMode) {
            return DoubleMath.roundToBigInteger(d10, roundingMode);
        }
    }

    static boolean a(BigInteger bigInteger) {
        return bigInteger.bitLength() <= 63;
    }

    static BigInteger b(List list) {
        return c(list, 0, list.size());
    }

    public static BigInteger binomial(int i10, int i11) {
        int i12;
        com.google.common.math.b.e("n", i10);
        com.google.common.math.b.e("k", i11);
        int i13 = 1;
        Preconditions.checkArgument(i11 <= i10, "k (%s) > n (%s)", i11, i10);
        if (i11 > (i10 >> 1)) {
            i11 = i10 - i11;
        }
        int[] iArr = LongMath.f27878e;
        if (i11 < iArr.length && i10 <= iArr[i11]) {
            return BigInteger.valueOf(LongMath.binomial(i10, i11));
        }
        BigInteger bigIntegerDivide = BigInteger.ONE;
        long j10 = i10;
        int iLog2 = LongMath.log2(j10, RoundingMode.CEILING);
        long j11 = 1;
        while (true) {
            int i14 = iLog2;
            while (i13 < i11) {
                i12 = i10 - i13;
                i13++;
                i14 += iLog2;
                if (i14 >= 63) {
                    break;
                }
                j10 *= (long) i12;
                j11 *= (long) i13;
            }
            return bigIntegerDivide.multiply(BigInteger.valueOf(j10)).divide(BigInteger.valueOf(j11));
            bigIntegerDivide = bigIntegerDivide.multiply(BigInteger.valueOf(j10)).divide(BigInteger.valueOf(j11));
            j10 = i12;
            j11 = i13;
        }
    }

    static BigInteger c(List list, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 == 0) {
            return BigInteger.ONE;
        }
        if (i12 == 1) {
            return (BigInteger) list.get(i10);
        }
        if (i12 == 2) {
            return ((BigInteger) list.get(i10)).multiply((BigInteger) list.get(i10 + 1));
        }
        if (i12 == 3) {
            return ((BigInteger) list.get(i10)).multiply((BigInteger) list.get(i10 + 1)).multiply((BigInteger) list.get(i10 + 2));
        }
        int i13 = (i11 + i10) >>> 1;
        return c(list, i10, i13).multiply(c(list, i13, i11));
    }

    public static BigInteger ceilingPowerOfTwo(BigInteger bigInteger) {
        return BigInteger.ZERO.setBit(log2(bigInteger, RoundingMode.CEILING));
    }

    private static BigInteger d(BigInteger bigInteger) {
        return DoubleMath.roundToBigInteger(Math.sqrt(com.google.common.math.a.a(bigInteger)), RoundingMode.HALF_EVEN);
    }

    public static BigInteger divide(BigInteger bigInteger, BigInteger bigInteger2, RoundingMode roundingMode) {
        return new BigDecimal(bigInteger).divide(new BigDecimal(bigInteger2), 0, roundingMode).toBigIntegerExact();
    }

    private static BigInteger e(BigInteger bigInteger) {
        BigInteger bigIntegerShiftLeft;
        int iLog2 = log2(bigInteger, RoundingMode.FLOOR);
        if (iLog2 < 1023) {
            bigIntegerShiftLeft = d(bigInteger);
        } else {
            int i10 = (iLog2 - 52) & (-2);
            bigIntegerShiftLeft = d(bigInteger.shiftRight(i10)).shiftLeft(i10 >> 1);
        }
        BigInteger bigIntegerShiftRight = bigIntegerShiftLeft.add(bigInteger.divide(bigIntegerShiftLeft)).shiftRight(1);
        if (bigIntegerShiftLeft.equals(bigIntegerShiftRight)) {
            return bigIntegerShiftLeft;
        }
        while (true) {
            BigInteger bigIntegerShiftRight2 = bigIntegerShiftRight.add(bigInteger.divide(bigIntegerShiftRight)).shiftRight(1);
            if (bigIntegerShiftRight2.compareTo(bigIntegerShiftRight) >= 0) {
                return bigIntegerShiftRight;
            }
            bigIntegerShiftRight = bigIntegerShiftRight2;
        }
    }

    public static BigInteger factorial(int i10) {
        com.google.common.math.b.e("n", i10);
        long[] jArr = LongMath.f27877d;
        if (i10 < jArr.length) {
            return BigInteger.valueOf(jArr[i10]);
        }
        RoundingMode roundingMode = RoundingMode.CEILING;
        ArrayList arrayList = new ArrayList(IntMath.divide(IntMath.log2(i10, roundingMode) * i10, 64, roundingMode));
        int length = jArr.length;
        long j10 = jArr[length - 1];
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j10);
        long j11 = j10 >> iNumberOfTrailingZeros;
        RoundingMode roundingMode2 = RoundingMode.FLOOR;
        int iLog2 = LongMath.log2(j11, roundingMode2) + 1;
        long j12 = length;
        int iLog22 = LongMath.log2(j12, roundingMode2);
        int i11 = iLog22 + 1;
        int i12 = 1 << iLog22;
        while (j12 <= i10) {
            if ((j12 & ((long) i12)) != 0) {
                i12 <<= 1;
                i11++;
            }
            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j12);
            long j13 = j12 >> iNumberOfTrailingZeros2;
            iNumberOfTrailingZeros += iNumberOfTrailingZeros2;
            if ((i11 - iNumberOfTrailingZeros2) + iLog2 >= 64) {
                arrayList.add(BigInteger.valueOf(j11));
                j11 = 1;
            }
            j11 *= j13;
            iLog2 = LongMath.log2(j11, RoundingMode.FLOOR) + 1;
            j12++;
        }
        if (j11 > 1) {
            arrayList.add(BigInteger.valueOf(j11));
        }
        return b(arrayList).shiftLeft(iNumberOfTrailingZeros);
    }

    public static BigInteger floorPowerOfTwo(BigInteger bigInteger) {
        return BigInteger.ZERO.setBit(log2(bigInteger, RoundingMode.FLOOR));
    }

    public static boolean isPowerOfTwo(BigInteger bigInteger) {
        Preconditions.checkNotNull(bigInteger);
        return bigInteger.signum() > 0 && bigInteger.getLowestSetBit() == bigInteger.bitLength() - 1;
    }

    public static int log10(BigInteger bigInteger, RoundingMode roundingMode) {
        int iCompareTo;
        com.google.common.math.b.j("x", bigInteger);
        if (a(bigInteger)) {
            return LongMath.log10(bigInteger.longValue(), roundingMode);
        }
        int iLog2 = (int) ((((double) log2(bigInteger, RoundingMode.FLOOR)) * f27854c) / f27853b);
        BigInteger bigInteger2 = BigInteger.TEN;
        BigInteger bigIntegerPow = bigInteger2.pow(iLog2);
        int iCompareTo2 = bigIntegerPow.compareTo(bigInteger);
        if (iCompareTo2 > 0) {
            do {
                iLog2--;
                bigIntegerPow = bigIntegerPow.divide(BigInteger.TEN);
                iCompareTo = bigIntegerPow.compareTo(bigInteger);
            } while (iCompareTo > 0);
        } else {
            BigInteger bigIntegerMultiply = bigInteger2.multiply(bigIntegerPow);
            int i10 = iCompareTo2;
            int iCompareTo3 = bigIntegerMultiply.compareTo(bigInteger);
            while (iCompareTo3 <= 0) {
                iLog2++;
                BigInteger bigIntegerMultiply2 = BigInteger.TEN.multiply(bigIntegerMultiply);
                int iCompareTo4 = bigIntegerMultiply2.compareTo(bigInteger);
                bigIntegerPow = bigIntegerMultiply;
                bigIntegerMultiply = bigIntegerMultiply2;
                i10 = iCompareTo3;
                iCompareTo3 = iCompareTo4;
            }
            iCompareTo = i10;
        }
        switch (a.f27855a[roundingMode.ordinal()]) {
            case 1:
                com.google.common.math.b.k(iCompareTo == 0);
            case 2:
            case 3:
                return iLog2;
            case 4:
            case 5:
                return bigIntegerPow.equals(bigInteger) ? iLog2 : iLog2 + 1;
            case 6:
            case 7:
            case 8:
                return bigInteger.pow(2).compareTo(bigIntegerPow.pow(2).multiply(BigInteger.TEN)) <= 0 ? iLog2 : iLog2 + 1;
            default:
                throw new AssertionError();
        }
    }

    public static int log2(BigInteger bigInteger, RoundingMode roundingMode) {
        com.google.common.math.b.j("x", (BigInteger) Preconditions.checkNotNull(bigInteger));
        int iBitLength = bigInteger.bitLength();
        int i10 = iBitLength - 1;
        switch (a.f27855a[roundingMode.ordinal()]) {
            case 1:
                com.google.common.math.b.k(isPowerOfTwo(bigInteger));
            case 2:
            case 3:
                return i10;
            case 4:
            case 5:
                return isPowerOfTwo(bigInteger) ? i10 : iBitLength;
            case 6:
            case 7:
            case 8:
                return i10 < 256 ? bigInteger.compareTo(f27852a.shiftRight(256 - i10)) <= 0 ? i10 : iBitLength : bigInteger.pow(2).bitLength() + (-1) < (i10 * 2) + 1 ? i10 : iBitLength;
            default:
                throw new AssertionError();
        }
    }

    public static double roundToDouble(BigInteger bigInteger, RoundingMode roundingMode) {
        return b.f27856a.b(bigInteger, roundingMode);
    }

    public static BigInteger sqrt(BigInteger bigInteger, RoundingMode roundingMode) {
        com.google.common.math.b.g("x", bigInteger);
        if (a(bigInteger)) {
            return BigInteger.valueOf(LongMath.sqrt(bigInteger.longValue(), roundingMode));
        }
        BigInteger bigIntegerE = e(bigInteger);
        switch (a.f27855a[roundingMode.ordinal()]) {
            case 1:
                com.google.common.math.b.k(bigIntegerE.pow(2).equals(bigInteger));
            case 2:
            case 3:
                return bigIntegerE;
            case 4:
            case 5:
                int iIntValue = bigIntegerE.intValue();
                return (iIntValue * iIntValue == bigInteger.intValue() && bigIntegerE.pow(2).equals(bigInteger)) ? bigIntegerE : bigIntegerE.add(BigInteger.ONE);
            case 6:
            case 7:
            case 8:
                return bigIntegerE.pow(2).add(bigIntegerE).compareTo(bigInteger) >= 0 ? bigIntegerE : bigIntegerE.add(BigInteger.ONE);
            default:
                throw new AssertionError();
        }
    }
}
