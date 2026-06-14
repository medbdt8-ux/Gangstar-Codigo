package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.smaato.sdk.core.SmaatoSdk;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class gu extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2235 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2236 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2237 = 132;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        ca caVar = new ca(mo6789());
        int i10 = f2235 + 79;
        f2236 = i10 % 128;
        if (i10 % 2 != 0) {
            return caVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int i10 = f2236 + 31;
        f2235 = i10 % 128;
        String strIntern = (i10 % 2 != 0 ? m6821("ￎ\u0003\u000f\u0012\u0005ￎ\ufff3\r\u0001\u0001\u0014\u000f\ufff3\u0004\u000b\u0003\u000f\rￎ\u0013\r\u0001\u0001\u0014\u000fￎ\u0013\u0004\u000b", 70 >>> (ViewConfiguration.getMaximumDrawingCacheSize() % 37), true, 44 >>> Color.red(1), View.MeasureSpec.getSize(0) + 19945) : m6821("ￎ\u0003\u000f\u0012\u0005ￎ\ufff3\r\u0001\u0001\u0014\u000f\ufff3\u0004\u000b\u0003\u000f\rￎ\u0013\r\u0001\u0001\u0014\u000fￎ\u0013\u0004\u000b", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 29, false, Color.red(0) + 15, View.MeasureSpec.getSize(0) + 228)).intern();
        int i11 = f2236 + 73;
        f2235 = i11 % 128;
        if (i11 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2236 = (f2235 + 85) % 128;
        String strIntern = m6821("\ufff6\u0002\b\u0004\t\ufff6", 6 - (Process.myPid() >> 22), true, 3 - TextUtils.indexOf("", "", 0), TextUtils.indexOf((CharSequence) "", '0') + 240).intern();
        int i10 = f2235 + 41;
        f2236 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 55 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2235 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2236 = i10 % 128;
        if (i10 % 2 != 0) {
            return SmaatoSdk.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6821(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f2237);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
