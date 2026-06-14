package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class dj extends cy implements ck {

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static int f1738 = 1;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static long f1739 = -7612144097639490785L;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int[] f1740 = {986017902, 473733466, 1466445220, 459185894, -76897939, -1305214878, -569207214, -1409460876, 1945064890, 1598346878, -436726077, 207679599, 178400161, 1451660061, -1774354841, 1120696754, 1859765957, 1922415912};

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f1741;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private String f1742;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private String f1743;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String f1744;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String f1745;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String f1746;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String f1747;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String f1748;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f1749;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f1750;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f1751;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1752;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f1753;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private void m6552(String str) {
        int i10 = f1738;
        int i11 = i10 + 81;
        f1741 = i11 % 128;
        int i12 = i11 % 2;
        this.f1743 = str;
        if (i12 != 0) {
            throw null;
        }
        f1741 = (i10 + 25) % 128;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private Object m6553() {
        int i10 = f1738 + 81;
        f1741 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1743;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private void m6555(String str) {
        int i10 = (f1741 + 87) % 128;
        f1738 = i10;
        this.f1742 = str;
        int i11 = i10 + 89;
        f1741 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 22 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private void m6557(String str) {
        int i10 = f1738 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1741 = i10 % 128;
        int i11 = i10 % 2;
        this.f1746 = str;
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private void m6559(String str) {
        int i10 = (f1738 + 19) % 128;
        f1741 = i10;
        this.f1747 = str;
        f1738 = (i10 + 59) % 128;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private void m6561(String str) {
        int i10 = f1738;
        this.f1748 = str;
        f1741 = (i10 + 29) % 128;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String m6562() {
        int i10 = f1741 + 111;
        int i11 = i10 % 128;
        f1738 = i11;
        if (i10 % 2 == 0) {
            throw null;
        }
        String str = this.f1745;
        f1741 = (i11 + 109) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String m6564() {
        int i10 = f1738 + 5;
        f1741 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1748;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6568(String str) {
        int i10 = f1738;
        this.f1750 = str;
        f1741 = (i10 + 57) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m6569() {
        int i10 = f1738;
        String str = this.f1752;
        int i11 = i10 + 87;
        f1741 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 9 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m6571() {
        String str;
        int i10 = f1741 + 69;
        int i11 = i10 % 128;
        f1738 = i11;
        if (i10 % 2 == 0) {
            str = this.f1749;
            int i12 = 14 / 0;
        } else {
            str = this.f1749;
        }
        f1741 = (i11 + 71) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6575(String str) {
        int i10 = f1741;
        this.f1751 = str;
        f1738 = (i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m6576() {
        int i10 = f1738;
        String str = this.f1750;
        int i11 = i10 + 53;
        f1741 = i11 % 128;
        if (i11 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private Object m6551() {
        int i10 = f1741 + 47;
        f1738 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1742;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private JSONObject m6554() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(ii.f2512, this.f1750);
            jSONObject.putOpt(ii.f2515, this.f1749);
            jSONObject.putOpt(ii.f2517, this.f1752);
            jSONObject.putOpt(ii.f2516, this.f1753);
            jSONObject.putOpt(ii.f2518, this.f1746);
            jSONObject.putOpt(ii.f2514, this.f1748);
            jSONObject.putOpt(ii.f2513, this.f1745);
            jSONObject.putOpt(ii.f2511, this.f1747);
            jSONObject.putOpt(ii.f2509, this.f1744);
        } catch (JSONException unused) {
        }
        int i10 = f1738 + 11;
        f1741 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 57 / 0;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String m6556() {
        int i10 = f1738 + 75;
        int i11 = i10 % 128;
        f1741 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        String str = this.f1746;
        f1738 = (i11 + 105) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String m6558() {
        int i10 = (f1741 + 81) % 128;
        f1738 = i10;
        String str = this.f1747;
        f1741 = (i10 + 39) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m6560() {
        int i10 = f1738 + 69;
        f1741 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1744;
        }
        int i11 = 56 / 0;
        return this.f1744;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private void m6563(String str) {
        int i10 = f1738;
        int i11 = i10 + 3;
        f1741 = i11 % 128;
        int i12 = i11 % 2;
        this.f1744 = str;
        if (i12 != 0) {
            throw null;
        }
        f1741 = (i10 + 63) % 128;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private void m6565(String str) {
        int i10 = (f1738 + 105) % 128;
        f1741 = i10;
        this.f1745 = str;
        f1738 = (i10 + 87) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String m6566() {
        int i10 = f1741;
        int i11 = i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1738 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        String str = this.f1753;
        int i12 = i10 + 11;
        f1738 = i12 % 128;
        if (i12 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6570(String str) {
        int i10 = f1741 + 29;
        f1738 = i10 % 128;
        int i11 = i10 % 2;
        this.f1753 = str;
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6573(String str) {
        int i10 = f1741;
        this.f1752 = str;
        int i11 = i10 + 105;
        f1738 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Object m6574() {
        int i10 = f1738;
        String str = this.f1751;
        int i11 = i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1741 = i11 % 128;
        if (i11 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6577(String str) {
        int i10 = (f1741 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        f1738 = i10;
        this.f1749 = str;
        int i11 = i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1741 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6567(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f1739, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f1739));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0331  */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5407(java.lang.String r23, java.util.List<java.lang.Object> r24, com.ironsource.adqualitysdk.sdk.i.ch r25) {
        /*
            Method dump skipped, instruction units count: 1504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dj.mo5407(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6572(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1740.clone();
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
