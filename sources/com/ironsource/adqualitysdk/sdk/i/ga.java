package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class ga extends gl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2132 = 90;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2133 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2134;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bd bdVar = new bd(mo6789());
        int i10 = f2134 + 57;
        f2133 = i10 % 128;
        if (i10 % 2 != 0) {
            return bdVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int i10 = f2133 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2134 = i10 % 128;
        return (i10 % 2 != 0 ? m6796("\u0010￼\u0007\u0004\u000f\u0014\ufffe\n\b\uffc9\u0004\r\n\t\u000e\n\u0010\r\ufffe\u0000\uffc9￼\uffff\f\u0010￼\u0007\u0004\u000f\u0014\u000e\uffff\u0006\uffc9\u000e\uffff\u0006\uffc9￤\r\n\t￮\n\u0010\r\ufffe\u0000ￜ\uffff￬", 43 % Color.alpha(1), false, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE >>> (SystemClock.elapsedRealtime() > 1L ? 1 : (SystemClock.elapsedRealtime() == 1L ? 0 : -1)), 29646 % (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))) : m6796("\u0010￼\u0007\u0004\u000f\u0014\ufffe\n\b\uffc9\u0004\r\n\t\u000e\n\u0010\r\ufffe\u0000\uffc9￼\uffff\f\u0010￼\u0007\u0004\u000f\u0014\u000e\uffff\u0006\uffc9\u000e\uffff\u0006\uffc9￤\r\n\t￮\n\u0010\r\ufffe\u0000ￜ\uffff￬", Color.alpha(0) + 51, false, 7 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 192 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2133 = (f2134 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        String strIntern = m6796("\u0007\ufffa\ufff9\ufff6\ufff9\u0006\n\ufff6\u0001\ufffe\t\u000e\b�\ufff6", 14 - ImageFormat.getBitsPerPixel(0), false, TextUtils.getOffsetAfter("", 0) + 3, KeyEvent.getDeadChar(0, 0) + 197).intern();
        f2134 = (f2133 + 9) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2133 + 51) % 128;
        f2134 = i10;
        int i11 = i10 + 65;
        f2133 = i11 % 128;
        if (i11 % 2 != 0) {
            return IronSourceAdQuality.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6796(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f2132);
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
