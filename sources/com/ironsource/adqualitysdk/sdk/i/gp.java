package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.ironsource.mediationsdk.IronSource;

/* JADX INFO: loaded from: classes7.dex */
public final class gp extends gl {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2206 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2207 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static short[] f2208 = null;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static byte[] f2209 = {-103, -120, -108, -99, -77, 124, -106, -108, -64, -78, 90, -98, -120, -100, -106, -99, -116, -86, -113, -100, -106, -113, -42, 96, -103, -120, -108, -99, -109, -100, -106, -108, -96, -46, 88, -107, -93, 52, 35, 47, 56, 46, 55, 49, 47, 59, 0, 0};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2210 = 43;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2211 = 2089838757;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2212 = 746423190;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bt btVar = new bt(mo6789());
        f2207 = (f2206 + 33) % 128;
        return btVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int i10 = f2207 + 99;
        f2206 = i10 % 128;
        String strIntern = (i10 % 2 != 0 ? m6814((ViewConfiguration.getMinimumFlingVelocity() / 104) - 2089838757, (short) (82 >> (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (-746423091) >> Color.alpha(0), (byte) (ViewConfiguration.getKeyRepeatDelay() * 11), 72 % (ViewConfiguration.getMaximumDrawingCacheSize() >>> 17)) : m6814((-2089838757) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) (106 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), Color.alpha(0) - 746423091, (byte) (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 5)).intern();
        f2207 = (f2206 + 31) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2207 + 27;
        f2206 = i10 % 128;
        return (i10 % 2 != 0 ? m6814((-2089838720) << KeyEvent.getDeadChar(1, 0), (short) (102 / TextUtils.indexOf("", "")), Color.blue(1) - 746423085, (byte) (ViewConfiguration.getMinimumFlingVelocity() << 47), 57 << TextUtils.getOffsetBefore("", 1)) : m6814((-2089838720) - KeyEvent.getDeadChar(0, 0), (short) ((-50) - TextUtils.indexOf("", "")), (-746423085) - Color.blue(0), (byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), TextUtils.getOffsetBefore("", 0) - 33)).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2206 + 67;
        f2207 = i10 % 128;
        if (i10 % 2 != 0) {
            return IronSource.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6814(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f2210;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f2209;
                    i14 = bArr != null ? (byte) (bArr[f2211 + i10] + i13) : (short) (f2208[f2211 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f2211 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f2212);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f2209;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f2208;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }
}
