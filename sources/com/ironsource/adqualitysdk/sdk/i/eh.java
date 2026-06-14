package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class eh extends eb {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1960 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1961 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f1962 = 6517229479046806081L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private eb f1963;

    public eh(eb ebVar, dm dmVar) {
        super(dmVar);
        this.f1963 = ebVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6745(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1962);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r5 != r6) goto Lc
            int r6 = com.ironsource.adqualitysdk.sdk.i.eh.f1960
            int r6 = r6 + 23
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.eh.f1961 = r6
            return r0
        Lc:
            r1 = 0
            if (r6 == 0) goto L3e
            int r2 = com.ironsource.adqualitysdk.sdk.i.eh.f1960
            int r2 = r2 + 13
            int r3 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.eh.f1961 = r3
            int r2 = r2 % 2
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.eh> r3 = com.ironsource.adqualitysdk.sdk.i.eh.class
            if (r2 == 0) goto L27
            java.lang.Class r2 = r6.getClass()
            r4 = 23
            int r4 = r4 / r1
            if (r3 == r2) goto L2e
            goto L3e
        L27:
            java.lang.Class r2 = r6.getClass()
            if (r3 == r2) goto L2e
            goto L3e
        L2e:
            com.ironsource.adqualitysdk.sdk.i.eh r6 = (com.ironsource.adqualitysdk.sdk.i.eh) r6
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r5.f1963
            com.ironsource.adqualitysdk.sdk.i.eb r6 = r6.f1963
            if (r2 == 0) goto L3b
            boolean r6 = r2.equals(r6)
            return r6
        L3b:
            if (r6 != 0) goto L3e
            return r0
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eh.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i10 = f1961;
        f1960 = (i10 + 89) % 128;
        eb ebVar = this.f1963;
        if (ebVar != null) {
            int iHashCode = ebVar.hashCode();
            f1961 = (f1960 + 39) % 128;
            return iHashCode;
        }
        int i11 = i10 + 105;
        f1960 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 39 / 0;
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6745("響", 36433 - Color.blue(0)).intern());
        sb2.append(this.f1963);
        sb2.append(m6745("難", Color.rgb(0, 0, 0) + 16836879).intern());
        String string = sb2.toString();
        int i10 = f1960 + 111;
        f1961 = i10 % 128;
        if (i10 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        f1961 = (f1960 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        dq dqVarM6731 = this.f1963.m6731(dsVar, cqVar);
        f1961 = (f1960 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return dqVarM6731;
    }
}
