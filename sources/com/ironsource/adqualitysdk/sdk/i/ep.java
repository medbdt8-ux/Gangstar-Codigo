package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;

/* JADX INFO: loaded from: classes7.dex */
public final class ep extends eo {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1988 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f1989 = 11425;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1990 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1991 = 18969;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f1992 = 59739;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f1993 = 10541;

    public ep(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        int i10 = f1988 + 89;
        f1990 = i10 % 128;
        String strIntern = m6758("\ud809屌", -ImageFormat.getBitsPerPixel(i10 % 2 != 0 ? 1 : 0)).intern();
        int i11 = f1988 + 21;
        f1990 = i11 % 128;
        if (i11 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eo
    /* JADX INFO: renamed from: ﾇ */
    public final Number mo6757(Number number, Number number2) {
        if (!(number instanceof Double)) {
            int i10 = f1990 + 83;
            int i11 = i10 % 128;
            f1988 = i11;
            if (i10 % 2 == 0) {
                boolean z10 = number2 instanceof Double;
                throw null;
            }
            if (!(number2 instanceof Double)) {
                if (!(number instanceof Long)) {
                    int i12 = i11 + 89;
                    f1990 = i12 % 128;
                    if (i12 % 2 != 0) {
                        boolean z11 = number2 instanceof Long;
                        throw null;
                    }
                    if (!(number2 instanceof Long)) {
                        return Integer.valueOf(number.intValue() / number2.intValue());
                    }
                }
                Long lValueOf = Long.valueOf(number.longValue() / number2.longValue());
                int i13 = f1988 + 11;
                f1990 = i13 % 128;
                if (i13 % 2 == 0) {
                    return lValueOf;
                }
                throw null;
            }
        }
        return Double.valueOf(number.doubleValue() / number2.doubleValue());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6758(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1989)) ^ ((c11 >>> 5) + f1991)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1993) ^ ((c12 + i12) ^ ((c12 << 4) + f1992))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
