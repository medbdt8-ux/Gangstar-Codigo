package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitMatrix;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p3.c;
import r3.a;
import s3.d;

/* JADX INFO: loaded from: classes7.dex */
public final class Encoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f30464a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(a aVar, int i10, int i11) {
        int[] iArr = new int[i11];
        int size = aVar.getSize() / i10;
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                i13 |= aVar.get((i12 * i10) + i14) ? 1 << ((i10 - i14) - 1) : 0;
            }
            iArr[i12] = i13;
        }
        return iArr;
    }

    private static void b(BitMatrix bitMatrix, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i10 - i12;
            int i14 = i13;
            while (true) {
                int i15 = i10 + i12;
                if (i14 <= i15) {
                    bitMatrix.set(i14, i13);
                    bitMatrix.set(i14, i15);
                    bitMatrix.set(i13, i14);
                    bitMatrix.set(i15, i14);
                    i14++;
                }
            }
        }
        int i16 = i10 - i11;
        bitMatrix.set(i16, i16);
        int i17 = i16 + 1;
        bitMatrix.set(i17, i16);
        bitMatrix.set(i16, i17);
        int i18 = i10 + i11;
        bitMatrix.set(i18, i16);
        bitMatrix.set(i18, i17);
        bitMatrix.set(i18, i18 - 1);
    }

    private static void c(BitMatrix bitMatrix, boolean z10, int i10, a aVar) {
        int i11 = i10 / 2;
        int i12 = 0;
        if (z10) {
            while (i12 < 7) {
                int i13 = (i11 - 3) + i12;
                if (aVar.get(i12)) {
                    bitMatrix.set(i13, i11 - 5);
                }
                if (aVar.get(i12 + 7)) {
                    bitMatrix.set(i11 + 5, i13);
                }
                if (aVar.get(20 - i12)) {
                    bitMatrix.set(i13, i11 + 5);
                }
                if (aVar.get(27 - i12)) {
                    bitMatrix.set(i11 - 5, i13);
                }
                i12++;
            }
            return;
        }
        while (i12 < 10) {
            int i14 = (i11 - 5) + i12 + (i12 / 5);
            if (aVar.get(i12)) {
                bitMatrix.set(i14, i11 - 7);
            }
            if (aVar.get(i12 + 10)) {
                bitMatrix.set(i11 + 7, i14);
            }
            if (aVar.get(29 - i12)) {
                bitMatrix.set(i14, i11 + 7);
            }
            if (aVar.get(39 - i12)) {
                bitMatrix.set(i11 - 7, i14);
            }
            i12++;
        }
    }

    private static a d(a aVar, int i10, int i11) {
        int size = aVar.getSize() / i11;
        d dVar = new d(f(i11));
        int i12 = i10 / i11;
        int[] iArrA = a(aVar, i11, i12);
        dVar.encode(iArrA, i12 - size);
        a aVar2 = new a();
        aVar2.appendBits(0, i10 % i11);
        for (int i13 : iArrA) {
            aVar2.appendBits(i13, i11);
        }
        return aVar2;
    }

    static a e(boolean z10, int i10, int i11) {
        a aVar = new a();
        if (z10) {
            aVar.appendBits(i10 - 1, 2);
            aVar.appendBits(i11 - 1, 6);
            return d(aVar, 28, 4);
        }
        aVar.appendBits(i10 - 1, 5);
        aVar.appendBits(i11 - 1, 11);
        return d(aVar, 40, 4);
    }

    public static p3.a encode(String str) {
        return encode(str.getBytes(StandardCharsets.ISO_8859_1));
    }

    private static s3.a f(int i10) {
        if (i10 == 4) {
            return s3.a.f82398k;
        }
        if (i10 == 6) {
            return s3.a.f82397j;
        }
        if (i10 == 8) {
            return s3.a.f82401n;
        }
        if (i10 == 10) {
            return s3.a.f82396i;
        }
        if (i10 == 12) {
            return s3.a.f82395h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i10);
    }

    static a g(a aVar, int i10) {
        a aVar2 = new a();
        int size = aVar.getSize();
        int i11 = (1 << i10) - 2;
        int i12 = 0;
        while (i12 < size) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = i12 + i14;
                if (i15 >= size || aVar.get(i15)) {
                    i13 |= 1 << ((i10 - 1) - i14);
                }
            }
            int i16 = i13 & i11;
            if (i16 == i11) {
                aVar2.appendBits(i16, i10);
            } else if (i16 == 0) {
                aVar2.appendBits(i13 | 1, i10);
            } else {
                aVar2.appendBits(i13, i10);
                i12 += i10;
            }
            i12--;
            i12 += i10;
        }
        return aVar2;
    }

    private static int h(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 * 16)) * i10;
    }

    public static p3.a encode(String str, int i10, int i11) {
        return encode(str.getBytes(StandardCharsets.ISO_8859_1), i10, i11, (Charset) null);
    }

    public static p3.a encode(String str, int i10, int i11, Charset charset) {
        return encode(str.getBytes(charset != null ? charset : StandardCharsets.ISO_8859_1), i10, i11, charset);
    }

    public static p3.a encode(byte[] bArr) {
        return encode(bArr, 33, 0, (Charset) null);
    }

    public static p3.a encode(byte[] bArr, int i10, int i11) {
        return encode(bArr, i10, i11, (Charset) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p3.a encode(byte[] bArr, int i10, int i11, Charset charset) {
        a aVarG;
        int i12;
        boolean z10;
        int iAbs;
        int iH;
        int i13;
        a aVarEncode = new c(bArr, charset).encode();
        int size = ((aVarEncode.getSize() * i10) / 100) + 11;
        int size2 = aVarEncode.getSize() + size;
        int i14 = 4;
        int i15 = 1;
        if (i11 != 0) {
            boolean z11 = i11 < 0;
            iAbs = Math.abs(i11);
            if (iAbs <= (z11 ? 4 : 32)) {
                iH = h(iAbs, z11);
                i12 = f30464a[iAbs];
                int i16 = iH - (iH % i12);
                aVarG = g(aVarEncode, i12);
                z10 = z11;
                if (aVarG.getSize() + size > i16) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
                if (z11) {
                    z10 = z11;
                    if (aVarG.getSize() > i12 * 64) {
                        throw new IllegalArgumentException("Data to large for user specified layer");
                    }
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i11)));
            }
        } else {
            a aVarG2 = null;
            int i17 = 0;
            int i18 = 0;
            while (i17 <= 32) {
                boolean z12 = i17 <= 3 ? i15 : 0;
                int i19 = z12 != 0 ? i17 + 1 : i17;
                int iH2 = h(i19, z12);
                if (size2 <= iH2) {
                    if (aVarG2 == null || i18 != f30464a[i19]) {
                        int i20 = f30464a[i19];
                        i18 = i20;
                        aVarG2 = g(aVarEncode, i20);
                    }
                    int i21 = iH2 - (iH2 % i18);
                    if ((z12 == 0 || aVarG2.getSize() <= i18 * 64) && aVarG2.getSize() + size <= i21) {
                        aVarG = aVarG2;
                        i12 = i18;
                        z10 = z12;
                        iAbs = i19;
                        iH = iH2;
                    }
                }
                i17++;
                i15 = i15;
                i14 = 4;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        a aVarD = d(aVarG, iH, i12);
        int size3 = aVarG.getSize() / i12;
        a aVarE = e(z10, iAbs, size3);
        int i22 = (z10 ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i22];
        int i23 = 2;
        if (z10) {
            for (int i24 = 0; i24 < i22; i24++) {
                iArr[i24] = i24;
            }
            i13 = i22;
        } else {
            int i25 = i22 / 2;
            i13 = i22 + 1 + (((i25 - 1) / 15) * 2);
            int i26 = i13 / 2;
            for (int i27 = 0; i27 < i25; i27++) {
                iArr[(i25 - i27) - 1] = (i26 - r15) - 1;
                iArr[i25 + i27] = (i27 / 15) + i27 + i26 + i15;
            }
        }
        BitMatrix bitMatrix = new BitMatrix(i13);
        int i28 = 0;
        int i29 = 0;
        while (i28 < iAbs) {
            int i30 = ((iAbs - i28) * i14) + (z10 ? 9 : 12);
            int i31 = 0;
            while (i31 < i30) {
                int i32 = i31 * 2;
                int i33 = 0;
                while (i33 < i23) {
                    if (aVarD.get(i29 + i32 + i33)) {
                        int i34 = i28 * 2;
                        bitMatrix.set(iArr[i34 + i33], iArr[i34 + i31]);
                    }
                    if (aVarD.get((i30 * 2) + i29 + i32 + i33)) {
                        int i35 = i28 * 2;
                        bitMatrix.set(iArr[i35 + i31], iArr[((i22 - 1) - i35) - i33]);
                    }
                    if (aVarD.get((i30 * 4) + i29 + i32 + i33)) {
                        int i36 = (i22 - 1) - (i28 * 2);
                        bitMatrix.set(iArr[i36 - i33], iArr[i36 - i31]);
                    }
                    if (aVarD.get((i30 * 6) + i29 + i32 + i33)) {
                        int i37 = i28 * 2;
                        bitMatrix.set(iArr[((i22 - 1) - i37) - i31], iArr[i37 + i33]);
                    }
                    i33++;
                    i23 = 2;
                }
                i31++;
                i23 = 2;
            }
            i29 += i30 * 8;
            i28++;
            i14 = 4;
            i23 = 2;
        }
        c(bitMatrix, z10, i13, aVarE);
        if (z10) {
            b(bitMatrix, i13 / 2, 5);
        } else {
            int i38 = i13 / 2;
            b(bitMatrix, i38, 7);
            int i39 = 0;
            int i40 = 0;
            while (i40 < (i22 / 2) - 1) {
                for (int i41 = i38 & 1; i41 < i13; i41 += 2) {
                    int i42 = i38 - i39;
                    bitMatrix.set(i42, i41);
                    int i43 = i38 + i39;
                    bitMatrix.set(i43, i41);
                    bitMatrix.set(i41, i42);
                    bitMatrix.set(i41, i43);
                }
                i40 += 15;
                i39 += 16;
            }
        }
        p3.a aVar = new p3.a();
        aVar.setCompact(z10);
        aVar.setSize(i13);
        aVar.setLayers(iAbs);
        aVar.setCodeWords(size3);
        aVar.setMatrix(bitMatrix);
        return aVar;
    }
}
