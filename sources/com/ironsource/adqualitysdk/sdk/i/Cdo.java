package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.do, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
public final class Cdo {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1791 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1792 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char[] f1793 = {'t', 12984, 26098, 38950, 35939, 48807, 59860, 5176, 18294, 29090, 'p', 12960, 26096, 38946, 52073, 64950, 'a', 12962, 26102, 38954, 52082, 64940, 12530, 25390, 38509, 51386, 'v', 12968, 26087, 38964, 52034, 64940, 12522, 25395, 38509, 51387, 24836, 21463, 1171, 63846, 43550, 40147, 20866, 583, 63292, 43487, 39565, 20300, 26, 62156};

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f1794 = 1423129208504595137L;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String f1795;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f1796;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ISAdQualityAdType f1797;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f1798;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<String> f1799;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private JSONObject f1800;

    public Cdo(JSONObject jSONObject) {
        this.f1797 = ISAdQualityAdType.UNKNOWN;
        this.f1798 = dy.m6705(jSONObject.optString(m6611((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 4 - View.combineMeasuredStates(0, 0)).intern()));
        String strM6705 = dy.m6705(jSONObject.optString(m6611(Gravity.getAbsoluteGravity(0, 0) + 4, (char) (35841 - ImageFormat.getBitsPerPixel(0)), TextUtils.getTrimmedLength("") + 6).intern()));
        if (!TextUtils.isEmpty(strM6705)) {
            this.f1797 = ISAdQualityAdType.fromInt(Integer.parseInt(strM6705));
        }
        this.f1800 = jSONObject.optJSONObject(m6611(10 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) View.MeasureSpec.getMode(0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 6).intern());
        this.f1799 = kb.m7440(jSONObject, m6611(16 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new ArrayList());
        this.f1796 = dy.m6705(jSONObject.optString(m6611(26 - (Process.myPid() >> 22), (char) (TextUtils.lastIndexOf("", '0', 0) + 1), AndroidCharacter.getMirror('0') - '&').intern()));
        this.f1795 = dy.m6705(jSONObject.optString(m6611(36 - (ViewConfiguration.getScrollBarSize() >> 8), (char) ((Process.myTid() >> 22) + 24947), 14 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern()));
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final String m6612() {
        int i10 = f1792 + 89;
        f1791 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1795;
        }
        int i11 = 62 / 0;
        return this.f1795;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m6613() {
        int i10 = f1792 + 19;
        int i11 = i10 % 128;
        f1791 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        String str = this.f1798;
        int i12 = i11 + 3;
        f1792 = i12 % 128;
        if (i12 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final List<String> m6614() {
        int i10 = f1791;
        List<String> list = this.f1799;
        int i11 = i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1792 = i11 % 128;
        if (i11 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final JSONObject m6615() {
        int i10 = f1791 + 75;
        f1792 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1800;
        }
        int i11 = 86 / 0;
        return this.f1800;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ISAdQualityAdType m6616() {
        int i10 = f1791 + 61;
        f1792 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1797;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m6617() {
        int i10 = (f1792 + 81) % 128;
        f1791 = i10;
        String str = this.f1796;
        int i11 = i10 + 39;
        f1792 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 7 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6611(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1793[i10 + i12]) ^ (((long) i12) * f1794)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
