package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.View;
import jp.maio.sdk.android.MaioAds;

/* JADX INFO: loaded from: classes7.dex */
public final class gq extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2213 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f2214 = {-703176967, -215556522, -320713529, 306485808, 730288994, -1553094261, 306918038, -992744085, -2045020951, 2046078291, -983203271, -673296887, 482960207, -60576405, -456658754, 130623670, -425021715, -603238058};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2215 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6815(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2214.clone();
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

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bv bvVar = new bv(mo6789());
        int i10 = f2215 + 89;
        f2213 = i10 % 128;
        if (i10 % 2 == 0) {
            return bvVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2213 = (f2215 + 61) % 128;
        String strIntern = m6815(new int[]{-1834446001, 1573339463, -598992417, 1647951868, -1980164805, -177281408, -1380262373, 1996605501, 1059561722, 1290412790, -5856478, 1420504072, 1206544569, 1322854130}, 27 - Color.blue(0)).intern();
        f2213 = (f2215 + 71) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2213 + 27;
        f2215 = i10 % 128;
        String strIntern = (i10 % 2 == 0 ? m6815(new int[]{-1361955612, 2088273226}, View.MeasureSpec.makeMeasureSpec(1, 1) + 3) : m6815(new int[]{-1361955612, 2088273226}, 4 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern();
        f2213 = (f2215 + 111) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2213 + 63) % 128;
        f2215 = i10;
        f2213 = (i10 + 97) % 128;
        return MaioAds.class;
    }
}
