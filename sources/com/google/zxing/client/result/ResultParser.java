package com.google.zxing.client.result;

import com.ironsource.C3411b4;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ResultParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ResultParser[] f30482a = {new e(), new c(), new h(), new b(), new o(), new d(), new p(), new g(), new l(), new q3.l(), new k(), new q3.j(), new j(), new r(), new q3.n(), new n(), new q3.f(), new q3.h(), new q3.d(), new q()};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f30483b = Pattern.compile("\\d+");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f30484c = Pattern.compile(C3411b4.j.f36698c);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f30485d = Pattern.compile(C3411b4.j.f36696b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String[] f30486e = new String[0];

    private static void a(CharSequence charSequence, Map map) {
        String[] strArrSplit = f30485d.split(charSequence, 2);
        if (strArrSplit.length == 2) {
            try {
                map.put(strArrSplit[0], l(strArrSplit[1]));
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    private static int b(CharSequence charSequence, int i10) {
        int i11 = 0;
        for (int i12 = i10 - 1; i12 >= 0 && charSequence.charAt(i12) == '\\'; i12--) {
            i11++;
        }
        return i11;
    }

    protected static String c(com.google.zxing.f fVar) {
        String text = fVar.getText();
        return text.startsWith("\ufeff") ? text.substring(1) : text;
    }

    protected static boolean d(CharSequence charSequence, int i10) {
        return charSequence != null && i10 > 0 && i10 == charSequence.length() && f30483b.matcher(charSequence).matches();
    }

    protected static boolean e(CharSequence charSequence, int i10, int i11) {
        int i12;
        return charSequence != null && i11 > 0 && charSequence.length() >= (i12 = i11 + i10) && f30483b.matcher(charSequence.subSequence(i10, i12)).matches();
    }

    static String[] f(String str, String str2, char c10, boolean z10) {
        int length = str2.length();
        ArrayList arrayList = null;
        int i10 = 0;
        while (i10 < length) {
            int iIndexOf = str2.indexOf(str, i10);
            if (iIndexOf < 0) {
                break;
            }
            int length2 = iIndexOf + str.length();
            boolean z11 = true;
            ArrayList arrayList2 = arrayList;
            int length3 = length2;
            while (z11) {
                int iIndexOf2 = str2.indexOf(c10, length3);
                if (iIndexOf2 < 0) {
                    length3 = str2.length();
                } else if (b(str2, iIndexOf2) % 2 != 0) {
                    length3 = iIndexOf2 + 1;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(3);
                    }
                    String strK = k(str2.substring(length2, iIndexOf2));
                    if (z10) {
                        strK = strK.trim();
                    }
                    if (!strK.isEmpty()) {
                        arrayList2.add(strK);
                    }
                    length3 = iIndexOf2 + 1;
                }
                z11 = false;
            }
            i10 = length3;
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(f30486e);
    }

    static String g(String str, String str2, char c10, boolean z10) {
        String[] strArrF = f(str, str2, c10, z10);
        if (strArrF == null) {
            return null;
        }
        return strArrF[0];
    }

    protected static String[] h(String str) {
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    protected static int i(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'a' && c10 <= 'f') {
            return c10 - 'W';
        }
        if (c10 < 'A' || c10 > 'F') {
            return -1;
        }
        return c10 - '7';
    }

    static Map j(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0) {
            return null;
        }
        HashMap map = new HashMap(3);
        for (String str2 : f30484c.split(str.substring(iIndexOf + 1))) {
            a(str2, map);
        }
        return map;
    }

    protected static String k(String str) {
        int iIndexOf = str.indexOf(92);
        if (iIndexOf < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length - 1);
        sb2.append(str.toCharArray(), 0, iIndexOf);
        boolean z10 = false;
        while (iIndexOf < length) {
            char cCharAt = str.charAt(iIndexOf);
            if (z10 || cCharAt != '\\') {
                sb2.append(cCharAt);
                z10 = false;
            } else {
                z10 = true;
            }
            iIndexOf++;
        }
        return sb2.toString();
    }

    static String l(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static ParsedResult parseResult(com.google.zxing.f fVar) {
        for (ResultParser resultParser : f30482a) {
            ParsedResult parsedResult = resultParser.parse(fVar);
            if (parsedResult != null) {
                return parsedResult;
            }
        }
        return new q3.m(fVar.getText(), null);
    }

    public abstract ParsedResult parse(com.google.zxing.f fVar);
}
