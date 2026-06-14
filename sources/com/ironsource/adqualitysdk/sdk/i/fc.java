package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;

/* JADX INFO: loaded from: classes7.dex */
public final class fc extends eb {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2037 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2038 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2039 = 28274;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2040 = 44226;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f2041 = 41769;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2042 = 10919;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb f2043;

    public fc(eb ebVar, dm dmVar) {
        super(dmVar);
        this.f2043 = ebVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6769(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2039)) ^ ((c11 >>> 5) + f2041)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2040) ^ ((c12 + i12) ^ ((c12 << 4) + f2042))));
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

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6769("㑆⽃", 1 - Color.red(0)).intern());
        sb2.append(this.f2043);
        String string = sb2.toString();
        f2038 = (f2037 + 49) % 128;
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        return new dq(Boolean.valueOf(!this.f2043.m6731(dsVar, cqVar).m6631()));
    }
}
