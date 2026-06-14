package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class co {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1369 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int[] f1370 = {935180641, 1208374281, -1317168761, 506205414, 1437831521, -1145031196, 642283646, 1682042332, -244047611, -888438862, 1540391613, 1159366246, 652207842, -571866262, -1963751644, 1505542598, -1882426196, -1085796640};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1371 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m6211(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6213(new int[]{788138401, -1801015166}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 4).intern());
        sb2.append(str);
        k.m7408(sb2.toString(), str2);
        f1371 = (f1369 + 11) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6213(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1370.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m6214(String str, String str2, Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6213(new int[]{-439434160, -382290117}, (ViewConfiguration.getTapTimeout() >> 16) + 4).intern());
        sb2.append(str);
        jz.m7382(sb2.toString(), str2, Integer.toHexString(str2.hashCode()), th, null, false);
        int i10 = f1371 + 35;
        f1369 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m6212(String str, String str2, Throwable th) {
        f1369 = (f1371 + 15) % 128;
        m6214(str, str2, th);
        int i10 = f1371 + 21;
        f1369 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 59 / 0;
        }
    }
}
