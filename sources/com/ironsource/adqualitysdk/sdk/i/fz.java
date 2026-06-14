package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;

/* JADX INFO: loaded from: classes7.dex */
public final class fz extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f2119 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2120 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2121 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f2122 = 61751;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2123 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bf bfVar = new bf(mo6789());
        f2120 = (f2123 + 39) % 128;
        return bfVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2123 = (f2120 + 9) % 128;
        String strIntern = m6795("宴鍋⢑\uecea懄䤦ᜫ螁ᛯ즐遱형뇊\ud96b獀䂺㷁骵嶍䏦ࠚ誧姹啊ᄳⴋ瞣鰗䟷⓴ꛫ麼需ᐇꕵ\uab00ሩ鴿譯䜳䙏ꃽὟꑰﻗ㼌쌥ὲ뜚㟍⢭", (char) TextUtils.indexOf("", ""), "\u0000\u0000\u0000\u0000", TextUtils.getTrimmedLength("") - 1152325530, "昗僨ົข").intern();
        f2123 = (f2120 + 39) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2120 + 109;
        f2123 = i10 % 128;
        return (i10 % 2 == 0 ? m6795("窭농㸽旝➙嘧ᗪᅰ飥䉴ක\uf038㦉⇛", (char) (35268 % (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", 1 / MotionEvent.axisFromString(""), "\ude6e䮗쏍붉") : m6795("窭농㸽旝➙嘧ᗪᅰ飥䉴ක\uf038㦉⇛", (char) (35268 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", MotionEvent.axisFromString("") + 1, "\ude6e䮗쏍붉")).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2123 + 75) % 128;
        f2120 = i10;
        f2123 = (i10 + 31) % 128;
        return IronSourceAdQuality.class;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6795(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2119) ^ ((long) f2121)) ^ ((long) f2122));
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
