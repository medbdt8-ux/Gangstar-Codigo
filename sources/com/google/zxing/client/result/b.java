package com.google.zxing.client.result;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ResultParser {
    private static String[] m(String str, String str2) {
        ArrayList arrayList = null;
        for (int i10 = 1; i10 <= 3; i10++) {
            String strG = ResultParser.g(str + i10 + ':', str2, '\r', true);
            if (strG == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(3);
            }
            arrayList.add(strG);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(ResultParser.f30486e);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public q3.a parse(com.google.zxing.f fVar) {
        String strC = ResultParser.c(fVar);
        if (!strC.contains("MEMORY") || !strC.contains("\r\n")) {
            return null;
        }
        String strG = ResultParser.g("NAME1:", strC, '\r', true);
        String strG2 = ResultParser.g("NAME2:", strC, '\r', true);
        String[] strArrM = m("TEL", strC);
        String[] strArrM2 = m("MAIL", strC);
        String strG3 = ResultParser.g("MEMORY:", strC, '\r', false);
        String strG4 = ResultParser.g("ADD:", strC, '\r', true);
        return new q3.a(ResultParser.h(strG), null, strG2, strArrM, null, strArrM2, null, null, strG3, strG4 != null ? new String[]{strG4} : null, null, null, null, null, null, null);
    }
}
