package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.five_corp.ad.FiveAd;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class gm extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2194 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2195;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f2196 = {1190935704, 4674541, -1373977990, 35775963, 1784979576, 1282743902, -1189397345, 442666344, 310550706, 799372696, -1178502384, -208679575, -1396798751, -465196593, 327948885, -1132375128, -141503218, -902116766};

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        br brVar = new br(mo6789());
        f2194 = (f2195 + 77) % 128;
        return brVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int i10 = f2194 + 39;
        f2195 = i10 % 128;
        int[] iArr = {-1918017961, -1657632280, -2083781859, -451212026, 319260405, -2064275843, -1066402639, -1204488210, 1340802895, 2007612990, 927246435, 1123650879};
        return (i10 % 2 != 0 ? m6811(iArr, 46 << TextUtils.getCapsMode("", 1, 1)) : m6811(iArr, 23 - TextUtils.getCapsMode("", 0, 0))).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2194 + 57;
        f2195 = i10 % 128;
        return (i10 % 2 != 0 ? m6811(new int[]{-2083781859, -451212026, 328758510, 1658147299}, 39 - TextUtils.indexOf("", "")) : m6811(new int[]{-2083781859, -451212026, 328758510, 1658147299}, 6 - TextUtils.indexOf("", ""))).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2194 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2195 = i10 % 128;
        if (i10 % 2 == 0) {
            return FiveAd.class;
        }
        int i11 = 81 / 0;
        return FiveAd.class;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6811(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2196.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
