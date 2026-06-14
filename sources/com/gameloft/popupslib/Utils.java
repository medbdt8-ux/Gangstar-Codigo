package com.gameloft.popupslib;

import android.app.Activity;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {
    static boolean s_debuggable = false;

    static void Initialize(Activity activity) {
        try {
            s_debuggable = (activity.getPackageManager().getApplicationInfo(activity.getPackageName(), 0).flags & 2) != 0;
        } catch (Exception unused) {
            s_debuggable = false;
        }
    }

    static void LogDebug(String str, Object... objArr) {
        try {
            String str2 = String.format(str, objArr);
            if (s_debuggable) {
                Log.d("PopUpsLib", str2);
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    static void LogError(String str, Object... objArr) {
        try {
            NativeLog(3, String.format(str, objArr));
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    static void LogInfo(String str, Object... objArr) {
        try {
            NativeLog(1, String.format(str, objArr));
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    static void LogWarning(String str, Object... objArr) {
        try {
            NativeLog(2, String.format(str, objArr));
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    private static native void NativeLog(int i10, String str);
}
