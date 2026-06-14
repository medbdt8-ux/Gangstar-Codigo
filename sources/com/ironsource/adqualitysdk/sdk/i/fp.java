package com.ironsource.adqualitysdk.sdk.i;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class fp extends fo {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2075 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f2076 = {151, 300, 264, 233, 20, 16, 5, 137, 281, 284, 277};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2077;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private fo f2078;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private fo f2079;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private eb f2080;

    public fp(eb ebVar, fo foVar, fo foVar2) {
        this.f2080 = ebVar;
        this.f2078 = foVar;
        this.f2079 = foVar2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6779(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f2076, i10, cArr, 0, i11);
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

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r5 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.fp.class == r5.getClass()) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r5 = (com.ironsource.adqualitysdk.sdk.i.fp) r5;
        r0 = r4.f2080;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        if (r0 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r0.equals(r5.f2080) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r5.f2080 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        r0 = r4.f2078;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        if (r0 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.fp.f2077 = (com.ironsource.adqualitysdk.sdk.i.fp.f2075 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if (r0.equals(r5.f2078) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        if (r5.f2078 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        r0 = r4.f2079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
    
        if (r0 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005f, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.fp.f2077 = (com.ironsource.adqualitysdk.sdk.i.fp.f2075 + 11) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        return r0.equals(r5.f2079);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0070, code lost:
    
        if (r5.f2079 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.fp.f2077 = (com.ironsource.adqualitysdk.sdk.i.fp.f2075 + 97) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r1 = r1 + 109;
        com.ironsource.adqualitysdk.sdk.i.fp.f2077 = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if ((r1 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.fp.f2077
            int r0 = r0 + 61
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f2075 = r1
            int r0 = r0 % 2
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L13
            r0 = 7
            int r0 = r0 / r3
            if (r4 != r5) goto L22
            goto L15
        L13:
            if (r4 != r5) goto L22
        L15:
            int r1 = r1 + 109
            int r5 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f2077 = r5
            int r1 = r1 % 2
            if (r1 != 0) goto L20
            return r2
        L20:
            r5 = 0
            throw r5
        L22:
            if (r5 == 0) goto L7b
            java.lang.Class r0 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.fp> r1 = com.ironsource.adqualitysdk.sdk.i.fp.class
            if (r1 == r0) goto L2d
            goto L7b
        L2d:
            com.ironsource.adqualitysdk.sdk.i.fp r5 = (com.ironsource.adqualitysdk.sdk.i.fp) r5
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r4.f2080
            if (r0 == 0) goto L3c
            com.ironsource.adqualitysdk.sdk.i.eb r1 = r5.f2080
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L41
            goto L40
        L3c:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r5.f2080
            if (r0 == 0) goto L41
        L40:
            return r3
        L41:
            com.ironsource.adqualitysdk.sdk.i.fo r0 = r4.f2078
            if (r0 == 0) goto L56
            int r1 = com.ironsource.adqualitysdk.sdk.i.fp.f2075
            int r1 = r1 + 119
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f2077 = r1
            com.ironsource.adqualitysdk.sdk.i.fo r1 = r5.f2078
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5b
            goto L5a
        L56:
            com.ironsource.adqualitysdk.sdk.i.fo r0 = r5.f2078
            if (r0 == 0) goto L5b
        L5a:
            return r3
        L5b:
            com.ironsource.adqualitysdk.sdk.i.fo r0 = r4.f2079
            if (r0 == 0) goto L6e
            int r1 = com.ironsource.adqualitysdk.sdk.i.fp.f2075
            int r1 = r1 + 11
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f2077 = r1
            com.ironsource.adqualitysdk.sdk.i.fo r5 = r5.f2079
            boolean r5 = r0.equals(r5)
            return r5
        L6e:
            com.ironsource.adqualitysdk.sdk.i.fo r5 = r5.f2079
            if (r5 != 0) goto L7b
            int r5 = com.ironsource.adqualitysdk.sdk.i.fp.f2075
            int r5 = r5 + 97
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f2077 = r5
            return r2
        L7b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fp.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        f2077 = (f2075 + 71) % 128;
        eb ebVar = this.f2080;
        int iHashCode2 = 0;
        int iHashCode3 = (ebVar != null ? ebVar.hashCode() : 0) * 31;
        fo foVar = this.f2078;
        if (foVar != null) {
            int i10 = f2077 + 3;
            f2075 = i10 % 128;
            if (i10 % 2 == 0) {
                foVar.hashCode();
                throw null;
            }
            iHashCode = foVar.hashCode();
            f2075 = (f2077 + 91) % 128;
        } else {
            iHashCode = 0;
        }
        int i11 = (iHashCode3 + iHashCode) * 31;
        fo foVar2 = this.f2079;
        if (foVar2 != null) {
            int i12 = f2075 + 103;
            f2077 = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 82 / 0;
                iHashCode2 = foVar2.hashCode();
            } else {
                iHashCode2 = foVar2.hashCode();
            }
        }
        int i14 = i11 + iHashCode2;
        f2075 = (f2077 + 37) % 128;
        return i14;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6779(new int[]{0, 4, 197, 4}, "\u0000\u0001\u0000\u0000", false).intern());
        sb2.append(this.f2080);
        sb2.append(m6779(new int[]{4, 1, 0, 1}, "\u0001", true).intern());
        if (this.f2078 instanceof fk) {
            sb2.append(m6779(new int[]{5, 1, 0, 0}, "\u0000", false).intern());
            f2075 = (f2077 + 9) % 128;
        } else {
            sb2.append(m6779(new int[]{6, 1, 0, 0}, "\u0000", true).intern());
        }
        sb2.append(this.f2078);
        fo foVar = this.f2079;
        if (foVar != null) {
            int i10 = f2075 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
            f2077 = i10 % 128;
            if (i10 % 2 != 0) {
                boolean z10 = foVar instanceof fk;
                throw null;
            }
            if (foVar instanceof fk) {
                sb2.append(m6779(new int[]{5, 1, 0, 0}, "\u0000", false).intern());
            } else {
                sb2.append(m6779(new int[]{6, 1, 0, 0}, "\u0000", true).intern());
            }
            sb2.append(m6779(new int[]{7, 4, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 0}, "\u0000\u0000\u0001\u0001", true).intern());
            if (this.f2079 instanceof fk) {
                sb2.append(m6779(new int[]{5, 1, 0, 0}, "\u0000", false).intern());
            } else {
                sb2.append(m6779(new int[]{6, 1, 0, 0}, "\u0000", true).intern());
            }
            sb2.append(this.f2079);
        }
        return sb2.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    public final dq mo6772(ds dsVar, cq cqVar) {
        f2075 = (f2077 + 19) % 128;
        if (this.f2080.m6731(dsVar, cqVar).m6631()) {
            int i10 = f2077 + 99;
            f2075 = i10 % 128;
            if (i10 % 2 != 0) {
                return this.f2078.mo6772(dsVar, cqVar);
            }
            dq dqVarMo6772 = this.f2078.mo6772(dsVar, cqVar);
            int i11 = 40 / 0;
            return dqVarMo6772;
        }
        fo foVar = this.f2079;
        if (foVar == null) {
            return new dq(Boolean.FALSE);
        }
        dq dqVarMo67722 = foVar.mo6772(dsVar, cqVar);
        int i12 = f2077 + 65;
        f2075 = i12 % 128;
        if (i12 % 2 != 0) {
            return dqVarMo67722;
        }
        throw null;
    }
}
