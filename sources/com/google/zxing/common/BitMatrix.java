package com.google.zxing.common;

import java.util.Arrays;
import r3.a;

/* JADX INFO: loaded from: classes7.dex */
public final class BitMatrix implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30519c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f30520e;

    public BitMatrix(int i10) {
        this(i10, i10);
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f30518b * (this.f30517a + 1));
        for (int i10 = 0; i10 < this.f30518b; i10++) {
            for (int i11 = 0; i11 < this.f30517a; i11++) {
                sb2.append(get(i11, i10) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public static BitMatrix parse(boolean[][] zArr) {
        int length = zArr.length;
        int length2 = zArr[0].length;
        BitMatrix bitMatrix = new BitMatrix(length2, length);
        for (int i10 = 0; i10 < length; i10++) {
            boolean[] zArr2 = zArr[i10];
            for (int i11 = 0; i11 < length2; i11++) {
                if (zArr2[i11]) {
                    bitMatrix.set(i11, i10);
                }
            }
        }
        return bitMatrix;
    }

    public void clear() {
        int length = this.f30520e.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f30520e[i10] = 0;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bitMatrix = (BitMatrix) obj;
        return this.f30517a == bitMatrix.f30517a && this.f30518b == bitMatrix.f30518b && this.f30519c == bitMatrix.f30519c && Arrays.equals(this.f30520e, bitMatrix.f30520e);
    }

    public void flip(int i10, int i11) {
        int i12 = (i11 * this.f30519c) + (i10 / 32);
        int[] iArr = this.f30520e;
        iArr[i12] = (1 << (i10 & 31)) ^ iArr[i12];
    }

    public boolean get(int i10, int i11) {
        return ((this.f30520e[(i11 * this.f30519c) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    public int[] getBottomRightOnBit() {
        int length = this.f30520e.length - 1;
        while (length >= 0 && this.f30520e[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i10 = this.f30519c;
        int i11 = length / i10;
        int i12 = (length % i10) * 32;
        int i13 = 31;
        while ((this.f30520e[length] >>> i13) == 0) {
            i13--;
        }
        return new int[]{i12 + i13, i11};
    }

    public int[] getEnclosingRectangle() {
        int i10 = this.f30517a;
        int i11 = this.f30518b;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < this.f30518b; i14++) {
            int i15 = 0;
            while (true) {
                int i16 = this.f30519c;
                if (i15 < i16) {
                    int i17 = this.f30520e[(i16 * i14) + i15];
                    if (i17 != 0) {
                        if (i14 < i11) {
                            i11 = i14;
                        }
                        if (i14 > i13) {
                            i13 = i14;
                        }
                        int i18 = i15 * 32;
                        if (i18 < i10) {
                            int i19 = 0;
                            while ((i17 << (31 - i19)) == 0) {
                                i19++;
                            }
                            int i20 = i19 + i18;
                            if (i20 < i10) {
                                i10 = i20;
                            }
                        }
                        if (i18 + 31 > i12) {
                            int i21 = 31;
                            while ((i17 >>> i21) == 0) {
                                i21--;
                            }
                            int i22 = i18 + i21;
                            if (i22 > i12) {
                                i12 = i22;
                            }
                        }
                    }
                    i15++;
                }
            }
        }
        if (i12 < i10 || i13 < i11) {
            return null;
        }
        return new int[]{i10, i11, (i12 - i10) + 1, (i13 - i11) + 1};
    }

    public int getHeight() {
        return this.f30518b;
    }

    public a getRow(int i10, a aVar) {
        if (aVar == null || aVar.getSize() < this.f30517a) {
            aVar = new a(this.f30517a);
        } else {
            aVar.clear();
        }
        int i11 = i10 * this.f30519c;
        for (int i12 = 0; i12 < this.f30519c; i12++) {
            aVar.setBulk(i12 * 32, this.f30520e[i11 + i12]);
        }
        return aVar;
    }

    public int getRowSize() {
        return this.f30519c;
    }

    public int[] getTopLeftOnBit() {
        int[] iArr;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            iArr = this.f30520e;
            if (i11 >= iArr.length || iArr[i11] != 0) {
                break;
            }
            i11++;
        }
        if (i11 == iArr.length) {
            return null;
        }
        int i12 = this.f30519c;
        int i13 = i11 / i12;
        int i14 = (i11 % i12) * 32;
        while ((iArr[i11] << (31 - i10)) == 0) {
            i10++;
        }
        return new int[]{i14 + i10, i13};
    }

    public int getWidth() {
        return this.f30517a;
    }

    public int hashCode() {
        int i10 = this.f30517a;
        return (((((((i10 * 31) + i10) * 31) + this.f30518b) * 31) + this.f30519c) * 31) + Arrays.hashCode(this.f30520e);
    }

    public void rotate(int i10) {
        int i11 = i10 % 360;
        if (i11 != 0) {
            if (i11 == 90) {
                rotate90();
                return;
            }
            if (i11 == 180) {
                rotate180();
            } else {
                if (i11 != 270) {
                    throw new IllegalArgumentException("degrees must be a multiple of 0, 90, 180, or 270");
                }
                rotate90();
                rotate180();
            }
        }
    }

    public void rotate180() {
        a aVar = new a(this.f30517a);
        a aVar2 = new a(this.f30517a);
        int i10 = (this.f30518b + 1) / 2;
        for (int i11 = 0; i11 < i10; i11++) {
            aVar = getRow(i11, aVar);
            int i12 = (this.f30518b - 1) - i11;
            aVar2 = getRow(i12, aVar2);
            aVar.reverse();
            aVar2.reverse();
            setRow(i11, aVar2);
            setRow(i12, aVar);
        }
    }

    public void rotate90() {
        int i10 = this.f30518b;
        int i11 = this.f30517a;
        int i12 = (i10 + 31) / 32;
        int[] iArr = new int[i12 * i11];
        for (int i13 = 0; i13 < this.f30518b; i13++) {
            for (int i14 = 0; i14 < this.f30517a; i14++) {
                if (((this.f30520e[(this.f30519c * i13) + (i14 / 32)] >>> (i14 & 31)) & 1) != 0) {
                    int i15 = (((i11 - 1) - i14) * i12) + (i13 / 32);
                    iArr[i15] = (1 << (i13 & 31)) | iArr[i15];
                }
            }
        }
        this.f30517a = i10;
        this.f30518b = i11;
        this.f30519c = i12;
        this.f30520e = iArr;
    }

    public void set(int i10, int i11) {
        int i12 = (i11 * this.f30519c) + (i10 / 32);
        int[] iArr = this.f30520e;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public void setRegion(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i13 < 1 || i12 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.f30518b || i14 > this.f30517a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i11 < i15) {
            int i16 = this.f30519c * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int[] iArr = this.f30520e;
                int i18 = (i17 / 32) + i16;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    public void setRow(int i10, a aVar) {
        int[] bitArray = aVar.getBitArray();
        int[] iArr = this.f30520e;
        int i11 = this.f30519c;
        System.arraycopy(bitArray, 0, iArr, i10 * i11, i11);
    }

    public String toString() {
        return toString("X ", "  ");
    }

    public void unset(int i10, int i11) {
        int i12 = (i11 * this.f30519c) + (i10 / 32);
        int[] iArr = this.f30520e;
        iArr[i12] = (~(1 << (i10 & 31))) & iArr[i12];
    }

    public void xor(BitMatrix bitMatrix) {
        if (this.f30517a != bitMatrix.f30517a || this.f30518b != bitMatrix.f30518b || this.f30519c != bitMatrix.f30519c) {
            throw new IllegalArgumentException("input matrix dimensions do not match");
        }
        a aVar = new a(this.f30517a);
        for (int i10 = 0; i10 < this.f30518b; i10++) {
            int i11 = this.f30519c * i10;
            int[] bitArray = bitMatrix.getRow(i10, aVar).getBitArray();
            for (int i12 = 0; i12 < this.f30519c; i12++) {
                int[] iArr = this.f30520e;
                int i13 = i11 + i12;
                iArr[i13] = iArr[i13] ^ bitArray[i12];
            }
        }
    }

    public BitMatrix(int i10, int i11) {
        if (i10 < 1 || i11 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f30517a = i10;
        this.f30518b = i11;
        int i12 = (i10 + 31) / 32;
        this.f30519c = i12;
        this.f30520e = new int[i12 * i11];
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BitMatrix m4829clone() {
        return new BitMatrix(this.f30517a, this.f30518b, this.f30519c, (int[]) this.f30520e.clone());
    }

    public String toString(String str, String str2) {
        return a(str, str2, "\n");
    }

    public void flip() {
        int length = this.f30520e.length;
        for (int i10 = 0; i10 < length; i10++) {
            int[] iArr = this.f30520e;
            iArr[i10] = ~iArr[i10];
        }
    }

    @Deprecated
    public String toString(String str, String str2, String str3) {
        return a(str, str2, str3);
    }

    public static BitMatrix parse(String str, String str2, String str3) {
        if (str != null) {
            boolean[] zArr = new boolean[str.length()];
            int i10 = -1;
            int length = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (length < str.length()) {
                if (str.charAt(length) == '\n' || str.charAt(length) == '\r') {
                    if (i11 > i12) {
                        if (i10 == -1) {
                            i10 = i11 - i12;
                        } else if (i11 - i12 != i10) {
                            throw new IllegalArgumentException("row lengths do not match");
                        }
                        i13++;
                        i12 = i11;
                    }
                    length++;
                } else {
                    if (str.startsWith(str2, length)) {
                        length += str2.length();
                        zArr[i11] = true;
                    } else if (str.startsWith(str3, length)) {
                        length += str3.length();
                        zArr[i11] = false;
                    } else {
                        throw new IllegalArgumentException("illegal character encountered: " + str.substring(length));
                    }
                    i11++;
                }
            }
            if (i11 > i12) {
                if (i10 == -1) {
                    i10 = i11 - i12;
                } else if (i11 - i12 != i10) {
                    throw new IllegalArgumentException("row lengths do not match");
                }
                i13++;
            }
            BitMatrix bitMatrix = new BitMatrix(i10, i13);
            for (int i14 = 0; i14 < i11; i14++) {
                if (zArr[i14]) {
                    bitMatrix.set(i14 % i10, i14 / i10);
                }
            }
            return bitMatrix;
        }
        throw new IllegalArgumentException();
    }

    private BitMatrix(int i10, int i11, int i12, int[] iArr) {
        this.f30517a = i10;
        this.f30518b = i11;
        this.f30519c = i12;
        this.f30520e = iArr;
    }
}
