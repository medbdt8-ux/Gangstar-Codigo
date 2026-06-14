package io.odeeo.internal.f;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f71834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f71835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f71837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f71838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[] f71839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[] f71840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f71841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public short[] f71842l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f71843m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public short[] f71844n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f71845o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f71846p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f71847q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f71848r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f71849s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f71850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f71851u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f71852v;

    public v(int i10, int i11, float f10, float f11, int i12) {
        this.f71831a = i10;
        this.f71832b = i11;
        this.f71833c = f10;
        this.f71834d = f11;
        this.f71835e = i10 / i12;
        this.f71836f = i10 / 400;
        int i13 = i10 / 65;
        this.f71837g = i13;
        int i14 = i13 * 2;
        this.f71838h = i14;
        this.f71839i = new short[i14];
        int i15 = i14 * i11;
        this.f71840j = new short[i15];
        this.f71842l = new short[i15];
        this.f71844n = new short[i15];
    }

    public final void a(short[] sArr, int i10, int i11) {
        short[] sArrC = c(this.f71842l, this.f71843m, i11);
        this.f71842l = sArrC;
        int i12 = this.f71832b;
        System.arraycopy(sArr, i10 * i12, sArrC, this.f71843m * i12, i12 * i11);
        this.f71843m += i11;
    }

    public final void b(short[] sArr, int i10, int i11) {
        int i12 = this.f71838h / i11;
        int i13 = this.f71832b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f71839i[i16] = (short) (i17 / i14);
        }
    }

    public final short[] c(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f71832b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    public final void d(int i10) {
        int i11 = this.f71841k - i10;
        short[] sArr = this.f71840j;
        int i12 = this.f71832b;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.f71841k = i11;
    }

    public void flush() {
        this.f71841k = 0;
        this.f71843m = 0;
        this.f71845o = 0;
        this.f71846p = 0;
        this.f71847q = 0;
        this.f71848r = 0;
        this.f71849s = 0;
        this.f71850t = 0;
        this.f71851u = 0;
        this.f71852v = 0;
    }

    public void getOutput(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f71832b, this.f71843m);
        shortBuffer.put(this.f71842l, 0, this.f71832b * iMin);
        int i10 = this.f71843m - iMin;
        this.f71843m = i10;
        short[] sArr = this.f71842l;
        int i11 = this.f71832b;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }

    public int getOutputSize() {
        return this.f71843m * this.f71832b * 2;
    }

    public int getPendingInputBytes() {
        return this.f71841k * this.f71832b * 2;
    }

    public void queueEndOfStream() {
        int i10;
        int i11 = this.f71841k;
        float f10 = this.f71833c;
        float f11 = this.f71834d;
        int i12 = this.f71843m + ((int) ((((i11 / (f10 / f11)) + this.f71845o) / (this.f71835e * f11)) + 0.5f));
        this.f71840j = c(this.f71840j, i11, (this.f71838h * 2) + i11);
        int i13 = 0;
        while (true) {
            i10 = this.f71838h * 2;
            int i14 = this.f71832b;
            if (i13 >= i10 * i14) {
                break;
            }
            this.f71840j[(i14 * i11) + i13] = 0;
            i13++;
        }
        this.f71841k += i10;
        a();
        if (this.f71843m > i12) {
            this.f71843m = i12;
        }
        this.f71841k = 0;
        this.f71848r = 0;
        this.f71845o = 0;
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.f71832b;
        int i11 = iRemaining / i10;
        short[] sArrC = c(this.f71840j, this.f71841k, i11);
        this.f71840j = sArrC;
        shortBuffer.get(sArrC, this.f71841k * this.f71832b, ((i10 * i11) * 2) / 2);
        this.f71841k += i11;
        a();
    }

    public final int a(int i10) {
        int iMin = Math.min(this.f71838h, this.f71848r);
        a(this.f71840j, i10, iMin);
        this.f71848r -= iMin;
        return iMin;
    }

    public final void c(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.f71844n;
        int i11 = this.f71832b;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.f71845o - i10) * i11);
        this.f71845o -= i10;
    }

    public final void b(int i10) {
        int i11 = this.f71843m - i10;
        short[] sArrC = c(this.f71844n, this.f71845o, i11);
        this.f71844n = sArrC;
        short[] sArr = this.f71842l;
        int i12 = this.f71832b;
        System.arraycopy(sArr, i10 * i12, sArrC, this.f71845o * i12, i12 * i11);
        this.f71843m = i10;
        this.f71845o += i11;
    }

    public final int a(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f71832b;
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
        this.f71851u = i15 / i16;
        this.f71852v = i17 / i14;
        return i16;
    }

    public final short b(short[] sArr, int i10, int i11, int i12) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.f71832b];
        int i13 = this.f71847q * i11;
        int i14 = this.f71846p;
        int i15 = i14 * i12;
        int i16 = (i14 + 1) * i12;
        int i17 = i16 - i13;
        int i18 = i16 - i15;
        return (short) (((s10 * i17) + ((i18 - i17) * s11)) / i18);
    }

    public final boolean a(int i10, int i11) {
        return i10 != 0 && this.f71849s != 0 && i11 <= i10 * 3 && i10 * 2 > this.f71850t * 3;
    }

    public final int a(short[] sArr, int i10) {
        int iA;
        int i11 = this.f71831a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f71832b == 1 && i12 == 1) {
            iA = a(sArr, i10, this.f71836f, this.f71837g);
        } else {
            b(sArr, i10, i12);
            int iA2 = a(this.f71839i, 0, this.f71836f / i12, this.f71837g / i12);
            if (i12 != 1) {
                int i13 = iA2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f71836f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f71837g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f71832b == 1) {
                    iA = a(sArr, i10, i15, i16);
                } else {
                    b(sArr, i10, 1);
                    iA = a(this.f71839i, 0, i15, i16);
                }
            } else {
                iA = iA2;
            }
        }
        int i19 = a(this.f71851u, this.f71852v) ? this.f71849s : iA;
        this.f71850t = this.f71851u;
        this.f71849s = iA;
        return i19;
    }

    public final int b(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 >= 2.0f) {
            i12 = (int) (i11 / (f10 - 1.0f));
        } else {
            this.f71848r = (int) ((i11 * (2.0f - f10)) / (f10 - 1.0f));
            i12 = i11;
        }
        short[] sArrC = c(this.f71842l, this.f71843m, i12);
        this.f71842l = sArrC;
        a(i12, this.f71832b, sArrC, this.f71843m, sArr, i10, sArr, i10 + i11);
        this.f71843m += i12;
        return i12;
    }

    public final void a(float f10, int i10) {
        int i11;
        int i12;
        if (this.f71843m == i10) {
            return;
        }
        int i13 = this.f71831a;
        int i14 = (int) (i13 / f10);
        while (true) {
            if (i14 <= 16384 && i13 <= 16384) {
                break;
            }
            i14 /= 2;
            i13 /= 2;
        }
        b(i10);
        int i15 = 0;
        while (true) {
            int i16 = this.f71845o - 1;
            if (i15 < i16) {
                while (true) {
                    i11 = this.f71846p + 1;
                    int i17 = i11 * i14;
                    i12 = this.f71847q;
                    if (i17 <= i12 * i13) {
                        break;
                    }
                    this.f71842l = c(this.f71842l, this.f71843m, 1);
                    int i18 = 0;
                    while (true) {
                        int i19 = this.f71832b;
                        if (i18 < i19) {
                            this.f71842l[(this.f71843m * i19) + i18] = b(this.f71844n, (i19 * i15) + i18, i13, i14);
                            i18++;
                        }
                    }
                    this.f71847q++;
                    this.f71843m++;
                }
                this.f71846p = i11;
                if (i11 == i13) {
                    this.f71846p = 0;
                    io.odeeo.internal.s0.a.checkState(i12 == i14);
                    this.f71847q = 0;
                }
                i15++;
            } else {
                c(i16);
                return;
            }
        }
    }

    public final int a(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 < 0.5f) {
            i12 = (int) ((i11 * f10) / (1.0f - f10));
        } else {
            this.f71848r = (int) ((i11 * ((2.0f * f10) - 1.0f)) / (1.0f - f10));
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrC = c(this.f71842l, this.f71843m, i13);
        this.f71842l = sArrC;
        int i14 = this.f71832b;
        System.arraycopy(sArr, i10 * i14, sArrC, this.f71843m * i14, i14 * i11);
        a(i12, this.f71832b, this.f71842l, this.f71843m + i11, sArr, i10 + i11, sArr, i10);
        this.f71843m += i13;
        return i12;
    }

    public final void a(float f10) {
        int iA;
        int i10 = this.f71841k;
        if (i10 < this.f71838h) {
            return;
        }
        int i11 = 0;
        do {
            if (this.f71848r > 0) {
                iA = a(i11);
            } else {
                int iA2 = a(this.f71840j, i11);
                if (f10 > 1.0d) {
                    iA = iA2 + b(this.f71840j, i11, f10, iA2);
                } else {
                    iA = a(this.f71840j, i11, f10, iA2);
                }
            }
            i11 += iA;
        } while (this.f71838h + i11 <= i10);
        d(i11);
    }

    public final void a() {
        int i10 = this.f71843m;
        float f10 = this.f71833c;
        float f11 = this.f71834d;
        float f12 = f10 / f11;
        float f13 = this.f71835e * f11;
        double d10 = f12;
        if (d10 <= 1.00001d && d10 >= 0.99999d) {
            a(this.f71840j, 0, this.f71841k);
            this.f71841k = 0;
        } else {
            a(f12);
        }
        if (f13 != 1.0f) {
            a(f13, i10);
        }
    }

    public static void a(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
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
}
