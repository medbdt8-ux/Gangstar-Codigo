package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f30693a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f30694b = new StringBuilder();

    p() {
    }

    private int a(r3.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f30693a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int size = aVar.getSize();
        int nextUnset = iArr[1];
        int i10 = 0;
        for (int i11 = 0; i11 < 2 && nextUnset < size; i11++) {
            int iF = s.f(aVar, iArr2, nextUnset, s.f30733h);
            sb2.append((char) ((iF % 10) + 48));
            for (int i12 : iArr2) {
                nextUnset += i12;
            }
            if (iF >= 10) {
                i10 |= 1 << (1 - i11);
            }
            if (i11 != 1) {
                nextUnset = aVar.getNextUnset(aVar.getNextSet(nextUnset));
            }
        }
        if (sb2.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (Integer.parseInt(sb2.toString()) % 4 == i10) {
            return nextUnset;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static Map c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    com.google.zxing.f b(int i10, r3.a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb2 = this.f30694b;
        sb2.setLength(0);
        int iA = a(aVar, iArr, sb2);
        String string = sb2.toString();
        Map<ResultMetadataType, Object> mapC = c(string);
        float f10 = i10;
        com.google.zxing.f fVar = new com.google.zxing.f(string, null, new ResultPoint[]{new ResultPoint((iArr[0] + iArr[1]) / 2.0f, f10), new ResultPoint(iA, f10)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapC != null) {
            fVar.putAllMetadata(mapC);
        }
        return fVar;
    }
}
