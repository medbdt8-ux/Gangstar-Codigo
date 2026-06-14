package q3;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.result.ResultParser;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ResultParser {
    private static String m(int i10, String str) {
        if (str.charAt(i10) != '(') {
            return null;
        }
        String strSubstring = str.substring(i10 + 1);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strSubstring.length(); i11++) {
            char cCharAt = strSubstring.charAt(i11);
            if (cCharAt == ')') {
                return sb2.toString();
            }
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    private static String n(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = str.substring(i10);
        for (int i11 = 0; i11 < strSubstring.length(); i11++) {
            char cCharAt = strSubstring.charAt(i11);
            if (cCharAt != '(') {
                sb2.append(cCharAt);
            } else {
                if (m(i11, strSubstring) != null) {
                    break;
                }
                sb2.append('(');
            }
        }
        return sb2.toString();
    }

    @Override // com.google.zxing.client.result.ResultParser
    public c parse(com.google.zxing.f fVar) {
        String strN;
        if (fVar.getBarcodeFormat() != BarcodeFormat.RSS_EXPANDED) {
            return null;
        }
        String strC = ResultParser.c(fVar);
        HashMap map = new HashMap();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String strSubstring = null;
        String strSubstring2 = null;
        String strSubstring3 = null;
        String strSubstring4 = null;
        int length = 0;
        while (length < strC.length()) {
            String strM = m(length, strC);
            if (strM == null) {
                return null;
            }
            int length2 = length + strM.length() + 2;
            strN = n(length2, strC);
            length = length2 + strN.length();
            switch (strM) {
                case "00":
                    str2 = strN;
                    continue;
                    break;
                case "01":
                    str = strN;
                    continue;
                    break;
                case "10":
                    str3 = strN;
                    continue;
                    break;
                case "11":
                    str4 = strN;
                    continue;
                    break;
                case "13":
                    str5 = strN;
                    continue;
                    break;
                case "15":
                    str6 = strN;
                    continue;
                    break;
                case "17":
                    str7 = strN;
                    continue;
                    break;
                case "3100":
                case "3101":
                case "3102":
                case "3103":
                case "3104":
                case "3105":
                case "3106":
                case "3107":
                case "3108":
                case "3109":
                    strSubstring = strM.substring(3);
                    str9 = "KG";
                    break;
                case "3200":
                case "3201":
                case "3202":
                case "3203":
                case "3204":
                case "3205":
                case "3206":
                case "3207":
                case "3208":
                case "3209":
                    strSubstring = strM.substring(3);
                    str9 = "LB";
                    break;
                case "3920":
                case "3921":
                case "3922":
                case "3923":
                    strSubstring3 = strM.substring(3);
                    strSubstring2 = strN;
                    continue;
                    break;
                case "3930":
                case "3931":
                case "3932":
                case "3933":
                    if (strN.length() >= 4) {
                        strSubstring2 = strN.substring(3);
                        strSubstring4 = strN.substring(0, 3);
                        strSubstring3 = strM.substring(3);
                        continue;
                        break;
                    } else {
                        return null;
                    }
                    break;
                default:
                    map.put(strM, strN);
                    continue;
                    break;
            }
            str8 = strN;
        }
        return new c(strC, str, str2, str3, str4, str5, str6, str7, str8, str9, strSubstring, strSubstring2, strSubstring3, strSubstring4, map);
    }
}
