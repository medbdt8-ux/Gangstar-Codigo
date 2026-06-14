package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.D5;
import com.ironsource.adqualitysdk.sdk.i.cf;
import com.unity3d.services.UnityServices;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class hb extends gl {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2267 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f2268 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f2269 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f2270 = {'r', '~', '|', D5.T, 132, '}', 'x', 131, 136, 'B', 's', 130, 't', 129, 133, 'd', 'b', 'p'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2271 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2272 = 15;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        cf cfVar = new cf(mo6789());
        f2267 = (f2271 + 31) % 128;
        return cfVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2267 = (f2271 + 109) % 128;
        String strIntern = m6830(null, 127 - TextUtils.indexOf("", "", 0), null, "\u008c\u008d\u0081\u0087\u008f\u008e\u008d\u0091\u0089\u0088\u0087\u0086\u0090\u0084\u008c\u008d\u0081\u0087\u008f\u008e\u008d\u008c\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        int i10 = f2271 + 73;
        f2267 = i10 % 128;
        if (i10 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2271 + 69;
        f2267 = i10 % 128;
        return m6830(null, i10 % 2 == 0 ? Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE >> (ViewConfiguration.getScrollBarFadeDuration() << 72) : (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, null, "\u008c\u008b\u0092\u0089\u0088\u0087\u0086\u0085").intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2267 + 31) % 128;
        f2271 = i10;
        int i11 = i10 + 53;
        f2267 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 54 / 0;
        }
        return UnityServices.class;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6830(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f2270;
                int i11 = f2272;
                if (f2268) {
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
                if (f2269) {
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

    public static class e extends gl {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char f2273 = 5;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static char[] f2274 = {'c', 'o', 'm', '.', 'u', 'n', 'i', 't', 'y', '3', 'd', 's', 'e', 'r', 'v', 'a', 'A', 'U', 'f', 'g', 'h', 'j', 'k', 'l', 'p'};

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f2275 = 0;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f2276 = 1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static boolean m6831() {
            boolean zM5269 = ay.m5269(new hb());
            f2275 = (f2276 + 105) % 128;
            return zM5269;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻐ */
        public final bg mo6787() {
            cf.e eVar = new cf.e(mo6789());
            int i10 = f2275 + 47;
            f2276 = i10 % 128;
            if (i10 % 2 != 0) {
                return eVar;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            int i10 = f2275 + 75;
            f2276 = i10 % 128;
            if (i10 % 2 == 0) {
                m6831();
                throw null;
            }
            if (m6831()) {
                return null;
            }
            String strIntern = m6832("\u0001\u0002\u0003\u0004\u0000\t\u0007\b\t\u0005\r\u0000\f\r\u000e\n\u0005\u0001\r\f\u0000\u0012\u000b\f\u0000\u0012\u000e\u0000\u0006\u0007\b\u0002\u000f\u000b\u000f\u0007\u0007\b\u000f\u0001\b\u0007\u000b\t\b\t", 46 - View.combineMeasuredStates(0, 0), (byte) (22 - Color.argb(0, 0, 0, 0))).intern();
            f2276 = (f2275 + 11) % 128;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ｋ */
        public final String mo6789() {
            int iResolveSizeAndState;
            int iRgb;
            int i10 = f2275 + 97;
            f2276 = i10 % 128;
            if (i10 % 2 == 0) {
                iResolveSizeAndState = 3 >> View.resolveSizeAndState(1, 1, 0);
                iRgb = (-16777092) << Color.rgb(1, 1, 0);
            } else {
                iResolveSizeAndState = 8 - View.resolveSizeAndState(0, 0, 0);
                iRgb = (-16777092) - Color.rgb(0, 0, 0);
            }
            return m6832("\u0000\t\u0007\b\u0005\u0012\u000b\f", iResolveSizeAndState, (byte) iRgb).intern();
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            f2275 = (f2276 + 93) % 128;
            if (!(!m6831())) {
                f2276 = (f2275 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
                return null;
            }
            int i10 = f2276 + 61;
            f2275 = i10 % 128;
            if (i10 % 2 == 0) {
                return AdUnitActivity.class;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m6832(String str, int i10, byte b10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.f2124) {
                try {
                    char[] cArr2 = f2274;
                    char c10 = f2273;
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
    }
}
