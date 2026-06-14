package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import tv.superawesome.sdk.publisher.AwesomeAds;

/* JADX INFO: loaded from: classes7.dex */
public final class gv extends gl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f2238 = {1085970683, 665580639, -1347444778, -572127049, 1391544413, 1376489500, -789398384, -267931789, -116766247, 1306530565, -1480495255, 684531071, 1610512410, -1363639298, -863453654, 1068485057, 518005172, -1639392536};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2239 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2240 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6822(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2238.clone();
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
        ce ceVar = new ce(mo6789());
        int i10 = f2239 + 81;
        f2240 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 1 / 0;
        }
        return ceVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int i10 = f2240 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2239 = i10 % 128;
        int i11 = i10 % 2;
        int[] iArr = {1321766440, 1035066592, -1085414679, 1037011419, -969318662, 1188350061, 384559356, 1983888604, 1831846907, -791325485, 1794732029, 1392896859, 1494067807, -2064636468, -352750273, -1955750679, -332816243, -722570633, 1507401841, -150910145};
        long packedPositionForGroup = ExpandableListView.getPackedPositionForGroup(0);
        String strIntern = (i11 != 0 ? m6822(iArr, 32 << (packedPositionForGroup > 1L ? 1 : (packedPositionForGroup == 1L ? 0 : -1))) : m6822(iArr, (packedPositionForGroup > 0L ? 1 : (packedPositionForGroup == 0L ? 0 : -1)) + 40)).intern();
        int i12 = f2240 + 95;
        f2239 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 93 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2239 = (f2240 + 47) % 128;
        String strIntern = m6822(new int[]{-1732254621, -386760167, 877585796, -435382102, -1900549470, 155912965}, 12 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern();
        f2239 = (f2240 + 27) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2240 + 13;
        f2239 = i10 % 128;
        if (i10 % 2 == 0) {
            return AwesomeAds.class;
        }
        throw null;
    }
}
