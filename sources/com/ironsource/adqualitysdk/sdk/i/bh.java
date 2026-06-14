package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bh extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f780 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f781 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f782 = 5586170436919602968L;

    public bh(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5411(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f782, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f782));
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

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﮐ */
    public final boolean mo5392() {
        int i10 = f780;
        int i11 = i10 + 99;
        f781 = i11 % 128;
        boolean z10 = i11 % 2 != 0;
        f781 = (i10 + 43) % 128;
        return z10;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﱟ */
    public final boolean mo5393() {
        f781 = (f780 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return true;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f781 = (f780 + 69) % 128;
        String strIntern = m5411("쑠䜻ᅈ쐥\ue86d᭧伹᙭硌Ⰶஜ", View.resolveSizeAndState(0, 0, 0)).intern();
        int i10 = f780 + 103;
        f781 = i10 % 128;
        if (i10 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        f781 = (f780 + 51) % 128;
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    final Class mo5351(String str) {
        int i10 = (f780 + 55) % 128;
        f781 = i10;
        int i11 = i10 + 85;
        f780 = i11 % 128;
        if (i11 % 2 == 0) {
            return null;
        }
        throw null;
    }
}
