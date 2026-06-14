package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.view.KeyEvent;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class dv extends eb {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1872 = 121;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1873 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1874;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1875;

    public dv(String str, dm dmVar) {
        super(dmVar);
        this.f1875 = dy.m6705(str);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6700(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f1872);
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

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        r0 = r0 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        com.ironsource.adqualitysdk.sdk.i.dv.f1873 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if ((r0 % 2) == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.dv.class == r5.getClass()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r5 = (com.ironsource.adqualitysdk.sdk.i.dv) r5;
        r0 = r4.f1875;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.dv.f1874 = (com.ironsource.adqualitysdk.sdk.i.dv.f1873 + 63) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        return r0.equals(r5.f1875);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r5.f1875 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.dv.f1874 = (com.ironsource.adqualitysdk.sdk.i.dv.f1873 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r5 == null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dv.f1874
            int r1 = r0 + 79
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dv.f1873 = r2
            int r1 = r1 % 2
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L13
            r1 = 1
            int r1 = r1 / r2
            if (r4 != r5) goto L16
            goto L15
        L13:
            if (r4 != r5) goto L16
        L15:
            return r3
        L16:
            if (r5 == 0) goto L53
            int r0 = r0 + 115
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dv.f1873 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L4e
            java.lang.Class r0 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.dv> r1 = com.ironsource.adqualitysdk.sdk.i.dv.class
            if (r1 == r0) goto L2b
            goto L53
        L2b:
            com.ironsource.adqualitysdk.sdk.i.dv r5 = (com.ironsource.adqualitysdk.sdk.i.dv) r5
            java.lang.String r0 = r4.f1875
            if (r0 == 0) goto L40
            int r1 = com.ironsource.adqualitysdk.sdk.i.dv.f1873
            int r1 = r1 + 63
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dv.f1874 = r1
            java.lang.String r5 = r5.f1875
            boolean r5 = r0.equals(r5)
            return r5
        L40:
            java.lang.String r5 = r5.f1875
            if (r5 != 0) goto L4d
            int r5 = com.ironsource.adqualitysdk.sdk.i.dv.f1873
            int r5 = r5 + 117
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.dv.f1874 = r5
            return r3
        L4d:
            return r2
        L4e:
            r5.getClass()
            r5 = 0
            throw r5
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dv.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        String str = this.f1875;
        if (str == null) {
            f1874 = (f1873 + 3) % 128;
            return 0;
        }
        int i10 = f1873 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1874 = i10 % 128;
        int i11 = i10 % 2;
        int iHashCode = str.hashCode();
        if (i11 != 0) {
            int i12 = 73 / 0;
        }
        return iHashCode;
    }

    public final String toString() {
        String str;
        int i10 = f1874 + 47;
        int i11 = i10 % 128;
        f1873 = i11;
        if (i10 % 2 == 0) {
            str = this.f1875;
            int i12 = 4 / 0;
        } else {
            str = this.f1875;
        }
        int i13 = i11 + 43;
        f1874 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 77 / 0;
        }
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final dq mo6701(ds dsVar, cq cqVar) {
        dq dqVar = new dq(cqVar.m6275().m5408(ka.m7413(this.f1875, m6700("\u0013\u0013\u0001\f\u0003ￎ", 6 - Color.green(0), true, KeyEvent.normalizeMetaState(0) + 6, 217 - ((Process.getThreadPriority(0) + 20) >> 6)).intern())));
        f1873 = (f1874 + 71) % 128;
        return dqVar;
    }
}
