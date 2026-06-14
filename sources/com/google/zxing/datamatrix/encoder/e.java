package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f30622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f30625d;

    public e(CharSequence charSequence, int i10, int i11) {
        this.f30622a = charSequence;
        this.f30624c = i10;
        this.f30623b = i11;
        byte[] bArr = new byte[i10 * i11];
        this.f30625d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    private void a(int i10) {
        e(this.f30623b - 1, 0, i10, 1);
        e(this.f30623b - 1, 1, i10, 2);
        e(this.f30623b - 1, 2, i10, 3);
        e(0, this.f30624c - 2, i10, 4);
        e(0, this.f30624c - 1, i10, 5);
        e(1, this.f30624c - 1, i10, 6);
        e(2, this.f30624c - 1, i10, 7);
        e(3, this.f30624c - 1, i10, 8);
    }

    private void b(int i10) {
        e(this.f30623b - 3, 0, i10, 1);
        e(this.f30623b - 2, 0, i10, 2);
        e(this.f30623b - 1, 0, i10, 3);
        e(0, this.f30624c - 4, i10, 4);
        e(0, this.f30624c - 3, i10, 5);
        e(0, this.f30624c - 2, i10, 6);
        e(0, this.f30624c - 1, i10, 7);
        e(1, this.f30624c - 1, i10, 8);
    }

    private void c(int i10) {
        e(this.f30623b - 3, 0, i10, 1);
        e(this.f30623b - 2, 0, i10, 2);
        e(this.f30623b - 1, 0, i10, 3);
        e(0, this.f30624c - 2, i10, 4);
        e(0, this.f30624c - 1, i10, 5);
        e(1, this.f30624c - 1, i10, 6);
        e(2, this.f30624c - 1, i10, 7);
        e(3, this.f30624c - 1, i10, 8);
    }

    private void d(int i10) {
        e(this.f30623b - 1, 0, i10, 1);
        e(this.f30623b - 1, this.f30624c - 1, i10, 2);
        e(0, this.f30624c - 3, i10, 3);
        e(0, this.f30624c - 2, i10, 4);
        e(0, this.f30624c - 1, i10, 5);
        e(1, this.f30624c - 3, i10, 6);
        e(1, this.f30624c - 2, i10, 7);
        e(1, this.f30624c - 1, i10, 8);
    }

    private void e(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            int i14 = this.f30623b;
            i10 += i14;
            i11 += 4 - ((i14 + 4) % 8);
        }
        if (i11 < 0) {
            int i15 = this.f30624c;
            i11 += i15;
            i10 += 4 - ((i15 + 4) % 8);
        }
        g(i11, i10, (this.f30622a.charAt(i12) & (1 << (8 - i13))) != 0);
    }

    private boolean f(int i10, int i11) {
        return this.f30625d[(i11 * this.f30624c) + i10] < 0;
    }

    private void g(int i10, int i11, boolean z10) {
        this.f30625d[(i11 * this.f30624c) + i10] = z10 ? (byte) 1 : (byte) 0;
    }

    private void h(int i10, int i11, int i12) {
        int i13 = i10 - 2;
        int i14 = i11 - 2;
        e(i13, i14, i12, 1);
        int i15 = i11 - 1;
        e(i13, i15, i12, 2);
        int i16 = i10 - 1;
        e(i16, i14, i12, 3);
        e(i16, i15, i12, 4);
        e(i16, i11, i12, 5);
        e(i10, i14, i12, 6);
        e(i10, i15, i12, 7);
        e(i10, i11, i12, 8);
    }

    public final boolean getBit(int i10, int i11) {
        return this.f30625d[(i11 * this.f30624c) + i10] == 1;
    }

    public final void place() {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 4;
        while (true) {
            if (i14 == this.f30623b && i12 == 0) {
                a(i13);
                i13++;
            }
            if (i14 == this.f30623b - 2 && i12 == 0 && this.f30624c % 4 != 0) {
                b(i13);
                i13++;
            }
            if (i14 == this.f30623b - 2 && i12 == 0 && this.f30624c % 8 == 4) {
                c(i13);
                i13++;
            }
            if (i14 == this.f30623b + 4 && i12 == 2 && this.f30624c % 8 == 0) {
                d(i13);
                i13++;
            }
            while (true) {
                if (i14 < this.f30623b && i12 >= 0 && f(i12, i14)) {
                    h(i14, i12, i13);
                    i13++;
                }
                int i15 = i14 - 2;
                int i16 = i12 + 2;
                if (i15 < 0 || i16 >= this.f30624c) {
                    break;
                }
                i14 = i15;
                i12 = i16;
            }
            int i17 = i14 - 1;
            int i18 = i12 + 5;
            while (true) {
                if (i17 >= 0 && i18 < this.f30624c && f(i18, i17)) {
                    h(i17, i18, i13);
                    i13++;
                }
                int i19 = i17 + 2;
                int i20 = i18 - 2;
                i10 = this.f30623b;
                if (i19 >= i10 || i20 < 0) {
                    break;
                }
                i17 = i19;
                i18 = i20;
            }
            i14 = i17 + 5;
            i12 = i18 - 1;
            if (i14 >= i10 && i12 >= (i11 = this.f30624c)) {
                break;
            }
        }
        if (f(i11 - 1, i10 - 1)) {
            g(this.f30624c - 1, this.f30623b - 1, true);
            g(this.f30624c - 2, this.f30623b - 2, true);
        }
    }
}
