package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.widget.ExpandableListView;

/* JADX INFO: loaded from: classes7.dex */
public final class ew extends em {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2011 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2012 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2013 = 64743;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2014 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2015 = 1;

    public ew(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6764(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                j.f2657 = 0;
                while (true) {
                    int i11 = j.f2657;
                    if (i11 < length) {
                        int i12 = (i11 + 2) % 4;
                        int i13 = (i11 + 3) % 4;
                        int i14 = cArr4[i11 % 4] * 32718;
                        char c11 = cArr5[i12];
                        char c12 = (char) ((i14 + c11) % 65535);
                        j.f2656 = c12;
                        cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                        cArr4[i13] = c12;
                        int i15 = j.f2657;
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2012) ^ ((long) f2014)) ^ ((long) f2013));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        long j10;
        int i10;
        int i11 = f2015 + 1;
        f2011 = i11 % 128;
        int i12 = i11 % 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (i12 != 0) {
            j10 = 1;
            i10 = 14070 - (jElapsedRealtime > 1L ? 1 : (jElapsedRealtime == 1L ? 0 : -1));
        } else {
            j10 = 0;
            i10 = (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) + 4724;
        }
        String strIntern = m6764("鷸ꗥ", (char) i10, "\u0000\u0000\u0000\u0000", ExpandableListView.getPackedPositionGroup(j10), "鯙穋甞︒").intern();
        int i13 = f2011 + 19;
        f2015 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 46 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6751(int i10) {
        int i11 = f2015;
        f2011 = (i11 + 63) % 128;
        if (i10 <= 0) {
            return true;
        }
        int i12 = i11 + 17;
        f2011 = i12 % 128;
        if (i12 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
