package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public enum hi {
    f2313(-1),
    f2314(0),
    f2316(1),
    f2317(2),
    f2315(3),
    f2311(4),
    f2310(5),
    f2312(6),
    f2309(7);


    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f2306 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f2307 = 1;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static char[] f2308;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private final int f2318;

    static {
        m6842();
        f2306 = (f2307 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
    }

    hi(int i10) {
        this.f2318 = i10;
    }

    public static hi valueOf(String str) {
        f2307 = (f2306 + 49) % 128;
        hi hiVar = (hi) Enum.valueOf(hi.class, str);
        int i10 = f2306 + 67;
        f2307 = i10 % 128;
        if (i10 % 2 != 0) {
            return hiVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static hi[] valuesCustom() {
        hi[] hiVarArr;
        int i10 = f2307 + 93;
        f2306 = i10 % 128;
        if (i10 % 2 != 0) {
            hiVarArr = (hi[]) values().clone();
            int i11 = 29 / 0;
        } else {
            hiVarArr = (hi[]) values().clone();
        }
        int i12 = f2307 + 13;
        f2306 = i12 % 128;
        if (i12 % 2 == 0) {
            return hiVarArr;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ironsource.adqualitysdk.sdk.i.hi m6840(int r3) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.hi.f2306
            int r1 = r0 + 77
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.hi.f2307 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L14
            r1 = 84
            int r1 = r1 / 0
            switch(r3) {
                case -1: goto L42;
                case 0: goto L3f;
                case 1: goto L3c;
                case 2: goto L39;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L2a;
                case 6: goto L27;
                case 7: goto L24;
                default: goto L13;
            }
        L13:
            goto L17
        L14:
            switch(r3) {
                case -1: goto L42;
                case 0: goto L3f;
                case 1: goto L3c;
                case 2: goto L39;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L2a;
                case 6: goto L27;
                case 7: goto L24;
                default: goto L17;
            }
        L17:
            int r2 = r2 + 63
            int r3 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.hi.f2306 = r3
            int r2 = r2 % 2
            r3 = 0
            if (r2 != 0) goto L23
            return r3
        L23:
            throw r3
        L24:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2309
            return r3
        L27:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2312
            return r3
        L2a:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2310
            int r0 = r0 + 23
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.hi.f2307 = r0
            return r3
        L33:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2311
            return r3
        L36:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2315
            return r3
        L39:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2317
            return r3
        L3c:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2316
            return r3
        L3f:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2314
            return r3
        L42:
            com.ironsource.adqualitysdk.sdk.i.hi r3 = com.ironsource.adqualitysdk.sdk.i.hi.f2313
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hi.m6840(int):com.ironsource.adqualitysdk.sdk.i.hi");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static void m6842() {
        f2308 = new char[]{'`', 196, 196, 191, 191, 193, 198, '\'', 'K', 'E', 'G', 'N', 'I', 'W', 167, 161, 166, 165, 163, 165, 177, 181, 166, 166, 168, '>', 130, 130, 136, 143, 137, 145, 143, 129, ')', 'Y', 'T', 'F', 'F', 'N', 'T', 'Q', 'I', '\"', 'I', 'G', 'G', 'V', 'W', 'P', 'H', '\"', 'D', 'K', 'L', 'F', 'M', '\"', 'C', 'J', 'I', 'G', 'I', 'Q', 'V', 'G', 'G', '&', 'H', 'R', 'T', 'F', 'C', 'K', 'Q', 'I'};
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final int m6843() {
        int i10 = f2306 + 75;
        f2307 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2318;
        }
        int i11 = 28 / 0;
        return this.f2318;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6841(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f2308, i10, cArr, 0, i11);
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
