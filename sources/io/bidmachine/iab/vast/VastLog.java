package io.bidmachine.iab.vast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Logger;
import io.bidmachine.iab.utils.a;

/* JADX INFO: loaded from: classes9.dex */
public class VastLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f56800a = new Logger("VastLog");

    public static void addLogListener(@Nullable a aVar) {
        f56800a.addLogListener(aVar);
    }

    public static boolean canSendDLog() {
        return f56800a.canSendDLog();
    }

    public static boolean canSendELog() {
        return f56800a.canSendELog();
    }

    public static boolean canSendWLog() {
        return f56800a.canSendWLog();
    }

    public static void d(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        f56800a.d(str, str2, objArr);
    }

    public static void e(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        f56800a.e(str, str2, objArr);
    }

    public static boolean removeLogListener(@Nullable a aVar) {
        return f56800a.removeLogListener(aVar);
    }

    public static void setLoggingLevel(@Nullable Logger.LogLevel logLevel) {
        f56800a.setLoggingLevel(logLevel);
    }

    public static void e(@NonNull String str, @NonNull Throwable th) {
        f56800a.e(str, th);
    }
}
