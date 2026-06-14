package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class gc extends gl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2139 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2140 = 67;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2141 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bh bhVar = new bh(mo6789());
        int i10 = f2139 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2141 = i10 % 128;
        if (i10 % 2 != 0) {
            return bhVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int iResolveSize;
        int size;
        int threadPriority;
        int i10 = f2139 + 9;
        f2141 = i10 % 128;
        if (i10 % 2 == 0) {
            iResolveSize = View.resolveSize(0, 0) + 111;
            size = 69 % View.MeasureSpec.getSize(0);
            threadPriority = 29153 << ((Process.getThreadPriority(0) - 125) << 9);
        } else {
            iResolveSize = View.resolveSize(0, 0) + 51;
            size = 8 - View.MeasureSpec.getSize(0);
            threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 168;
        }
        return m6798("\uffff￬\u0010￼\u0007\u0004\u000f\u0014\ufffe\n\b\uffc9\u0004\r\n\t\u000e\n\u0010\r\ufffe\u0000\uffc9￼\uffff\f\u0010￼\u0007\u0004\u000f\u0014\u000e\uffff\u0006\uffc9\u000e\uffff\u0006\uffc9￤\r\n\t￮\n\u0010\r\ufffe\u0000ￜ", iResolveSize, false, size, threadPriority).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2139 = (f2141 + 35) % 128;
        String strIntern = m6798("\u0001\ufffb￼\t\ufff8\uffff\n\b\ufffb\ufff8\n", 12 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), true, View.MeasureSpec.getMode(0) + 10, 172 - Color.alpha(0)).intern();
        f2141 = (f2139 + 69) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2141 + 79;
        f2139 = i10 % 128;
        if (i10 % 2 == 0) {
            return IronSourceAdQuality.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6798(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f2140);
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
