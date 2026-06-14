package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class fn extends eb {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2068 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2069;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f2070;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2071;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static fn f2072;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f2073;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f2074;

    static {
        m6777();
        f2072 = new fn();
        f2069 = (f2068 + 39) % 128;
    }

    public fn() {
        super(dm.m6598("", -1));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static void m6777() {
        f2073 = true;
        f2070 = true;
        f2071 = 49;
        f2074 = new char[]{159, 166, 157};
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized fn m6778() {
        fn fnVar;
        int i10 = (f2068 + 101) % 128;
        f2069 = i10;
        fnVar = f2072;
        f2068 = (i10 + 53) % 128;
        return fnVar;
    }

    public final String toString() {
        int i10 = f2069 + 49;
        f2068 = i10 % 128;
        return m6776(null, i10 % 2 == 0 ? TextUtils.indexOf("", "") + 6 : TextUtils.indexOf("", "") + 127, null, "\u0083\u0083\u0082\u0081").intern();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6776(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f2074;
                int i11 = f2071;
                if (f2070) {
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
                if (f2073) {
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

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        dq dqVar = new dq(null);
        int i10 = f2069 + 27;
        f2068 = i10 % 128;
        if (i10 % 2 != 0) {
            return dqVar;
        }
        throw null;
    }
}
