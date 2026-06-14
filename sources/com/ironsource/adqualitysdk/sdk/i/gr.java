package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bu;
import com.mbridge.msdk.MBridgeSDK;
import com.mintegral.msdk.MIntegralSDK;

/* JADX INFO: loaded from: classes7.dex */
public final class gr {

    public static class a extends gl {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f2216 = 93;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f2217 = 1;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f2218;

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻐ */
        public final bg mo6787() {
            bu.c cVar = new bu.c(mo6789());
            int i10 = f2217 + 55;
            f2218 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 6 / 0;
            }
            return cVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            int i10 = f2217 + 3;
            f2218 = i10 % 128;
            return (i10 % 2 != 0 ? m6816("\f\u0001\u0012\u0007\u0005\u0014\u000e￩￭ￎ\u000b\u0004\u0013\rￎ\f\u0001\u0012\u0007\u0005\u0014\u000e\t\rￎ\r\u000f\u0003￫￤\ufff3", 61 >>> (ViewConfiguration.getMinimumFlingVelocity() << 25), false, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 7, Color.green(1) + 15292) : m6816("\f\u0001\u0012\u0007\u0005\u0014\u000e￩￭ￎ\u000b\u0004\u0013\rￎ\f\u0001\u0012\u0007\u0005\u0014\u000e\t\rￎ\r\u000f\u0003￫￤\ufff3", 31 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), true, 29 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 189 - Color.green(0))).intern();
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ｋ */
        public final String mo6789() {
            f2217 = (f2218 + 99) % 128;
            String strIntern = m6816("\u0002\ufffe\u0003\t\ufffa￼\u0007\ufff6\u0001", 10 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), false, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 9, KeyEvent.getDeadChar(0, 0) + 200).intern();
            int i10 = f2218 + 49;
            f2217 = i10 % 128;
            if (i10 % 2 != 0) {
                return strIntern;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            int i10 = (f2218 + 1) % 128;
            f2217 = i10;
            int i11 = i10 + 75;
            f2218 = i11 % 128;
            if (i11 % 2 == 0) {
                return MIntegralSDK.class;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m6816(String str, int i10, boolean z10, int i11, int i12) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (com.ironsource.adqualitysdk.sdk.i.b.f640) {
                try {
                    char[] cArr2 = new char[i10];
                    com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                    while (true) {
                        int i13 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                        if (i13 >= i10) {
                            break;
                        }
                        com.ironsource.adqualitysdk.sdk.i.b.f643 = cArr[i13];
                        cArr2[com.ironsource.adqualitysdk.sdk.i.b.f641] = (char) (com.ironsource.adqualitysdk.sdk.i.b.f643 + i12);
                        int i14 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                        cArr2[i14] = (char) (cArr2[i14] - f2216);
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = i14 + 1;
                    }
                    if (i11 > 0) {
                        com.ironsource.adqualitysdk.sdk.i.b.f642 = i11;
                        char[] cArr3 = new char[i10];
                        System.arraycopy(cArr2, 0, cArr3, 0, i10);
                        int i15 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                        System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                        int i16 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                        System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                    }
                    if (z10) {
                        char[] cArr4 = new char[i10];
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                        while (true) {
                            int i17 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                            if (i17 >= i10) {
                                break;
                            }
                            cArr4[i17] = cArr2[(i10 - i17) - 1];
                            com.ironsource.adqualitysdk.sdk.i.b.f641 = i17 + 1;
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
    }

    public static class b extends gl {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f2219 = 193;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f2220 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f2221;

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻐ */
        public final bg mo6787() {
            bu.d dVar = new bu.d(mo6789());
            f2221 = (f2220 + 29) % 128;
            return dVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            f2220 = (f2221 + 29) % 128;
            String strIntern = m6817("\u0016\u0006\u0011ￒ\u0011\u0013\u0007\uffef￨\ufff7\t\u000b\b\r\u0016￦\ufff1ￒ\u000f\b\u0017\u0011ￒ\t\u000b\b\r", 27 - (KeyEvent.getMaxKeyCode() >> 16), true, 7 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 285 - (ViewConfiguration.getScrollBarSize() >> 8)).intern();
            int i10 = f2220 + 87;
            f2221 = i10 % 128;
            if (i10 % 2 == 0) {
                return strIntern;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ｋ */
        public final String mo6789() {
            f2221 = (f2220 + 67) % 128;
            String strIntern = m6817("\u0007￼\ufffa\t\u0003\ufffe\u0002\u0001\ufff6", 10 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), true, 7 - TextUtils.getCapsMode("", 0, 0), View.resolveSize(0, 0) + 300).intern();
            int i10 = f2220 + 71;
            f2221 = i10 % 128;
            if (i10 % 2 == 0) {
                return strIntern;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            f2220 = (f2221 + 61) % 128;
            return MBridgeSDK.class;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m6817(String str, int i10, boolean z10, int i11, int i12) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (com.ironsource.adqualitysdk.sdk.i.b.f640) {
                try {
                    char[] cArr2 = new char[i10];
                    com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                    while (true) {
                        int i13 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                        if (i13 >= i10) {
                            break;
                        }
                        com.ironsource.adqualitysdk.sdk.i.b.f643 = cArr[i13];
                        cArr2[com.ironsource.adqualitysdk.sdk.i.b.f641] = (char) (com.ironsource.adqualitysdk.sdk.i.b.f643 + i12);
                        int i14 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                        cArr2[i14] = (char) (cArr2[i14] - f2219);
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = i14 + 1;
                    }
                    if (i11 > 0) {
                        com.ironsource.adqualitysdk.sdk.i.b.f642 = i11;
                        char[] cArr3 = new char[i10];
                        System.arraycopy(cArr2, 0, cArr3, 0, i10);
                        int i15 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                        System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                        int i16 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                        System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                    }
                    if (z10) {
                        char[] cArr4 = new char[i10];
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                        while (true) {
                            int i17 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                            if (i17 >= i10) {
                                break;
                            }
                            cArr4[i17] = cArr2[(i10 - i17) - 1];
                            com.ironsource.adqualitysdk.sdk.i.b.f641 = i17 + 1;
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
    }

    public gr() {
    }

    public gr(Context context) {
        context.getApplicationContext();
    }
}
