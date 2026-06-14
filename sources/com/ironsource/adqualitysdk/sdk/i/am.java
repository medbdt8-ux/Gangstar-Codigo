package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class am {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f341 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f342 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f343 = 4;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f344 = {'a', 'd', 'q', '_', 'i', 'n', 't', 'b', 'l', 'o', 'c', 'e', 'f', 'g', 'h', 'j'};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m5032(String str, String str2) {
        if (!ka.m7417(str, 64)) {
            return false;
        }
        int i10 = f342 + 93;
        f341 = i10 % 128;
        if (i10 % 2 == 0) {
            if (!ka.m7417(str2, 87)) {
                return false;
            }
        } else if (!ka.m7417(str2, 64)) {
            return false;
        }
        int i11 = f342 + 109;
        f341 = i11 % 128;
        return i11 % 2 != 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m5034(String str) {
        f342 = (f341 + 111) % 128;
        boolean zEquals = m5033("\u0001\u0002\u0003\u0000\u0005\u0006\u0005\u0007\u0007\u000b\t\n°", TextUtils.indexOf((CharSequence) "", '0') + 14, (byte) (TextUtils.indexOf("", "", 0, 0) + 78)).intern().equals(str);
        int i10 = f341 + 55;
        f342 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 99 / 0;
        }
        return zEquals;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m5036(Map<String, String> map, String str) {
        int i10;
        int i11 = f341 + 79;
        f342 = i11 % 128;
        if (i11 % 2 != 0) {
            map.containsKey(str);
            throw null;
        }
        if (map.containsKey(str)) {
            return false;
        }
        int size = map.size();
        if (m5035(map)) {
            f342 = (f341 + 87) % 128;
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (size < 5 + i10) {
            return false;
        }
        f341 = (f342 + 95) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5033(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f344;
                char c10 = f343;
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m5035(Map<String, String> map) {
        f341 = (f342 + 93) % 128;
        boolean zContainsKey = map.containsKey(m5033("\u0001\u0002\u0003\u0000\u0005\u0006\u0005\u0007\u0007\u000b\t\n°", 13 - View.resolveSize(0, 0), (byte) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 78)).intern());
        f341 = (f342 + 55) % 128;
        return zContainsKey;
    }
}
