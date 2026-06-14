package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.View;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class gz extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2248 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2249 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f2250 = {'Q', 165, 166, 167, 174, 178};

    public static class b extends gz {

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f2251 = 1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static boolean f2252 = true;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static boolean f2253 = true;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f2254 = 0;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char[] f2255 = {324, 336, 334, 271, 343, 342, 335, 328, 333, 326, 322, 325, 340, 330, 341, 339, 344, 332, 311, 290, 337, 292};

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f2256 = 225;

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻐ */
        public final bg mo6787() {
            ci ciVar = new ci(mo6789());
            int i10 = f2251 + 33;
            f2254 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 62 / 0;
            }
            return ciVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            f2254 = (f2251 + 25) % 128;
            String strIntern = m6826(null, 127 - View.resolveSize(0, 0), null, "\u008f\u0087\u008a\u008e\u0089\u0096\u008e\u0095\u0094\u008a\u0089\u0088\u0087\u0086\u0093\u0084\u0092\u0090\u0082\u0091\u008f\u008a\u0087\u0084\u0089\u008b\u0087\u0090\u008a\u008f\u0087\u008e\u0084\u008d\u008c\u008b\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            f2251 = (f2254 + 27) % 128;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            int i10 = f2254 + 1;
            int i11 = i10 % 128;
            f2251 = i11;
            if (i10 % 2 == 0) {
                throw null;
            }
            f2254 = (i11 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return VungleApiClient.class;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m6826(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (m.f2969) {
                try {
                    char[] cArr2 = f2255;
                    int i11 = f2256;
                    if (f2253) {
                        int length = bArr.length;
                        m.f2968 = length;
                        char[] cArr3 = new char[length];
                        m.f2970 = 0;
                        while (m.f2970 < m.f2968) {
                            int i12 = m.f2970;
                            int i13 = m.f2968 - 1;
                            int i14 = m.f2970;
                            cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                            m.f2970 = i14 + 1;
                        }
                        return new String(cArr3);
                    }
                    if (f2252) {
                        int length2 = cArr.length;
                        m.f2968 = length2;
                        char[] cArr4 = new char[length2];
                        m.f2970 = 0;
                        while (m.f2970 < m.f2968) {
                            int i15 = m.f2970;
                            int i16 = m.f2968 - 1;
                            int i17 = m.f2970;
                            cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                            m.f2970 = i17 + 1;
                        }
                        return new String(cArr4);
                    }
                    int length3 = iArr.length;
                    m.f2968 = length3;
                    char[] cArr5 = new char[length3];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i18 = m.f2970;
                        int i19 = m.f2968 - 1;
                        int i20 = m.f2970;
                        cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                        m.f2970 = i20 + 1;
                    }
                    return new String(cArr5);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class e extends gz {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static long f2257 = -5585637090306424610L;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f2258 = 0;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f2259 = 1;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m6827(String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (h.f2260) {
                try {
                    char[] cArrM6828 = h.m6828(f2257, cArr, i10);
                    h.f2262 = 4;
                    while (true) {
                        int i11 = h.f2262;
                        if (i11 < cArrM6828.length) {
                            h.f2261 = i11 - 4;
                            cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2257));
                            h.f2262++;
                        } else {
                            str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻐ */
        public final bg mo6787() {
            cc ccVar = new cc(m6827("Ꝫꜜ봎\uf0d9㎦붥ꑾ릖\uf10bㅛ", KeyEvent.getDeadChar(0, 0)).intern());
            int i10 = f2259 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
            f2258 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 30 / 0;
            }
            return ccVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            int i10 = f2259 + 45;
            f2258 = i10 % 128;
            String strIntern = m6827("\ue646\ue625ⓣ\udc3f㢫\u2452\ue548ⁱ\uddee㨟\ud8b4㱪\ue0da⏹핬㏢\uec4f⽦톸㝸\uebc8⫂툤⨐\uf770㘃캖⦈\uf2d7ㆌ쬋ⴶ﹢㴝잏ₓﷲ", i10 % 2 != 0 ? View.resolveSizeAndState(1, 0, 0) : View.resolveSizeAndState(0, 0, 0)).intern();
            f2258 = (f2259 + 41) % 128;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            int i10 = (f2258 + 89) % 128;
            f2259 = i10;
            int i11 = i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
            f2258 = i11 % 128;
            if (i11 % 2 == 0) {
                return com.vungle.warren.VungleApiClient.class;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6825(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f2250, i10, cArr, 0, i11);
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

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2249 = (f2248 + 43) % 128;
        String strIntern = m6825(new int[]{0, 6, 61, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001", true).intern();
        int i10 = f2249 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2248 = i10 % 128;
        if (i10 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }
}
