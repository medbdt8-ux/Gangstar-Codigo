package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class an {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static boolean f345 = false;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f346 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f347;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static boolean f348;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f349;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f350;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f351 = m5038(null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, null, "\u008d\u008f\u0094\u008c\u008a\u0093\u0092\u0082\u0087\u0090\u0091\u008c\u0090\u008f\u0087\u0082\u0089\u0087\u008a\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0086\u0085\u0084\u0083\u0082\u0082\u0081").intern();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f353 = m5038(null, TextUtils.getTrimmedLength("") + 127, null, "\u008d\u008f\u0094\u008c\u008a\u0093\u0092\u0082\u0087\u0090\u0091\u008c\u0090\u008f\u0087\u0082\u0089\u0087\u008a\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u008f\u0086\u0086\u0085\u0084\u0083\u0082\u0082\u0081").intern();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f352 = m5038(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "\u008d\u008f\u0094\u008c\u008a\u0093\u0092\u0082\u0087\u0090\u0091\u008c\u0090\u008f\u0087\u0082\u0089\u0087\u008a\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u0089\u0086\u0086\u0085\u0084\u0083\u0082\u0082\u0081").intern();

    static {
        m5039();
        m5038(null, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 126, null, "£¢¡ \u009f\u009e\u009d\u009c\u008f\u009b\u008a\u0089\u009a\u008a\u0099").intern();
        int i10 = f346 + 41;
        f347 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    public an() {
        m5038(null, 127 - ((Process.getThreadPriority(0) + 20) >> 6), null, "\u0096\u008a\u008c\u0098\u0097\u008c\u0097\u0094\u0089\u0096\u008e\u0094\u0089\u0095\u0082").intern();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m5037() {
        f346 = (f347 + 25) % 128;
        String strIntern = m5038(null, AndroidCharacter.getMirror('0') + 'O', null, "\u0096\u008a\u008c\u0098\u0097\u008c\u0097\u0094\u0089\u0096\u008e\u0094\u0089\u0095\u0082").intern();
        int i10 = f346 + 59;
        f347 = i10 % 128;
        if (i10 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static void m5039() {
        f345 = true;
        f348 = true;
        f349 = Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f350 = new char[]{219, 231, 227, 230, 173, 162, 220, 160, 212, 215, 228, 161, 224, 216, 226, 225, 232, 236, 166, 214, 229, 213, 222, 233, 164, 184, 182, 234, 176, 194, 197, 170, 183, 148, 159};
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5040(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            int i10 = f346 + 25;
            f347 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 74 / 0;
            }
        } else {
            f346 = (f347 + 3) % 128;
            str = "";
        }
        sb2.append(str);
        sb2.append(m5038(null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), null, "\u0086").intern());
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m5041() {
        int i10 = f347;
        String str = this.f352;
        f346 = (i10 + 111) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m5044(String str) {
        f346 = (f347 + 13) % 128;
        String strM5040 = m5040(this.f353, str);
        int i10 = f346 + 101;
        f347 = i10 % 128;
        if (i10 % 2 == 0) {
            return strM5040;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m5042(String str) {
        int i10 = f347 + 63;
        f346 = i10 % 128;
        if (i10 % 2 == 0) {
            m5040(this.f351, str);
            throw null;
        }
        String strM5040 = m5040(this.f351, str);
        f347 = (f346 + 109) % 128;
        return strM5040;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m5043() {
        int i10 = f347 + 77;
        f346 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f351;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5038(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.f2969) {
            try {
                char[] cArr2 = f350;
                int i11 = f349;
                if (f348) {
                    int length = bArr.length;
                    m.f2968 = length;
                    char[] cArr3 = new char[length];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i12 = m.f2970;
                        int i13 = m.f2968 - 1;
                        int i14 = m.f2970;
                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                        m.f2970 = i14 + 1;
                    }
                    return new String(cArr3);
                }
                if (f345) {
                    int length2 = cArr.length;
                    m.f2968 = length2;
                    char[] cArr4 = new char[length2];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i15 = m.f2970;
                        int i16 = m.f2968 - 1;
                        int i17 = m.f2970;
                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                        m.f2970 = i17 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                m.f2968 = length3;
                char[] cArr5 = new char[length3];
                m.f2970 = 0;
                while (m.f2970 < m.f2968) {
                    int i18 = m.f2970;
                    int i19 = m.f2968 - 1;
                    int i20 = m.f2970;
                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                    m.f2970 = i20 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
