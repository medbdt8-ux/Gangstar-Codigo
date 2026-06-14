package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes7.dex */
public final class eu extends em {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2005 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f2006 = 7581883361927453574L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2007 = 1;

    public eu(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6762(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2006, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2006));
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
        f2005 = (f2007 + 1) % 128;
        String strIntern = m6762("⊤⊘蜃ꉱ鳁", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
        f2005 = (f2007 + 109) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6751(int i10) {
        if (i10 < 0) {
            f2007 = (f2005 + 21) % 128;
            return true;
        }
        int i11 = f2005 + 11;
        f2007 = i11 % 128;
        if (i11 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
