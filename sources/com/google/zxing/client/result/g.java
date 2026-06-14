package com.google.zxing.client.result;

import androidx.core.net.MailTo;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends ResultParser {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f30492f = Pattern.compile(",");

    @Override // com.google.zxing.client.result.ResultParser
    public f parse(com.google.zxing.f fVar) {
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        String str;
        String str2;
        String str3;
        String strC = ResultParser.c(fVar);
        if (!strC.startsWith(MailTo.MAILTO_SCHEME) && !strC.startsWith("MAILTO:")) {
            if (h.o(strC)) {
                return new f(strC);
            }
            return null;
        }
        String strSubstring = strC.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            String strL = ResultParser.l(strSubstring);
            String[] strArrSplit = !strL.isEmpty() ? f30492f.split(strL) : null;
            Map mapJ = ResultParser.j(strC);
            if (mapJ != null) {
                if (strArrSplit == null && (str3 = (String) mapJ.get("to")) != null) {
                    strArrSplit = f30492f.split(str3);
                }
                String str4 = (String) mapJ.get("cc");
                String[] strArrSplit2 = str4 != null ? f30492f.split(str4) : null;
                String str5 = (String) mapJ.get("bcc");
                String[] strArrSplit3 = str5 != null ? f30492f.split(str5) : null;
                String str6 = (String) mapJ.get("subject");
                str2 = (String) mapJ.get("body");
                strArr = strArrSplit;
                strArr3 = strArrSplit3;
                strArr2 = strArrSplit2;
                str = str6;
            } else {
                strArr = strArrSplit;
                strArr2 = null;
                strArr3 = null;
                str = null;
                str2 = null;
            }
            return new f(strArr, strArr2, strArr3, str, str2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
