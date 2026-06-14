package com.google.zxing.client.result;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends a {
    private static String o(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + ' ' + str2;
    }

    private static String[] p(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList(3);
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (str3 != null) {
            arrayList.add(str3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[size]);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public q3.a parse(com.google.zxing.f fVar) {
        String strC = ResultParser.c(fVar);
        if (!strC.startsWith("BIZCARD:")) {
            return null;
        }
        String strO = o(a.n("N:", strC, true), a.n("X:", strC, true));
        String strN = a.n("T:", strC, true);
        String strN2 = a.n("C:", strC, true);
        return new q3.a(ResultParser.h(strO), null, null, p(a.n("B:", strC, true), a.n("M:", strC, true), a.n("F:", strC, true)), null, ResultParser.h(a.n("E:", strC, true)), null, null, null, a.m("A:", strC), null, strN2, null, strN, null, null);
    }
}
