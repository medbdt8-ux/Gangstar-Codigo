package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class jv {

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f2887 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static short[] f2888 = null;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2891 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f2894 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2895 = 208;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f2897 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f2896 = {320, 318, 307, 310, 326, 275, 319, 325, 316, 308, 247, 324, 240, 311, 309, 305, 315, 317, 322, 253, 266, 313, 314, 323, 254, 329, 259, 293, 288};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2893 = -1511083519;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2889 = 74;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2890 = -836461487;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static byte[] f2892 = {7, 3, -11, 31, -27, 0, 47, -1, -4, 9, 74, -79, -5, 84, -79, 9, -8, 5, 73, -68, 27, -28, -7, 8, -10, -7, 19, 66, -68, 0, 3, 65, -84, 77, -71, 10, -8, -9, 6, 44, -26, -56, 3, -3, 0, 13, 69, -14, -64, -1, -4, 9, 74, -79, -5, 84, -69, -8, 12, -13, 78, -69, -2, 6, -10, 8, 2, -15, 80, -82, 13, -7, 0, 11, -19, 1, 5, 5, 73, -68, 0, 3, 65, -84, 77, -71, 10, -8, -9, 6, 44, -8, -26, -56, 3, -3, 0, 13, 69, -14, -64, -1, -4, 9, 74, -79, -5, 84, -79, 9, -8, 5, 73, -78, -1, 6, -10, 1, 13, -17, 86, -80, 0, 15, 65, -68, 0, 3, 65, -84, 77, -71, 10, -8, -9, 6, 44, 10, -1, 6, -10, 5, 9, -15, -4, 51, -38, 8, 2, -1, -3, 2, 2, -17, 30, -13, -11, -1, -2, 0, 28, 37, -68, 9, 8, 51, -61, 7, -15, 69, -61, 7, -15, -6, 5, 11, -3, 11, -20, 4, 13, 3, 51, -55, 2, -15, -3, 6, -4, 5, -1, -3, 9, 59, -63, -2, 12, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m7340(Context context, String str) {
        f2887 = (f2891 + 91) % 128;
        if (context.checkCallingOrSelfPermission(str) != 0) {
            return false;
        }
        f2891 = (f2887 + 53) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7342(Context context, JSONObject jSONObject) {
        String strIntern = m7339(1511083519 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) TextUtils.getCapsMode("", 0, 0), 836461552 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (byte) (KeyEvent.getMaxKeyCode() >> 16), 65518 - AndroidCharacter.getMirror('0')).intern();
        String packageName = context.getPackageName();
        try {
            jSONObject.put(m7343(null, KeyEvent.keyCodeFromString("") + 127, null, "\u0082\u0081").intern(), packageName);
            f2887 = (f2891 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        } catch (JSONException e10) {
            k.m7410(strIntern, m7339(1511083525 - MotionEvent.axisFromString(""), (short) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 836461554, (byte) (ViewConfiguration.getTapTimeout() >> 16), (-39) - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), e10);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            jSONObject.put(m7343(null, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 126, null, "\u0084\u0083").intern(), packageManager.getInstallerPackageName(packageName));
        } catch (JSONException e11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7339(View.getDefaultSize(0, 0) + 1511083559, (short) ((-1) - Process.getGidForName("")), 836461554 - View.resolveSize(0, 0), (byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 22).intern());
            sb2.append(e11.getLocalizedMessage());
            k.m7391(strIntern, sb2.toString());
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            jSONObject.put(m7343(null, 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), null, "\u0083\u0085").intern(), Integer.toString(packageInfo.versionCode));
            jSONObject.put(m7339(1511083610 - (ViewConfiguration.getJumpTapTimeout() >> 16), (short) (KeyEvent.getMaxKeyCode() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 836461606, (byte) TextUtils.getOffsetAfter("", 0), View.MeasureSpec.getSize(0) - 72).intern(), packageInfo.versionName);
            f2887 = (f2891 + 101) % 128;
        } catch (PackageManager.NameNotFoundException e12) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m7343(null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), null, "\u008d\u0093\u0087\u0084\u008d\u0093\u008f\u008e\u0090\u0082\u0090\u0092\u008d\u008f\u008e\u0090\u0091\u0083\u0090\u0081\u008d\u008c\u008f\u008e\u008d\u008c\u008b\u0082\u008a\u0089\u0088\u0087\u0086").intern());
            sb3.append(packageName);
            sb3.append(m7343(null, 126 - ExpandableListView.getPackedPositionChild(0L), null, "\u008d\u0095\u0093\u0087\u0093\u0093\u008f\u008d\u0094\u008d").intern());
            sb3.append(e12.getLocalizedMessage());
            k.m7391(strIntern, sb3.toString());
        } catch (JSONException e13) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m7339(1511083611 - Color.alpha(0), (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), MotionEvent.axisFromString("") + 836461555, (byte) View.MeasureSpec.getMode(0), (-28) - Color.blue(0)).intern());
            sb4.append(e13.getLocalizedMessage());
            k.m7391(strIntern, sb4.toString());
        }
        try {
            jSONObject.put(m7339(1511083656 - View.resolveSizeAndState(0, 0, 0), (short) TextUtils.getOffsetBefore("", 0), 836461587 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 72).intern(), packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
        } catch (PackageManager.NameNotFoundException e14) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(m7343(null, ExpandableListView.getPackedPositionChild(0L) + 128, null, "\u008d\u0093\u0087\u0084\u008d\u0093\u008f\u008e\u0090\u0082\u0090\u0092\u008d\u008f\u008e\u0090\u0091\u0083\u0090\u0081\u008d\u008c\u008f\u008e\u008d\u008c\u008b\u0082\u008a\u0089\u0088\u0087\u0086").intern());
            sb5.append(packageName);
            sb5.append(m7343(null, 127 - (ViewConfiguration.getTouchSlop() >> 8), null, "\u008d\u0095\u0093\u0087\u0093\u0093\u008f\u008d\u0094\u008d").intern());
            sb5.append(e14.getLocalizedMessage());
            k.m7391(strIntern, sb5.toString());
        } catch (JSONException e15) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(m7343(null, KeyEvent.keyCodeFromString("") + 127, null, "\u008d\u0095\u0093\u0087\u0093\u0093\u008f\u008d\u0099\u0082\u0087\u0098\u0097\u008d\u0087\u008c\u008d\u0087\u0084\u0082\u0096\u008d\u008f\u0092\u0090\u0082\u008d\u0081\u0081\u0090\u008d\u008a\u008a\u0090\u008d\u008c\u008b\u0082\u008a\u0089\u0088\u0087\u0086").intern());
            sb6.append(e15.getLocalizedMessage());
            k.m7391(strIntern, sb6.toString());
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7343(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f2896;
                int i11 = f2895;
                if (f2894) {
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
                if (f2897) {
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m7344(Context context) {
        f2887 = (f2891 + 45) % 128;
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            String str = packageManager.getPackageInfo(packageName, 0).versionName;
            f2891 = (f2887 + 69) % 128;
            return str;
        } catch (PackageManager.NameNotFoundException e10) {
            String strIntern = m7339(1511083519 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (short) (ExpandableListView.getPackedPositionChild(0L) + 1), 836461552 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) TextUtils.getTrimmedLength(""), (-66) - (ViewConfiguration.getScrollBarSize() >> 8)).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7343(null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), null, "\u008d\u0093\u0087\u0084\u008d\u0093\u008f\u008e\u0090\u0082\u0090\u0092\u008d\u008f\u008e\u0090\u0091\u0083\u0090\u0081\u008d\u008c\u008f\u008e\u008d\u008c\u008b\u0082\u008a\u0089\u0088\u0087\u0086").intern());
            sb2.append(packageName);
            sb2.append(m7343(null, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 126, null, "\u008d\u0095\u0093\u0087\u0093\u0093\u008f\u008d\u0094\u008d").intern());
            sb2.append(e10.getLocalizedMessage());
            k.m7391(strIntern, sb2.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7339(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f2889;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f2892;
                    i14 = bArr != null ? (byte) (bArr[f2893 + i10] + i13) : (short) (f2888[f2893 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f2893 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f2890);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f2892;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f2888;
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m7341() {
        f2887 = (f2891 + 17) % 128;
        try {
            try {
                Class.forName(m7343(null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 126, null, "\u0093\u008f\u009a\u0090\u0089\u009d\u009a\u008c\u0096\u0082\u009c\u0099\u0093\u008f\u009a\u0090\u0089\u0081\u0099\u008a\u009b\u009a\u008c\u0096\u0082\u0088\u0099\u0092\u0087\u0083").intern());
                String strIntern = m7339(1511083657 - View.MeasureSpec.makeMeasureSpec(0, 0), (short) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 836461604 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (byte) (ViewConfiguration.getTouchSlop() >> 8), (-74) - TextUtils.indexOf((CharSequence) "", '0')).intern();
                int i10 = f2891 + 13;
                f2887 = i10 % 128;
                if (i10 % 2 != 0) {
                    return strIntern;
                }
                throw null;
            } catch (ClassNotFoundException unused) {
                return m7343(null, 126 - ((byte) KeyEvent.getModifierMetaStateMask()), null, "\u0082").intern();
            }
        } catch (ClassNotFoundException unused2) {
            Class.forName(m7339((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1511083657, (short) View.MeasureSpec.getMode(0), 836461586 - View.getDefaultSize(0, 0), (byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), (-14) - (ViewConfiguration.getPressedStateDuration() >> 16)).intern());
            return m7339(1511083716 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (short) (Process.getGidForName("") + 1), Color.alpha(0) + 836461584, (byte) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 65511 - AndroidCharacter.getMirror('0')).intern();
        }
    }
}
