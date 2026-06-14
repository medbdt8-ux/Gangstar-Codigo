package io.bidmachine.media3.common.audio;

import io.bidmachine.media3.common.util.Assertions;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class Sonic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f57815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f57816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f57817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f57818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f57819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f57820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final short[] f57821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[] f57822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f57824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[] f57826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57828p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f57829q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57830r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f57831s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f57832t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f57833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f57834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private double f57835w;

    public Sonic(int i10, int i11, float f10, float f11, int i12) {
        this.f57813a = i10;
        this.f57814b = i11;
        this.f57815c = f10;
        this.f57816d = f11;
        this.f57817e = i10 / i12;
        this.f57818f = i10 / 400;
        int i13 = i10 / 65;
        this.f57819g = i13;
        int i14 = i13 * 2;
        this.f57820h = i14;
        this.f57821i = new short[i14];
        this.f57822j = new short[i14 * i11];
        this.f57824l = new short[i14 * i11];
        this.f57826n = new short[i14 * i11];
    }

    private void a(float f10, int i10) {
        int i11;
        int i12;
        if (this.f57825m == i10) {
            return;
        }
        int i13 = this.f57813a;
        long j10 = (long) (i13 / f10);
        long j11 = i13;
        while (j10 != 0 && j11 != 0 && j10 % 2 == 0 && j11 % 2 == 0) {
            j10 /= 2;
            j11 /= 2;
        }
        n(i10);
        int i14 = 0;
        while (true) {
            int i15 = this.f57827o;
            if (i14 >= i15 - 1) {
                r(i15 - 1);
                return;
            }
            while (true) {
                i11 = this.f57828p;
                long j12 = ((long) (i11 + 1)) * j10;
                i12 = this.f57829q;
                if (j12 <= ((long) i12) * j11) {
                    break;
                }
                this.f57824l = g(this.f57824l, this.f57825m, 1);
                int i16 = 0;
                while (true) {
                    int i17 = this.f57814b;
                    if (i16 < i17) {
                        this.f57824l[(this.f57825m * i17) + i16] = m(this.f57826n, (i17 * i14) + i16, j11, j10);
                        i16++;
                    }
                }
                this.f57829q++;
                this.f57825m++;
            }
            int i18 = i11 + 1;
            this.f57828p = i18;
            if (i18 == j11) {
                this.f57828p = 0;
                Assertions.checkState(((long) i12) == j10);
                this.f57829q = 0;
            }
            i14++;
        }
    }

    static long b(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 20, roundingMode);
        BigDecimal bigDecimalDivide2 = bigDecimal2.divide(bigDecimal3, 20, roundingMode);
        RoundingMode roundingMode2 = RoundingMode.FLOOR;
        return bigDecimalDivide.multiply(bigDecimalDivide2.subtract(bigDecimalDivide2.setScale(0, roundingMode2))).setScale(0, roundingMode2).longValueExact();
    }

    private void c(double d10) {
        int iL;
        int i10 = this.f57823k;
        if (i10 < this.f57820h) {
            return;
        }
        int iT = 0;
        do {
            if (this.f57830r > 0) {
                iL = d(iT);
            } else {
                int iH = h(this.f57822j, iT);
                if (d10 > 1.0d) {
                    iT += iH + t(this.f57822j, iT, d10, iH);
                } else {
                    iL = l(this.f57822j, iT, d10, iH);
                }
            }
            iT += iL;
        } while (this.f57820h + iT <= i10);
        s(iT);
    }

    private int d(int i10) {
        int iMin = Math.min(this.f57820h, this.f57830r);
        e(this.f57822j, i10, iMin);
        this.f57830r -= iMin;
        return iMin;
    }

    private void e(short[] sArr, int i10, int i11) {
        short[] sArrG = g(this.f57824l, this.f57825m, i11);
        this.f57824l = sArrG;
        int i12 = this.f57814b;
        System.arraycopy(sArr, i10 * i12, sArrG, this.f57825m * i12, i12 * i11);
        this.f57825m += i11;
    }

    private void f(short[] sArr, int i10, int i11) {
        int i12 = this.f57820h / i11;
        int i13 = this.f57814b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f57821i[i16] = (short) (i17 / i14);
        }
    }

    private short[] g(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f57814b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    public static long getExpectedFrameCountAfterProcessorApplied(int i10, int i11, float f10, float f11, long j10) {
        float f12 = (i10 / i11) * f11;
        double d10 = f10 / f11;
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f12));
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j10);
        if (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) {
            bigDecimalValueOf = bigDecimalValueOf.divide(BigDecimal.valueOf(d10), RoundingMode.HALF_EVEN);
        }
        return f12 == 1.0f ? bigDecimalValueOf.longValueExact() : bigDecimalValueOf.divide(bigDecimal, RoundingMode.HALF_EVEN).longValueExact() - b(bigDecimalValueOf, BigDecimal.valueOf(i10), bigDecimal);
    }

    private int h(short[] sArr, int i10) {
        int i11;
        int i12 = this.f57813a;
        int i13 = i12 > 4000 ? i12 / 4000 : 1;
        if (this.f57814b == 1 && i13 == 1) {
            i11 = i(sArr, i10, this.f57818f, this.f57819g);
        } else {
            f(sArr, i10, i13);
            int i14 = i(this.f57821i, 0, this.f57818f / i13, this.f57819g / i13);
            if (i13 != 1) {
                int i15 = i14 * i13;
                int i16 = i13 * 4;
                int i17 = i15 - i16;
                int i18 = i15 + i16;
                int i19 = this.f57818f;
                if (i17 < i19) {
                    i17 = i19;
                }
                int i20 = this.f57819g;
                if (i18 > i20) {
                    i18 = i20;
                }
                if (this.f57814b == 1) {
                    i11 = i(sArr, i10, i17, i18);
                } else {
                    f(sArr, i10, 1);
                    i11 = i(this.f57821i, 0, i17, i18);
                }
            } else {
                i11 = i14;
            }
        }
        int i21 = p(this.f57833u, this.f57834v) ? this.f57831s : i11;
        this.f57832t = this.f57833u;
        this.f57831s = i11;
        return i21;
    }

    private int i(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f57814b;
        int i14 = 255;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int iAbs = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
            }
            if (iAbs * i16 < i15 * i11) {
                i16 = i11;
                i15 = iAbs;
            }
            if (iAbs * i14 > i17 * i11) {
                i14 = i11;
                i17 = iAbs;
            }
            i11++;
        }
        this.f57833u = i15 / i16;
        this.f57834v = i17 / i14;
        return i16;
    }

    static long j(int i10, int i11, float f10, float f11, long j10) {
        long jK = k(BigDecimal.valueOf(i10), new BigDecimal(String.valueOf((i10 / i11) * f11)), BigDecimal.valueOf(j10));
        double d10 = f10 / f11;
        return (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) ? BigDecimal.valueOf(jK).multiply(BigDecimal.valueOf(d10)).setScale(0, RoundingMode.FLOOR).longValueExact() : jK;
    }

    private static long k(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.FLOOR;
        return bigDecimal.multiply(bigDecimal3).divide(bigDecimal.divide(bigDecimal2, 0, roundingMode), 0, roundingMode).longValueExact();
    }

    private int l(short[] sArr, int i10, double d10, int i11) {
        int i12;
        if (d10 < 0.5d) {
            double d11 = ((((double) i11) * d10) / (1.0d - d10)) + this.f57835w;
            int iRound = (int) Math.round(d11);
            this.f57835w = d11 - ((double) iRound);
            i12 = iRound;
        } else {
            double d12 = ((((double) i11) * ((2.0d * d10) - 1.0d)) / (1.0d - d10)) + this.f57835w;
            int iRound2 = (int) Math.round(d12);
            this.f57830r = iRound2;
            this.f57835w = d12 - ((double) iRound2);
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrG = g(this.f57824l, this.f57825m, i13);
        this.f57824l = sArrG;
        int i14 = this.f57814b;
        System.arraycopy(sArr, i10 * i14, sArrG, this.f57825m * i14, i14 * i11);
        o(i12, this.f57814b, this.f57824l, this.f57825m + i11, sArr, i10 + i11, sArr, i10);
        this.f57825m += i13;
        return i12;
    }

    private short m(short[] sArr, int i10, long j10, long j11) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.f57814b];
        long j12 = ((long) this.f57829q) * j10;
        int i11 = this.f57828p;
        long j13 = ((long) i11) * j11;
        long j14 = ((long) (i11 + 1)) * j11;
        long j15 = j14 - j12;
        long j16 = j14 - j13;
        return (short) (((((long) s10) * j15) + ((j16 - j15) * ((long) s11))) / j16);
    }

    private void n(int i10) {
        int i11 = this.f57825m - i10;
        short[] sArrG = g(this.f57826n, this.f57827o, i11);
        this.f57826n = sArrG;
        short[] sArr = this.f57824l;
        int i12 = this.f57814b;
        System.arraycopy(sArr, i10 * i12, sArrG, this.f57827o * i12, i12 * i11);
        this.f57825m = i10;
        this.f57827o += i11;
    }

    private static void o(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr2[i18] * (i10 - i19)) + (sArr3[i17] * i19)) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    private boolean p(int i10, int i11) {
        return i10 != 0 && this.f57831s != 0 && i11 <= i10 * 3 && i10 * 2 > this.f57832t * 3;
    }

    private void q() {
        int i10 = this.f57825m;
        float f10 = this.f57815c;
        float f11 = this.f57816d;
        double d10 = f10 / f11;
        float f12 = this.f57817e * f11;
        if (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) {
            c(d10);
        } else {
            e(this.f57822j, 0, this.f57823k);
            this.f57823k = 0;
        }
        if (f12 != 1.0f) {
            a(f12, i10);
        }
    }

    private void r(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.f57826n;
        int i11 = this.f57814b;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.f57827o - i10) * i11);
        this.f57827o -= i10;
    }

    private void s(int i10) {
        int i11 = this.f57823k - i10;
        short[] sArr = this.f57822j;
        int i12 = this.f57814b;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.f57823k = i11;
    }

    private int t(short[] sArr, int i10, double d10, int i11) {
        int iRound;
        if (d10 >= 2.0d) {
            double d11 = (((double) i11) / (d10 - 1.0d)) + this.f57835w;
            iRound = (int) Math.round(d11);
            this.f57835w = d11 - ((double) iRound);
        } else {
            double d12 = ((((double) i11) * (2.0d - d10)) / (d10 - 1.0d)) + this.f57835w;
            int iRound2 = (int) Math.round(d12);
            this.f57830r = iRound2;
            this.f57835w = d12 - ((double) iRound2);
            iRound = i11;
        }
        short[] sArrG = g(this.f57824l, this.f57825m, iRound);
        this.f57824l = sArrG;
        o(iRound, this.f57814b, sArrG, this.f57825m, sArr, i10, sArr, i10 + i11);
        this.f57825m += iRound;
        return iRound;
    }

    public void flush() {
        this.f57823k = 0;
        this.f57825m = 0;
        this.f57827o = 0;
        this.f57828p = 0;
        this.f57829q = 0;
        this.f57830r = 0;
        this.f57831s = 0;
        this.f57832t = 0;
        this.f57833u = 0;
        this.f57834v = 0;
        this.f57835w = 0.0d;
    }

    public void getOutput(ShortBuffer shortBuffer) {
        Assertions.checkState(this.f57825m >= 0);
        int iMin = Math.min(shortBuffer.remaining() / this.f57814b, this.f57825m);
        shortBuffer.put(this.f57824l, 0, this.f57814b * iMin);
        int i10 = this.f57825m - iMin;
        this.f57825m = i10;
        short[] sArr = this.f57824l;
        int i11 = this.f57814b;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }

    public int getOutputSize() {
        Assertions.checkState(this.f57825m >= 0);
        return this.f57825m * this.f57814b * 2;
    }

    public int getPendingInputBytes() {
        return this.f57823k * this.f57814b * 2;
    }

    public void queueEndOfStream() {
        int i10;
        int i11 = this.f57823k;
        float f10 = this.f57815c;
        float f11 = this.f57816d;
        double d10 = f10 / f11;
        double d11 = this.f57817e * f11;
        int i12 = this.f57830r;
        int i13 = this.f57825m + ((int) ((((((((double) (i11 - i12)) / d10) + ((double) i12)) + this.f57835w) + ((double) this.f57827o)) / d11) + 0.5d));
        this.f57835w = 0.0d;
        this.f57822j = g(this.f57822j, i11, (this.f57820h * 2) + i11);
        int i14 = 0;
        while (true) {
            i10 = this.f57820h;
            int i15 = this.f57814b;
            if (i14 >= i10 * 2 * i15) {
                break;
            }
            this.f57822j[(i15 * i11) + i14] = 0;
            i14++;
        }
        this.f57823k += i10 * 2;
        q();
        if (this.f57825m > i13) {
            this.f57825m = Math.max(i13, 0);
        }
        this.f57823k = 0;
        this.f57830r = 0;
        this.f57827o = 0;
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.f57814b;
        int i11 = iRemaining / i10;
        short[] sArrG = g(this.f57822j, this.f57823k, i11);
        this.f57822j = sArrG;
        shortBuffer.get(sArrG, this.f57823k * this.f57814b, ((i10 * i11) * 2) / 2);
        this.f57823k += i11;
        q();
    }
}
