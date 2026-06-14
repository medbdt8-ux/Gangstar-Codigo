package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.D5;
import com.my.target.common.MyTargetManager;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class gn extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f2197 = {'9', 'k', 'f', 'd', 'g', 'g', 'W', '`', 'l', 'f', 'l', 'i', 'Z', 'f', 'c', D5.T, 'N', 'n', 'n', 'm', 'n', 'i', 'H', 'Q', 'l', 'f', 'l', 'i', 'j', 'Q', 'S', 's', 'M', 'M', 'n', 'i', 'Z', 174, 168, 174, 178, 181, 184, 172};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2198 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2199;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        by byVar = new by(mo6789());
        int i10 = f2199 + 93;
        f2198 = i10 % 128;
        if (i10 % 2 != 0) {
            return byVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2199 = (f2198 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        String strIntern = m6812(new int[]{0, 36, 0, 0}, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000", true).intern();
        int i10 = f2198 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2199 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 29 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2199 + 83;
        f2198 = i10 % 128;
        return (i10 % 2 == 0 ? m6812(new int[]{36, 8, 66, 4}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001", false) : m6812(new int[]{36, 8, 66, 4}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001", false)).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2199 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        f2198 = i10;
        f2199 = (i10 + 11) % 128;
        return MyTargetManager.class;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6812(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f2197, i10, cArr, 0, i11);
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
