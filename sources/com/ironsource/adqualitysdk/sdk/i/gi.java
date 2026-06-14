package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import android.view.ViewConfiguration;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;

/* JADX INFO: loaded from: classes7.dex */
public final class gi extends gl {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2172 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2173 = 44053;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2174 = 58853;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2175 = 2619;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2176 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2177 = 27089;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bw bwVar = new bw(mo6789());
        f2176 = (f2172 + 85) % 128;
        return bwVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2176 = (f2172 + 83) % 128;
        String strIntern = m6806("㧚冱뜙鹹䄆蜚㫫ﯓⅾ\udf5d鵜⌵ᰯ㐣碎ꤢ妨엪⊢궐ጘᒊ쎧䄱ꧥ鬰ﲭ⼞ಞ\uf8f1\ue343넆ኙ형ǔ桌쉭媗塢尭ﭕ跻燝찿ꮼ釰暭䳾鈍﹥䭢빭钤챂Ⓘꗁ", (ViewConfiguration.getWindowTouchSlop() >> 8) + 55).intern();
        f2176 = (f2172 + 33) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2172 + 41;
        f2176 = i10 % 128;
        String strIntern = m6806("鵜⌵ᰯ㐣碎ꤢ妨엪⊢궐兂㬰", i10 % 2 != 0 ? View.resolveSizeAndState(0, 1, 1) * 24 : 11 - View.resolveSizeAndState(0, 0, 0)).intern();
        int i11 = f2172 + 63;
        f2176 = i11 % 128;
        if (i11 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2172 + 53) % 128;
        f2176 = i10;
        int i11 = i10 + 19;
        f2172 = i11 % 128;
        if (i11 % 2 != 0) {
            return InneractiveAdManager.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6806(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2174)) ^ ((c11 >>> 5) + f2173)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2177) ^ ((c12 + i12) ^ ((c12 << 4) + f2175))));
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
