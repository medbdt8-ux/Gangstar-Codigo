package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.hyprmx.android.sdk.placement.PlacementType;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class gk extends gl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2184 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2185;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f2183 = {582, 3202, 8152, 11859, 14701, 19380, 23269, 25903, 29704, 34645, 37339, 41180, 45867, 49769, 52391, 57330, 61132, 63753, 2075, 6798, 9697, 13350, 18235, 20909, 24713, 29644, 33302, 36184, 40872, 44776, 47419, 51305, 56075, 58813, 62681, 1820, 5734, 8360, 13304, 16952, 19723, 23641, 28321, 31172, 34869, 39784, 415, 3910, 7191, 11741, 15034, 18535};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2186 = 3017364102436490952L;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bp bpVar = new bp(mo6789());
        int i10 = f2184 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2185 = i10 % 128;
        if (i10 % 2 == 0) {
            return bpVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2185 = (f2184 + 37) % 128;
        String strIntern = m6808(TextUtils.lastIndexOf("", '0') + 1, (char) (549 - View.resolveSizeAndState(0, 0, 0)), 46 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        f2184 = (f2185 + 31) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2184 = (f2185 + 91) % 128;
        String strIntern = m6808(46 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (503 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 7).intern();
        f2185 = (f2184 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2184 + 35) % 128;
        f2185 = i10;
        f2184 = (i10 + 91) % 128;
        return PlacementType.class;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6808(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2183[i10 + i12]) ^ (((long) i12) * f2186)) ^ ((long) c10));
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
