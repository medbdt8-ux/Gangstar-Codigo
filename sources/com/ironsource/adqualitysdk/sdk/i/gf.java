package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewConfiguration;
import io.bidmachine.BidMachine;

/* JADX INFO: loaded from: classes7.dex */
public final class gf extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2151 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2152 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f2153 = {'i', 'o', '.', 'b', 'd', 'm', 'a', 'c', 'h', 'n', 'e', 'B', 'M', 'j', 'k', 'l'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2154 = 4;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bm bmVar = new bm(mo6789());
        f2152 = (f2151 + 63) % 128;
        return bmVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int threadPriority;
        int i10;
        int i11 = f2152 + 55;
        f2151 = i11 % 128;
        if (i11 % 2 == 0) {
            threadPriority = ((Process.getThreadPriority(1) % 29) % 93) * 4;
            i10 = 27 >> (TypedValue.complexToFraction(1, 2.0f, 1.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(1, 2.0f, 1.0f) == 0.0f ? 0 : -1));
        } else {
            threadPriority = 24 - ((Process.getThreadPriority(0) + 20) >> 6);
            i10 = 124 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
        }
        return m6801("\u0001\u0002\u0003\u0000\u0004\b\u0006\u0007\u0004\u000b\u0001\b\u000e\u0006\b\u0003\b\u0000\u0007\u0004\f\u0004\n\u000b", threadPriority, (byte) i10).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2152 = (f2151 + 15) % 128;
        String strIntern = m6801("\u0000\u0001\u0005\u0006\u0007\u0004\f\u0004\n\u000b", 10 - (ViewConfiguration.getTapTimeout() >> 16), (byte) (Gravity.getAbsoluteGravity(0, 0) + 5)).intern();
        f2152 = (f2151 + 39) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2152 + 105) % 128;
        f2151 = i10;
        f2152 = (i10 + 77) % 128;
        return BidMachine.class;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6801(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f2153;
                char c10 = f2154;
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
