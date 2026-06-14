package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;

/* JADX INFO: loaded from: classes7.dex */
public final class fl extends fh<String> {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2058 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2059 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2060 = -412639670;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static byte[] f2061 = {0};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2062 = 390053162;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static short[] f2063 = null;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2064 = 31;

    public fl(String str, dm dmVar) {
        super(dy.m6705(str), dmVar);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6774(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f2064;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f2061;
                    i14 = bArr != null ? (byte) (bArr[f2060 + i10] + i13) : (short) (f2063[f2060 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f2060 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f2062);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f2061;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f2063;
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

    @Override // com.ironsource.adqualitysdk.sdk.i.fh
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6774((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 412639669, (short) (ViewConfiguration.getPressedStateDuration() >> 16), View.MeasureSpec.makeMeasureSpec(0, 0) - 390053128, (byte) (TextUtils.lastIndexOf("", '0', 0, 0) - 115), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 29).intern());
        sb2.append(super.toString());
        sb2.append(m6774((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 412639669, (short) View.combineMeasuredStates(0, 0), (-390053128) - KeyEvent.keyCodeFromString(""), (byte) ((-115) - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (-30) - Gravity.getAbsoluteGravity(0, 0)).intern());
        String string = sb2.toString();
        int i10 = f2059 + 15;
        f2058 = i10 % 128;
        if (i10 % 2 != 0) {
            return string;
        }
        throw null;
    }
}
