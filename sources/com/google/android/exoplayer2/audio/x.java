package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f21641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f21642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f21643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f21644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f21645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final short[] f21647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[] f21648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f21650l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f21651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[] f21652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f21653o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21655q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f21656r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f21657s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f21658t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f21659u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21660v;

    public x(int i10, int i11, float f10, float f11, int i12) {
        this.f21639a = i10;
        this.f21640b = i11;
        this.f21641c = f10;
        this.f21642d = f11;
        this.f21643e = i10 / i12;
        this.f21644f = i10 / 400;
        int i13 = i10 / 65;
        this.f21645g = i13;
        int i14 = i13 * 2;
        this.f21646h = i14;
        this.f21647i = new short[i14];
        this.f21648j = new short[i14 * i11];
        this.f21650l = new short[i14 * i11];
        this.f21652n = new short[i14 * i11];
    }

    private void a(float f10, int i10) {
        int i11;
        int i12;
        if (this.f21651m == i10) {
            return;
        }
        int i13 = this.f21639a;
        int i14 = (int) (i13 / f10);
        while (true) {
            if (i14 <= 16384 && i13 <= 16384) {
                break;
            }
            i14 /= 2;
            i13 /= 2;
        }
        k(i10);
        int i15 = 0;
        while (true) {
            int i16 = this.f21653o;
            if (i15 >= i16 - 1) {
                o(i16 - 1);
                return;
            }
            while (true) {
                i11 = this.f21654p;
                int i17 = (i11 + 1) * i14;
                i12 = this.f21655q;
                if (i17 <= i12 * i13) {
                    break;
                }
                this.f21650l = f(this.f21650l, this.f21651m, 1);
                int i18 = 0;
                while (true) {
                    int i19 = this.f21640b;
                    if (i18 < i19) {
                        this.f21650l[(this.f21651m * i19) + i18] = j(this.f21652n, (i19 * i15) + i18, i13, i14);
                        i18++;
                    }
                }
                this.f21655q++;
                this.f21651m++;
            }
            int i20 = i11 + 1;
            this.f21654p = i20;
            if (i20 == i13) {
                this.f21654p = 0;
                Assertions.checkState(i12 == i14);
                this.f21655q = 0;
            }
            i15++;
        }
    }

    private void b(float f10) {
        int iQ;
        int i10 = this.f21649k;
        if (i10 < this.f21646h) {
            return;
        }
        int i11 = 0;
        do {
            if (this.f21656r > 0) {
                iQ = c(i11);
            } else {
                int iG = g(this.f21648j, i11);
                iQ = ((double) f10) > 1.0d ? iG + q(this.f21648j, i11, f10, iG) : i(this.f21648j, i11, f10, iG);
            }
            i11 += iQ;
        } while (this.f21646h + i11 <= i10);
        p(i11);
    }

    private int c(int i10) {
        int iMin = Math.min(this.f21646h, this.f21656r);
        d(this.f21648j, i10, iMin);
        this.f21656r -= iMin;
        return iMin;
    }

    private void d(short[] sArr, int i10, int i11) {
        short[] sArrF = f(this.f21650l, this.f21651m, i11);
        this.f21650l = sArrF;
        int i12 = this.f21640b;
        System.arraycopy(sArr, i10 * i12, sArrF, this.f21651m * i12, i12 * i11);
        this.f21651m += i11;
    }

    private void e(short[] sArr, int i10, int i11) {
        int i12 = this.f21646h / i11;
        int i13 = this.f21640b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f21647i[i16] = (short) (i17 / i14);
        }
    }

    private short[] f(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f21640b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    private int g(short[] sArr, int i10) {
        int iH;
        int i11 = this.f21639a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f21640b == 1 && i12 == 1) {
            iH = h(sArr, i10, this.f21644f, this.f21645g);
        } else {
            e(sArr, i10, i12);
            int iH2 = h(this.f21647i, 0, this.f21644f / i12, this.f21645g / i12);
            if (i12 != 1) {
                int i13 = iH2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f21644f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f21645g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f21640b == 1) {
                    iH = h(sArr, i10, i15, i16);
                } else {
                    e(sArr, i10, 1);
                    iH = h(this.f21647i, 0, i15, i16);
                }
            } else {
                iH = iH2;
            }
        }
        int i19 = m(this.f21659u, this.f21660v) ? this.f21657s : iH;
        this.f21658t = this.f21659u;
        this.f21657s = iH;
        return i19;
    }

    private int h(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f21640b;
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
        this.f21659u = i15 / i16;
        this.f21660v = i17 / i14;
        return i16;
    }

    private int i(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 < 0.5f) {
            i12 = (int) ((i11 * f10) / (1.0f - f10));
        } else {
            this.f21656r = (int) ((i11 * ((2.0f * f10) - 1.0f)) / (1.0f - f10));
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrF = f(this.f21650l, this.f21651m, i13);
        this.f21650l = sArrF;
        int i14 = this.f21640b;
        System.arraycopy(sArr, i10 * i14, sArrF, this.f21651m * i14, i14 * i11);
        l(i12, this.f21640b, this.f21650l, this.f21651m + i11, sArr, i10 + i11, sArr, i10);
        this.f21651m += i13;
        return i12;
    }

    private short j(short[] sArr, int i10, int i11, int i12) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.f21640b];
        int i13 = this.f21655q * i11;
        int i14 = this.f21654p;
        int i15 = i14 * i12;
        int i16 = (i14 + 1) * i12;
        int i17 = i16 - i13;
        int i18 = i16 - i15;
        return (short) (((s10 * i17) + ((i18 - i17) * s11)) / i18);
    }

    private void k(int i10) {
        int i11 = this.f21651m - i10;
        short[] sArrF = f(this.f21652n, this.f21653o, i11);
        this.f21652n = sArrF;
        short[] sArr = this.f21650l;
        int i12 = this.f21640b;
        System.arraycopy(sArr, i10 * i12, sArrF, this.f21653o * i12, i12 * i11);
        this.f21651m = i10;
        this.f21653o += i11;
    }

    private static void l(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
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

    private boolean m(int i10, int i11) {
        return i10 != 0 && this.f21657s != 0 && i11 <= i10 * 3 && i10 * 2 > this.f21658t * 3;
    }

    private void n() {
        int i10 = this.f21651m;
        float f10 = this.f21641c;
        float f11 = this.f21642d;
        float f12 = f10 / f11;
        float f13 = this.f21643e * f11;
        double d10 = f12;
        if (d10 > 1.00001d || d10 < 0.99999d) {
            b(f12);
        } else {
            d(this.f21648j, 0, this.f21649k);
            this.f21649k = 0;
        }
        if (f13 != 1.0f) {
            a(f13, i10);
        }
    }

    private void o(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.f21652n;
        int i11 = this.f21640b;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.f21653o - i10) * i11);
        this.f21653o -= i10;
    }

    private void p(int i10) {
        int i11 = this.f21649k - i10;
        short[] sArr = this.f21648j;
        int i12 = this.f21640b;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.f21649k = i11;
    }

    private int q(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 >= 2.0f) {
            i12 = (int) (i11 / (f10 - 1.0f));
        } else {
            this.f21656r = (int) ((i11 * (2.0f - f10)) / (f10 - 1.0f));
            i12 = i11;
        }
        short[] sArrF = f(this.f21650l, this.f21651m, i12);
        this.f21650l = sArrF;
        l(i12, this.f21640b, sArrF, this.f21651m, sArr, i10, sArr, i10 + i11);
        this.f21651m += i12;
        return i12;
    }

    public void flush() {
        this.f21649k = 0;
        this.f21651m = 0;
        this.f21653o = 0;
        this.f21654p = 0;
        this.f21655q = 0;
        this.f21656r = 0;
        this.f21657s = 0;
        this.f21658t = 0;
        this.f21659u = 0;
        this.f21660v = 0;
    }

    public void getOutput(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f21640b, this.f21651m);
        shortBuffer.put(this.f21650l, 0, this.f21640b * iMin);
        int i10 = this.f21651m - iMin;
        this.f21651m = i10;
        short[] sArr = this.f21650l;
        int i11 = this.f21640b;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }

    public int getOutputSize() {
        return this.f21651m * this.f21640b * 2;
    }

    public int getPendingInputBytes() {
        return this.f21649k * this.f21640b * 2;
    }

    public void queueEndOfStream() {
        int i10;
        int i11 = this.f21649k;
        float f10 = this.f21641c;
        float f11 = this.f21642d;
        int i12 = this.f21651m + ((int) ((((i11 / (f10 / f11)) + this.f21653o) / (this.f21643e * f11)) + 0.5f));
        this.f21648j = f(this.f21648j, i11, (this.f21646h * 2) + i11);
        int i13 = 0;
        while (true) {
            i10 = this.f21646h;
            int i14 = this.f21640b;
            if (i13 >= i10 * 2 * i14) {
                break;
            }
            this.f21648j[(i14 * i11) + i13] = 0;
            i13++;
        }
        this.f21649k += i10 * 2;
        n();
        if (this.f21651m > i12) {
            this.f21651m = i12;
        }
        this.f21649k = 0;
        this.f21656r = 0;
        this.f21653o = 0;
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.f21640b;
        int i11 = iRemaining / i10;
        short[] sArrF = f(this.f21648j, this.f21649k, i11);
        this.f21648j = sArrF;
        shortBuffer.get(sArrF, this.f21649k * this.f21640b, ((i10 * i11) * 2) / 2);
        this.f21649k += i11;
        n();
    }
}
