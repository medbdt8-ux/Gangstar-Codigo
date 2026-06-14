package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class fw extends gl {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2110 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2112 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f2109 = {48237, 39098, 62933, 53937, 12043, 1083, 24899, 48541, 39589, 63442, 52469, 10517, 1577, 25460, 49114, 38074, 61914, 52980, 11037, '.', 23934, 47504, 38568, 62426, 51445, 9481, 603, 24377, 48009, 37029, 60879, 51877, 10023, 31815, 22903, 46481, 37521, 61382, 50425, 8481, 32341, 23416, 47009, 36003, 59899, 50692, 9013, 30807, 21879, 45457, 36529, 36704, 43966, 50886, 57827, 7173, 14119, 21073, 36505, 43453, 50387, 65515, 6686, 13606, 20586, 35981};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f2111 = -2283986241463900965L;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        be beVar = new be(mo6789());
        int i10 = f2112 + 41;
        f2110 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 11 / 0;
        }
        return beVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int tapTimeout;
        char cRed;
        int scrollBarSize;
        int i10 = f2112 + 67;
        f2110 = i10 % 128;
        if (i10 % 2 != 0) {
            tapTimeout = ViewConfiguration.getTapTimeout() >> 29;
            cRed = (char) (48142 - Color.red(1));
            scrollBarSize = 8 >>> (ViewConfiguration.getScrollBarSize() + 29);
        } else {
            tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
            cRed = (char) (Color.red(0) + 48142);
            scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 51;
        }
        String strIntern = m6793(tapTimeout, cRed, scrollBarSize).intern();
        f2112 = (f2110 + 15) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int mode;
        char maximumDrawingCacheSize;
        int iResolveOpacity;
        int i10 = f2110 + 81;
        f2112 = i10 % 128;
        if (i10 % 2 == 0) {
            mode = 101 % View.MeasureSpec.getMode(0);
            maximumDrawingCacheSize = (char) (36609 / (ViewConfiguration.getMaximumDrawingCacheSize() / Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
            iResolveOpacity = Drawable.resolveOpacity(1, 0) + 102;
        } else {
            mode = 51 - View.MeasureSpec.getMode(0);
            maximumDrawingCacheSize = (char) (36609 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
            iResolveOpacity = 15 - Drawable.resolveOpacity(0, 0);
        }
        String strIntern = m6793(mode, maximumDrawingCacheSize, iResolveOpacity).intern();
        f2112 = (f2110 + 73) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2112 + 3;
        int i11 = i10 % 128;
        f2110 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        int i12 = i11 + 109;
        f2112 = i12 % 128;
        if (i12 % 2 != 0) {
            return IronSourceAdQuality.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6793(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2109[i10 + i12]) ^ (((long) i12) * f2111)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
