package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ak {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static short[] f309 = null;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f310 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f311 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f312 = -979830832;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] f313 = {120, 113, -94, 120, 124, -84, -122, -109, 111, -84, -54, -30, -43, 90, 2, 106, 61, -116, -110, -73, 123, -86, -74, -51, -39, -47, -42, 13, -1, 59, 106, 62, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f314 = 17;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f315 = -522391145;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final af f316;

    public ak(af afVar) {
        this.f316 = afVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static JSONObject m5015(ISAdQualitySegment iSAdQualitySegment) {
        JSONObject jSONObject = new JSONObject(iSAdQualitySegment.getCustomData());
        try {
            if (!TextUtils.isEmpty(iSAdQualitySegment.getName())) {
                jSONObject.put(m5016((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 979830842, (short) ((-86) - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 505614044 - Color.rgb(0, 0, 0), (byte) ((-117) - (ViewConfiguration.getFadingEdgeLength() >> 16)), TextUtils.getCapsMode("", 0, 0) - 13).intern(), iSAdQualitySegment.getName());
            }
            if (iSAdQualitySegment.getAge() != -1) {
                jSONObject.put(m5016(979830845 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (short) (View.MeasureSpec.getSize(0) - 49), (KeyEvent.getMaxKeyCode() >> 16) + 522391260, (byte) (TextUtils.indexOf("", "") - 41), ExpandableListView.getPackedPositionType(0L) - 13).intern(), iSAdQualitySegment.getAge());
            }
            if (!TextUtils.isEmpty(iSAdQualitySegment.getGender())) {
                f311 = (f310 + 13) % 128;
                jSONObject.put(m5016(KeyEvent.normalizeMetaState(0) + 979830848, (short) (View.MeasureSpec.getSize(0) - 105), 522391260 - View.resolveSize(0, 0), (byte) ((-35) - (ViewConfiguration.getTapTimeout() >> 16)), View.combineMeasuredStates(0, 0) - 13).intern(), iSAdQualitySegment.getGender());
            }
            if (iSAdQualitySegment.getLevel() != -1) {
                f311 = (f310 + 109) % 128;
                jSONObject.put(m5016(979830851 - (ViewConfiguration.getTapTimeout() >> 16), (short) (TextUtils.indexOf("", "", 0, 0) + 103), (Process.myTid() >> 22) + 522391260, (byte) ((-24) - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (-13) - Gravity.getAbsoluteGravity(0, 0)).intern(), iSAdQualitySegment.getLevel());
            }
            if (iSAdQualitySegment.getIsPaying() != null) {
                f311 = (f310 + 103) % 128;
                jSONObject.put(m5016(MotionEvent.axisFromString("") + 979830855, (short) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 67), TextUtils.indexOf((CharSequence) "", '0', 0) + 522391261, (byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) - 31), (-13) - TextUtils.indexOf("", "", 0)).intern(), iSAdQualitySegment.getIsPaying().get());
            }
            if (iSAdQualitySegment.getInAppPurchasesTotal() != -1.0d) {
                f311 = (f310 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
                jSONObject.put(m5016(TextUtils.indexOf("", "", 0) + 979830857, (short) ((-110) - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getFadingEdgeLength() >> 16) + 522391260, (byte) (103 - TextUtils.getOffsetBefore("", 0)), (-12) - KeyEvent.getDeadChar(0, 0)).intern(), iSAdQualitySegment.getInAppPurchasesTotal());
            }
            if (iSAdQualitySegment.getUserCreationDate() != 0) {
                f311 = (f310 + 89) % 128;
                jSONObject.put(m5016((Process.myTid() >> 22) + 979830861, (short) (Process.getGidForName("") - 74), View.resolveSize(0, 0) + 522391260, (byte) ((ViewConfiguration.getTouchSlop() >> 8) - 15), (-13) - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), iSAdQualitySegment.getUserCreationDate());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5016(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f314;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f313;
                    i14 = bArr != null ? (byte) (bArr[f312 + i10] + i13) : (short) (f309[f312 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f312 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f315);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f313;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f309;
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m5017(ISAdQualitySegment iSAdQualitySegment) {
        f311 = (f310 + 109) % 128;
        this.f316.m4963(m5016((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 979830831, (short) (116 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), TextUtils.lastIndexOf("", '0', 0, 0) + 522391261, (byte) ((-20) - Process.getGidForName("")), (-6) - KeyEvent.keyCodeFromString("")).intern(), m5015(iSAdQualitySegment));
        int i10 = f310 + 63;
        f311 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 10 / 0;
        }
    }
}
