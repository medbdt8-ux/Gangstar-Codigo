package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class s extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f30729d = {1, 1, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f30730e = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f30731f = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[][] f30732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[][] f30733h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f30734a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f30735b = new r();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f30736c = new k();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f30732g = iArr;
        int[][] iArr2 = new int[20][];
        f30733h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f30732g[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f30733h[i10] = iArr4;
        }
    }

    protected s() {
    }

    static boolean e(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        return m(charSequence.subSequence(0, i10)) == Character.digit(charSequence.charAt(i10), 10);
    }

    static int f(r3.a aVar, int[] iArr, int i10, int[][] iArr2) throws NotFoundException {
        m.c(aVar, i10, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float fB = m.b(iArr, iArr2[i12], 0.7f);
            if (fB < f10) {
                i11 = i12;
                f10 = fB;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    static int[] i(r3.a aVar, int i10, boolean z10, int[] iArr) {
        return j(aVar, i10, z10, iArr, new int[iArr.length]);
    }

    private static int[] j(r3.a aVar, int i10, boolean z10, int[] iArr, int[] iArr2) throws NotFoundException {
        int size = aVar.getSize();
        int nextUnset = z10 ? aVar.getNextUnset(i10) : aVar.getNextSet(i10);
        int length = iArr.length;
        boolean z11 = z10;
        int i11 = 0;
        int i12 = nextUnset;
        while (nextUnset < size) {
            if (aVar.get(nextUnset) != z11) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else {
                    if (m.b(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i12, nextUnset};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z11 = !z11;
            }
            nextUnset++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    static int[] k(r3.a aVar) throws NotFoundException {
        int[] iArr = new int[f30729d.length];
        int[] iArrJ = null;
        boolean zIsRange = false;
        int i10 = 0;
        while (!zIsRange) {
            int[] iArr2 = f30729d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrJ = j(aVar, i10, false, iArr2, iArr);
            int i11 = iArrJ[0];
            int i12 = iArrJ[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                zIsRange = aVar.isRange(i13, i11, false);
            }
            i10 = i12;
        }
        return iArrJ;
    }

    static int m(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int iCharAt = charSequence.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i10 += iCharAt;
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int iCharAt2 = charSequence.charAt(i13) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i12 += iCharAt2;
        }
        return (1000 - i12) % 10;
    }

    boolean d(String str) {
        return e(str);
    }

    @Override // com.google.zxing.oned.m
    public com.google.zxing.f decodeRow(int i10, r3.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return decodeRow(i10, aVar, k(aVar), map);
    }

    int[] g(r3.a aVar, int i10) {
        return i(aVar, i10, false, f30729d);
    }

    protected abstract int h(r3.a aVar, int[] iArr, StringBuilder sb2);

    abstract BarcodeFormat l();

    public com.google.zxing.f decodeRow(int i10, r3.a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String strC;
        if (map != null) {
            coil.intercept.a.a(map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK));
        }
        StringBuilder sb2 = this.f30734a;
        sb2.setLength(0);
        int[] iArrG = g(aVar, h(aVar, iArr, sb2));
        int i11 = iArrG[1];
        int i12 = (i11 - iArrG[0]) + i11;
        if (i12 >= aVar.getSize() || !aVar.isRange(i11, i12, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb2.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!d(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        BarcodeFormat barcodeFormatL = l();
        float f10 = i10;
        com.google.zxing.f fVar = new com.google.zxing.f(string, null, new ResultPoint[]{new ResultPoint((iArr[1] + iArr[0]) / 2.0f, f10), new ResultPoint((iArrG[1] + iArrG[0]) / 2.0f, f10)}, barcodeFormatL);
        try {
            com.google.zxing.f fVarA = this.f30735b.a(i10, aVar, iArrG[1]);
            fVar.putMetadata(ResultMetadataType.UPC_EAN_EXTENSION, fVarA.getText());
            fVar.putAllMetadata(fVarA.getResultMetadata());
            fVar.addResultPoints(fVarA.getResultPoints());
            length = fVarA.getText().length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            for (int i13 : iArr2) {
                if (length != i13) {
                }
            }
            throw NotFoundException.getNotFoundInstance();
        }
        if ((barcodeFormatL == BarcodeFormat.EAN_13 || barcodeFormatL == BarcodeFormat.UPC_A) && (strC = this.f30736c.c(string)) != null) {
            fVar.putMetadata(ResultMetadataType.POSSIBLE_COUNTRY, strC);
        }
        fVar.putMetadata(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]E" + (barcodeFormatL == BarcodeFormat.EAN_8 ? 4 : 0));
        return fVar;
    }
}
