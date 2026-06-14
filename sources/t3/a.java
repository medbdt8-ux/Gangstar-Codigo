package t3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.encoder.SymbolInfo;
import com.google.zxing.datamatrix.encoder.e;
import com.google.zxing.h;
import com.google.zxing.qrcode.encoder.b;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements h {
    private static BitMatrix a(b bVar, int i10, int i11) {
        BitMatrix bitMatrix;
        int width = bVar.getWidth();
        int height = bVar.getHeight();
        int iMax = Math.max(i10, width);
        int iMax2 = Math.max(i11, height);
        int iMin = Math.min(iMax / width, iMax2 / height);
        int i12 = (iMax - (width * iMin)) / 2;
        int i13 = (iMax2 - (height * iMin)) / 2;
        if (i11 < height || i10 < width) {
            bitMatrix = new BitMatrix(width, height);
            i12 = 0;
            i13 = 0;
        } else {
            bitMatrix = new BitMatrix(i10, i11);
        }
        bitMatrix.clear();
        int i14 = 0;
        while (i14 < height) {
            int i15 = i12;
            int i16 = 0;
            while (i16 < width) {
                if (bVar.get(i16, i14) == 1) {
                    bitMatrix.setRegion(i15, i13, iMin, iMin);
                }
                i16++;
                i15 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return bitMatrix;
    }

    private static BitMatrix b(e eVar, SymbolInfo symbolInfo, int i10, int i11) {
        int symbolDataWidth = symbolInfo.getSymbolDataWidth();
        int symbolDataHeight = symbolInfo.getSymbolDataHeight();
        b bVar = new b(symbolInfo.getSymbolWidth(), symbolInfo.getSymbolHeight());
        int i12 = 0;
        for (int i13 = 0; i13 < symbolDataHeight; i13++) {
            if (i13 % symbolInfo.f30614e == 0) {
                int i14 = 0;
                for (int i15 = 0; i15 < symbolInfo.getSymbolWidth(); i15++) {
                    bVar.set(i14, i12, i15 % 2 == 0);
                    i14++;
                }
                i12++;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < symbolDataWidth; i17++) {
                if (i17 % symbolInfo.f30613d == 0) {
                    bVar.set(i16, i12, true);
                    i16++;
                }
                bVar.set(i16, i12, eVar.getBit(i17, i13));
                int i18 = i16 + 1;
                int i19 = symbolInfo.f30613d;
                if (i17 % i19 == i19 - 1) {
                    bVar.set(i18, i12, i13 % 2 == 0);
                    i16 += 2;
                } else {
                    i16 = i18;
                }
            }
            int i20 = i12 + 1;
            int i21 = symbolInfo.f30614e;
            if (i13 % i21 == i21 - 1) {
                int i22 = 0;
                for (int i23 = 0; i23 < symbolInfo.getSymbolWidth(); i23++) {
                    bVar.set(i22, i20, true);
                    i22++;
                }
                i12 += 2;
            } else {
                i12 = i20;
            }
        }
        return a(bVar, i10, i11);
    }

    @Override // com.google.zxing.h
    public BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i10, int i11) {
        return encode(str, barcodeFormat, i10, i11, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    @Override // com.google.zxing.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.zxing.common.BitMatrix encode(java.lang.String r8, com.google.zxing.BarcodeFormat r9, int r10, int r11, java.util.Map<com.google.zxing.EncodeHintType, ?> r12) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t3.a.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
    }
}
