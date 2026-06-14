package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class jz {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2915 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2916 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2917 = 6011;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static WeakReference<bc> f2918 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2919 = 46848;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f2920 = 64524;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2921 = 12667;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7379(String str, String str2, String str3, Throwable th) {
        int i10 = f2916 + 31;
        f2915 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                m7383(str, str2, str3, th, true);
            } else {
                m7383(str, str2, str3, th, false);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7381(bc bcVar) {
        f2918 = new WeakReference<>(bcVar);
        int i10 = f2916 + 1;
        f2915 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Throwable m7386(Throwable th) {
        while (th.getCause() != null) {
            f2916 = (f2915 + 19) % 128;
            th = th.getCause();
            f2916 = (f2915 + 9) % 128;
        }
        return th;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m7387(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2920)) ^ ((c11 >>> 5) + f2921)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2919) ^ ((c12 + i12) ^ ((c12 << 4) + f2917))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m7389(String str, String str2, Throwable th, boolean z10, boolean z11, boolean z12) {
        f2916 = (f2915 + 89) % 128;
        try {
            if (z10) {
                k.m7401(str, str2, z12);
                if (th != null) {
                    int i10 = f2915 + 53;
                    f2916 = i10 % 128;
                    k.m7400(str, (i10 % 2 == 0 ? m7387("\uf1c8\uf636嗄ﯯ\u0bd4䃳ꓟ䗰", TextUtils.lastIndexOf("", 'f') * Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) : m7387("\uf1c8\uf636嗄ﯯ\u0bd4䃳ꓟ䗰", TextUtils.lastIndexOf("", '0') + 9)).intern(), th, z12);
                }
            } else {
                k.m7400(str, str2, th, z12);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7387("狵\uf78b嘂聺〾Ⓢ嘂聺\uf615脋", ExpandableListView.getPackedPositionChild(0L) + 11).intern());
            sb2.append(str);
            m7380(str, str2, sb2.toString(), th, null, false, z11, z12);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m7380(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z10, boolean z11, boolean z12) {
        f2915 = (f2916 + 39) % 128;
        if (z10) {
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append(m7387("\ue79d뾲", 1 - KeyEvent.keyCodeFromString("")).intern());
                sb2.append(str);
                str3 = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str2);
                sb3.append(m7387("駎뭘솉㩤颳\uee6d捑굒", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 6).intern());
                sb3.append(str3);
                sb3.append(m7387("\ud9d0뫍", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1).intern());
                k.m7400(str, sb3.toString(), th, z12);
            } catch (Throwable unused) {
                return;
            }
        }
        String str4 = str3;
        bc bcVar = f2918.get();
        if (bcVar != null) {
            int i10 = f2916 + 59;
            f2915 = i10 % 128;
            if (i10 % 2 != 0) {
                bcVar.m5381(str, str2, str4, Log.getStackTraceString(th), jSONObject, z11);
                int i11 = 56 / 0;
            } else {
                bcVar.m5381(str, str2, str4, Log.getStackTraceString(th), jSONObject, z11);
            }
        }
        f2916 = (f2915 + 9) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7384(String str, String str2, Throwable th, boolean z10) {
        int i10 = f2916 + 49;
        f2915 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                m7385(str, str2, th, z10, true);
            } else {
                m7385(str, str2, th, z10, false);
            }
            f2915 = (f2916 + 31) % 128;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7385(String str, String str2, Throwable th, boolean z10, boolean z11) {
        f2916 = (f2915 + 19) % 128;
        try {
            m7389(str, str2, th, z10, z11, false);
            f2915 = (f2916 + 69) % 128;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7382(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z10) {
        int i10 = f2915 + 89;
        f2916 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                m7380(str, str2, str3, th, jSONObject, false, false, z10);
            } else {
                m7380(str, str2, str3, th, jSONObject, true, false, z10);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m7383(String str, String str2, String str3, Throwable th, boolean z10) {
        int i10 = f2915 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2916 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                m7380(str, str2, str3, th, null, false, false, false);
            } else {
                m7380(str, str2, str3, th, null, false, false, false);
            }
            int i11 = f2916 + 71;
            f2915 = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7378(String str, String str2, String str3, String str4) {
        int i10 = f2916 + 61;
        f2915 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                m7388(str, str2, str3, str4);
                throw null;
            }
            m7388(str, str2, str3, str4);
            int i11 = f2915 + 89;
            f2916 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m7388(String str, String str2, String str3, String str4) {
        String string = "";
        try {
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append(m7387("\ue79d뾲", TextUtils.indexOf("", "", 0) + 1).intern());
            sb2.append(str);
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m7387("콨檉뮐ട㹙\ude77㏎갗囯\ue081捑굒", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 10).intern());
            sb3.append(string2);
            sb3.append(m7387("\u0b79\uf436♧䭞昊䘊꾏ꩣ⃥ᒸ\udd9a炌膏閄", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 14).intern());
            k.m7401(str, sb3.toString(), false);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str2);
            if (str4 != null) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(m7387("ஆ凁", TextUtils.getTrimmedLength("") + 1).intern());
                sb5.append(str4);
                string = sb5.toString();
            }
            sb4.append(string);
            k.m7401(str, sb4.toString(), false);
            bc bcVar = f2918.get();
            if (bcVar != null) {
                int i10 = f2916 + 103;
                f2915 = i10 % 128;
                if (i10 % 2 != 0) {
                    bcVar.m5387(str, str2, string2, str4);
                    throw null;
                }
                bcVar.m5387(str, str2, string2, str4);
                f2916 = (f2915 + 55) % 128;
            }
        } catch (Throwable unused) {
        }
    }
}
