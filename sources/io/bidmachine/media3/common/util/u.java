package io.bidmachine.media3.common.util;

import androidx.core.view.MotionEventCompat;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes9.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f58120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58123d;

    public u() {
        this.f58120a = Util.f58031f;
    }

    private void a() {
        int i10;
        int i11 = this.f58121b;
        Assertions.checkState(i11 >= 0 && (i11 < (i10 = this.f58123d) || (i11 == i10 && this.f58122c == 0)));
    }

    public int bitsLeft() {
        return ((this.f58123d - this.f58121b) * 8) - this.f58122c;
    }

    public void byteAlign() {
        if (this.f58122c == 0) {
            return;
        }
        this.f58122c = 0;
        this.f58121b++;
        a();
    }

    public int getBytePosition() {
        Assertions.checkState(this.f58122c == 0);
        return this.f58121b;
    }

    public int getPosition() {
        return (this.f58121b * 8) + this.f58122c;
    }

    public void putInt(int i10, int i11) {
        if (i11 < 32) {
            i10 &= (1 << i11) - 1;
        }
        int iMin = Math.min(8 - this.f58122c, i11);
        int i12 = this.f58122c;
        int i13 = (8 - i12) - iMin;
        int i14 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i12) | ((1 << i13) - 1);
        byte[] bArr = this.f58120a;
        int i15 = this.f58121b;
        byte b10 = (byte) (i14 & bArr[i15]);
        bArr[i15] = b10;
        int i16 = i11 - iMin;
        bArr[i15] = (byte) (b10 | ((i10 >>> i16) << i13));
        int i17 = i15 + 1;
        while (i16 > 8) {
            this.f58120a[i17] = (byte) (i10 >>> (i16 - 8));
            i16 -= 8;
            i17++;
        }
        int i18 = 8 - i16;
        byte[] bArr2 = this.f58120a;
        byte b11 = (byte) (bArr2[i17] & ((1 << i18) - 1));
        bArr2[i17] = b11;
        bArr2[i17] = (byte) (((i10 & ((1 << i16) - 1)) << i18) | b11);
        skipBits(i11);
        a();
    }

    public boolean readBit() {
        boolean z10 = (this.f58120a[this.f58121b] & (128 >> this.f58122c)) != 0;
        skipBit();
        return z10;
    }

    public int readBits(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f58122c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f58122c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f58122c = i13;
            byte[] bArr = this.f58120a;
            int i14 = this.f58121b;
            this.f58121b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f58120a;
        int i15 = this.f58121b;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f58122c = 0;
            this.f58121b = i15 + 1;
        }
        a();
        return i16;
    }

    public long readBitsToLong(int i10) {
        return i10 <= 32 ? Util.toUnsignedLong(readBits(i10)) : Util.toLong(readBits(i10 - 32), readBits(32));
    }

    public void readBytes(byte[] bArr, int i10, int i11) {
        Assertions.checkState(this.f58122c == 0);
        System.arraycopy(this.f58120a, this.f58121b, bArr, i10, i11);
        this.f58121b += i11;
        a();
    }

    public String readBytesAsString(int i10) {
        return readBytesAsString(i10, StandardCharsets.UTF_8);
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public void setPosition(int i10) {
        int i11 = i10 / 8;
        this.f58121b = i11;
        this.f58122c = i10 - (i11 * 8);
        a();
    }

    public void skipBit() {
        int i10 = this.f58122c + 1;
        this.f58122c = i10;
        if (i10 == 8) {
            this.f58122c = 0;
            this.f58121b++;
        }
        a();
    }

    public void skipBits(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f58121b + i11;
        this.f58121b = i12;
        int i13 = this.f58122c + (i10 - (i11 * 8));
        this.f58122c = i13;
        if (i13 > 7) {
            this.f58121b = i12 + 1;
            this.f58122c = i13 - 8;
        }
        a();
    }

    public void skipBytes(int i10) {
        Assertions.checkState(this.f58122c == 0);
        this.f58121b += i10;
        a();
    }

    public String readBytesAsString(int i10, Charset charset) {
        byte[] bArr = new byte[i10];
        readBytes(bArr, 0, i10);
        return new String(bArr, charset);
    }

    public void reset(v vVar) {
        reset(vVar.getData(), vVar.limit());
        setPosition(vVar.getPosition() * 8);
    }

    public u(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public u(byte[] bArr, int i10) {
        this.f58120a = bArr;
        this.f58123d = i10;
    }

    public void reset(byte[] bArr, int i10) {
        this.f58120a = bArr;
        this.f58121b = 0;
        this.f58122c = 0;
        this.f58123d = i10;
    }

    public void readBits(byte[] bArr, int i10, int i11) {
        int i12 = (i11 >> 3) + i10;
        while (i10 < i12) {
            byte[] bArr2 = this.f58120a;
            int i13 = this.f58121b;
            int i14 = i13 + 1;
            this.f58121b = i14;
            byte b10 = bArr2[i13];
            int i15 = this.f58122c;
            byte b11 = (byte) (b10 << i15);
            bArr[i10] = b11;
            bArr[i10] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b11);
            i10++;
        }
        int i16 = i11 & 7;
        if (i16 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i12] & (255 >> i16));
        bArr[i12] = b12;
        int i17 = this.f58122c;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f58120a;
            int i18 = this.f58121b;
            this.f58121b = i18 + 1;
            bArr[i12] = (byte) (b12 | ((bArr3[i18] & 255) << i17));
            this.f58122c = i17 - 8;
        }
        int i19 = this.f58122c + i16;
        this.f58122c = i19;
        byte[] bArr4 = this.f58120a;
        int i20 = this.f58121b;
        bArr[i12] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i12]);
        if (i19 == 8) {
            this.f58122c = 0;
            this.f58121b = i20 + 1;
        }
        a();
    }
}
