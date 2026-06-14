package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Logger;

/* JADX INFO: loaded from: classes9.dex */
public class MraidLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f56546a = new Logger("MraidLog");

    public static void addLogListener(@Nullable io.bidmachine.iab.utils.a aVar) {
        f56546a.addLogListener(aVar);
    }

    public static boolean canSendDLog() {
        return f56546a.canSendDLog();
    }

    public static boolean canSendELog() {
        return f56546a.canSendELog();
    }

    public static boolean canSendWLog() {
        return f56546a.canSendWLog();
    }

    public static void d(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        f56546a.d(str, str2, objArr);
    }

    public static void e(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        f56546a.e(str, str2, objArr);
    }

    @Nullable
    public static Logger.LogLevel getLoggingLevel() {
        return f56546a.getLoggingLevel();
    }

    public static boolean removeLogListener(@Nullable io.bidmachine.iab.utils.a aVar) {
        return f56546a.removeLogListener(aVar);
    }

    public static void setLoggingLevel(@Nullable Logger.LogLevel logLevel) {
        f56546a.setLoggingLevel(logLevel);
    }

    public static void w(@NonNull String str, @Nullable String str2, @Nullable Object... objArr) {
        f56546a.w(str, str2, objArr);
    }

    public static void e(@NonNull String str, @NonNull Throwable th) {
        f56546a.e(str, th);
    }
}
