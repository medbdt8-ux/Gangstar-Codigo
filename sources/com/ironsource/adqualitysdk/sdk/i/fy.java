package com.ironsource.adqualitysdk.sdk.i;

import com.amazon.device.ads.DTBAdRequest;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class fy extends gl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2116 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f2117 = {'\"', '9', 'P', 'k', 'b', 'G', 'I', 'd', 'f', 'o', 'm', 'd', 'I', 'N', 'n', 't', 'm', 'g', 'g', 'G', 'M', 'n', 'i', 'k', 's', 'l', 'm', 's', 'k', '[', '[', 'R', 'A', 'K', '0', 'j', 'q', 'h', 'g', 'n', 't', 'm', 'g'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2118;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bl blVar = new bl(mo6789());
        f2118 = (f2116 + 41) % 128;
        return blVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2118 = (f2116 + 35) % 128;
        String strIntern = m6794(new int[]{0, 34, 0, 23}, "\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000", true).intern();
        int i10 = f2118 + 35;
        f2116 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 92 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2118 = (f2116 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        String strIntern = m6794(new int[]{34, 9, 0, 1}, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000", true).intern();
        int i10 = f2118 + 81;
        f2116 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 44 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2118 + 65) % 128;
        f2116 = i10;
        int i11 = i10 + 81;
        f2118 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 78 / 0;
        }
        return DTBAdRequest.class;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6794(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f2117, i10, cArr, 0, i11);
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
