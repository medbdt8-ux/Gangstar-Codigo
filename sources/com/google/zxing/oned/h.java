package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[] f30684j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f30685i = new int[4];

    private static void n(StringBuilder sb2, int i10) throws NotFoundException {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == f30684j[i11]) {
                sb2.insert(0, (char) (i11 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.s
    protected int h(r3.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f30685i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int size = aVar.getSize();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 6 && i10 < size; i12++) {
            int iF = s.f(aVar, iArr2, i10, s.f30733h);
            sb2.append((char) ((iF % 10) + 48));
            for (int i13 : iArr2) {
                i10 += i13;
            }
            if (iF >= 10) {
                i11 |= 1 << (5 - i12);
            }
        }
        n(sb2, i11);
        int i14 = s.i(aVar, i10, true, s.f30730e)[1];
        for (int i15 = 0; i15 < 6 && i14 < size; i15++) {
            sb2.append((char) (s.f(aVar, iArr2, i14, s.f30732g) + 48));
            for (int i16 : iArr2) {
                i14 += i16;
            }
        }
        return i14;
    }

    @Override // com.google.zxing.oned.s
    BarcodeFormat l() {
        return BarcodeFormat.EAN_13;
    }
}
