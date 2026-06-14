package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class fu extends fo {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2100 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f2101 = {20, 'O', 'o', 'h', 'j', 'h', 'B', '9', 'w'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2102;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private eb f2103;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private fo f2104;

    public fu(eb ebVar, fo foVar) {
        this.f2103 = ebVar;
        this.f2104 = foVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6791(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f2101, i10, cArr, 0, i11);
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

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r2.equals(r5.f2103) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        if (r5.f2103 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
    
        r2 = r4.f2104;
        r5 = r5.f2104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        if (r2 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        return r2.equals(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0037, code lost:
    
        if (r5 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.fu.f2100 = (com.ironsource.adqualitysdk.sdk.i.fu.f2102 + 41) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L42
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.fu> r3 = com.ironsource.adqualitysdk.sdk.i.fu.class
            if (r3 == r2) goto L10
            goto L42
        L10:
            com.ironsource.adqualitysdk.sdk.i.fu r5 = (com.ironsource.adqualitysdk.sdk.i.fu) r5
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r4.f2103
            if (r2 == 0) goto L27
            int r3 = com.ironsource.adqualitysdk.sdk.i.fu.f2102
            int r3 = r3 + 63
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.fu.f2100 = r3
            com.ironsource.adqualitysdk.sdk.i.eb r3 = r5.f2103
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2c
            goto L2b
        L27:
            com.ironsource.adqualitysdk.sdk.i.eb r2 = r5.f2103
            if (r2 == 0) goto L2c
        L2b:
            return r1
        L2c:
            com.ironsource.adqualitysdk.sdk.i.fo r2 = r4.f2104
            com.ironsource.adqualitysdk.sdk.i.fo r5 = r5.f2104
            if (r2 == 0) goto L37
            boolean r5 = r2.equals(r5)
            return r5
        L37:
            if (r5 != 0) goto L42
            int r5 = com.ironsource.adqualitysdk.sdk.i.fu.f2102
            int r5 = r5 + 41
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.fu.f2100 = r5
            return r0
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fu.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        int i10 = (f2102 + 55) % 128;
        f2100 = i10;
        eb ebVar = this.f2103;
        int iHashCode2 = 0;
        if (ebVar != null) {
            int i11 = i10 + 57;
            f2102 = i11 % 128;
            if (i11 % 2 != 0) {
                ebVar.hashCode();
                throw null;
            }
            iHashCode = ebVar.hashCode();
        } else {
            iHashCode = 0;
        }
        int i12 = iHashCode * 31;
        fo foVar = this.f2104;
        if (foVar != null) {
            f2100 = (f2102 + 109) % 128;
            iHashCode2 = foVar.hashCode();
            f2102 = (f2100 + 83) % 128;
        }
        return i12 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6791(new int[]{0, 7, 0, 1}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001", false).intern());
        sb2.append(this.f2103);
        sb2.append(m6791(new int[]{7, 2, 83, 0}, "\u0001\u0001", true).intern());
        sb2.append(this.f2104);
        String string = sb2.toString();
        f2100 = (f2102 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[SYNTHETIC] */
    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.i.dq mo6772(com.ironsource.adqualitysdk.sdk.i.ds r5, com.ironsource.adqualitysdk.sdk.i.cq r6) {
        /*
            r4 = this;
        L0:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r4.f2103
            com.ironsource.adqualitysdk.sdk.i.dq r0 = r0.m6731(r5, r6)
            boolean r0 = r0.m6631()
            r1 = 0
            if (r0 == 0) goto L50
            int r0 = com.ironsource.adqualitysdk.sdk.i.fu.f2102
            int r0 = r0 + 43
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fu.f2100 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L2c
            com.ironsource.adqualitysdk.sdk.i.fo r0 = r4.f2104
            com.ironsource.adqualitysdk.sdk.i.dq r0 = r0.mo6772(r5, r6)
            boolean r2 = r0.m6630()
            r3 = 99
            int r3 = r3 / 0
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == r3) goto L38
            goto L50
        L2c:
            com.ironsource.adqualitysdk.sdk.i.fo r0 = r4.f2104
            com.ironsource.adqualitysdk.sdk.i.dq r0 = r0.mo6772(r5, r6)
            boolean r2 = r0.m6630()
            if (r2 != 0) goto L50
        L38:
            int r2 = com.ironsource.adqualitysdk.sdk.i.fu.f2100
            int r2 = r2 + 37
            int r3 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.fu.f2102 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L4c
            boolean r1 = r0.m6633()
            if (r1 != 0) goto L4b
            goto L0
        L4b:
            return r0
        L4c:
            r0.m6633()
            throw r1
        L50:
            com.ironsource.adqualitysdk.sdk.i.dq r5 = new com.ironsource.adqualitysdk.sdk.i.dq
            r5.<init>(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fu.mo6772(com.ironsource.adqualitysdk.sdk.i.ds, com.ironsource.adqualitysdk.sdk.i.cq):com.ironsource.adqualitysdk.sdk.i.dq");
    }
}
