package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.ironsource.D5;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public final class dw extends eb {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1876 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f1877 = 2;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f1878 = {' ', D5.T, '!', '\"'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1879;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private en f1880;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private eb f1881;

    public dw(en enVar, eb ebVar, dm dmVar) {
        super(dmVar);
        this.f1880 = enVar;
        this.f1881 = ebVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6702(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f1878;
                char c10 = f1877;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r1.equals(r7.f1880) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r1.equals(r7.f1880) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r7.f1880 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        r7 = com.ironsource.adqualitysdk.sdk.i.dw.f1879 + 91;
        com.ironsource.adqualitysdk.sdk.i.dw.f1876 = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((r7 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r1 = r6.f1881;
        r7 = r7.f1881;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        if (r1 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        return r1.equals(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
    
        if (r7 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dw.f1876
            int r0 = r0 + 23
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dw.f1879 = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 != 0) goto L71
            r0 = 1
            if (r6 != r7) goto L17
            int r1 = r1 + 109
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dw.f1876 = r1
            return r0
        L17:
            r3 = 0
            if (r7 == 0) goto L70
            int r1 = r1 + 119
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dw.f1876 = r1
            java.lang.Class r1 = r7.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.dw> r4 = com.ironsource.adqualitysdk.sdk.i.dw.class
            if (r4 == r1) goto L29
            goto L70
        L29:
            com.ironsource.adqualitysdk.sdk.i.dw r7 = (com.ironsource.adqualitysdk.sdk.i.dw) r7
            com.ironsource.adqualitysdk.sdk.i.en r1 = r6.f1880
            if (r1 == 0) goto L50
            int r4 = com.ironsource.adqualitysdk.sdk.i.dw.f1879
            int r4 = r4 + 41
            int r5 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.dw.f1876 = r5
            int r4 = r4 % 2
            if (r4 != 0) goto L47
            com.ironsource.adqualitysdk.sdk.i.en r4 = r7.f1880
            boolean r1 = r1.equals(r4)
            r4 = 85
            int r4 = r4 / r3
            if (r1 != 0) goto L62
            goto L54
        L47:
            com.ironsource.adqualitysdk.sdk.i.en r4 = r7.f1880
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L62
            goto L54
        L50:
            com.ironsource.adqualitysdk.sdk.i.en r1 = r7.f1880
            if (r1 == 0) goto L62
        L54:
            int r7 = com.ironsource.adqualitysdk.sdk.i.dw.f1879
            int r7 = r7 + 91
            int r0 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.dw.f1876 = r0
            int r7 = r7 % 2
            if (r7 == 0) goto L61
            return r3
        L61:
            throw r2
        L62:
            com.ironsource.adqualitysdk.sdk.i.eb r1 = r6.f1881
            com.ironsource.adqualitysdk.sdk.i.eb r7 = r7.f1881
            if (r1 == 0) goto L6d
            boolean r7 = r1.equals(r7)
            return r7
        L6d:
            if (r7 != 0) goto L70
            return r0
        L70:
            return r3
        L71:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dw.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        int i10 = f1879;
        int i11 = i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1876 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        en enVar = this.f1880;
        if (enVar != null) {
            int i12 = i10 + 63;
            f1876 = i12 % 128;
            if (i12 % 2 == 0) {
                enVar.hashCode();
                throw null;
            }
            iHashCode = enVar.hashCode();
        } else {
            iHashCode = 0;
        }
        int i13 = iHashCode * 31;
        eb ebVar = this.f1881;
        int iHashCode2 = i13 + (ebVar != null ? ebVar.hashCode() : 0);
        int i14 = f1879 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1876 = i14 % 128;
        if (i14 % 2 != 0) {
            return iHashCode2;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1880);
        sb2.append(m6702("\u0001\u0000\u0089", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3, (byte) (105 - (ViewConfiguration.getMinimumFlingVelocity() >> 16))).intern());
        sb2.append(this.f1881);
        String string = sb2.toString();
        int i10 = f1879 + 9;
        f1876 = i10 % 128;
        if (i10 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final en m6703() {
        int i10 = f1879 + 103;
        f1876 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1880;
        }
        int i11 = 23 / 0;
        return this.f1880;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        f1879 = (f1876 + 7) % 128;
        dq dqVarM6731 = this.f1881.m6731(dsVar, cqVar);
        dsVar.m6689(this.f1880.m6756(), dqVarM6731.m6629());
        int i10 = f1879 + 97;
        f1876 = i10 % 128;
        if (i10 % 2 != 0) {
            return dqVarM6731;
        }
        throw null;
    }
}
