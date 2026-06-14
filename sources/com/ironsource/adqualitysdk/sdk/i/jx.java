package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.ExpandableListView;
import androidx.compose.material.MenuKt;
import androidx.media3.extractor.ts.TsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class jx {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2904 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2905;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static JSONObject f2906;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static JSONObject f2907;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2908;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f2909;

    static {
        m7360();
        f2907 = null;
        int i10 = f2905 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2904 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 56 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static synchronized JSONObject m7347() {
        JSONObject jSONObject;
        int i10 = (f2904 + 71) % 128;
        f2905 = i10;
        jSONObject = f2906;
        f2904 = (i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static synchronized JSONObject m7348() {
        try {
            f2904 = (f2905 + 101) % 128;
            if (f2907 == null) {
                JSONObject jSONObject = new JSONObject();
                f2907 = jSONObject;
                try {
                    jSONObject.put(m7369("\u0000", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1, false, 1 - Color.green(0), 160 - ImageFormat.getBitsPerPixel(0)).intern(), -1);
                    f2907.put(m7369("\u0000", 1 - (ViewConfiguration.getJumpTapTimeout() >> 16), false, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 146 - TextUtils.getTrimmedLength("")).intern(), -1);
                    f2904 = (f2905 + 111) % 128;
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2907;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static JSONObject m7349() {
        JSONObject jSONObjectM7436;
        int i10 = f2904 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2905 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObjectM7436 = kb.m7436(m7347());
            int i11 = 44 / 0;
        } else {
            jSONObjectM7436 = kb.m7436(m7347());
        }
        f2905 = (f2904 + 37) % 128;
        return jSONObjectM7436;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int m7350() {
        f2904 = (f2905 + 83) % 128;
        int iOptInt = m7364().optInt(m7369("\u0000", (ViewConfiguration.getWindowTouchSlop() >> 8) + 1, false, -TextUtils.lastIndexOf("", '0', 0, 0), 146 - View.combineMeasuredStates(0, 0)).intern());
        f2905 = (f2904 + 75) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m7354() {
        int i10 = f2905 + 13;
        f2904 = i10 % 128;
        if (i10 % 2 != 0) {
            return Build.VERSION.RELEASE;
        }
        String str = Build.VERSION.RELEASE;
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static void m7360() {
        f2909 = new char[]{'9', 'n', 'q', 'o', 135, 275, 285, 268, 257, 273, 276, 272, 277, 261, 261, 284, 282, 282, 243, 238, 277, 241, 237, 272, 278, 286, 280, 277, 276, 237, 245, 282, 277, 275, 275, 285, 268, 259, 278, 285, 279, 272, 277, 243, 237, 278, 282, 280, 240, 245, 282, 277, 138, 239, 244, 283, 283, 285, 262, 263, 289, 281, 279, 284, 281, 276, 236, 241, 281, 283, 279, 238, 244, 278, 273, 280, 286, 279, 260, 270, 280, 273, 281, 284, 281, 257, 221, 238, 277, 278, 281, 287, 279, 273, 238, 242, '\"', '[', 'r', 'p', 'p', 'I', 'I', 'l', 'l', 't', 'n', 'k', 'j', 'C', 'I', 'k', 'j', 'k', 'e', 'i', 'G', 'I', 'n', 'q', 'o', '1', 'k', 'n', 'o', 'o', 'n', 'v', 'm', 136, 261, 257, 263, '{', 247, 246, 251, '9', 't', 'x', 'u', 't', 254, 277, 275, 275, 236, 230, 265, 271, 279, 273, 270, 269, 230, 228, 268, 277, 237, 227, 266, 268, 229, 234, 268, 271, 280, 278, 275, 273, 232, 237, 279, 269, 263, 265, 'L', 146, 147, 147, 146, 154, 146, 141, 146, 146, 141, 136, 'U', 175, 177, 176, 179, '@', 128, 'w', 't', ':', 'k', 'g', 'k', 'l', 249, 252, 256, 238, '7', 'n', 'h', 'g', '6', 'g', 'h', 'n', 'o', 227, 226, 221, '6', 'n', 'q', 'j', '6', 'g', 'j', 'p', '2', 'h', 'j', 'e', 'h', 'n', 'F', 'C', 'j', 'k', 'f', 'd', 'b', '@', 'I', 'p', 'p', 'r', '[', '\\', 'q', 'i', 'm', 'm', 'B', 'G', 'q', 'J', 'G', 'j', 'j', 'k', 'D', 215, 203, 203, 189, 187, 187, 185, 166, 230, 231, 225, 235, 235, 225, 229, 234, 221, 232, 166, 220, 225, 231, 234, 220, 230, 217, 189, 204, 185, 204, 203, 215, 193, 190, 193, 207, '9', 'l', 'n', 'u', 139, 281, 288, 250, 251, 290, 248, 246, 287, 290, 287, 261, 222, 227, 268, 291, 289, 289, 250, 241, 275, 277, 279, 284, 283, 244, 242, 274, 283, 293, 285, 284, 294, 253, 247, 281, 286};
        f2908 = 42;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7366(JSONObject jSONObject) {
        f2904 = (f2905 + 45) % 128;
        try {
            jSONObject.put(m7359(new int[]{0, 4, 0, 0}, "\u0001\u0000\u0001\u0001", false).intern(), m7364());
            int i10 = f2904 + 13;
            f2905 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 0 / 0;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int m7368() {
        JSONObject jSONObjectM7364;
        String strM7369;
        int i10 = f2904 + 37;
        f2905 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObjectM7364 = m7364();
            ViewConfiguration.getScrollBarSize();
            strM7369 = m7369("\u0000", 0, true, 0 % Color.argb(0, 1, 0, 0), 26548 >> Color.red(1));
        } else {
            jSONObjectM7364 = m7364();
            strM7369 = m7369("\u0000", 1 - (ViewConfiguration.getScrollBarSize() >> 8), false, 1 - Color.argb(0, 0, 0, 0), Color.red(0) + 161);
        }
        return jSONObjectM7364.optInt(strM7369.intern());
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7356(Application application) {
        int i10 = (f2904 + 57) % 128;
        f2905 = i10;
        if (application != null) {
            f2904 = (i10 + 109) % 128;
            m7351(application.getApplicationContext());
        }
        f2904 = (f2905 + 83) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static synchronized void m7361(Activity activity) {
        if (activity != null) {
            try {
                int i10 = f2904 + 41;
                f2905 = i10 % 128;
                if (i10 % 2 != 0) {
                    m7351(activity.getApplicationContext());
                    throw null;
                }
                m7351(activity.getApplicationContext());
                f2904 = (f2905 + 55) % 128;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m7355(int i10, int i11) {
        int i12 = f2904;
        int i13 = i12 + 29;
        f2905 = i13 % 128;
        if (i13 % 2 != 0) {
            try {
                int i14 = 23 / 0;
                if (i10 <= 0) {
                    return;
                }
            } catch (Throwable th) {
                k.m7410(m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", 11 - (ViewConfiguration.getTapTimeout() >> 16), false, 8 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 142).intern(), m7359(new int[]{96, 25, 0, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false).intern(), th);
                return;
            }
        } else if (i10 <= 0) {
            return;
        }
        int i15 = i12 + 111;
        f2905 = i15 % 128;
        if (i15 % 2 != 0) {
            throw null;
        }
        if (i11 > 0) {
            JSONObject jSONObjectM7348 = m7348();
            jSONObjectM7348.put(m7369("\u0000", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), false, 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 161).intern(), i11);
            jSONObjectM7348.put(m7369("\u0000", 1 - KeyEvent.keyCodeFromString(""), false, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, 146 - TextUtils.getOffsetBefore("", 0)).intern(), i10);
            f2904 = (f2905 + 23) % 128;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7363(JSONObject jSONObject) {
        JSONObject jSONObjectM7349 = m7349();
        if (jSONObjectM7349 != null) {
            int i10 = f2904 + 61;
            f2905 = i10 % 128;
            int i11 = i10 % 2;
            kb.m7438(jSONObject, jSONObjectM7349);
            if (i11 != 0) {
                throw null;
            }
        }
        f2905 = (f2904 + 89) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static synchronized void m7351(Context context) {
        if (context != null) {
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService(m7369("\t\ufffb\u0000\ufff6\u0001\t", 6 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), false, View.MeasureSpec.getSize(0) + 6, 151 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
                if (windowManager != null) {
                    int i10 = f2904 + 89;
                    f2905 = i10 % 128;
                    if (i10 % 2 != 0 || Build.VERSION.SDK_INT >= 30) {
                        try {
                            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                            if (bounds != null) {
                                int i11 = f2905 + 9;
                                f2904 = i11 % 128;
                                if (i11 % 2 != 0) {
                                    m7355(bounds.height(), bounds.width());
                                    return;
                                } else {
                                    m7355(bounds.height(), bounds.width());
                                    throw null;
                                }
                            }
                        } catch (Throwable th) {
                            k.m7410(m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", ExpandableListView.getPackedPositionChild(0L) + 12, false, 8 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 143).intern(), m7359(new int[]{4, 48, 170, 9}, "\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001", false).intern(), th);
                        }
                    }
                }
                Resources resources = context.getResources();
                if (resources != null) {
                    int i12 = f2904 + 17;
                    f2905 = i12 % 128;
                    if (i12 % 2 != 0) {
                        m7353(resources.getDisplayMetrics());
                        int i13 = 4 / 0;
                    } else {
                        m7353(resources.getDisplayMetrics());
                    }
                }
            } catch (Throwable th2) {
                k.m7410(m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", (ViewConfiguration.getEdgeSlop() >> 16) + 11, false, 8 - (ViewConfiguration.getPressedStateDuration() >> 16), 143 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), m7359(new int[]{52, 44, 171, 7}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", true).intern(), th2);
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m7367(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            return false;
        }
        f2904 = (f2905 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        if (i10 > m7368()) {
            return false;
        }
        f2905 = (f2904 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        if (i11 > m7350()) {
            return false;
        }
        f2904 = (f2905 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7362(Intent intent) {
        int intExtra;
        int intExtra2;
        JSONObject jSONObject = new JSONObject();
        if (intent != null) {
            try {
                int intExtra3 = -1;
                if (intent.hasExtra(m7369("\ufffa\u0006\u0002\u000b��\ufffb", 7 - View.MeasureSpec.makeMeasureSpec(0, 0), false, (ViewConfiguration.getWindowTouchSlop() >> 8) + 1, 148 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                    f2905 = (f2904 + 35) % 128;
                    intExtra = intent.getIntExtra(m7369("\ufffa\u0006\u0002\u000b��\ufffb", 7 - TextUtils.indexOf("", "", 0, 0), false, Color.rgb(0, 0, 0) + 16777217, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 148).intern(), -1);
                } else {
                    intExtra = -1;
                }
                jSONObject.put(m7369("\ufff6\u0000\u0004\b", '4' - AndroidCharacter.getMirror('0'), true, 1 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 150 - TextUtils.indexOf("", "")).intern(), intExtra);
                if (intent.hasExtra(m7369("\ufffa\u000b\ufffa\u0001\u0001", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 4, false, 4 - Gravity.getAbsoluteGravity(0, 0), 150 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern())) {
                    f2905 = (f2904 + 89) % 128;
                    intExtra2 = intent.getIntExtra(m7369("\ufffa\u000b\ufffa\u0001\u0001", Drawable.resolveOpacity(0, 0) + 5, false, 4 - View.MeasureSpec.getSize(0), (ViewConfiguration.getLongPressTimeout() >> 16) + 149).intern(), -1);
                } else {
                    intExtra2 = -1;
                }
                if (intent.hasExtra(m7369("\u000b\ufffb\ufff9\u0004�", 5 - (ViewConfiguration.getScrollBarSize() >> 8), false, 5 - (ViewConfiguration.getTapTimeout() >> 16), 147 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())) {
                    int i10 = f2905 + 109;
                    f2904 = i10 % 128;
                    intExtra3 = intent.getIntExtra(i10 % 2 == 0 ? m7369("\u000b\ufffb\ufff9\u0004�", 5 >> Gravity.getAbsoluteGravity(0, 1), true, 3 << (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 27952 >>> (ExpandableListView.getPackedPositionForChild(0, 1) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 1) == 0L ? 0 : -1))).intern() : m7369("\u000b\ufffb\ufff9\u0004�", 5 - Gravity.getAbsoluteGravity(0, 0), false, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 4, 145 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), -1);
                }
                jSONObject.put(m7369("\b\ufffe\u0006\ufff4", TextUtils.indexOf("", "", 0) + 4, true, 4 - (ViewConfiguration.getLongPressTimeout() >> 16), 153 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), Math.round((intExtra2 * 100.0f) / intExtra3));
            } catch (Throwable th) {
                String strIntern = m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", View.resolveSizeAndState(0, 0, 0) + 11, false, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 7, 143 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m7359(new int[]{299, 37, 177, 13}, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false).intern());
                sb2.append(th.getLocalizedMessage());
                k.m7411(strIntern, sb2.toString());
            }
        }
        m7370(jSONObject);
        int i11 = f2905 + 103;
        f2904 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static JSONObject m7364() {
        f2905 = (f2904 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        JSONObject jSONObjectM7436 = kb.m7436(m7348());
        int i10 = f2904 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2905 = i10 % 128;
        if (i10 % 2 == 0) {
            return jSONObjectM7436;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7365(Context context, JSONObject jSONObject, boolean z10) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m7359(new int[]{176, 12, 36, 6}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000", false).intern());
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m7359(new int[]{TsExtractor.TS_PACKET_SIZE, 5, 69, 1}, "\u0000\u0001\u0000\u0001\u0001", false).intern());
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            if (networkInfo != null) {
                jSONObject.put(m7359(new int[]{193, 4, 13, 0}, "\u0001\u0001\u0001\u0001", true).intern(), networkInfo.getState());
                if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    f2904 = (f2905 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
                    jSONObject.put(m7359(new int[]{197, 5, 0, 3}, "\u0000\u0000\u0001\u0000\u0001", true).intern(), networkInfo.getType());
                    jSONObject.put(m7359(new int[]{202, 4, 140, 1}, null, true).intern(), networkInfo.getTypeName());
                    jSONObject.put(m7369("\u0002\ufff7\b\u0005\ufffe", 5 - TextUtils.getOffsetBefore("", 0), false, (-16777211) - Color.rgb(0, 0, 0), TextUtils.getCapsMode("", 0, 0) + 149).intern(), networkInfo.getSubtype());
                    jSONObject.put(m7369("\u0001\ufff6\u0007\u0004", TextUtils.indexOf("", "", 0) + 4, false, Color.alpha(0) + 4, Color.alpha(0) + 150).intern(), networkInfo.getSubtypeName());
                    jSONObject.put(m7359(new int[]{206, 4, 0, 4}, "\u0001\u0001\u0000\u0001", true).intern(), telephonyManager.getNetworkOperator());
                    jSONObject.put(m7359(new int[]{210, 4, 0, 0}, "\u0001\u0001\u0001\u0001", false).intern(), telephonyManager.getNetworkOperatorName());
                    jSONObject.put(m7359(new int[]{Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 4, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 1}, "\u0000\u0000\u0001\u0001", false).intern(), telephonyManager.getNetworkCountryIso());
                    if (z10) {
                        f2905 = (f2904 + 85) % 128;
                        jSONObject.put(m7359(new int[]{Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 4, 0, 1}, "\u0001\u0000\u0000\u0001", true).intern(), telephonyManager.getSimOperator());
                        jSONObject.put(m7359(new int[]{Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 4, 0, 0}, "\u0001\u0001\u0001\u0001", false).intern(), telephonyManager.getSimOperatorName());
                    }
                }
            }
        } catch (Throwable th) {
            k.m7410(m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", 12 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), false, 8 - View.resolveSizeAndState(0, 0, 0), Drawable.resolveOpacity(0, 0) + 143).intern(), m7359(new int[]{Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 33, 0, 19}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001", true).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static synchronized void m7370(JSONObject jSONObject) {
        int i10 = f2904 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2905 = i10 % 128;
        if (i10 % 2 != 0) {
            f2906 = jSONObject;
            throw null;
        }
        f2906 = jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7369(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f2908);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7357(Context context, JSONObject jSONObject) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(m7359(new int[]{Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 8, 0, 7}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000", false).intern());
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jSONObject.put(m7359(new int[]{129, 4, 154, 0}, "\u0000\u0001\u0000\u0000", true).intern(), memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            jSONObject.put(m7369("\u0000\u0000\u0007\ufffb", (ViewConfiguration.getTapTimeout() >> 16) + 4, false, 4 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 151 - Color.green(0)).intern(), memoryInfo.threshold / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            if (memoryInfo.lowMemory) {
                jSONObject.put(m7359(new int[]{Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 4, 138, 0}, "\u0001\u0000\u0001\u0001", false).intern(), memoryInfo.lowMemory);
            }
            f2905 = (f2904 + 1) % 128;
            jSONObject.put(m7369("\u0004\u0004��", Color.argb(0, 0, 0, 0) + 4, true, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 4, 154 - TextUtils.indexOf("", "", 0, 0)).intern(), memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            f2904 = (f2905 + 111) % 128;
        } catch (Throwable th) {
            String strIntern = m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", 11 - (ViewConfiguration.getPressedStateDuration() >> 16), false, 8 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.blue(0) + 143).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7369("￦\uffc1ￛ\u0006\b\u0002\u0014\u0016\uffc1\u001a\u0013\u0010\u000e\u0006\u000e\uffc1\b\u000f\n\u0015\u0015\u0006\b\uffc1\u0013\u0010\u0013\u0013", 28 - View.getDefaultSize(0, 0), true, 1 - View.getDefaultSize(0, 0), 137 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
            sb2.append(th.getLocalizedMessage());
            k.m7411(strIntern, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m7353(DisplayMetrics displayMetrics) {
        if (displayMetrics != null) {
            f2905 = (f2904 + 79) % 128;
            m7355(displayMetrics.heightPixels, displayMetrics.widthPixels);
            f2905 = (f2904 + 111) % 128;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7352(Context context, JSONObject jSONObject) {
        f2905 = (f2904 + 19) % 128;
        try {
            if (!(!jv.m7340(context, m7359(new int[]{259, 36, MenuKt.InTransitionDuration, 26}, null, true).intern()))) {
                f2904 = (f2905 + 23) % 128;
                WifiInfo connectionInfo = ((WifiManager) context.getSystemService(m7369("\f\ufffe\ufffb\ufffe", 3 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), false, 5 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 149 - Color.green(0)).intern())).getConnectionInfo();
                jSONObject.put(m7359(new int[]{295, 4, 0, 3}, "\u0001\u0001\u0001\u0001", true).intern(), connectionInfo.getSupplicantState());
                if (connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
                    jSONObject.put(m7369("\u0007\ufff6\u0002\u0003", 4 - Color.alpha(0), false, (KeyEvent.getMaxKeyCode() >> 16) + 4, TextUtils.lastIndexOf("", '0', 0, 0) + 155).intern(), connectionInfo.getRssi());
                    jSONObject.put(m7369("\u0000\u0003\ufff6\u0007", 4 - KeyEvent.keyCodeFromString(""), true, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 3, 154 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), connectionInfo.getLinkSpeed());
                }
            }
            f2905 = (f2904 + 77) % 128;
        } catch (Throwable th) {
            k.m7410(m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 12, false, 9 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 143).intern(), m7369("ￂ\u000b\b\u000b\u0019ￂ\t\u0010\u000b\u0006\u0006\u0003ￂ\u0014\u0011\u0014\u0014\uffe7\u0016\u0010\u0007\u0018\u0007ￂ\u0011\u0016ￂ\u0011\b\u0010\u000b", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 30, true, 18 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 136 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7358(JSONObject jSONObject) {
        long totalRxBytes;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        int i10 = f2904 + 65;
        f2905 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                totalRxBytes = TrafficStats.getTotalRxBytes();
                jCurrentTimeMillis = System.currentTimeMillis();
                jCurrentTimeMillis2 = System.currentTimeMillis();
                int i11 = 40 / 0;
                if (totalRxBytes != -1) {
                    long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                    jSONObject.put(m7359(new int[]{Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 4, 3, 0}, "\u0001\u0001\u0000\u0001", true).intern(), Math.round((totalRxBytes2 - totalRxBytes) * (1000.0f / (jCurrentTimeMillis2 - jCurrentTimeMillis))));
                    jSONObject.put(m7369("\u0004\ufffb\u0005\uffff", 4 - TextUtils.indexOf("", "", 0), true, '2' - AndroidCharacter.getMirror('0'), ExpandableListView.getPackedPositionChild(0L) + 158).intern(), totalRxBytes2);
                }
            } else {
                totalRxBytes = TrafficStats.getTotalRxBytes();
                jCurrentTimeMillis = System.currentTimeMillis();
                jCurrentTimeMillis2 = System.currentTimeMillis();
                if (totalRxBytes != -1) {
                    long totalRxBytes22 = TrafficStats.getTotalRxBytes();
                    jSONObject.put(m7359(new int[]{Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 4, 3, 0}, "\u0001\u0001\u0000\u0001", true).intern(), Math.round((totalRxBytes22 - totalRxBytes) * (1000.0f / (jCurrentTimeMillis2 - jCurrentTimeMillis))));
                    jSONObject.put(m7369("\u0004\ufffb\u0005\uffff", 4 - TextUtils.indexOf("", "", 0), true, '2' - AndroidCharacter.getMirror('0'), ExpandableListView.getPackedPositionChild(0L) + 158).intern(), totalRxBytes22);
                }
            }
            f2905 = (f2904 + 67) % 128;
        } catch (Throwable th) {
            k.m7410(m7369("\u0004\ufffe\u0000\ufff0\u000f\u0004\u0007\u000e\uffdf\u0000\u0011", 12 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), false, 9 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 143 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m7359(new int[]{141, 35, 163, 0}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000", false).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7359(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (i.f2431) {
            try {
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int i13 = iArr[3];
                char[] cArr = new char[i11];
                System.arraycopy(f2909, i10, cArr, 0, i11);
                if (bArr != null) {
                    char[] cArr2 = new char[i11];
                    i.f2430 = 0;
                    char c10 = 0;
                    while (true) {
                        int i14 = i.f2430;
                        if (i14 >= i11) {
                            break;
                        }
                        if (bArr[i14] == 1) {
                            cArr2[i14] = (char) (((cArr[i14] << 1) + 1) - c10);
                        } else {
                            cArr2[i14] = (char) ((cArr[i14] << 1) - c10);
                        }
                        c10 = cArr2[i14];
                        i.f2430 = i14 + 1;
                    }
                    cArr = cArr2;
                }
                if (i13 > 0) {
                    char[] cArr3 = new char[i11];
                    System.arraycopy(cArr, 0, cArr3, 0, i11);
                    int i15 = i11 - i13;
                    System.arraycopy(cArr3, 0, cArr, i15, i13);
                    System.arraycopy(cArr3, i13, cArr, 0, i15);
                }
                if (z10) {
                    char[] cArr4 = new char[i11];
                    i.f2430 = 0;
                    while (true) {
                        int i16 = i.f2430;
                        if (i16 >= i11) {
                            break;
                        }
                        cArr4[i16] = cArr[(i11 - i16) - 1];
                        i.f2430 = i16 + 1;
                    }
                    cArr = cArr4;
                }
                if (i12 > 0) {
                    i.f2430 = 0;
                    while (true) {
                        int i17 = i.f2430;
                        if (i17 >= i11) {
                            break;
                        }
                        cArr[i17] = (char) (cArr[i17] - iArr[2]);
                        i.f2430 = i17 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
