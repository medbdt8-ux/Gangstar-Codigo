package n7;

import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f80006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f80008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f80009d;

    public d(byte[] bArr, int i10, int i11) {
        reset(bArr, i10, i11);
    }

    private void a() {
        int i10;
        int i11 = this.f80008c;
        Assertions.checkState(i11 >= 0 && (i11 < (i10 = this.f80007b) || (i11 == i10 && this.f80009d == 0)));
    }

    private int b() {
        int i10 = 0;
        while (!readBit()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? readBits(i10) : 0);
    }

    private boolean c(int i10) {
        if (2 <= i10 && i10 < this.f80007b) {
            byte[] bArr = this.f80006a;
            if (bArr[i10] == 3 && bArr[i10 - 2] == 0 && bArr[i10 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void byteAlign() {
        int i10 = this.f80009d;
        if (i10 > 0) {
            skipBits(8 - i10);
        }
    }

    public boolean canReadBits(int i10) {
        int i11 = this.f80008c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f80009d + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f80007b) {
                break;
            }
            if (c(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f80007b;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    public boolean canReadExpGolombCodedNum() {
        int i10 = this.f80008c;
        int i11 = this.f80009d;
        int i12 = 0;
        while (this.f80008c < this.f80007b && !readBit()) {
            i12++;
        }
        boolean z10 = this.f80008c == this.f80007b;
        this.f80008c = i10;
        this.f80009d = i11;
        return !z10 && canReadBits((i12 * 2) + 1);
    }

    public boolean readBit() {
        boolean z10 = (this.f80006a[this.f80008c] & (128 >> this.f80009d)) != 0;
        skipBit();
        return z10;
    }

    public int readBits(int i10) {
        int i11;
        this.f80009d += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f80009d;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f80009d = i13;
            byte[] bArr = this.f80006a;
            int i14 = this.f80008c;
            i12 |= (bArr[i14] & 255) << i13;
            if (!c(i14 + 1)) {
                i = 1;
            }
            this.f80008c = i14 + i;
        }
        byte[] bArr2 = this.f80006a;
        int i15 = this.f80008c;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f80009d = 0;
            this.f80008c = i15 + (c(i15 + 1) ? 2 : 1);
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
        this.f80006a = bArr;
        this.f80008c = i10;
        this.f80007b = i11;
        this.f80009d = 0;
        a();
    }

    public void skipBit() {
        int i10 = this.f80009d + 1;
        this.f80009d = i10;
        if (i10 == 8) {
            this.f80009d = 0;
            int i11 = this.f80008c;
            this.f80008c = i11 + (c(i11 + 1) ? 2 : 1);
        }
        a();
    }

    public void skipBits(int i10) {
        int i11 = this.f80008c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f80008c = i13;
        int i14 = this.f80009d + (i10 - (i12 * 8));
        this.f80009d = i14;
        if (i14 > 7) {
            this.f80008c = i13 + 1;
            this.f80009d = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f80008c) {
                a();
                return;
            } else if (c(i11)) {
                this.f80008c++;
                i11 += 2;
            }
        }
    }
}
