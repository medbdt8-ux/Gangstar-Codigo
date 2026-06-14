package io.odeeo.internal.s0;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes10.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f74935a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f74936b = true;

    public static String a(String str, @Nullable Throwable th) {
        String throwableString = getThrowableString(th);
        if (TextUtils.isEmpty(throwableString)) {
            return str;
        }
        return str + "\n  " + throwableString.replace("\n", "\n  ") + '\n';
    }

    public static void d(String str, String str2) {
        if (f74935a == 0) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f74935a <= 3) {
            Log.e(str, str2);
        }
    }

    public static int getLogLevel() {
        return f74935a;
    }

    @Nullable
    public static String getThrowableString(@Nullable Throwable th) {
        if (th == null) {
            return null;
        }
        return a(th) ? "UnknownHostException (no network)" : !f74936b ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    public static void i(String str, String str2) {
        if (f74935a <= 1) {
            Log.i(str, str2);
        }
    }

    public static void setLogLevel(int i10) {
        f74935a = i10;
    }

    public static void setLogStackTraces(boolean z10) {
        f74936b = z10;
    }

    public static void w(String str, String str2) {
        if (f74935a <= 2) {
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2, @Nullable Throwable th) {
        d(str, a(str2, th));
    }

    public static void e(String str, String str2, @Nullable Throwable th) {
        e(str, a(str2, th));
    }

    public static void i(String str, String str2, @Nullable Throwable th) {
        i(str, a(str2, th));
    }

    public static void w(String str, String str2, @Nullable Throwable th) {
        w(str, a(str2, th));
    }

    public static boolean a(@Nullable Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }
}
