package q3;

import com.google.zxing.client.result.ResultParser;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public com.google.zxing.client.result.m parse(com.google.zxing.f fVar) {
        int iIndexOf;
        String strC = ResultParser.c(fVar);
        if ((strC.startsWith("urlto:") || strC.startsWith("URLTO:")) && (iIndexOf = strC.indexOf(58, 6)) >= 0) {
            return new com.google.zxing.client.result.m(strC.substring(iIndexOf + 1), iIndexOf > 6 ? strC.substring(6, iIndexOf) : null);
        }
        return null;
    }
}
