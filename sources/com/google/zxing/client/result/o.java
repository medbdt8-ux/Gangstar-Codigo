package com.google.zxing.client.result;

import com.facebook.share.internal.ShareConstants;
import com.ironsource.C3411b4;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends ResultParser {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f30505f = Pattern.compile("BEGIN:VCARD", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f30506g = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f30507h = Pattern.compile("\r\n[ \t]");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f30508i = Pattern.compile("\\\\[nN]");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f30509j = Pattern.compile("\\\\([,;\\\\])");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f30510k = Pattern.compile(C3411b4.j.f36696b);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f30511l = Pattern.compile(";");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f30512m = Pattern.compile("(?<!\\\\);+");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f30513n = Pattern.compile(",");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f30514o = Pattern.compile("[;,]");

    private static String m(CharSequence charSequence, String str) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt2 = charSequence.charAt(i10);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    s(byteArrayOutputStream, str, sb2);
                    sb2.append(cCharAt2);
                } else if (i10 < length - 2 && (cCharAt = charSequence.charAt(i10 + 1)) != '\r' && cCharAt != '\n') {
                    i10 += 2;
                    char cCharAt3 = charSequence.charAt(i10);
                    int i11 = ResultParser.i(cCharAt);
                    int i12 = ResultParser.i(cCharAt3);
                    if (i11 >= 0 && i12 >= 0) {
                        byteArrayOutputStream.write((i11 << 4) + i12);
                    }
                }
            }
            i10++;
        }
        s(byteArrayOutputStream, str, sb2);
        return sb2.toString();
    }

    private static void n(Iterable iterable) {
        int iIndexOf;
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                String str = (String) list.get(0);
                String[] strArr = new String[5];
                int i10 = 0;
                int i11 = 0;
                while (i10 < 4 && (iIndexOf = str.indexOf(59, i11)) >= 0) {
                    strArr[i10] = str.substring(i11, iIndexOf);
                    i10++;
                    i11 = iIndexOf + 1;
                }
                strArr[i10] = str.substring(i11);
                StringBuilder sb2 = new StringBuilder(100);
                r(strArr, 3, sb2);
                r(strArr, 1, sb2);
                r(strArr, 2, sb2);
                r(strArr, 0, sb2);
                r(strArr, 4, sb2);
                list.set(0, sb2.toString().trim());
            }
        }
    }

    private static boolean o(CharSequence charSequence) {
        return charSequence == null || f30506g.matcher(charSequence).matches();
    }

    static List p(CharSequence charSequence, String str, boolean z10, boolean z11) {
        List listQ = q(charSequence, str, z10, z11);
        if (listQ == null || listQ.isEmpty()) {
            return null;
        }
        return (List) listQ.get(0);
    }

    static List q(CharSequence charSequence, String str, boolean z10, boolean z11) {
        ArrayList arrayList;
        int i10;
        String str2;
        String str3;
        int iIndexOf;
        int i11;
        int i12;
        String strReplaceAll;
        int length = str.length();
        int i13 = 0;
        int i14 = 0;
        ArrayList arrayList2 = null;
        while (i14 < length) {
            int i15 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:]*))?:", 2).matcher(str);
            if (i14 > 0) {
                i14--;
            }
            if (!matcher.find(i14)) {
                break;
            }
            int iEnd = matcher.end(i13);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                String[] strArrSplit = f30511l.split(strGroup);
                int length2 = strArrSplit.length;
                int i16 = i13;
                i10 = i16;
                arrayList = null;
                str2 = null;
                str3 = null;
                while (i16 < length2) {
                    String str4 = strArrSplit[i16];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str4);
                    String[] strArrSplit2 = f30510k.split(str4, i15);
                    if (strArrSplit2.length > 1) {
                        String str5 = strArrSplit2[0];
                        String str6 = strArrSplit2[1];
                        if ("ENCODING".equalsIgnoreCase(str5) && "QUOTED-PRINTABLE".equalsIgnoreCase(str6)) {
                            i10 = 1;
                        } else if ("CHARSET".equalsIgnoreCase(str5)) {
                            str2 = str6;
                        } else if ("VALUE".equalsIgnoreCase(str5)) {
                            str3 = str6;
                        }
                    }
                    i16++;
                    i15 = 2;
                }
            } else {
                arrayList = null;
                i10 = 0;
                str2 = null;
                str3 = null;
            }
            int i17 = iEnd;
            while (true) {
                iIndexOf = str.indexOf(10, i17);
                if (iIndexOf < 0) {
                    break;
                }
                if (iIndexOf < str.length() - 1) {
                    int i18 = iIndexOf + 1;
                    if (str.charAt(i18) == ' ' || str.charAt(i18) == '\t') {
                        i17 = iIndexOf + 2;
                    }
                }
                if (i10 == 0 || ((iIndexOf < 1 || str.charAt(iIndexOf - 1) != '=') && (iIndexOf < 2 || str.charAt(iIndexOf - 2) != '='))) {
                    break;
                }
                i17 = iIndexOf + 1;
            }
            if (iIndexOf < 0) {
                i12 = length;
                i11 = 0;
            } else if (iIndexOf <= iEnd) {
                i11 = 0;
                i12 = iIndexOf + 1;
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                if (iIndexOf >= 1 && str.charAt(iIndexOf - 1) == '\r') {
                    iIndexOf--;
                }
                String strSubstring = str.substring(iEnd, iIndexOf);
                if (z10) {
                    strSubstring = strSubstring.trim();
                }
                if (i10 != 0) {
                    strReplaceAll = m(strSubstring, str2);
                    if (z11) {
                        strReplaceAll = f30512m.matcher(strReplaceAll).replaceAll("\n").trim();
                    }
                } else {
                    if (z11) {
                        strSubstring = f30512m.matcher(strSubstring).replaceAll("\n").trim();
                    }
                    strReplaceAll = f30509j.matcher(f30508i.matcher(f30507h.matcher(strSubstring).replaceAll("")).replaceAll("\n")).replaceAll("$1");
                }
                if (ShareConstants.MEDIA_URI.equals(str3)) {
                    try {
                        strReplaceAll = URI.create(strReplaceAll).getSchemeSpecificPart();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                if (arrayList == null) {
                    ArrayList arrayList3 = new ArrayList(1);
                    arrayList3.add(strReplaceAll);
                    arrayList2.add(arrayList3);
                    i11 = 0;
                    i12 = iIndexOf + 1;
                } else {
                    i11 = 0;
                    arrayList.add(0, strReplaceAll);
                    arrayList2.add(arrayList);
                    i12 = iIndexOf + 1;
                }
            }
            i13 = i11;
            i14 = i12;
        }
        return arrayList2;
    }

    private static void r(String[] strArr, int i10, StringBuilder sb2) {
        String str = strArr[i10];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append(' ');
        }
        sb2.append(strArr[i10]);
    }

    private static void s(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb2) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb2.append(str2);
        }
    }

    private static String t(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    private static String[] u(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) ((List) it.next()).get(0);
            if (str != null && !str.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(ResultParser.f30486e);
    }

    private static String[] v(Collection collection) {
        String strSubstring;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            String str = (String) list.get(0);
            if (str != null && !str.isEmpty()) {
                int i10 = 1;
                while (true) {
                    if (i10 >= list.size()) {
                        strSubstring = null;
                        break;
                    }
                    strSubstring = (String) list.get(i10);
                    int iIndexOf = strSubstring.indexOf(61);
                    if (iIndexOf < 0) {
                        break;
                    }
                    if ("TYPE".equalsIgnoreCase(strSubstring.substring(0, iIndexOf))) {
                        strSubstring = strSubstring.substring(iIndexOf + 1);
                        break;
                    }
                    i10++;
                }
                arrayList.add(strSubstring);
            }
        }
        return (String[]) arrayList.toArray(ResultParser.f30486e);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public q3.a parse(com.google.zxing.f fVar) {
        String strC = ResultParser.c(fVar);
        Matcher matcher = f30505f.matcher(strC);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        List listQ = q("FN", strC, true, false);
        if (listQ == null) {
            listQ = q("N", strC, true, false);
            n(listQ);
        }
        List listP = p("NICKNAME", strC, true, false);
        String[] strArrSplit = listP == null ? null : f30513n.split((CharSequence) listP.get(0));
        List listQ2 = q("TEL", strC, true, false);
        List listQ3 = q("EMAIL", strC, true, false);
        List listP2 = p("NOTE", strC, false, false);
        List listQ4 = q("ADR", strC, true, true);
        List listP3 = p("ORG", strC, true, true);
        List listP4 = p("BDAY", strC, true, false);
        List list = (listP4 == null || o((CharSequence) listP4.get(0))) ? listP4 : null;
        List listP5 = p("TITLE", strC, true, false);
        List listQ5 = q("URL", strC, true, false);
        List listP6 = p("IMPP", strC, true, false);
        List listP7 = p("GEO", strC, true, false);
        String[] strArrSplit2 = listP7 == null ? null : f30514o.split((CharSequence) listP7.get(0));
        return new q3.a(u(listQ), strArrSplit, null, u(listQ2), v(listQ2), u(listQ3), v(listQ3), t(listP6), t(listP2), u(listQ4), v(listQ4), t(listP3), t(list), t(listP5), u(listQ5), (strArrSplit2 == null || strArrSplit2.length == 2) ? strArrSplit2 : null);
    }
}
