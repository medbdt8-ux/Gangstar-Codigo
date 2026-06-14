package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class fj extends fo {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2048 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2049 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2050 = 7666803880783220377L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6771(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2050, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2050));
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

    public final String toString() {
        int i10 = f2048 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2049 = i10 % 128;
        String strIntern = (i10 % 2 != 0 ? m6771("䏋䎩밇㋬㮒⛅仠\ue54a秄飯", 0 % Color.green(0)) : m6771("䏋䎩밇㋬㮒⛅仠\ue54a秄飯", 1 - Color.green(0))).intern();
        f2048 = (f2049 + 73) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final dq mo6772(ds dsVar, cq cqVar) {
        dq dqVar = new dq(null);
        dqVar.m6626();
        f2049 = (f2048 + 77) % 128;
        return dqVar;
    }
}
