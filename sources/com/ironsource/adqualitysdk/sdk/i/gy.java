package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import com.yandex.mobile.ads.common.MobileAds;

/* JADX INFO: loaded from: classes7.dex */
public final class gy extends gl {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2245 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2246 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2247 = 62;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        cj cjVar = new cj(mo6789());
        int i10 = f2246 + 79;
        f2245 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 69 / 0;
        }
        return cjVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2246 = (f2245 + 7) % 128;
        String strIntern = m6824("\u0019\u0001\u000e\u0004\u0005\u0018ￎ\r\u000f\u0002\t\f\u0005ￎ\u0001\u0004\u0013ￎ\u0003\u000f\r\r\u000f\u000eￎ￭\u000f\u0002\t\f\u0005￡\u0004\u0013\u0003\u000f\rￎ", 38 - ExpandableListView.getPackedPositionGroup(0L), false, 34 - (Process.myTid() >> 22), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 158).intern();
        int i10 = f2245 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2246 = i10 % 128;
        if (i10 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2245 = (f2246 + 3) % 128;
        String strIntern = m6824("\ufff9\ufff8\u0002\ufff5\r\f", 6 - TextUtils.getTrimmedLength(""), true, 5 - View.MeasureSpec.makeMeasureSpec(0, 0), 170 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern();
        f2245 = (f2246 + 9) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2245 + 83) % 128;
        f2246 = i10;
        int i11 = i10 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2245 = i11 % 128;
        if (i11 % 2 == 0) {
            return MobileAds.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6824(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f2247);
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
