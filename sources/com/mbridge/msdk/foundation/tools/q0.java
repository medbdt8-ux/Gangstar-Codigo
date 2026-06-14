package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: loaded from: classes7.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f42909a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f42910b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f42911c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f42912d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f42913e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f42914f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f42915g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f42916h = true;

    static {
        if (MBridgeConstans.DEBUG) {
            return;
        }
        f42915g = false;
        f42909a = false;
        f42911c = false;
        f42916h = false;
        f42910b = false;
        f42914f = false;
        f42913e = false;
        f42912d = false;
    }

    public static void a(String str, String str2) {
        if (!f42909a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(a(str), str2);
    }

    public static void b(String str, String str2) {
        if (!f42910b || str2 == null) {
            return;
        }
        Log.e(a(str), str2);
    }

    public static void c(String str, String str2) {
        if (!f42911c || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(a(str), str2);
    }

    public static void d(String str, String str2) {
        if (!f42916h || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(a(str), str2);
    }

    public static void b(String str, String str2, Throwable th) {
        if (!f42910b || str2 == null || th == null) {
            return;
        }
        Log.e(a(str), str2, th);
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return "MBRIDGE_" + str;
    }

    public static void c(String str, String str2, Throwable th) {
        if (!f42916h || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(a(str), str2, th);
    }

    public static void a(String str, String str2, Throwable th) {
        if (!f42909a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(a(str), str2, th);
    }

    public static void a(String str, Throwable th) {
        if (!f42916h || th == null) {
            return;
        }
        Log.w(a(str), th);
    }
}
