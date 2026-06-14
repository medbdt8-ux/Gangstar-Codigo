package com.google.zxing.pdf417.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.b;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import w3.a;

/* JADX INFO: loaded from: classes7.dex */
public final class Detector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f30779a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f30780b = {6, 2, 7, 3};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f30781c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f30782d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f30783e = {0, 180, 270, 90};

    private static BitMatrix a(BitMatrix bitMatrix, int i10) {
        if (i10 % 360 == 0) {
            return bitMatrix;
        }
        BitMatrix bitMatrixM4829clone = bitMatrix.m4829clone();
        bitMatrixM4829clone.rotate(i10);
        return bitMatrixM4829clone;
    }

    private static void b(ResultPoint[] resultPointArr, ResultPoint[] resultPointArr2, int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            resultPointArr[iArr[i10]] = resultPointArr2[i10];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3.hasNext() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        r4 = (com.google.zxing.ResultPoint[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r7 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r7.getY());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r4 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r4.getY());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List c(boolean r8, com.google.zxing.common.BitMatrix r9) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
            r3 = r2
        L8:
            r4 = r3
        L9:
            int r5 = r9.getHeight()
            if (r2 >= r5) goto L7a
            com.google.zxing.ResultPoint[] r3 = f(r9, r2, r3)
            r5 = r3[r1]
            r6 = 1
            if (r5 != 0) goto L50
            r5 = 3
            r7 = r3[r5]
            if (r7 != 0) goto L50
            if (r4 != 0) goto L20
            goto L7a
        L20:
            java.util.Iterator r3 = r0.iterator()
        L24:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r3.next()
            com.google.zxing.ResultPoint[] r4 = (com.google.zxing.ResultPoint[]) r4
            r7 = r4[r6]
            if (r7 == 0) goto L3e
            float r2 = (float) r2
            float r7 = r7.getY()
            float r2 = java.lang.Math.max(r2, r7)
            int r2 = (int) r2
        L3e:
            r4 = r4[r5]
            if (r4 == 0) goto L24
            float r4 = r4.getY()
            int r4 = (int) r4
            int r2 = java.lang.Math.max(r2, r4)
            goto L24
        L4c:
            int r2 = r2 + 5
            r3 = r1
            goto L8
        L50:
            r0.add(r3)
            if (r8 != 0) goto L56
            goto L7a
        L56:
            r2 = 2
            r4 = r3[r2]
            if (r4 == 0) goto L69
            float r4 = r4.getX()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.getY()
        L66:
            int r2 = (int) r2
            r3 = r4
            goto L78
        L69:
            r2 = 4
            r4 = r3[r2]
            float r4 = r4.getX()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.getY()
            goto L66
        L78:
            r4 = r6
            goto L9
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.c(boolean, com.google.zxing.common.BitMatrix):java.util.List");
    }

    private static int[] d(BitMatrix bitMatrix, int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (bitMatrix.get(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        int i15 = i10;
        int i16 = 0;
        boolean z10 = false;
        while (i10 < i12) {
            if (bitMatrix.get(i10, i11) != z10) {
                iArr2[i16] = iArr2[i16] + 1;
            } else {
                if (i16 != length - 1) {
                    i16++;
                } else {
                    if (g(iArr2, iArr) < 0.42f) {
                        return new int[]{i15, i10};
                    }
                    i15 += iArr2[0] + iArr2[1];
                    int i17 = i16 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i16] = 0;
                    i16--;
                }
                iArr2[i16] = 1;
                z10 = !z10;
            }
            i10++;
        }
        if (i16 != length - 1 || g(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i15, i10 - 1};
    }

    public static a detect(b bVar, Map<DecodeHintType, ?> map, boolean z10) throws NotFoundException {
        BitMatrix blackMatrix = bVar.getBlackMatrix();
        for (int i10 : f30783e) {
            BitMatrix bitMatrixA = a(blackMatrix, i10);
            List listC = c(z10, bitMatrixA);
            if (!listC.isEmpty()) {
                return new a(bitMatrixA, listC, i10);
            }
        }
        return new a(blackMatrix, new ArrayList(), 0);
    }

    private static ResultPoint[] e(BitMatrix bitMatrix, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        boolean z10;
        int i15;
        ResultPoint[] resultPointArr = new ResultPoint[4];
        int[] iArr2 = new int[iArr.length];
        int i16 = i12;
        while (true) {
            if (i16 >= i10) {
                z10 = false;
                break;
            }
            int[] iArrD = d(bitMatrix, i13, i16, i11, iArr, iArr2);
            if (iArrD != null) {
                int i17 = i16;
                int[] iArr3 = iArrD;
                while (i17 > 0) {
                    int i18 = i17 - 1;
                    int[] iArrD2 = d(bitMatrix, i13, i18, i11, iArr, iArr2);
                    if (iArrD2 == null) {
                        break;
                    }
                    iArr3 = iArrD2;
                    i17 = i18;
                }
                float f10 = i17;
                resultPointArr[0] = new ResultPoint(iArr3[0], f10);
                resultPointArr[1] = new ResultPoint(iArr3[1], f10);
                z10 = true;
                i16 = i17;
            } else {
                i16 += 5;
            }
        }
        int i19 = i16 + 1;
        if (z10) {
            int[] iArr4 = {(int) resultPointArr[0].getX(), (int) resultPointArr[1].getX()};
            int i20 = i19;
            int i21 = 0;
            while (true) {
                if (i20 >= i10) {
                    i15 = i21;
                    break;
                }
                i15 = i21;
                int[] iArrD3 = d(bitMatrix, iArr4[0], i20, i11, iArr, iArr2);
                if (iArrD3 != null && Math.abs(iArr4[0] - iArrD3[0]) < 5 && Math.abs(iArr4[1] - iArrD3[1]) < 5) {
                    iArr4 = iArrD3;
                    i21 = 0;
                } else {
                    if (i15 > 25) {
                        break;
                    }
                    i21 = i15 + 1;
                }
                i20++;
            }
            i19 = i20 - (i15 + 1);
            float f11 = i19;
            resultPointArr[2] = new ResultPoint(iArr4[0], f11);
            resultPointArr[3] = new ResultPoint(iArr4[1], f11);
        }
        if (i19 - i16 < i14) {
            Arrays.fill(resultPointArr, (Object) null);
        }
        return resultPointArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x004a A[PHI: r12 r13
      0x004a: PHI (r12v1 int) = (r12v0 int), (r12v6 int) binds: [B:3:0x0022, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r13v1 int) = (r13v0 int), (r13v2 int) binds: [B:3:0x0022, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.zxing.ResultPoint[] f(com.google.zxing.common.BitMatrix r11, int r12, int r13) {
        /*
            int r7 = r11.getHeight()
            int r8 = r11.getWidth()
            r0 = 8
            com.google.zxing.ResultPoint[] r9 = new com.google.zxing.ResultPoint[r0]
            int[] r6 = com.google.zxing.pdf417.detector.Detector.f30781c
            r10 = 10
            r0 = r11
            r1 = r7
            r2 = r8
            r3 = r12
            r4 = r13
            r5 = r10
            com.google.zxing.ResultPoint[] r0 = e(r0, r1, r2, r3, r4, r5, r6)
            int[] r1 = com.google.zxing.pdf417.detector.Detector.f30779a
            b(r9, r0, r1)
            r0 = 4
            r1 = r9[r0]
            if (r1 == 0) goto L4a
            float r12 = r1.getX()
            int r13 = (int) r12
            r12 = r9[r0]
            float r12 = r12.getY()
            int r12 = (int) r12
            r0 = 5
            r0 = r9[r0]
            if (r0 == 0) goto L4a
            float r0 = r0.getY()
            int r0 = (int) r0
            int r0 = r0 - r12
            float r0 = (float) r0
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r1
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = java.lang.Math.max(r0, r1)
            int r0 = (int) r0
            r3 = r12
            r4 = r13
            r5 = r0
            goto L4d
        L4a:
            r3 = r12
            r4 = r13
            r5 = r10
        L4d:
            int[] r6 = com.google.zxing.pdf417.detector.Detector.f30782d
            r0 = r11
            r1 = r7
            r2 = r8
            com.google.zxing.ResultPoint[] r11 = e(r0, r1, r2, r3, r4, r5, r6)
            int[] r12 = com.google.zxing.pdf417.detector.Detector.f30780b
            b(r9, r11, r12)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.detector.Detector.f(com.google.zxing.common.BitMatrix, int, int):com.google.zxing.ResultPoint[]");
    }

    private static float g(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f10 = i10;
        float f11 = f10 / i11;
        float f12 = 0.8f * f11;
        float f13 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f14 = iArr2[i13] * f11;
            float f15 = iArr[i13];
            float f16 = f15 > f14 ? f15 - f14 : f14 - f15;
            if (f16 > f12) {
                return Float.POSITIVE_INFINITY;
            }
            f13 += f16;
        }
        return f13 / f10;
    }
}
