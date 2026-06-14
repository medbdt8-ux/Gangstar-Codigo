package com.google.zxing.client.result;

import androidx.core.net.MailTo;
import com.google.android.gms.stats.CodePackage;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends ResultParser {
    private static String m(CharSequence charSequence, String str) {
        List listP = o.p(charSequence, str, true, false);
        if (listP == null || listP.isEmpty()) {
            return null;
        }
        return (String) listP.get(0);
    }

    private static String[] n(CharSequence charSequence, String str) {
        List listQ = o.q(charSequence, str, true, false);
        if (listQ == null || listQ.isEmpty()) {
            return null;
        }
        int size = listQ.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (String) ((List) listQ.get(i10)).get(0);
        }
        return strArr;
    }

    private static String o(String str) {
        return str != null ? (str.startsWith(MailTo.MAILTO_SCHEME) || str.startsWith("MAILTO:")) ? str.substring(7) : str : str;
    }

    @Override // com.google.zxing.client.result.ResultParser
    public q3.b parse(com.google.zxing.f fVar) {
        double d10;
        double d11;
        String strC = ResultParser.c(fVar);
        if (strC.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String strM = m("SUMMARY", strC);
        String strM2 = m("DTSTART", strC);
        if (strM2 == null) {
            return null;
        }
        String strM3 = m("DTEND", strC);
        String strM4 = m("DURATION", strC);
        String strM5 = m(CodePackage.LOCATION, strC);
        String strO = o(m("ORGANIZER", strC));
        String[] strArrN = n("ATTENDEE", strC);
        if (strArrN != null) {
            for (int i10 = 0; i10 < strArrN.length; i10++) {
                strArrN[i10] = o(strArrN[i10]);
            }
        }
        String strM6 = m("DESCRIPTION", strC);
        String strM7 = m("GEO", strC);
        if (strM7 == null) {
            d10 = Double.NaN;
            d11 = Double.NaN;
        } else {
            int iIndexOf = strM7.indexOf(59);
            if (iIndexOf < 0) {
                return null;
            }
            try {
                d10 = Double.parseDouble(strM7.substring(0, iIndexOf));
                d11 = Double.parseDouble(strM7.substring(iIndexOf + 1));
            } catch (NumberFormatException | IllegalArgumentException unused) {
                return null;
            }
        }
        return new q3.b(strM, strM2, strM3, strM4, strM5, strO, strArrN, strM6, d10, d11);
    }
}
