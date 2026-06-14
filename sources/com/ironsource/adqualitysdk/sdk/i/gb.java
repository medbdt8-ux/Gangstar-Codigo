package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.applovin.sdk.AppLovinSdk;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class gb extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f2135 = {'c', 'o', 'm', '.', 'a', 'p', 'l', 'v', 'i', 'n', 's', 'd', 'k', 'A', 'L', 'S'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2136 = 4;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2137 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2138 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bj bjVar = new bj(mo6789());
        int i10 = f2137 + 67;
        f2138 = i10 % 128;
        if (i10 % 2 != 0) {
            return bjVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2138 = (f2137 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        String strIntern = m6797("\u0001\u0002\u0003\u0000\u0005\u0006\u0006\u0007\u0003\u0005\t\n\u0002\u000b\b\u000f\u0001\u000fÑÑ\r\u0002\u0004\u000b\u000b\r\b\u000f", 28 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (byte) (96 - MotionEvent.axisFromString(""))).intern();
        int i10 = f2137 + 5;
        f2138 = i10 % 128;
        if (i10 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        String strM6797;
        int i10 = f2138 + 13;
        f2137 = i10 % 128;
        if (i10 % 2 != 0) {
            TextUtils.getOffsetBefore("", 0);
            strM6797 = m6797("\u0005\u0006\u0006\u0007\u0003\u0005\t\n", 0, (byte) (47 << View.resolveSize(0, 1)));
        } else {
            strM6797 = m6797("\u0005\u0006\u0006\u0007\u0003\u0005\t\n", 8 - TextUtils.getOffsetBefore("", 0), (byte) (View.resolveSize(0, 0) + 65));
        }
        String strIntern = strM6797.intern();
        int i11 = f2138 + 57;
        f2137 = i11 % 128;
        if (i11 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2137;
        int i11 = i10 + 85;
        f2138 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 98 / 0;
        }
        f2138 = (i10 + 53) % 128;
        return AppLovinSdk.class;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6797(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f2135;
                char c10 = f2136;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
