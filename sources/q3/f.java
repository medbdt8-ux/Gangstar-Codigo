package q3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.result.ResultParser;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public e parse(com.google.zxing.f fVar) {
        if (fVar.getBarcodeFormat() != BarcodeFormat.EAN_13) {
            return null;
        }
        String strC = ResultParser.c(fVar);
        if (strC.length() != 13) {
            return null;
        }
        if (strC.startsWith("978") || strC.startsWith("979")) {
            return new e(strC);
        }
        return null;
    }
}
