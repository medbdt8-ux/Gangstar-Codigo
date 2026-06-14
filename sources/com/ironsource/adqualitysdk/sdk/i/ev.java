package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class ev extends eo {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2008 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2009 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f2010 = -4469007644165108338L;

    public ev(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6763(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2010, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2010));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        f2009 = (f2008 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        String strIntern = m6763("⣷⣚藭\uf7cf茴", (-1) - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
        f2008 = (f2009 + 79) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eo
    /* JADX INFO: renamed from: ﾇ */
    public final Number mo6757(Number number, Number number2) {
        if ((number instanceof Double) || (number2 instanceof Double)) {
            return Double.valueOf(number.doubleValue() - number2.doubleValue());
        }
        if (!(number instanceof Long)) {
            f2009 = (f2008 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            if (!(number2 instanceof Long)) {
                Integer numValueOf = Integer.valueOf(number.intValue() - number2.intValue());
                f2009 = (f2008 + 71) % 128;
                return numValueOf;
            }
        }
        return Long.valueOf(number.longValue() - number2.longValue());
    }
}
