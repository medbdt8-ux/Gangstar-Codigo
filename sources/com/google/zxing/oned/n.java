package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n implements com.google.zxing.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f30691a = Pattern.compile("[0-9]+");

    protected static int a(boolean[] zArr, int i10, int[] iArr, boolean z10) {
        int i11 = 0;
        for (int i12 : iArr) {
            int i13 = 0;
            while (i13 < i12) {
                zArr[i10] = z10;
                i13++;
                i10++;
            }
            i11 += i12;
            z10 = !z10;
        }
        return i11;
    }

    protected static void b(String str) {
        if (!f30691a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    private static BitMatrix d(boolean[] zArr, int i10, int i11, int i12) {
        int length = zArr.length;
        int i13 = i12 + length;
        int iMax = Math.max(i10, i13);
        int iMax2 = Math.max(1, i11);
        int i14 = iMax / i13;
        int i15 = (iMax - (length * i14)) / 2;
        BitMatrix bitMatrix = new BitMatrix(iMax, iMax2);
        int i16 = 0;
        while (i16 < length) {
            if (zArr[i16]) {
                bitMatrix.setRegion(i15, 0, i14, iMax2);
            }
            i16++;
            i15 += i14;
        }
        return bitMatrix;
    }

    protected Collection c() {
        return null;
    }

    public abstract boolean[] encode(String str);

    public boolean[] encode(String str, Map<EncodeHintType, ?> map) {
        return encode(str);
    }

    public int getDefaultMargin() {
        return 10;
    }

    @Override // com.google.zxing.h
    public final BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i10, int i11) {
        return encode(str, barcodeFormat, i10, i11, null);
    }

    @Override // com.google.zxing.h
    public BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i10 >= 0 && i11 >= 0) {
            Collection collectionC = c();
            if (collectionC != null && !collectionC.contains(barcodeFormat)) {
                throw new IllegalArgumentException("Can only encode " + collectionC + ", but got " + barcodeFormat);
            }
            int defaultMargin = getDefaultMargin();
            if (map != null) {
                EncodeHintType encodeHintType = EncodeHintType.MARGIN;
                if (map.containsKey(encodeHintType)) {
                    defaultMargin = Integer.parseInt(map.get(encodeHintType).toString());
                }
            }
            return d(encode(str, map), i10, i11, defaultMargin);
        }
        throw new IllegalArgumentException("Negative size is not allowed. Input: " + i10 + 'x' + i11);
    }
}
