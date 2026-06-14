package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2924 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2925;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f2923 = {'\n', 57064, 17315, 58414, 1695, 43826, 52734, 28276, 37059, 13634, 22068, 63713, 7472, 49029, 8256, 17140, 59216, 2509, 43704, 53045, 29064, 37467, 13489};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f2922 = -7004983622510535312L;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static void m7390(String str, String str2) {
        f2925 = (f2924 + 69) % 128;
        m7395(str, str, str2);
        int i10 = f2925 + 19;
        f2924 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 44 / 0;
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static void m7391(String str, String str2) {
        int i10 = f2925 + 19;
        f2924 = i10 % 128;
        int i11 = i10 % 2;
        m7403(str, str2, null);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static ISAdQualityLogLevel m7392() {
        int i10 = f2925 + 53;
        f2924 = i10 % 128;
        if (i10 % 2 != 0) {
            return s.m7541().m7567();
        }
        s.m7541().m7567();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7397(String str, String str2) {
        int i10 = f2924 + 15;
        f2925 = i10 % 128;
        int i11 = i10 % 2;
        m7396(str, str2, (Throwable) null);
        if (i11 != 0) {
            throw null;
        }
        f2925 = (f2924 + 83) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean m7406() {
        int i10 = f2924 + 43;
        f2925 = i10 % 128;
        if (i10 % 2 == 0) {
            return s.m7541().m7566();
        }
        s.m7541().m7566();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7410(String str, String str2, Throwable th) {
        f2924 = (f2925 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        m7404(str, str, str2, th, false);
        f2924 = (f2925 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m7411(String str, String str2) {
        f2924 = (f2925 + 99) % 128;
        m7410(str, str2, null);
        int i10 = f2925 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2924 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 57 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7396(String str, String str2, Throwable th) {
        int i10 = f2925 + 89;
        f2924 = i10 % 128;
        m7404(str, str, str2, th, i10 % 2 != 0);
        f2925 = (f2924 + 9) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7401(String str, String str2, boolean z10) {
        f2924 = (f2925 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        m7405(str, str, str2, z10);
        int i10 = f2925 + 61;
        f2924 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 6 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7405(String str, String str2, String str3, boolean z10) {
        f2925 = (f2924 + 9) % 128;
        m7404(str, str2, str3, null, z10);
        int i10 = f2924 + 19;
        f2925 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7408(String str, String str2) {
        f2925 = (f2924 + 31) % 128;
        m7399(str, str, str2, false);
        int i10 = f2925 + 37;
        f2924 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m7412(String str, String str2, Object obj) {
        int i10 = f2924 + 5;
        f2925 = i10 % 128;
        int i11 = i10 % 2;
        m7398(str, str, str2, obj);
        if (i11 != 0) {
            throw null;
        }
        int i12 = f2925 + 11;
        f2924 = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 32 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7394(String str, String str2) {
        int i10 = f2925 + 45;
        f2924 = i10 % 128;
        int i11 = i10 % 2;
        m7399(str, str, str2, true);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7400(String str, String str2, Throwable th, boolean z10) {
        f2924 = (f2925 + 97) % 128;
        m7404(str, str, str2, th, z10);
        int i10 = f2924 + 57;
        f2925 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m7404(String str, String str2, String str3, Throwable th, boolean z10) {
        if (m7406()) {
            Log.e(m7407(str), str3, th);
            return;
        }
        if (z10 && m7392().shouldPrintLog(ISAdQualityLogLevel.ERROR)) {
            f2924 = (f2925 + 45) % 128;
            Log.e(m7407(str2), str3, th);
        }
        f2925 = (f2924 + 1) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7409(String str, String str2, String str3, Object obj, boolean z10) {
        f2925 = (f2924 + 45) % 128;
        if (obj != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append(m7393((char) (ViewConfiguration.getTouchSlop() >> 8), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1, -TextUtils.lastIndexOf("", '0', 0, 0)).intern());
            sb2.append(obj.toString());
            str3 = sb2.toString();
        }
        if (!m7406()) {
            if (z10 && m7392().shouldPrintLog(ISAdQualityLogLevel.DEBUG)) {
                int i10 = f2924 + 25;
                f2925 = i10 % 128;
                if (i10 % 2 == 0) {
                    Log.d(m7407(str2), str3);
                    return;
                } else {
                    Log.d(m7407(str2), str3);
                    throw null;
                }
            }
            return;
        }
        Log.d(m7407(str), str3);
        f2924 = (f2925 + 25) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m7395(String str, String str2, String str3) {
        if (m7406()) {
            f2925 = (f2924 + 59) % 128;
            Log.v(m7407(str), str3);
        } else if (m7392().shouldPrintLog(ISAdQualityLogLevel.VERBOSE)) {
            f2925 = (f2924 + 93) % 128;
            Log.v(m7407(str2), str3);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m7399(String str, String str2, String str3, boolean z10) {
        if (m7406()) {
            int i10 = f2924 + 75;
            f2925 = i10 % 128;
            if (i10 % 2 == 0) {
                Log.i(m7407(str), str3);
                return;
            } else {
                Log.i(m7407(str), str3);
                throw null;
            }
        }
        if ((!z10) || !m7392().shouldPrintLog(ISAdQualityLogLevel.INFO)) {
            return;
        }
        int i11 = f2924 + 57;
        f2925 = i11 % 128;
        if (i11 % 2 == 0) {
            Log.i(m7407(str2), str3);
        } else {
            Log.i(m7407(str2), str3);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7402(String str, String str2) {
        int i10 = f2925 + 29;
        f2924 = i10 % 128;
        int i11 = i10 % 2;
        m7398(str, str, str2, (Object) null);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7403(String str, String str2, Object obj) {
        int i10 = f2924 + 109;
        f2925 = i10 % 128;
        m7409(str, str, str2, obj, i10 % 2 != 0);
        int i11 = f2925 + 75;
        f2924 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7393(char c10, int i10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2923[i10 + i12]) ^ (((long) i12) * f2922)) ^ ((long) c10));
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m7398(String str, String str2, String str3, Object obj) {
        int i10 = f2924 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2925 = i10 % 128;
        int i11 = i10 % 2;
        m7409(str, str2, str3, obj, true);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m7407(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m7393((char) (56993 - View.resolveSize(0, 0)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, 22 - ExpandableListView.getPackedPositionGroup(0L)).intern());
        sb2.append(str);
        String string = sb2.toString();
        int i10 = f2925 + 7;
        f2924 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 59 / 0;
        }
        return string;
    }
}
