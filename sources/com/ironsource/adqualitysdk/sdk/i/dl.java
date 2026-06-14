package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class dl {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1768 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int[] f1769 = {-455832842, 898848244, -991523301, -1317211840, -420700208, 2016365037, -383959265, 386607374, -1971770084, 1706445152, 1561386838, 1118007, -1586975258, 1954647997, 1051307855, -1813419671, -1928429539, -1950265311};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1770;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f1771;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f1772;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private boolean f1773;

    public dl(JSONObject jSONObject) {
        this.f1771 = jSONObject.optBoolean(m6594(new int[]{1051344061, 383358243, -853719529, 1613386972, 1386064513, -1510773659}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 10).intern());
        this.f1773 = jSONObject.optBoolean(m6594(new int[]{1008256281, -1168507441, 366651432, 1520080696, -1307151365, 460641393}, 9 - TextUtils.indexOf("", "", 0, 0)).intern());
        this.f1772 = dy.m6705(jSONObject.optString(m6594(new int[]{1947584144, 1261553532, 312980926, -1816584938}, 5 - TextUtils.lastIndexOf("", '0', 0)).intern()));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m6595() {
        int i10 = (f1770 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        f1768 = i10;
        boolean z10 = this.f1773;
        int i11 = i10 + 53;
        f1770 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 76 / 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m6596() {
        int i10 = (f1768 + 19) % 128;
        f1770 = i10;
        String str = this.f1772;
        f1768 = (i10 + 1) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m6597() {
        int i10 = f1770;
        boolean z10 = this.f1771;
        int i11 = i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1768 = i11 % 128;
        if (i11 % 2 != 0) {
            return z10;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6594(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1769.clone();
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
