package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.ap;
import com.vungle.ads.internal.protos.Sdk;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class as extends ap.AnonymousClass3 {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f422 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static short[] f423 = null;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f424 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f425 = 2005944607;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f426 = 1746368099;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f427 = 34;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] f428 = {75, 77, 69, 91, 72, 65, 74, 73, 86, 74, 68, 9, 16, 0, 11, 23, 25, -18, 13, 5, 27, 8, 1, 10, 9, 22, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final String f429;

    public as(ax axVar) {
        m5149((ViewConfiguration.getTapTimeout() >> 16) - 2005944607, (short) ((Process.myTid() >> 22) - 74), ExpandableListView.getPackedPositionType(0L) - 1746368000, (byte) ((-1) - TextUtils.lastIndexOf("", '0')), (-24) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m5149((-2005944598) - (ViewConfiguration.getJumpTapTimeout() >> 16), (short) (View.MeasureSpec.getMode(0) - 37), Color.alpha(0) - 1746367984, (byte) ((-1) - Process.getGidForName("")), (-34) - Process.getGidForName("")).intern());
        sb2.append(UUID.randomUUID().toString().replace(m5149((-2005944598) - (ViewConfiguration.getFadingEdgeLength() >> 16), (short) (50 - Color.blue(0)), (-1746368054) - (ViewConfiguration.getPressedStateDuration() >> 16), (byte) (ViewConfiguration.getTouchSlop() >> 8), (-32) - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), ""));
        this.f429 = sb2.toString();
        m5093(axVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private JSONObject m5148() {
        f424 = (f422 + 51) % 128;
        JSONObject jSONObjectOptJSONObject = m5092().optJSONObject(m5149(View.MeasureSpec.makeMeasureSpec(0, 0) - 2005944607, (short) ((KeyEvent.getMaxKeyCode() >> 16) - 74), TextUtils.indexOf("", "", 0) - 1746368000, (byte) Color.blue(0), (-24) - (ViewConfiguration.getTapTimeout() >> 16)).intern());
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        JSONObject jSONObject = new JSONObject();
        f424 = (f422 + 93) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m5150() {
        f424 = (f422 + 35) % 128;
        boolean zHas = m5092().has(m5149((ViewConfiguration.getTouchSlop() >> 8) - 2005944607, (short) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 75), (-1746368001) - Process.getGidForName(""), (byte) KeyEvent.normalizeMetaState(0), (-24) - TextUtils.indexOf("", "", 0)).intern());
        int i10 = f422 + 51;
        f424 = i10 % 128;
        if (i10 % 2 != 0) {
            return zHas;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m5151(String str) {
        f424 = (f422 + 111) % 128;
        JSONObject jSONObjectOptJSONObject = m5148().optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        f422 = (f424 + 85) % 128;
        String strOptString = jSONObjectOptJSONObject.optString(m5149((-2005944596) - View.MeasureSpec.getMode(0), (short) ((-10) - TextUtils.indexOf("", "")), (-1746368000) - (KeyEvent.getMaxKeyCode() >> 16), (byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (-18) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern());
        f424 = (f422 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m5152() {
        f422 = (f424 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        String strOptString = m5092().optString(m5149((ViewConfiguration.getScrollDefaultDelay() >> 16) - 2005944598, (short) (View.resolveSize(0, 0) - 69), TextUtils.lastIndexOf("", '0', 0) - 1746367992, (byte) ((-1) - ImageFormat.getBitsPerPixel(0)), TextUtils.getOffsetBefore("", 0) - 31).intern(), this.f429);
        f422 = (f424 + 79) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5149(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f427;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f428;
                    i14 = bArr != null ? (byte) (bArr[f425 + i10] + i13) : (short) (f423[f425 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f425 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f426);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f428;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f423;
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
