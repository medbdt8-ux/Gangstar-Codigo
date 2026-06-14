package q3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.result.ResultParser;
import com.google.zxing.oned.UPCEReader;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public g parse(com.google.zxing.f fVar) {
        BarcodeFormat barcodeFormat = fVar.getBarcodeFormat();
        if (barcodeFormat != BarcodeFormat.UPC_A && barcodeFormat != BarcodeFormat.UPC_E && barcodeFormat != BarcodeFormat.EAN_8 && barcodeFormat != BarcodeFormat.EAN_13) {
            return null;
        }
        String strC = ResultParser.c(fVar);
        if (ResultParser.d(strC, strC.length())) {
            return new g(strC, (barcodeFormat == BarcodeFormat.UPC_E && strC.length() == 8) ? UPCEReader.convertUPCEtoUPCA(strC) : strC);
        }
        return null;
    }
}
