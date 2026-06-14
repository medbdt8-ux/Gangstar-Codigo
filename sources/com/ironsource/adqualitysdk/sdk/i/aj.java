package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class aj {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f302 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f303 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f304 = 116;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f305 = -797830256;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] f306 = {-105, 2, -11, 13, -19, 1, 5, 37, -43, 15, -2, -100, 13, -17, 13, 4, 2, -2, 19, -32, 13, -15, 1, 10, 2, 2, -13, -98, 13, -17, 13, 4, 2, -2, 19, -32, 13, -15, 1, 10, 2, 2, -13, 4, -7, -56, 13, -2, 6, -13, 13, 20, -39, 1, 18, -2, -1, 3, -14, -3, 48, -42, 11, -2, -12, 35, 30, -70, 6, 9, -15, 6, -1, 12, 53, -68, 13, -2, 6, -13, 13, -12, -7, 1, 18, -2, -1, 3, -14, -3, 16, -10, 11, -2, -12, 3, 62, -74, 20, -5, -6, -3, 14, -10, 13};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static short[] f307 = null;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f308 = -164124341;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Object m5010(Context context) {
        f303 = (f302 + 89) % 128;
        try {
            Object objInvoke = kd.m7464(m5014(), m5012((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 164124340, (short) ('0' - AndroidCharacter.getMirror('0')), 797830359 - KeyEvent.normalizeMetaState(0), (byte) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (-118) - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), (List<Object>) Arrays.asList(context)).invoke(null, context);
            f302 = (f303 + 75) % 128;
            return objInvoke;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5012(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f304;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f306;
                    i14 = bArr != null ? (byte) (bArr[f308 + i10] + i13) : (short) (f307[f308 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f308 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f305);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f306;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f307;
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m5013(Object obj, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        f302 = (f303 + 39) % 128;
        try {
            kd.m7464(obj, m5012(164124352 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (short) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), TextUtils.indexOf((CharSequence) "", '0', 0) + 797830371, (byte) (ViewConfiguration.getTapTimeout() >> 16), (-117) - (ViewConfiguration.getEdgeSlop() >> 16)).intern(), (List<Object>) Arrays.asList(broadcastReceiver, intentFilter)).invoke(obj, broadcastReceiver, intentFilter);
            int i10 = f303 + 21;
            f302 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Class m5014() {
        f302 = (f303 + 51) % 128;
        Class clsM7454 = kd.m7454(m5012(TextUtils.indexOf("", "", 0) + 164124386, (short) (MotionEvent.axisFromString("") + 1), 797830353 - (Process.myTid() >> 22), (byte) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), Color.green(0) - 117).intern(), false);
        f302 = (f303 + 15) % 128;
        return clsM7454;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m5011(Object obj, BroadcastReceiver broadcastReceiver) {
        f302 = (f303 + 101) % 128;
        try {
            kd.m7464(obj, m5012(164124368 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (short) (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 797830373, (byte) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (-116) - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), (List<Object>) Arrays.asList(broadcastReceiver)).invoke(obj, broadcastReceiver);
            int i10 = f303 + 63;
            f302 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 4 / 0;
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
