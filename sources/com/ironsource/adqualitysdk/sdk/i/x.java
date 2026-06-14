package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class x {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f3143 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f3144;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f3145 = {']', 195, 199, 197, 199, 181, 177, 200, 202, 196, 202, 197, 191, 197, 23, 'E', 142, 140, '|', 136, 155, 147, 148, 148, 147, 144, 'w', 'w', 135, 'Q', 167, 165, 149, 158, 177, 168, 164, 149, 155, 172, 165, 173, '6', 'i', 'c', 'b', ']', '_', 'g', 'n', ']', 'W', 'f', 'j', 's', '`', 'W'};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Map<String, u> f3146 = new HashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<String, ac> f3148 = new HashMap();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Map<String, z> f3147 = new HashMap();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Map m7639(x xVar) {
        int i10 = f3144;
        f3143 = (i10 + 7) % 128;
        Map<String, ac> map = xVar.f3148;
        f3143 = (i10 + 85) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Map m7642(x xVar) {
        int i10 = f3144 + 31;
        f3143 = i10 % 128;
        int i11 = i10 % 2;
        Map<String, u> map = xVar.f3146;
        if (i11 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m7643(JSONObject jSONObject) {
        f3143 = (f3144 + 21) % 128;
        String strM7640 = m7640(jSONObject);
        f3144 = (f3143 + 5) % 128;
        return strM7640;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7647(final JSONObject jSONObject, final v vVar) {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.x.2
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                String strM7643 = x.m7643(jSONObject);
                ac acVar = (ac) x.m7639(x.this).get(strM7643);
                if (acVar == null) {
                    acVar = new ac(jSONObject);
                    x.m7639(x.this).put(strM7643, acVar);
                } else {
                    acVar.m4882(jSONObject);
                }
                acVar.m7638(vVar);
            }
        });
        f3143 = (f3144 + 71) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7649(final JSONObject jSONObject, final l lVar, final ji jiVar, final iq iqVar) {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.x.4
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                String strM7643 = x.m7643(jSONObject);
                u uVar = (u) x.m7642(x.this).get(strM7643);
                if (uVar == null) {
                    uVar = new u(jSONObject, iqVar);
                    x.m7642(x.this).put(strM7643, uVar);
                } else {
                    uVar.m7656(iqVar);
                    uVar.m7613(jSONObject);
                }
                uVar.m7638(lVar);
                uVar.m7612((jh) jiVar);
            }
        });
        int i10 = f3144 + 11;
        f3143 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Map m7644(x xVar) {
        int i10 = (f3144 + 97) % 128;
        f3143 = i10;
        Map<String, z> map = xVar.f3147;
        int i11 = i10 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f3144 = i11 % 128;
        if (i11 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7646(final JSONObject jSONObject, final p pVar, final iu iuVar) {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.x.5
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                String strM7643 = x.m7643(jSONObject);
                z zVar = (z) x.m7644(x.this).get(strM7643);
                if (zVar == null) {
                    zVar = new z(jSONObject, iuVar);
                    x.m7644(x.this).put(strM7643, zVar);
                } else {
                    zVar.m7698(jSONObject, iuVar);
                }
                zVar.m7638(pVar);
            }
        });
        f3144 = (f3143 + 5) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m7648() {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.x.1
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                ArrayList arrayList = new ArrayList(x.m7639(x.this).values());
                x.m7639(x.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ac) it.next()).m4879();
                }
            }
        });
        int i10 = f3144 + 23;
        f3143 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7650(JSONObject jSONObject, p pVar) {
        f3143 = (f3144 + 5) % 128;
        m7646(jSONObject, pVar, null);
        f3143 = (f3144 + 103) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7640(JSONObject jSONObject) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jSONObject.optString(m7641(false, new int[]{0, 14, 89, 8}, "\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001").intern()));
        sb2.append(m7641(false, new int[]{14, 1, 0, 0}, "\u0000").intern());
        sb2.append(jSONObject.optString(m7641(true, new int[]{15, 14, 37, 0}, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001").intern()));
        sb2.append(jSONObject.optString(m7641(true, new int[]{29, 13, 62, 0}, "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001").intern()));
        sb2.append(jSONObject.optString(m7641(false, new int[]{42, 15, 0, 2}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001").intern()));
        String string = sb2.toString();
        int i10 = f3143 + 23;
        f3144 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 72 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7645() {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.x.6
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                ArrayList arrayList = new ArrayList(x.m7644(x.this).values());
                x.m7644(x.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).m7699();
                }
            }
        });
        f3143 = (f3144 + 95) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7651() {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.x.3
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                ArrayList arrayList = new ArrayList(x.m7642(x.this).values());
                x.m7642(x.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((u) it.next()).m7617();
                }
            }
        });
        int i10 = f3143 + 81;
        f3144 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 92 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7641(boolean z10, int[] iArr, String str) throws UnsupportedEncodingException {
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
                System.arraycopy(f3145, i10, cArr, 0, i11);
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
}
