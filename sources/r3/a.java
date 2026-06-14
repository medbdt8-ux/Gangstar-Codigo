package r3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f82106c = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f82107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82108b;

    public a() {
        this.f82108b = 0;
        this.f82107a = f82106c;
    }

    private void a(int i10) {
        if (i10 > this.f82107a.length * 32) {
            int[] iArrB = b((int) Math.ceil(i10 / 0.75f));
            int[] iArr = this.f82107a;
            System.arraycopy(iArr, 0, iArrB, 0, iArr.length);
            this.f82107a = iArrB;
        }
    }

    private static int[] b(int i10) {
        return new int[(i10 + 31) / 32];
    }

    public void appendBit(boolean z10) {
        a(this.f82108b + 1);
        if (z10) {
            int[] iArr = this.f82107a;
            int i10 = this.f82108b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f82108b++;
    }

    public void appendBitArray(a aVar) {
        int i10 = aVar.f82108b;
        a(this.f82108b + i10);
        for (int i11 = 0; i11 < i10; i11++) {
            appendBit(aVar.get(i11));
        }
    }

    public void appendBits(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i12 = this.f82108b;
        a(i12 + i11);
        for (int i13 = i11 - 1; i13 >= 0; i13--) {
            if (((1 << i13) & i10) != 0) {
                int[] iArr = this.f82107a;
                int i14 = i12 / 32;
                iArr[i14] = iArr[i14] | (1 << (i12 & 31));
            }
            i12++;
        }
        this.f82108b = i12;
    }

    public void clear() {
        int length = this.f82107a.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f82107a[i10] = 0;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82108b == aVar.f82108b && Arrays.equals(this.f82107a, aVar.f82107a);
    }

    public void flip(int i10) {
        int[] iArr = this.f82107a;
        int i11 = i10 / 32;
        iArr[i11] = (1 << (i10 & 31)) ^ iArr[i11];
    }

    public boolean get(int i10) {
        return ((1 << (i10 & 31)) & this.f82107a[i10 / 32]) != 0;
    }

    public int[] getBitArray() {
        return this.f82107a;
    }

    public int getNextSet(int i10) {
        int i11 = this.f82108b;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & this.f82107a[i12];
        while (i13 == 0) {
            i12++;
            int[] iArr = this.f82107a;
            if (i12 == iArr.length) {
                return this.f82108b;
            }
            i13 = iArr[i12];
        }
        return Math.min((i12 * 32) + Integer.numberOfTrailingZeros(i13), this.f82108b);
    }

    public int getNextUnset(int i10) {
        int i11 = this.f82108b;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & (~this.f82107a[i12]);
        while (i13 == 0) {
            i12++;
            int[] iArr = this.f82107a;
            if (i12 == iArr.length) {
                return this.f82108b;
            }
            i13 = ~iArr[i12];
        }
        return Math.min((i12 * 32) + Integer.numberOfTrailingZeros(i13), this.f82108b);
    }

    public int getSize() {
        return this.f82108b;
    }

    public int getSizeInBytes() {
        return (this.f82108b + 7) / 8;
    }

    public int hashCode() {
        return (this.f82108b * 31) + Arrays.hashCode(this.f82107a);
    }

    public boolean isRange(int i10, int i11, boolean z10) {
        if (i11 < i10 || i10 < 0 || i11 > this.f82108b) {
            throw new IllegalArgumentException();
        }
        if (i11 == i10) {
            return true;
        }
        int i12 = i11 - 1;
        int i13 = i10 / 32;
        int i14 = i12 / 32;
        int i15 = i13;
        while (i15 <= i14) {
            int i16 = (2 << (i15 >= i14 ? 31 & i12 : 31)) - (1 << (i15 > i13 ? 0 : i10 & 31));
            int i17 = this.f82107a[i15] & i16;
            if (!z10) {
                i16 = 0;
            }
            if (i17 != i16) {
                return false;
            }
            i15++;
        }
        return true;
    }

    public void reverse() {
        int[] iArr = new int[this.f82107a.length];
        int i10 = (this.f82108b - 1) / 32;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i10 - i12] = Integer.reverse(this.f82107a[i12]);
        }
        int i13 = this.f82108b;
        int i14 = i11 * 32;
        if (i13 != i14) {
            int i15 = i14 - i13;
            int i16 = iArr[0] >>> i15;
            for (int i17 = 1; i17 < i11; i17++) {
                int i18 = iArr[i17];
                iArr[i17 - 1] = i16 | (i18 << (32 - i15));
                i16 = i18 >>> i15;
            }
            iArr[i10] = i16;
        }
        this.f82107a = iArr;
    }

    public void set(int i10) {
        int[] iArr = this.f82107a;
        int i11 = i10 / 32;
        iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
    }

    public void setBulk(int i10, int i11) {
        this.f82107a[i10 / 32] = i11;
    }

    public void setRange(int i10, int i11) {
        if (i11 < i10 || i10 < 0 || i11 > this.f82108b) {
            throw new IllegalArgumentException();
        }
        if (i11 == i10) {
            return;
        }
        int i12 = i11 - 1;
        int i13 = i10 / 32;
        int i14 = i12 / 32;
        int i15 = i13;
        while (i15 <= i14) {
            int i16 = 31;
            int i17 = i15 > i13 ? 0 : i10 & 31;
            if (i15 >= i14) {
                i16 = 31 & i12;
            }
            int i18 = (2 << i16) - (1 << i17);
            int[] iArr = this.f82107a;
            iArr[i15] = i18 | iArr[i15];
            i15++;
        }
    }

    public void toBytes(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < 8; i15++) {
                if (get(i10)) {
                    i14 |= 1 << (7 - i15);
                }
                i10++;
            }
            bArr[i11 + i13] = (byte) i14;
        }
    }

    public String toString() {
        int i10 = this.f82108b;
        StringBuilder sb2 = new StringBuilder(i10 + (i10 / 8) + 1);
        for (int i11 = 0; i11 < this.f82108b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(get(i11) ? 'X' : '.');
        }
        return sb2.toString();
    }

    public void xor(a aVar) {
        if (this.f82108b != aVar.f82108b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f82107a;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = iArr[i10] ^ aVar.f82107a[i10];
            i10++;
        }
    }

    public a clone() {
        return new a((int[]) this.f82107a.clone(), this.f82108b);
    }

    public a(int i10) {
        this.f82108b = i10;
        this.f82107a = b(i10);
    }

    a(int[] iArr, int i10) {
        this.f82107a = iArr;
        this.f82108b = i10;
    }
}
