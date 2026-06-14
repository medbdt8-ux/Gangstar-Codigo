package q3;

import com.google.zxing.client.result.ResultParser;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public k parse(com.google.zxing.f fVar) {
        String str;
        String strC = ResultParser.c(fVar);
        if (!strC.startsWith("tel:") && !strC.startsWith("TEL:")) {
            return null;
        }
        if (strC.startsWith("TEL:")) {
            str = "tel:" + strC.substring(4);
        } else {
            str = strC;
        }
        int iIndexOf = strC.indexOf(63, 4);
        return new k(iIndexOf < 0 ? strC.substring(4) : strC.substring(4, iIndexOf), str, null);
    }
}
