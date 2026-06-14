package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.ViewConfiguration;
import com.tapjoy.Tapjoy;

/* JADX INFO: loaded from: classes7.dex */
public final class gt extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int[] f2232 = {680536997, -312507823, -721121200, -1241121023, -343571284, 564712258, -835053384, -445959939, 709745463, 210422346, 251046601, -151457704, 693031837, -1401449927, 1508340, -351552830, -329834746, 930012760};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2233 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2234;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        cg cgVar = new cg(mo6789());
        int i10 = f2234 + 101;
        f2233 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 99 / 0;
        }
        return cgVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int i10 = f2234 + 77;
        f2233 = i10 % 128;
        int[] iArr = {-856162851, -1629139240, -298838664, 1707833947, 2135556571, 1766729341, 1060104213, 1675777461, -469988339, 1742205124};
        String strIntern = (i10 % 2 == 0 ? m6820(iArr, 16777233 - Color.rgb(0, 0, 1)) : m6820(iArr, Color.rgb(0, 0, 0) + 16777233)).intern();
        int i11 = f2233 + 83;
        f2234 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 60 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2233 + 9;
        f2234 = i10 % 128;
        return (i10 % 2 != 0 ? m6820(new int[]{-298838664, 1707833947, -1859549817, -1057271391}, 96 >> (ViewConfiguration.getScrollDefaultDelay() / 17)) : m6820(new int[]{-298838664, 1707833947, -1859549817, -1057271391}, 6 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2233 + 35;
        f2234 = i10 % 128;
        if (i10 % 2 == 0) {
            return Tapjoy.class;
        }
        int i11 = 85 / 0;
        return Tapjoy.class;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6820(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2232.clone();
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
}
