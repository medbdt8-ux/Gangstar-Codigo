package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f30695c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f30696a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f30697b = new StringBuilder();

    q() {
    }

    private int a(r3.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f30696a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int size = aVar.getSize();
        int nextUnset = iArr[1];
        int i10 = 0;
        for (int i11 = 0; i11 < 5 && nextUnset < size; i11++) {
            int iF = s.f(aVar, iArr2, nextUnset, s.f30733h);
            sb2.append((char) ((iF % 10) + 48));
            for (int i12 : iArr2) {
                nextUnset += i12;
            }
            if (iF >= 10) {
                i10 |= 1 << (4 - i11);
            }
            if (i11 != 4) {
                nextUnset = aVar.getNextUnset(aVar.getNextSet(nextUnset));
            }
        }
        if (sb2.length() != 5) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (d(sb2.toString()) == c(i10)) {
            return nextUnset;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int c(int i10) throws NotFoundException {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == f30695c[i11]) {
                return i11;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i10 = length - 2; i10 >= 0; i10 -= 2) {
            iCharAt += charSequence.charAt(i10) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            iCharAt2 += charSequence.charAt(i11) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    private static String e(String str) {
        String str2;
        String strValueOf;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str) {
                    case "90000":
                        return null;
                    case "99990":
                        return "Used";
                    case "99991":
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i10 = Integer.parseInt(str.substring(1));
        String strValueOf2 = String.valueOf(i10 / 100);
        int i11 = i10 % 100;
        if (i11 < 10) {
            strValueOf = "0" + i11;
        } else {
            strValueOf = String.valueOf(i11);
        }
        return str2 + strValueOf2 + '.' + strValueOf;
    }

    private static Map f(String str) {
        String strE;
        if (str.length() != 5 || (strE = e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.SUGGESTED_PRICE, strE);
        return enumMap;
    }

    com.google.zxing.f b(int i10, r3.a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb2 = this.f30697b;
        sb2.setLength(0);
        int iA = a(aVar, iArr, sb2);
        String string = sb2.toString();
        Map<ResultMetadataType, Object> mapF = f(string);
        float f10 = i10;
        com.google.zxing.f fVar = new com.google.zxing.f(string, null, new ResultPoint[]{new ResultPoint((iArr[0] + iArr[1]) / 2.0f, f10), new ResultPoint(iA, f10)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapF != null) {
            fVar.putAllMetadata(mapF);
        }
        return fVar;
    }
}
