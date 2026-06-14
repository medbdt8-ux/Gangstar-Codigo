package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class dh extends cy implements ck {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1702 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1704;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private hi f1707;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f1708;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1710;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f1711;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char[] f1705 = {'c', 184, 191, 205, 206, 208, 208, 213, 205, 207, 207, 180, 188, 206, 200, '2', 'R', 'Z', 'l', 'l', 'k', 'V', ']', 'k', 'l', 'n', 'n', 's', 'k', 'm', '3', 'f', 'l', 'Z', 'R', 'm', 'm', 'k', 's', 'n', 'n', 'l', 'k', ']', 'V', '\\', 'f', 't', 'j', ':', '|', 131, 't', 's', 127, 'y', 'v', '|', 'l', '9', 'l', 'l', '\\', 'T', 'l', 's', 'd', 'c', 'o', '9', 'o', 'o', 'c', ']', 'd', 'j', 's', 'r', 'a', 'c', 'l', 'f', 'c', 'r', 'u', 'o', 'S', 'd', 'd', 'a', 'l', 'r', 'U', 'e', '2', 'k', 's', 'n', 'n', 'l', 'k', ']', 'V', '[', 'a', 'r', 's', 'j', 'd', 'f', 'f', 'l', 'Z', 'R', 'm', ':', 'c', 'a', 'r', 's', 'j', 'd', ']', 'c', 'o', '_', 'a', 'r', 's', 'j', 'd', 'f', 'f', '9', 'Z', 'R', 'm', 'm', 'k', 's', 'n', 'n', 'l', 'k', ']', '[', 'j', 'j', 'k', 'd', 145, 288, 267, 269, 288, 285};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1703 = 23;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final JSONObject f1709 = new JSONObject();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final List<String> f1706 = new ArrayList();

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private JSONObject m6513() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f1711;
            if (str != null) {
                int i10 = (f1704 + 77) % 128;
                f1702 = i10;
                if (this.f1707 != null) {
                    f1704 = (i10 + 91) % 128;
                    jSONObject.putOpt(ii.f2534, str);
                    jSONObject.putOpt(ii.f2532, Integer.valueOf(this.f1707.m6843()));
                }
            }
            jSONObject.putOpt(ii.f2528, this.f1710);
            jSONObject.putOpt(ii.f2526, this.f1708);
            if (this.f1706.size() > 0) {
                jSONObject.putOpt(ii.f2522, new JSONArray((Collection) this.f1706));
            }
            if (this.f1709.length() > 0) {
                jSONObject.putOpt(ii.f2535, this.f1709.toString());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object m6514() {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dh.f1704
            int r0 = r0 + 53
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dh.f1702 = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L1a
            java.lang.String r0 = r4.f1711
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r3 = 13
            int r3 = r3 / r2
            if (r0 == 0) goto L55
            goto L22
        L1a:
            java.lang.String r0 = r4.f1711
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L55
        L22:
            java.lang.String r0 = r4.f1710
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L55
            int r0 = com.ironsource.adqualitysdk.sdk.i.dh.f1702
            int r0 = r0 + 57
            int r3 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dh.f1704 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L43
            java.lang.String r0 = r4.f1708
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r3 = 11
            int r3 = r3 / r2
            r0 = r0 ^ r1
            if (r0 == r1) goto L55
            goto L4b
        L43:
            java.lang.String r0 = r4.f1708
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L55
        L4b:
            java.util.List<java.lang.String> r0 = r4.f1706
            int r0 = r0.size()
            if (r0 <= 0) goto L54
            goto L55
        L54:
            r1 = r2
        L55:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dh.m6514():java.lang.Object");
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private Object m6515() {
        f1702 = (f1704 + 25) % 128;
        String strOptString = this.f1709.optString(ii.f2526);
        int i10 = f1702 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f1704 = i10 % 128;
        if (i10 % 2 == 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String m6517() {
        f1704 = (f1702 + 65) % 128;
        String strOptString = this.f1709.optString(ii.f2534);
        f1702 = (f1704 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m6519() {
        int i10 = f1704 + 41;
        f1702 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f1709.optString(ii.f2528);
            throw null;
        }
        String strOptString = this.f1709.optString(ii.f2528);
        f1702 = (f1704 + 101) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String m6520() {
        f1704 = (f1702 + 71) % 128;
        String strOptString = this.f1709.optString(ii.f2522);
        f1704 = (f1702 + 35) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private void m6522(String str) {
        int i10 = f1702 + 39;
        f1704 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                this.f1709.put(ii.f2522, str);
                throw null;
            }
            this.f1709.put(ii.f2522, str);
            int i11 = f1702 + 101;
            f1704 = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 65 / 0;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String m6523() {
        int i10 = (f1702 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        f1704 = i10;
        String str = this.f1708;
        int i11 = i10 + 77;
        f1702 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 32 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6528(String str) {
        int i10 = f1704 + 17;
        f1702 = i10 % 128;
        int i11 = i10 % 2;
        this.f1711 = str;
        if (i11 == 0) {
            int i12 = 95 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m6529() {
        int i10 = f1704;
        String str = this.f1710;
        f1702 = (i10 + 55) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6533(String str) {
        int i10 = f1704 + 105;
        int i11 = i10 % 128;
        f1702 = i11;
        int i12 = i10 % 2;
        this.f1710 = str;
        if (i12 == 0) {
            throw null;
        }
        f1704 = (i11 + 89) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m6534() {
        int i10 = f1704;
        String str = this.f1711;
        int i11 = i10 + 41;
        f1702 = i11 % 128;
        if (i11 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private void m6516(String str) {
        int i10 = f1702 + 75;
        f1704 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                this.f1709.put(ii.f2526, str);
                int i11 = 97 / 0;
            } else {
                this.f1709.put(ii.f2526, str);
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private void m6518(String str) {
        f1704 = (f1702 + 43) % 128;
        try {
            this.f1709.put(ii.f2528, str);
            f1704 = (f1702 + 75) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6524(String str) {
        int i10 = f1704;
        int i11 = i10 + 49;
        f1702 = i11 % 128;
        int i12 = i11 % 2;
        this.f1708 = str;
        if (i12 == 0) {
            throw null;
        }
        f1702 = (i10 + 89) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private hi m6526() {
        int i10 = f1702 + 97;
        f1704 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1707;
        }
        int i11 = 33 / 0;
        return this.f1707;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6530(String str) {
        int i10 = f1702 + 83;
        f1704 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                this.f1709.put(ii.f2534, str);
                int i11 = 60 / 0;
            } else {
                this.f1709.put(ii.f2534, str);
            }
            f1702 = (f1704 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<String> m6532() {
        int i10 = (f1702 + 75) % 128;
        f1704 = i10;
        List<String> list = this.f1706;
        f1702 = (i10 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6536(String str) {
        f1702 = (f1704 + 45) % 128;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f1702 = (f1704 + 9) % 128;
        if (this.f1706.contains(str)) {
            return;
        }
        this.f1706.add(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6525(List<String> list) {
        Iterator<String> it = list.iterator();
        f1702 = (f1704 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        while (it.hasNext()) {
            int i10 = f1702 + 33;
            f1704 = i10 % 128;
            if (i10 % 2 != 0) {
                m6536(it.next());
                throw null;
            }
            m6536(it.next());
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6527(hi hiVar) {
        int i10 = (f1702 + 39) % 128;
        f1704 = i10;
        this.f1707 = hiVar;
        f1702 = (i10 + 101) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6531(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f1703);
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

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private JSONObject m6521() {
        int i10 = f1704 + 41;
        f1702 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1709;
        }
        int i11 = 59 / 0;
        return this.f1709;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6535(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (i.f2431) {
            try {
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int i13 = iArr[3];
                char[] cArr = new char[i11];
                System.arraycopy(f1705, i10, cArr, 0, i11);
                if (bArr != null) {
                    char[] cArr2 = new char[i11];
                    i.f2430 = 0;
                    char c10 = 0;
                    while (true) {
                        int i14 = i.f2430;
                        if (i14 >= i11) {
                            break;
                        }
                        if (bArr[i14] == 1) {
                            cArr2[i14] = (char) (((cArr[i14] << 1) + 1) - c10);
                        } else {
                            cArr2[i14] = (char) ((cArr[i14] << 1) - c10);
                        }
                        c10 = cArr2[i14];
                        i.f2430 = i14 + 1;
                    }
                    cArr = cArr2;
                }
                if (i13 > 0) {
                    char[] cArr3 = new char[i11];
                    System.arraycopy(cArr, 0, cArr3, 0, i11);
                    int i15 = i11 - i13;
                    System.arraycopy(cArr3, 0, cArr, i15, i13);
                    System.arraycopy(cArr3, i13, cArr, 0, i15);
                }
                if (z10) {
                    char[] cArr4 = new char[i11];
                    i.f2430 = 0;
                    while (true) {
                        int i16 = i.f2430;
                        if (i16 >= i11) {
                            break;
                        }
                        cArr4[i16] = cArr[(i11 - i16) - 1];
                        i.f2430 = i16 + 1;
                    }
                    cArr = cArr4;
                }
                if (i12 > 0) {
                    i.f2430 = 0;
                    while (true) {
                        int i17 = i.f2430;
                        if (i17 >= i11) {
                            break;
                        }
                        cArr[i17] = (char) (cArr[i17] - iArr[2]);
                        i.f2430 = i17 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0368  */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5407(java.lang.String r18, java.util.List<java.lang.Object> r19, com.ironsource.adqualitysdk.sdk.i.ch r20) {
        /*
            Method dump skipped, instruction units count: 1210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dh.mo5407(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }
}
