package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.facebook.ads.AdSettings;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public final class gg extends gl {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2155 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2156 = 51043;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2157 = 36265;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2158 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f2159 = 54618;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2160 = 29575;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bo boVar = new bo(mo6789());
        int i10 = f2155 + 43;
        f2158 = i10 % 128;
        if (i10 % 2 == 0) {
            return boVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int i10 = f2155 + 11;
        f2158 = i10 % 128;
        int i11 = i10 % 2;
        long zoomControlsTimeout = ViewConfiguration.getZoomControlsTimeout();
        String strIntern = m6802("\udff0瞻ឈ孁䴰\udcdf物㟂㚧벋鳙푹꾵\udcadꕙꀱᚭ\uf13a䓫믽鄞⬓쯅\ue002橩㊰\uec61刴", i11 != 0 ? 50 << (zoomControlsTimeout > 0L ? 1 : (zoomControlsTimeout == 0L ? 0 : -1)) : 28 - (zoomControlsTimeout > 0L ? 1 : (zoomControlsTimeout == 0L ? 0 : -1))).intern();
        int i12 = f2155 + 13;
        f2158 = i12 % 128;
        if (i12 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2155 + 33;
        f2158 = i10 % 128;
        String strIntern = m6802("䴰\udcdf物㟂㚧벋鳙푹", i10 % 2 != 0 ? 112 << TextUtils.indexOf("", "") : 8 - TextUtils.indexOf("", "")).intern();
        f2158 = (f2155 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2155;
        int i11 = i10 + 5;
        f2158 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        f2158 = (i10 + 45) % 128;
        return AdSettings.class;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6802(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2157)) ^ ((c11 >>> 5) + f2156)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2160) ^ ((c12 + i12) ^ ((c12 << 4) + f2159))));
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
