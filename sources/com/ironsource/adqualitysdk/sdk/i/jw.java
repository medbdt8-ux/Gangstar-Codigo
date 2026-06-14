package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import java.io.UnsupportedEncodingException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public final class jw {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2898 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2899 = 120;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f2900 = {184, 193, 224, 172, 238, 171, 174, 235, 198, 231, 202, 227, 196, 158, 187, 176, 175, 221, 165, 230, 177, 220, 189, 239, 199, 188, 153, 205, 204, 190, 152, 130, 185, 237, 236, 225, 228, 234, 178};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f2901 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2902 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f2903 = true;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m7345(String str) {
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(m7346(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "\u009b\u009a\u0091\u008b\u0099\u0098\u0097\u0096\u008b\u0095\u0094\u008f\u0093\u008b\u0092\u0091\u0090\u008a\u008f\u008e\u008d\u0086\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern().getBytes(m7346(null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), null, "\u0090\u0093\u009e\u009d\u009c").intern()), mac.getAlgorithm()));
            String strM7055 = id.m7055(mac.doFinal(str.replaceAll(m7346(null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, null, "\u009f").intern(), "").replaceAll(m7346(null, 127 - (ViewConfiguration.getJumpTapTimeout() >> 16), null, " ").intern(), "").getBytes(m7346(null, 128 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), null, "\u0090\u0093\u009e\u009d\u009c").intern())));
            f2898 = (f2902 + 25) % 128;
            return strM7055;
        } catch (Exception e10) {
            String strIntern = m7346(null, (-16777089) - Color.rgb(0, 0, 0), null, "\u0088¥¤£\u009c\u0083£¢¡").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7346(null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, null, "\u009f§¦\u008a¦¦\u0097").intern());
            sb2.append(e10.getLocalizedMessage());
            k.m7411(strIntern, sb2.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7346(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f2900;
                int i11 = f2899;
                if (f2903) {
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
                if (f2901) {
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
