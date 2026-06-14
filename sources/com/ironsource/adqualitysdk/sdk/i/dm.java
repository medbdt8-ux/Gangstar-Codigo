package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class dm {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1774 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1775 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1776 = 28;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1777;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private int f1778;

    private dm(String str, int i10) {
        this.f1777 = str;
        this.f1778 = i10;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static dm m6598(String str, int i10) {
        f1774 = (f1775 + 29) % 128;
        if (s.m7541().m7566()) {
            return new dm(str, i10);
        }
        int i11 = f1774 + 19;
        f1775 = i11 % 128;
        if (i11 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6599(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f1776);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1777);
        sb2.append(m6599("\u0000", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), true, 1 - (ViewConfiguration.getJumpTapTimeout() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 85).intern());
        sb2.append(this.f1778);
        String string = sb2.toString();
        f1775 = (f1774 + 21) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final int m6600() {
        int i10 = f1774;
        int i11 = this.f1778;
        f1775 = (i10 + 97) % 128;
        return i11;
    }
}
