package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class dk extends cy implements ck {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f1754 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f1756 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f1758 = 50062;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char f1759 = 16630;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f1760 = 31617;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f1761 = 32608;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f1763;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f1764;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f1767;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static char[] f1755 = {56387, 26942, 46752, 64536, 2459, 22291, 40185, 10866, 30696, 48413, 46867, 624, 56830, 38770, 25297, 15437, 63415, 16690, 7356, 54808, 41366, 31529, 13945, 33253, 23409, 5844, 57410, 48078, 29972, 49326, 39465, 21916, 55042, 25205, 48635, 63351, 724, 23624, 38834, 8503, 31929, 46621, 49555, 6956, 22140, 57824, 15220, 30417, 32839, 56267, 5393, 41131, 64044, 13721, 's', 46352, 27294, 8222, 54704, 35611, 16603, 63045, 43981, 24947, 5863, 52322, 2296, 48539, 25109, 10397, 56620, 33668, 18496, 65236, 41807, 27109, 7802, 50430, 35218, 15903, 58499, 43281, 24511, 'g', 46352, 27294, 8214, 54695, 35599, 16587, 63071, 43972, 24942, 5873, 52341, 33049, 13972, 60424, 41370, 22324, 58161, 22086, 35272, 50009, 14062, 26750, 41867, 5376, 18579, 33326, 62890, 12069, 25187, 54723, 18003, 62244, 11434, 26146, 37779, 52542, 1791, 45172, 60904, 10054, 20683, 'g', 46352, 27294, 8221, 54694, 35622, 16607, 63063, 43979, 24956, 5857, 52339, 33081, 13959, 60419, 41397, 22308, 3211, 49755, 30658, 11585, 't', 46362, 27296, 8236, 54715, 35623};

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static long f1757 = -3700889316041640587L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1766 = "";

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private double f1765 = -1.0d;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private boolean f1762 = false;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String m6578() {
        String strIntern;
        if (m6579()) {
            f1754 = (f1756 + 23) % 128;
            strIntern = m6584("ꄡ앆ǹ戰ᅇ텦歞姶밂ᎁ", 10 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        } else {
            strIntern = m6584("醖稟뇺į︫\ue5f8", 6 - View.resolveSizeAndState(0, 0, 0)).intern();
            f1754 = (f1756 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6587(TextUtils.getOffsetAfter("", 0), (char) (56366 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 10 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern());
        sb2.append(this.f1766);
        sb2.append(m6584("㽲怮", Color.green(0) + 1).intern());
        sb2.append(strIntern);
        String string = sb2.toString();
        f1756 = (f1754 + 11) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private boolean m6579() {
        int i10 = (f1756 + 111) % 128;
        f1754 = i10;
        boolean z10 = this.f1763;
        int i11 = i10 + 63;
        f1756 = i11 % 128;
        if (i11 % 2 != 0) {
            return z10;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String m6580() {
        int i10 = (f1754 + 45) % 128;
        f1756 = i10;
        String str = this.f1764;
        int i11 = i10 + 65;
        f1754 = i11 % 128;
        if (i11 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String m6581() {
        int i10 = f1756;
        String str = this.f1767;
        f1754 = (i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6582(String str) {
        int i10 = f1754;
        this.f1766 = str;
        f1756 = (i10 + 11) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m6583() {
        int i10 = (f1756 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        f1754 = i10;
        String str = this.f1766;
        f1756 = (i10 + 3) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m6592(String str) {
        int i10 = f1754 + 97;
        f1756 = i10 % 128;
        int i11 = i10 % 2;
        this.f1767 = str;
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m6593(boolean z10) {
        int i10 = f1754;
        int i11 = i10 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1756 = i11 % 128;
        int i12 = i11 % 2;
        this.f1762 = z10;
        if (i12 == 0) {
            throw null;
        }
        f1756 = (i10 + 51) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m6588() {
        int i10 = f1756 + 25;
        f1754 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1762;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final JSONObject m6589() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(ii.f2545, this.f1767);
            double d10 = this.f1765;
            if (d10 > -1.0d) {
                jSONObject2.put(ii.f2495, d10);
                f1756 = (f1754 + 63) % 128;
            }
            jSONObject2.put(ii.f2491, this.f1764);
        } catch (JSONException unused) {
        }
        try {
            if (jSONObject2.length() > 0) {
                if (this.f1762) {
                    f1754 = (f1756 + 1) % 128;
                    jSONObject2.put(ii.f2494, true);
                }
                jSONObject.put(ii.f2492, jSONObject2);
            }
            f1754 = (f1756 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m6590(String str) {
        int i10 = f1756;
        this.f1764 = str;
        f1754 = (i10 + 27) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m6591(Double d10) {
        int i10 = f1756 + 55;
        f1754 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f1765 = d10.doubleValue();
            throw null;
        }
        this.f1765 = d10.doubleValue();
        f1754 = (f1756 + 97) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Double m6585() {
        int i10 = f1756 + 13;
        f1754 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        Double dValueOf = Double.valueOf(this.f1765);
        f1756 = (f1754 + 77) % 128;
        return dValueOf;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6587(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1755[i10 + i12]) ^ (((long) i12) * f1757)) ^ ((long) c10));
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006c A[PHI: r6
      0x006c: PHI (r6v22 byte) = (r6v1 byte), (r6v2 byte), (r6v3 byte), (r6v4 byte), (r6v0 byte), (r6v23 byte) binds: [B:48:0x022d, B:45:0x01fd, B:42:0x01e4, B:39:0x01c9, B:11:0x0066, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001e  */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5407(java.lang.String r17, java.util.List<java.lang.Object> r18, com.ironsource.adqualitysdk.sdk.i.ch r19) {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dk.mo5407(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6586(boolean z10) {
        int i10 = f1754;
        int i11 = i10 + 71;
        f1756 = i11 % 128;
        int i12 = i11 % 2;
        this.f1763 = z10;
        if (i12 == 0) {
            throw null;
        }
        int i13 = i10 + 33;
        f1756 = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6584(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1760)) ^ ((c11 >>> 5) + f1759)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1761) ^ ((c12 + i12) ^ ((c12 << 4) + f1758))));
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
