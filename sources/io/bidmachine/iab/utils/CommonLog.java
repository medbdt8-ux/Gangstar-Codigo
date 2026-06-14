package io.bidmachine.iab.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Logger;

/* JADX INFO: loaded from: classes9.dex */
public class CommonLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f56740a = new Logger("CommonLog");

    public static boolean canSendDLog() {
        return f56740a.canSendDLog();
    }

    public static boolean canSendELog() {
        return f56740a.canSendELog();
    }

    public static boolean canSendWLog() {
        return f56740a.canSendWLog();
    }

    public static void d(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        f56740a.d(str, str2, objArr);
    }

    public static void e(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        f56740a.e(str, str2, objArr);
    }

    public static void setLoggingLevel(@Nullable Logger.LogLevel logLevel) {
        f56740a.setLoggingLevel(logLevel);
    }

    public static void e(@NonNull String str, @NonNull Throwable th) {
        f56740a.e(str, th);
    }
}
