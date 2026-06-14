package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public enum hn {
    f2344(-1),
    f2347(0),
    f2345(1),
    f2346(2),
    f2348(3),
    f2340(4),
    f2343(5),
    f2342(6);


    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f2337 = 0;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int[] f2338 = null;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f2339 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private final int f2349;

    static {
        m6855();
        f2337 = (f2339 + 9) % 128;
    }

    hn(int i10) {
        this.f2349 = i10;
    }

    public static hn valueOf(String str) {
        int i10 = f2339 + 39;
        f2337 = i10 % 128;
        if (i10 % 2 == 0) {
            return (hn) Enum.valueOf(hn.class, str);
        }
        Enum.valueOf(hn.class, str);
        throw null;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static hn[] valuesCustom() throws CloneNotSupportedException {
        int i10 = f2337 + 105;
        f2339 = i10 % 128;
        if (i10 % 2 != 0) {
            return (hn[]) values().clone();
        }
        values().clone();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6853(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2338.clone();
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static hn m6854(int i10) {
        int i11 = f2337;
        int i12 = i11 + 35;
        f2339 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
        switch (i10) {
            case -1:
                hn hnVar = f2344;
                int i13 = i11 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                f2339 = i13 % 128;
                if (i13 % 2 != 0) {
                    return hnVar;
                }
                throw null;
            case 0:
                return f2347;
            case 1:
                return f2345;
            case 2:
                return f2346;
            case 3:
                return f2348;
            case 4:
                hn hnVar2 = f2340;
                f2339 = (i11 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
                return hnVar2;
            case 5:
                return f2343;
            case 6:
                return f2342;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static void m6855() {
        f2338 = new int[]{1026415770, -193474746, -1093783655, 534112962, -854648281, -937052388, -1424262381, 877023373, -926198423, 804891018, 980448902, 1880440228, 1687068818, -1996059452, -341715442, -655351680, 1549796004, -1963858257};
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m6856() {
        int i10 = (f2339 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        f2337 = i10;
        int i11 = this.f2349;
        int i12 = i10 + 99;
        f2339 = i12 % 128;
        if (i12 % 2 != 0) {
            return i11;
        }
        throw null;
    }
}
