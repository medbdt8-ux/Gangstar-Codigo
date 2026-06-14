package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class ed extends eb {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1935 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1936;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f1937 = {'.'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f1938 = 2185630704471148785L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private eb f1939;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1940;

    public ed(eb ebVar, String str, dm dmVar) {
        super(dmVar);
        this.f1939 = ebVar;
        this.f1940 = str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6735(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1937[i10 + i12]) ^ (((long) i12) * f1938)) ^ ((long) c10));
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

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r5.f1939 != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto Lc
            int r5 = com.ironsource.adqualitysdk.sdk.i.ed.f1936
            int r5 = r5 + 21
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1935 = r5
            return r0
        Lc:
            r1 = 0
            if (r5 == 0) goto L74
            int r2 = com.ironsource.adqualitysdk.sdk.i.ed.f1936
            int r2 = r2 + 119
            int r3 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1935 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L72
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.ed> r3 = com.ironsource.adqualitysdk.sdk.i.ed.class
            if (r3 == r2) goto L24
            goto L74
        L24:
            com.ironsource.adqualitysdk.sdk.i.ed r5 = (com.ironsource.adqualitysdk.sdk.i.ed) r5
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r4.f1939
            if (r2 == 0) goto L3b
            com.ironsource.adqualitysdk.sdk.i.eb r3 = r5.f1939
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L40
            int r5 = com.ironsource.adqualitysdk.sdk.i.ed.f1936
            int r5 = r5 + 89
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1935 = r5
            goto L3f
        L3b:
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r5.f1939
            if (r2 == 0) goto L40
        L3f:
            return r1
        L40:
            java.lang.String r2 = r4.f1940
            java.lang.String r5 = r5.f1940
            if (r2 == 0) goto L53
            boolean r5 = r2.equals(r5)
            int r0 = com.ironsource.adqualitysdk.sdk.i.ed.f1935
            int r0 = r0 + 9
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1936 = r0
            return r5
        L53:
            if (r5 != 0) goto L71
            int r5 = com.ironsource.adqualitysdk.sdk.i.ed.f1936
            int r5 = r5 + 71
            int r2 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1935 = r2
            int r5 = r5 % 2
            if (r5 != 0) goto L63
            r5 = r1
            goto L64
        L63:
            r5 = r0
        L64:
            int r2 = r2 + r0
            int r0 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1936 = r0
            int r2 = r2 % 2
            if (r2 == 0) goto L70
            r0 = 24
            int r0 = r0 / r1
        L70:
            return r5
        L71:
            return r1
        L72:
            r5 = 0
            throw r5
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ed.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        eb ebVar = this.f1939;
        int iHashCode2 = 0;
        if (ebVar != null) {
            int i10 = f1936 + 81;
            f1935 = i10 % 128;
            if (i10 % 2 == 0) {
                ebVar.hashCode();
                throw null;
            }
            iHashCode = ebVar.hashCode();
        } else {
            iHashCode = 0;
        }
        int i11 = iHashCode * 31;
        String str = this.f1940;
        if (str != null) {
            int i12 = f1936 + 5;
            f1935 = i12 % 128;
            if (i12 % 2 == 0) {
                str.hashCode();
                throw null;
            }
            iHashCode2 = str.hashCode();
        } else {
            f1935 = (f1936 + 79) % 128;
        }
        return i11 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1939.toString());
        sb2.append(m6735(ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (ViewConfiguration.getPressedStateDuration() >> 16), 1 - Color.blue(0)).intern());
        sb2.append(this.f1940);
        String string = sb2.toString();
        f1935 = (f1936 + 11) % 128;
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        return new com.ironsource.adqualitysdk.sdk.i.dq(((com.ironsource.adqualitysdk.sdk.i.cq) r3).m6281(r2.f1940));
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        r4 = new com.ironsource.adqualitysdk.sdk.i.dq(r3.getClass().getDeclaredField(r2.f1940).get(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.ed.f1936 = (com.ironsource.adqualitysdk.sdk.i.ed.f1935 + 17) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0056, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        return new com.ironsource.adqualitysdk.sdk.i.dq(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if ((r3 instanceof com.ironsource.adqualitysdk.sdk.i.cq) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if ((r3 instanceof com.ironsource.adqualitysdk.sdk.i.cq) != false) goto L9;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.i.dq mo6701(com.ironsource.adqualitysdk.sdk.i.ds r3, com.ironsource.adqualitysdk.sdk.i.cq r4) {
        /*
            r2 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.ed.f1935
            int r0 = r0 + 7
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1936 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L1f
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r2.f1939
            com.ironsource.adqualitysdk.sdk.i.dq r3 = r0.m6731(r3, r4)
            java.lang.Object r3 = r3.m6629()
            boolean r4 = r3 instanceof com.ironsource.adqualitysdk.sdk.i.cq
            r0 = 94
            int r0 = r0 / 0
            if (r4 == 0) goto L3b
            goto L2d
        L1f:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r2.f1939
            com.ironsource.adqualitysdk.sdk.i.dq r3 = r0.m6731(r3, r4)
            java.lang.Object r3 = r3.m6629()
            boolean r4 = r3 instanceof com.ironsource.adqualitysdk.sdk.i.cq
            if (r4 == 0) goto L3b
        L2d:
            com.ironsource.adqualitysdk.sdk.i.dq r4 = new com.ironsource.adqualitysdk.sdk.i.dq
            com.ironsource.adqualitysdk.sdk.i.cq r3 = (com.ironsource.adqualitysdk.sdk.i.cq) r3
            java.lang.String r0 = r2.f1940
            com.ironsource.adqualitysdk.sdk.i.du r3 = r3.m6281(r0)
            r4.<init>(r3)
            return r4
        L3b:
            com.ironsource.adqualitysdk.sdk.i.dq r4 = new com.ironsource.adqualitysdk.sdk.i.dq     // Catch: java.lang.Exception -> L57
            java.lang.Class r0 = r3.getClass()     // Catch: java.lang.Exception -> L57
            java.lang.String r1 = r2.f1940     // Catch: java.lang.Exception -> L57
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch: java.lang.Exception -> L57
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Exception -> L57
            r4.<init>(r3)     // Catch: java.lang.Exception -> L57
            int r3 = com.ironsource.adqualitysdk.sdk.i.ed.f1935
            int r3 = r3 + 17
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.ed.f1936 = r3
            return r4
        L57:
            com.ironsource.adqualitysdk.sdk.i.dq r3 = new com.ironsource.adqualitysdk.sdk.i.dq
            r4 = 0
            r3.<init>(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ed.mo6701(com.ironsource.adqualitysdk.sdk.i.ds, com.ironsource.adqualitysdk.sdk.i.cq):com.ironsource.adqualitysdk.sdk.i.dq");
    }
}
