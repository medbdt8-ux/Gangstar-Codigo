package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class dp {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1801 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f1802 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f1803 = 5395319252759566620L;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1804;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1805;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f1806;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f1807;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f1808;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1809;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f1810;

    public dp(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f1806 = jSONObject.optString(m6618("㝑䍎杊䅁樏\uf621뤼", (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), "夜嚏ن䫠", 1657881476 - ImageFormat.getBitsPerPixel(0), "薺텃腢ↇ").intern());
            this.f1808 = jSONObject.optString(m6618("弼醋ᎌಁ\ud98b婔", (char) (3002 - View.resolveSize(0, 0)), "夜嚏ن䫠", ViewConfiguration.getWindowTouchSlop() >> 8, "ꑬ៖며쨋").intern());
            this.f1809 = jSONObject.optString(m6618("渴ﰉꗰ膕\udc3e", (char) (31747 - ExpandableListView.getPackedPositionGroup(0L)), "夜嚏ن䫠", (-250290940) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), "Λᓝϱ屼").intern());
            this.f1807 = jSONObject.optString(m6618("匭펪멍Չ飱쿡괜", (char) KeyEvent.normalizeMetaState(0), "夜嚏ن䫠", (-340680329) - View.MeasureSpec.getSize(0), "瞋놡㋫읺").intern());
            this.f1810 = jSONObject.optBoolean(m6618("ⵊ⮷욁㋪ꓦሀ뽊ቴ\uf84f꜂", (char) (ViewConfiguration.getTapTimeout() >> 16), "夜嚏ن䫠", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "䎙셧擢넖").intern());
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m6619() {
        int i10 = (f1801 + 109) % 128;
        f1804 = i10;
        String str = this.f1808;
        int i11 = i10 + 43;
        f1801 = i11 % 128;
        if (i11 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m6620() {
        int i10 = f1801;
        String str = this.f1809;
        f1804 = (i10 + 103) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m6621() {
        String str;
        int i10 = f1801 + 109;
        int i11 = i10 % 128;
        f1804 = i11;
        if (i10 % 2 != 0) {
            str = this.f1806;
            int i12 = 47 / 0;
        } else {
            str = this.f1806;
        }
        f1801 = (i11 + 19) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m6622() {
        int i10 = (f1804 + 99) % 128;
        f1801 = i10;
        boolean z10 = this.f1810;
        int i11 = i10 + 51;
        f1804 = i11 % 128;
        if (i11 % 2 == 0) {
            return z10;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m6623() {
        int i10 = f1801;
        String str = this.f1807;
        int i11 = i10 + 57;
        f1804 = i11 % 128;
        if (i11 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6618(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                j.f2657 = 0;
                while (true) {
                    int i11 = j.f2657;
                    if (i11 < length) {
                        int i12 = (i11 + 2) % 4;
                        int i13 = (i11 + 3) % 4;
                        int i14 = cArr4[i11 % 4] * 32718;
                        char c11 = cArr5[i12];
                        char c12 = (char) ((i14 + c11) % 65535);
                        j.f2656 = c12;
                        cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                        cArr4[i13] = c12;
                        int i15 = j.f2657;
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1803) ^ ((long) f1805)) ^ ((long) f1802));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }
}
