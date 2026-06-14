package com.google.zxing.pdf417.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.pdf417.PDF417Common;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Formatter;

/* JADX INFO: loaded from: classes7.dex */
public final class PDF417ScanningDecoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v3.a f30750a = new v3.a();

    private static c a(g gVar) {
        int[] iArrJ;
        if (gVar == null || (iArrJ = gVar.j()) == null) {
            return null;
        }
        int iO = o(iArrJ);
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArrJ) {
            i11 += iO - i12;
            if (i12 > 0) {
                break;
            }
        }
        d[] dVarArrD = gVar.d();
        for (int i13 = 0; i11 > 0 && dVarArrD[i13] == null; i13++) {
            i11--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            int i14 = iArrJ[length];
            i10 += iO - i14;
            if (i14 > 0) {
                break;
            }
        }
        for (int length2 = dVarArrD.length - 1; i10 > 0 && dVarArrD[length2] == null; length2--) {
            i10--;
        }
        return gVar.a().a(i11, i10, gVar.k());
    }

    private static void b(e eVar, b[][] bVarArr) throws NotFoundException {
        b bVar = bVarArr[0][1];
        int[] iArrB = bVar.b();
        int iJ = (eVar.j() * eVar.l()) - q(eVar.k());
        if (iArrB.length == 0) {
            if (iJ < 1 || iJ > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.c(iJ);
            return;
        }
        if (iArrB[0] == iJ || iJ < 1 || iJ > 928) {
            return;
        }
        bVar.c(iJ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        r0 = -r0;
        r8 = !r8;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int c(com.google.zxing.common.BitMatrix r5, int r6, int r7, boolean r8, int r9, int r10) {
        /*
            if (r8 == 0) goto L4
            r0 = -1
            goto L5
        L4:
            r0 = 1
        L5:
            r1 = 0
            r2 = r9
        L7:
            r3 = 2
            if (r1 >= r3) goto L28
        La:
            if (r8 == 0) goto Lf
            if (r2 < r6) goto L22
            goto L11
        Lf:
            if (r2 >= r7) goto L22
        L11:
            boolean r4 = r5.get(r2, r10)
            if (r8 != r4) goto L22
            int r4 = r9 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r3) goto L20
            return r9
        L20:
            int r2 = r2 + r0
            goto La
        L22:
            int r0 = -r0
            r8 = r8 ^ 1
            int r1 = r1 + 1
            goto L7
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.c(com.google.zxing.common.BitMatrix, int, int, boolean, int, int):int");
    }

    private static boolean d(int i10, int i11, int i12) {
        return i11 + (-2) <= i10 && i10 <= i12 + 2;
    }

    public static r3.b decode(BitMatrix bitMatrix, ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4, int i10, int i11) throws NotFoundException, ChecksumException, FormatException {
        c cVar;
        e eVarU;
        f gVar;
        int i12;
        int i13;
        int i14;
        int i15;
        f fVar;
        c cVar2 = new c(bitMatrix, resultPoint, resultPoint2, resultPoint3, resultPoint4);
        g gVarR = null;
        boolean z10 = true;
        g gVarR2 = null;
        boolean z11 = true;
        while (true) {
            cVar = cVar2;
            if (resultPoint != null) {
                gVarR = r(bitMatrix, cVar, resultPoint, true, i10, i11);
            }
            if (resultPoint3 != null) {
                gVarR2 = r(bitMatrix, cVar, resultPoint3, false, i10, i11);
            }
            eVarU = u(gVarR, gVarR2);
            if (eVarU == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            cVar2 = eVarU.m();
            if (!z11 || cVar2 == null || (cVar2.g() >= cVar.g() && cVar2.e() <= cVar.e())) {
                break;
            }
            z11 = false;
        }
        eVarU.p(cVar);
        int iJ = eVarU.j() + 1;
        eVarU.q(0, gVarR);
        eVarU.q(iJ, gVarR2);
        boolean z12 = gVarR != null;
        int iMin = i10;
        int iMax = i11;
        int i16 = 1;
        while (i16 <= iJ) {
            int i17 = z12 ? i16 : iJ - i16;
            if (eVarU.n(i17) == null) {
                if (i17 == 0 || i17 == iJ) {
                    gVar = new g(cVar, i17 == 0 ? z10 : false);
                } else {
                    gVar = new f(cVar);
                }
                f fVar2 = gVar;
                eVarU.q(i17, fVar2);
                int i18 = -1;
                int iG = cVar.g();
                int i19 = -1;
                while (iG <= cVar.e()) {
                    int iS = s(eVarU, i17, iG, z12);
                    if (iS >= 0 && iS <= cVar.d()) {
                        i12 = iS;
                    } else if (i19 == i18) {
                        i13 = i19;
                        i14 = iG;
                        i15 = i18;
                        fVar = fVar2;
                        i19 = i13;
                        iG = i14 + 1;
                        fVar2 = fVar;
                        i18 = i15;
                    } else {
                        i12 = i19;
                    }
                    i13 = i19;
                    int i20 = iG;
                    i15 = i18;
                    fVar = fVar2;
                    d dVarJ = j(bitMatrix, cVar.f(), cVar.d(), z12, i12, i20, iMin, iMax);
                    i14 = i20;
                    if (dVarJ != null) {
                        fVar.f(i14, dVarJ);
                        iMin = Math.min(iMin, dVarJ.f());
                        iMax = Math.max(iMax, dVarJ.f());
                        i19 = i12;
                    } else {
                        i19 = i13;
                    }
                    iG = i14 + 1;
                    fVar2 = fVar;
                    i18 = i15;
                }
            }
            i16++;
            z10 = true;
        }
        return g(eVarU);
    }

    private static int e(int[] iArr, int[] iArr2, int i10) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i10 / 2) + 3) && i10 >= 0 && i10 <= 512) {
            return f30750a.decode(iArr, i10, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    private static b[][] f(e eVar) {
        int iC;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, eVar.l(), eVar.j() + 2);
        for (b[] bVarArr2 : bVarArr) {
            int i10 = 0;
            while (true) {
                if (i10 < bVarArr2.length) {
                    bVarArr2[i10] = new b();
                    i10++;
                }
            }
        }
        int i11 = 0;
        for (f fVar : eVar.o()) {
            if (fVar != null) {
                for (d dVar : fVar.d()) {
                    if (dVar != null && (iC = dVar.c()) >= 0 && iC < bVarArr.length) {
                        bVarArr[iC][i11].c(dVar.e());
                    }
                }
            }
            i11++;
        }
        return bVarArr;
    }

    private static r3.b g(e eVar) throws NotFoundException {
        b[][] bVarArrF = f(eVar);
        b(eVar, bVarArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[eVar.l() * eVar.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i10 = 0; i10 < eVar.l(); i10++) {
            int i11 = 0;
            while (i11 < eVar.j()) {
                int i12 = i11 + 1;
                int[] iArrB = bVarArrF[i10][i12].b();
                int iJ = (eVar.j() * i10) + i11;
                if (iArrB.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrB.length == 1) {
                    iArr[iJ] = iArrB[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrB);
                }
                i11 = i12;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i13 = 0; i13 < size; i13++) {
            iArr2[i13] = (int[]) arrayList2.get(i13);
        }
        return h(eVar.k(), iArr, PDF417Common.toIntArray(arrayList), PDF417Common.toIntArray(arrayList3), iArr2);
    }

    private static r3.b h(int i10, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws ChecksumException {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i11 = 100;
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                throw ChecksumException.getChecksumInstance();
            }
            for (int i13 = 0; i13 < length; i13++) {
                iArr[iArr3[i13]] = iArr4[i13][iArr5[i13]];
            }
            try {
                return i(iArr, i10, iArr2);
            } catch (ChecksumException unused) {
                if (length == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        break;
                    }
                    int i15 = iArr5[i14];
                    if (i15 < iArr4[i14].length - 1) {
                        iArr5[i14] = i15 + 1;
                        break;
                    }
                    iArr5[i14] = 0;
                    if (i14 == length - 1) {
                        throw ChecksumException.getChecksumInstance();
                    }
                    i14++;
                }
                i11 = i12;
            }
        }
    }

    private static r3.b i(int[] iArr, int i10, int[] iArr2) throws ChecksumException, FormatException {
        if (iArr.length == 0) {
            throw FormatException.getFormatInstance();
        }
        int i11 = 1 << (i10 + 1);
        int iE = e(iArr, iArr2, i11);
        v(iArr, i11);
        r3.b bVarB = DecodedBitStreamParser.b(iArr, String.valueOf(i10));
        bVarB.setErrorsCorrected(Integer.valueOf(iE));
        bVarB.setErasures(Integer.valueOf(iArr2.length));
        return bVarB;
    }

    private static d j(BitMatrix bitMatrix, int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
        int i16;
        int iD;
        int codeword;
        int iC = c(bitMatrix, i10, i11, z10, i12, i13);
        int[] iArrP = p(bitMatrix, i10, i11, z10, iC, i13);
        if (iArrP == null) {
            return null;
        }
        int iSum = MathUtils.sum(iArrP);
        if (z10) {
            i16 = iC + iSum;
        } else {
            for (int i17 = 0; i17 < iArrP.length / 2; i17++) {
                int i18 = iArrP[i17];
                iArrP[i17] = iArrP[(iArrP.length - 1) - i17];
                iArrP[(iArrP.length - 1) - i17] = i18;
            }
            iC -= iSum;
            i16 = iC;
        }
        if (d(iSum, i14, i15) && (codeword = PDF417Common.getCodeword((iD = h.d(iArrP)))) != -1) {
            return new d(iC, i16, m(iD), codeword);
        }
        return null;
    }

    private static a k(g gVar, g gVar2) {
        a aVarI;
        a aVarI2;
        if (gVar == null || (aVarI = gVar.i()) == null) {
            if (gVar2 == null) {
                return null;
            }
            return gVar2.i();
        }
        if (gVar2 == null || (aVarI2 = gVar2.i()) == null || aVarI.a() == aVarI2.a() || aVarI.b() == aVarI2.b() || aVarI.c() == aVarI2.c()) {
            return aVarI;
        }
        return null;
    }

    private static int[] l(int i10) {
        int[] iArr = new int[8];
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i10 & 1;
            if (i13 != i11) {
                i12--;
                if (i12 < 0) {
                    return iArr;
                }
                i11 = i13;
            }
            iArr[i12] = iArr[i12] + 1;
            i10 >>= 1;
        }
    }

    private static int m(int i10) {
        return n(l(i10));
    }

    private static int n(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    private static int o(int[] iArr) {
        int iMax = -1;
        for (int i10 : iArr) {
            iMax = Math.max(iMax, i10);
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int[] p(com.google.zxing.common.BitMatrix r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r10 == 0) goto L9
            r3 = r2
            goto La
        L9:
            r3 = -1
        La:
            r4 = 0
            r5 = r10
        Lc:
            if (r10 == 0) goto L11
            if (r11 >= r9) goto L27
            goto L13
        L11:
            if (r11 < r8) goto L27
        L13:
            if (r4 >= r0) goto L27
            boolean r6 = r7.get(r11, r12)
            if (r6 != r5) goto L22
            r6 = r1[r4]
            int r6 = r6 + r2
            r1[r4] = r6
            int r11 = r11 + r3
            goto Lc
        L22:
            int r4 = r4 + 1
            r5 = r5 ^ 1
            goto Lc
        L27:
            if (r4 == r0) goto L34
            if (r10 == 0) goto L2c
            r8 = r9
        L2c:
            if (r11 != r8) goto L32
            r7 = 7
            if (r4 != r7) goto L32
            goto L34
        L32:
            r7 = 0
            return r7
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417ScanningDecoder.p(com.google.zxing.common.BitMatrix, int, int, boolean, int, int):int[]");
    }

    private static int q(int i10) {
        return 2 << i10;
    }

    private static g r(BitMatrix bitMatrix, c cVar, ResultPoint resultPoint, boolean z10, int i10, int i11) {
        g gVar = new g(cVar, z10);
        int i12 = 0;
        while (i12 < 2) {
            int i13 = i12 == 0 ? 1 : -1;
            int x10 = (int) resultPoint.getX();
            for (int y10 = (int) resultPoint.getY(); y10 <= cVar.e() && y10 >= cVar.g(); y10 += i13) {
                d dVarJ = j(bitMatrix, 0, bitMatrix.getWidth(), z10, x10, y10, i10, i11);
                if (dVarJ != null) {
                    gVar.f(y10, dVarJ);
                    x10 = z10 ? dVarJ.d() : dVarJ.b();
                }
            }
            i12++;
        }
        return gVar;
    }

    private static int s(e eVar, int i10, int i11, boolean z10) {
        int i12 = z10 ? 1 : -1;
        int i13 = i10 - i12;
        d dVarB = t(eVar, i13) ? eVar.n(i13).b(i11) : null;
        if (dVarB != null) {
            return z10 ? dVarB.b() : dVarB.d();
        }
        d dVarC = eVar.n(i10).c(i11);
        if (dVarC != null) {
            return z10 ? dVarC.d() : dVarC.b();
        }
        if (t(eVar, i13)) {
            dVarC = eVar.n(i13).c(i11);
        }
        if (dVarC != null) {
            return z10 ? dVarC.b() : dVarC.d();
        }
        int i14 = 0;
        while (true) {
            i10 -= i12;
            if (!t(eVar, i10)) {
                c cVarM = eVar.m();
                return z10 ? cVarM.f() : cVarM.d();
            }
            for (d dVar : eVar.n(i10).d()) {
                if (dVar != null) {
                    return (z10 ? dVar.b() : dVar.d()) + (i12 * i14 * (dVar.b() - dVar.d()));
                }
            }
            i14++;
        }
    }

    private static boolean t(e eVar, int i10) {
        return i10 >= 0 && i10 <= eVar.j() + 1;
    }

    public static String toString(b[][] bVarArr) {
        Formatter formatter = new Formatter();
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            try {
                formatter.format("Row %2d: ", Integer.valueOf(i10));
                int i11 = 0;
                while (true) {
                    b[] bVarArr2 = bVarArr[i10];
                    if (i11 < bVarArr2.length) {
                        b bVar = bVarArr2[i11];
                        if (bVar.b().length == 0) {
                            formatter.format("        ", null);
                        } else {
                            formatter.format("%4d(%2d)", Integer.valueOf(bVar.b()[0]), bVar.a(bVar.b()[0]));
                        }
                        i11++;
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    formatter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    private static e u(g gVar, g gVar2) {
        a aVarK;
        if ((gVar == null && gVar2 == null) || (aVarK = k(gVar, gVar2)) == null) {
            return null;
        }
        return new e(aVarK, c.j(a(gVar), a(gVar2)));
    }

    private static void v(int[] iArr, int i10) throws FormatException {
        if (iArr.length < 4) {
            throw FormatException.getFormatInstance();
        }
        int i11 = iArr[0];
        if (i11 > iArr.length) {
            throw FormatException.getFormatInstance();
        }
        if (i11 == 0) {
            if (i10 >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            iArr[0] = iArr.length - i10;
        }
    }
}
