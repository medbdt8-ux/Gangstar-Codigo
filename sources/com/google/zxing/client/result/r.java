package com.google.zxing.client.result;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public q3.p parse(com.google.zxing.f fVar) {
        String strSubstring;
        String strG;
        String str;
        boolean z10;
        String strC = ResultParser.c(fVar);
        if (!strC.startsWith("WIFI:") || (strG = ResultParser.g("S:", (strSubstring = strC.substring(5)), ';', false)) == null || strG.isEmpty()) {
            return null;
        }
        String strG2 = ResultParser.g("P:", strSubstring, ';', false);
        String strG3 = ResultParser.g("T:", strSubstring, ';', false);
        if (strG3 == null) {
            strG3 = "nopass";
        }
        String str2 = strG3;
        String strG4 = ResultParser.g("PH2:", strSubstring, ';', false);
        String strG5 = ResultParser.g("H:", strSubstring, ';', false);
        if (strG5 == null) {
            str = strG4;
        } else {
            if (strG4 != null || "true".equalsIgnoreCase(strG5) || TJAdUnitConstants.String.FALSE.equalsIgnoreCase(strG5)) {
                str = strG4;
                z10 = Boolean.parseBoolean(strG5);
                return new q3.p(str2, strG, strG2, z10, ResultParser.g("I:", strSubstring, ';', false), ResultParser.g("A:", strSubstring, ';', false), ResultParser.g("E:", strSubstring, ';', false), str);
            }
            str = strG5;
        }
        z10 = false;
        return new q3.p(str2, strG, strG2, z10, ResultParser.g("I:", strSubstring, ';', false), ResultParser.g("A:", strSubstring, ';', false), ResultParser.g("E:", strSubstring, ';', false), str);
    }
}
