package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class hl extends gx<View.OnTouchListener> implements View.OnTouchListener {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2329 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2330 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static short[] f2331 = null;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2332 = -912095059;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2333 = 18;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2334 = -2009839192;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static byte[] f2335 = {6, -113, 119, -97, 99, -113, -128, 114, -83, 94, -127, 123, -123, 125, -115, -122, -111, 104, -119, 98, -118, -105, 106, -109, 10, 54, -35, 53, 40, -43, -52, 124, -99, 62, -60, 58, -62, 50, 57, 46, -39, 61, -44, 126, -127, 54, 122, -99, 48, -50, 51, 30};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private b f2336;

    public interface b {
        /* JADX INFO: renamed from: ﾒ */
        boolean mo6420(hl hlVar, View view, MotionEvent motionEvent);
    }

    public hl(View.OnTouchListener onTouchListener, b bVar) {
        super(onTouchListener);
        this.f2336 = bVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6851(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f2333;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f2335;
                    i14 = bArr != null ? (byte) (bArr[f2332 + i10] + i13) : (short) (f2331[f2332 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f2332 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f2334);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f2335;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f2331;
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

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            this.f2336.mo6420(this, view, motionEvent);
            f2329 = (f2330 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        } catch (Throwable th) {
            jz.m7384(m6851(912095059 - TextUtils.indexOf("", "", 0, 0), (short) TextUtils.getTrimmedLength(""), 2009839271 - Gravity.getAbsoluteGravity(0, 0), (byte) ((-116) - Color.red(0)), (-19) - (ViewConfiguration.getTapTimeout() >> 16)).intern(), m6851(912095083 - Drawable.resolveOpacity(0, 0), (short) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (ViewConfiguration.getScrollBarSize() >> 8) + 2009839261, (byte) (51 - Color.alpha(0)), (-19) - Color.blue(0)).intern(), th, false);
        }
        if (mo5358() == null) {
            return false;
        }
        int i10 = f2329 + 83;
        f2330 = i10 % 128;
        if (i10 % 2 == 0) {
            return mo5358().onTouch(view, motionEvent);
        }
        boolean zOnTouch = mo5358().onTouch(view, motionEvent);
        int i11 = 60 / 0;
        return zOnTouch;
    }
}
