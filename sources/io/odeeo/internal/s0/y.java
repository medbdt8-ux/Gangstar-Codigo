package io.odeeo.internal.s0;

/* JADX INFO: loaded from: classes10.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f74991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74994d;

    public y(byte[] bArr, int i10, int i11) {
        reset(bArr, i10, i11);
    }

    public final boolean a(int i10) {
        if (2 <= i10 && i10 < this.f74992b) {
            byte[] bArr = this.f74991a;
            if (bArr[i10] == 3 && bArr[i10 - 2] == 0 && bArr[i10 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final int b() {
        int i10 = 0;
        while (!readBit()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? readBits(i10) : 0);
    }

    public boolean canReadBits(int i10) {
        int i11 = this.f74993c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f74994d + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            int i15 = i11 + 1;
            if (i15 > i13 || i13 >= this.f74992b) {
                break;
            }
            if (a(i15)) {
                i13++;
                i11 += 3;
            } else {
                i11 = i15;
            }
        }
        int i16 = this.f74992b;
        return i13 < i16 || (i13 == i16 && i14 == 0);
    }

    public boolean canReadExpGolombCodedNum() {
        int i10 = this.f74993c;
        int i11 = this.f74994d;
        int i12 = 0;
        while (this.f74993c < this.f74992b && !readBit()) {
            i12++;
        }
        boolean z10 = this.f74993c == this.f74992b;
        this.f74993c = i10;
        this.f74994d = i11;
        return !z10 && canReadBits((i12 * 2) + 1);
    }

    public boolean readBit() {
        boolean z10 = (this.f74991a[this.f74993c] & (128 >> this.f74994d)) != 0;
        skipBit();
        return z10;
    }

    public int readBits(int i10) {
        int i11;
        this.f74994d += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f74994d;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f74994d = i13;
            byte[] bArr = this.f74991a;
            int i14 = this.f74993c;
            i12 |= (bArr[i14] & 255) << i13;
            if (!a(i14 + 1)) {
                i = 1;
            }
            this.f74993c = i14 + i;
        }
        byte[] bArr2 = this.f74991a;
        int i15 = this.f74993c;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f74994d = 0;
            this.f74993c = i15 + (a(i15 + 1) ? 2 : 1);
        }
        a();
        return i16;
    }

    public int readSignedExpGolombCodedInt() {
        int iB = b();
        return (iB % 2 == 0 ? -1 : 1) * ((iB + 1) / 2);
    }

    public int readUnsignedExpGolombCodedInt() {
        return b();
    }

    public void reset(byte[] bArr, int i10, int i11) {
        this.f74991a = bArr;
        this.f74993c = i10;
        this.f74992b = i11;
        this.f74994d = 0;
        a();
    }

    public void skipBit() {
        int i10 = this.f74994d + 1;
        this.f74994d = i10;
        if (i10 == 8) {
            this.f74994d = 0;
            int i11 = this.f74993c;
            this.f74993c = i11 + (a(i11 + 1) ? 2 : 1);
        }
        a();
    }

    public void skipBits(int i10) {
        int i11 = this.f74993c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f74993c = i13;
        int i14 = this.f74994d + (i10 - (i12 * 8));
        this.f74994d = i14;
        if (i14 > 7) {
            this.f74993c = i13 + 1;
            this.f74994d = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f74993c) {
                a();
                return;
            } else if (a(i11)) {
                this.f74993c++;
                i11 += 2;
            }
        }
    }

    public final void a() {
        int i10;
        int i11 = this.f74993c;
        a.checkState(i11 >= 0 && (i11 < (i10 = this.f74992b) || (i11 == i10 && this.f74994d == 0)));
    }
}
