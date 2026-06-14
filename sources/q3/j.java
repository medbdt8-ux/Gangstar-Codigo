package q3;

import com.google.zxing.client.result.ResultParser;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public i parse(com.google.zxing.f fVar) {
        String strSubstring;
        String strC = ResultParser.c(fVar);
        if (!strC.startsWith("smsto:") && !strC.startsWith("SMSTO:") && !strC.startsWith("mmsto:") && !strC.startsWith("MMSTO:")) {
            return null;
        }
        String strSubstring2 = strC.substring(6);
        int iIndexOf = strSubstring2.indexOf(58);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring2.substring(iIndexOf + 1);
            strSubstring2 = strSubstring2.substring(0, iIndexOf);
        } else {
            strSubstring = null;
        }
        return new i(strSubstring2, (String) null, (String) null, strSubstring);
    }
}
