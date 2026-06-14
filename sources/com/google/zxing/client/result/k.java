package com.google.zxing.client.result;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends ResultParser {
    private static void m(Collection collection, Collection collection2, String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            collection.add(str);
            collection2.add(null);
        } else {
            collection.add(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            collection2.add(strSubstring.startsWith("via=") ? strSubstring.substring(4) : null);
        }
    }

    @Override // com.google.zxing.client.result.ResultParser
    public q3.i parse(com.google.zxing.f fVar) {
        boolean z10;
        String str;
        String strC = ResultParser.c(fVar);
        String str2 = null;
        if (!strC.startsWith("sms:") && !strC.startsWith("SMS:") && !strC.startsWith("mms:") && !strC.startsWith("MMS:")) {
            return null;
        }
        Map mapJ = ResultParser.j(strC);
        if (mapJ == null || mapJ.isEmpty()) {
            z10 = false;
            str = null;
        } else {
            str2 = (String) mapJ.get("subject");
            str = (String) mapJ.get("body");
            z10 = true;
        }
        int iIndexOf = strC.indexOf(63, 4);
        String strSubstring = (iIndexOf < 0 || !z10) ? strC.substring(4) : strC.substring(4, iIndexOf);
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        int i10 = -1;
        while (true) {
            int i11 = i10 + 1;
            int iIndexOf2 = strSubstring.indexOf(44, i11);
            if (iIndexOf2 <= i10) {
                m(arrayList, arrayList2, strSubstring.substring(i11));
                String[] strArr = ResultParser.f30486e;
                return new q3.i((String[]) arrayList.toArray(strArr), (String[]) arrayList2.toArray(strArr), str2, str);
            }
            m(arrayList, arrayList2, strSubstring.substring(i11, iIndexOf2));
            i10 = iIndexOf2;
        }
    }
}
