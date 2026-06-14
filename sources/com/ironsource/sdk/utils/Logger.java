package com.ironsource.sdk.utils;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C3671q8;

/* JADX INFO: loaded from: classes7.dex */
public class Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f39433a;

    public static void d(String str, String str2) {
        if (f39433a) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f39433a) {
            Log.e(str, str2);
        }
    }

    public static void enableLogging(int i10) {
        f39433a = C3671q8.d.MODE_0.b() != i10;
    }

    public static void i(String str, String str2) {
        if (f39433a) {
            Log.i(str, str2);
        }
    }

    public static void v(String str, String str2) {
        if (f39433a) {
            Log.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (f39433a) {
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (f39433a) {
            Log.d(str, str2, th);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (f39433a) {
            Log.e(str, str2, th);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        if (!f39433a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2, th);
    }

    public static void v(String str, String str2, Throwable th) {
        if (f39433a) {
            Log.v(str, str2, th);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (f39433a) {
            Log.w(str, str2, th);
        }
    }
}
