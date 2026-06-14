package com.ironsource.adqualitysdk.sdk.i;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class ez extends ef {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f2023 = {'$'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2024 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2025;

    public ez(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6766(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f2023, i10, cArr, 0, i11);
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

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        f2024 = (f2025 + 57) % 128;
        String strIntern = m6766(new int[]{0, 1, 30, 1}, "\u0001", false).intern();
        f2024 = (f2025 + 1) % 128;
        return strIntern;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042 A[PHI: r0 r4
      0x0042: PHI (r0v5 com.ironsource.adqualitysdk.sdk.i.dq) = (r0v4 com.ironsource.adqualitysdk.sdk.i.dq), (r0v16 com.ironsource.adqualitysdk.sdk.i.dq) binds: [B:8:0x003f, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0042: PHI (r4v2 com.ironsource.adqualitysdk.sdk.i.dq) = (r4v1 com.ironsource.adqualitysdk.sdk.i.dq), (r4v17 com.ironsource.adqualitysdk.sdk.i.dq) binds: [B:8:0x003f, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.i.dq mo6701(com.ironsource.adqualitysdk.sdk.i.ds r4, com.ironsource.adqualitysdk.sdk.i.cq r5) {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.ez.f2024
            int r0 = r0 + 117
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ez.f2025 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L29
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r3.m6741()
            com.ironsource.adqualitysdk.sdk.i.dq r0 = r0.m6731(r4, r5)
            com.ironsource.adqualitysdk.sdk.i.eb r1 = r3.m6742()
            com.ironsource.adqualitysdk.sdk.i.dq r4 = r1.m6731(r4, r5)
            java.lang.Object r5 = r0.m6629()
            boolean r5 = r5 instanceof java.lang.String
            r1 = 88
            int r1 = r1 / 0
            if (r5 != 0) goto L4a
            goto L42
        L29:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r3.m6741()
            com.ironsource.adqualitysdk.sdk.i.dq r0 = r0.m6731(r4, r5)
            com.ironsource.adqualitysdk.sdk.i.eb r1 = r3.m6742()
            com.ironsource.adqualitysdk.sdk.i.dq r4 = r1.m6731(r4, r5)
            java.lang.Object r5 = r0.m6629()
            boolean r5 = r5 instanceof java.lang.String
            if (r5 == 0) goto L42
            goto L4a
        L42:
            java.lang.Object r5 = r4.m6629()
            boolean r5 = r5 instanceof java.lang.String
            if (r5 == 0) goto L67
        L4a:
            com.ironsource.adqualitysdk.sdk.i.dq r5 = new com.ironsource.adqualitysdk.sdk.i.dq
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Object r0 = r0.m6629()
            r1.append(r0)
            java.lang.Object r4 = r4.m6629()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r5.<init>(r4)
            return r5
        L67:
            java.lang.Number r5 = r0.m6632()
            java.lang.Number r4 = r4.m6632()
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 != 0) goto Lb5
            boolean r0 = r4 instanceof java.lang.Double
            if (r0 == 0) goto L78
            goto Lb5
        L78:
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 != 0) goto L94
            boolean r0 = r4 instanceof java.lang.Long
            if (r0 == 0) goto L81
            goto L94
        L81:
            com.ironsource.adqualitysdk.sdk.i.dq r0 = new com.ironsource.adqualitysdk.sdk.i.dq
            int r5 = r5.intValue()
            int r4 = r4.intValue()
            int r5 = r5 + r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r0.<init>(r4)
            return r0
        L94:
            com.ironsource.adqualitysdk.sdk.i.dq r0 = new com.ironsource.adqualitysdk.sdk.i.dq
            long r1 = r5.longValue()
            long r4 = r4.longValue()
            long r1 = r1 + r4
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            r0.<init>(r4)
            int r4 = com.ironsource.adqualitysdk.sdk.i.ez.f2025
            int r4 = r4 + 17
            int r5 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.ez.f2024 = r5
            int r4 = r4 % 2
            if (r4 == 0) goto Lb3
            return r0
        Lb3:
            r4 = 0
            throw r4
        Lb5:
            com.ironsource.adqualitysdk.sdk.i.dq r0 = new com.ironsource.adqualitysdk.sdk.i.dq
            double r1 = r5.doubleValue()
            double r4 = r4.doubleValue()
            double r1 = r1 + r4
            java.lang.Double r4 = java.lang.Double.valueOf(r1)
            r0.<init>(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ez.mo6701(com.ironsource.adqualitysdk.sdk.i.ds, com.ironsource.adqualitysdk.sdk.i.cq):com.ironsource.adqualitysdk.sdk.i.dq");
    }
}
