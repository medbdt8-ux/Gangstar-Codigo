package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ef extends eb {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1949 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1950 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f1951 = 7864261687729992820L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb f1952;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private eb f1953;

    public ef(eb ebVar, eb ebVar2, dm dmVar) {
        super(dmVar);
        this.f1952 = ebVar;
        this.f1953 = ebVar2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6739(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1951);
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

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r6.f1952 != null) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            r1 = 0
            if (r6 == 0) goto L5e
            int r2 = com.ironsource.adqualitysdk.sdk.i.ef.f1950
            int r2 = r2 + 57
            int r3 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.ef.f1949 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L21
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r6.getClass()
            r4 = 77
            int r4 = r4 / r1
            if (r2 == r3) goto L2c
            goto L5e
        L21:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r6.getClass()
            if (r2 == r3) goto L2c
            goto L5e
        L2c:
            com.ironsource.adqualitysdk.sdk.i.ef r6 = (com.ironsource.adqualitysdk.sdk.i.ef) r6
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r5.f1952
            if (r2 == 0) goto L4b
            int r3 = com.ironsource.adqualitysdk.sdk.i.ef.f1949
            int r3 = r3 + 37
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.ef.f1950 = r3
            com.ironsource.adqualitysdk.sdk.i.eb r3 = r6.f1952
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L50
            int r6 = com.ironsource.adqualitysdk.sdk.i.ef.f1949
            int r6 = r6 + 3
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.ef.f1950 = r6
            goto L4f
        L4b:
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r6.f1952
            if (r2 == 0) goto L50
        L4f:
            return r1
        L50:
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r5.f1953
            com.ironsource.adqualitysdk.sdk.i.eb r6 = r6.f1953
            if (r2 == 0) goto L5b
            boolean r6 = r2.equals(r6)
            return r6
        L5b:
            if (r6 != 0) goto L5e
            return r0
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ef.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iHashCode;
        f1950 = (f1949 + 77) % 128;
        eb ebVar = this.f1952;
        int iHashCode2 = 0;
        if (ebVar != null) {
            iHashCode = ebVar.hashCode();
            f1950 = (f1949 + 35) % 128;
        } else {
            iHashCode = 0;
        }
        int i10 = iHashCode * 31;
        eb ebVar2 = this.f1953;
        if (ebVar2 != null) {
            int i11 = f1950 + 81;
            f1949 = i11 % 128;
            if (i11 % 2 == 0) {
                ebVar2.hashCode();
                throw null;
            }
            iHashCode2 = ebVar2.hashCode();
        }
        return i10 + iHashCode2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1952);
        sb2.append(m6739("㑔", 42208 - ExpandableListView.getPackedPositionChild(0L)).intern());
        sb2.append(mo6740());
        sb2.append(m6739("㑔", 42209 - TextUtils.getCapsMode("", 0, 0)).intern());
        sb2.append(this.f1953);
        String string = sb2.toString();
        f1950 = (f1949 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public abstract String mo6740();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final eb m6741() {
        int i10 = f1950;
        eb ebVar = this.f1952;
        f1949 = (i10 + 101) % 128;
        return ebVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final eb m6742() {
        int i10 = f1949 + 91;
        f1950 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1953;
        }
        throw null;
    }
}
