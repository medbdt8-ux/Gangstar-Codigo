package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.jd;

/* JADX INFO: loaded from: classes7.dex */
public abstract class gl {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2187 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2188 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2189 = -1299084673;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2190 = 96;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2191 = -512387729;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static byte[] f2192 = {-85, 47, -60, -62, 106, -44, 109, 118, -61, 110, -65, -93, -88, 21};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static short[] f2193;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6809(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f2190;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f2192;
                    i14 = bArr != null ? (byte) (bArr[f2189 + i10] + i13) : (short) (f2193[f2189 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f2189 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f2191);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f2192;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f2193;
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

    /* JADX INFO: renamed from: ﻐ */
    public abstract bg mo6787();

    /* JADX INFO: renamed from: ﻛ */
    public abstract String mo6788();

    /* JADX INFO: renamed from: ｋ */
    public abstract String mo6789();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final jd.b m6810() {
        int i10 = f2187 + 63;
        f2188 = i10 % 128;
        if (i10 % 2 == 0) {
            ap.m5057().mo5070().m5150();
            throw null;
        }
        if (!ap.m5057().mo5070().m5150()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6809(1299084673 - KeyEvent.normalizeMetaState(0), (short) ((-25) - View.resolveSize(0, 0)), TextUtils.getOffsetBefore("", 0) + 512387828, (byte) ((-86) - (ViewConfiguration.getLongPressTimeout() >> 16)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 97).intern());
            sb2.append(mo6789());
            return new jd.b(sb2.toString(), m6809(1299084684 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (short) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 90), 512387783 - ImageFormat.getBitsPerPixel(0), (byte) (76 - (ViewConfiguration.getScrollBarSize() >> 8)), (-98) - MotionEvent.axisFromString("")).intern());
        }
        String strM5151 = ap.m5057().mo5070().m5151(mo6789());
        if (TextUtils.isEmpty(strM5151)) {
            int i11 = f2188 + 47;
            f2187 = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 36 / 0;
            }
            return null;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m6809((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1299084672, (short) ((-25) - KeyEvent.getDeadChar(0, 0)), (ViewConfiguration.getTouchSlop() >> 8) + 512387828, (byte) ((-86) - TextUtils.getOffsetAfter("", 0)), 65487 - AndroidCharacter.getMirror('0')).intern());
        sb3.append(mo6789());
        jd.d dVar = new jd.d(sb3.toString(), m6809(TextUtils.indexOf("", "", 0) + 1299084684, (short) (Color.rgb(0, 0, 0) + 16777126), 512387783 - ((byte) KeyEvent.getModifierMetaStateMask()), (byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 75), (-98) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), strM5151);
        f2188 = (f2187 + 97) % 128;
        return dVar;
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract Class mo6790();
}
