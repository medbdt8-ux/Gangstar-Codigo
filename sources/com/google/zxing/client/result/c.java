package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends a {
    private static String o(String str) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf < 0) {
            return str;
        }
        return str.substring(iIndexOf + 1) + ' ' + str.substring(0, iIndexOf);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public q3.a parse(com.google.zxing.f fVar) {
        String[] strArrM;
        String strC = ResultParser.c(fVar);
        if (!strC.startsWith("MECARD:") || (strArrM = a.m("N:", strC)) == null) {
            return null;
        }
        String strO = o(strArrM[0]);
        String strN = a.n("SOUND:", strC, true);
        String[] strArrM2 = a.m("TEL:", strC);
        String[] strArrM3 = a.m("EMAIL:", strC);
        String strN2 = a.n("NOTE:", strC, false);
        String[] strArrM4 = a.m("ADR:", strC);
        String strN3 = a.n("BDAY:", strC, true);
        return new q3.a(ResultParser.h(strO), null, strN, strArrM2, null, strArrM3, null, null, strN2, strArrM4, null, a.n("ORG:", strC, true), !ResultParser.d(strN3, 8) ? null : strN3, null, a.m("URL:", strC), null);
    }
}
