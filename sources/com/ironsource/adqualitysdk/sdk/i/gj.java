package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.inmobi.sdk.InMobiSdk;

/* JADX INFO: loaded from: classes7.dex */
public final class gj extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2178 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2179 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2180 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2181 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2182 = 9147359094060571968L;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bq bqVar = new bq(mo6789());
        f2181 = (f2180 + 91) % 128;
        return bqVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        char touchSlop;
        int maxKeyCode;
        int i10 = f2180 + 79;
        f2181 = i10 % 128;
        if (i10 % 2 != 0) {
            touchSlop = (char) (ViewConfiguration.getTouchSlop() / 93);
            maxKeyCode = KeyEvent.getMaxKeyCode() >>> 8;
        } else {
            touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
            maxKeyCode = KeyEvent.getMaxKeyCode() >> 16;
        }
        String strIntern = m6807("\ud9d7蛸ݵ\ue340ؘ靤漢嘠ᱞ抭鳻\uf707\ue056漗毨\ue3fc썻躭\uf1a0ꂋ⺕ⱗ聬ꠞ", touchSlop, "嵀驫\uf2a1绱", maxKeyCode, "ᑑ\ue747묥⢍").intern();
        f2180 = (f2181 + 65) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        char cIndexOf;
        int windowTouchSlop;
        int i10 = f2181 + 71;
        f2180 = i10 % 128;
        if (i10 % 2 == 0) {
            cIndexOf = (char) (1719 << TextUtils.indexOf((CharSequence) "", 'I', 1, 0));
            windowTouchSlop = ViewConfiguration.getWindowTouchSlop() * 29;
        } else {
            cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 18760);
            windowTouchSlop = ViewConfiguration.getWindowTouchSlop() >> 8;
        }
        return m6807("迌吷ꪚ거베帞", cIndexOf, "嵀驫\uf2a1绱", windowTouchSlop, "ﳡ燌䟑ᑉ").intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2181 + 81) % 128;
        f2180 = i10;
        int i11 = i10 + 63;
        f2181 = i11 % 128;
        if (i11 % 2 == 0) {
            return InMobiSdk.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6807(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2182) ^ ((long) f2178)) ^ ((long) f2179));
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
}
