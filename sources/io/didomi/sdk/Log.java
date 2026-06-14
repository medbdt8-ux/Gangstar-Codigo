package io.didomi.sdk;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class Log {

    @NotNull
    private static final String TAG = "Didomi";

    @NotNull
    public static final Log INSTANCE = new Log();
    private static int level = 4;

    private Log() {
    }

    public static final void d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        d$default(message, null, 2, null);
    }

    public static /* synthetic */ void d$default(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        d(str, th);
    }

    public static final void e(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        e$default(message, null, 2, null);
    }

    public static /* synthetic */ void e$default(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        e(str, th);
    }

    public static final int getLevel() {
        return level;
    }

    public static /* synthetic */ void getLevel$annotations() {
    }

    public static final void i(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        i$default(message, null, 2, null);
    }

    public static /* synthetic */ void i$default(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        i(str, th);
    }

    public static final void setLevel(int i10) {
        level = i10;
    }

    public static final void v(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        v$default(message, null, 2, null);
    }

    public static /* synthetic */ void v$default(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        v(str, th);
    }

    public static final void w(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        w$default(message, null, 2, null);
    }

    public static /* synthetic */ void w$default(String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        w(str, th);
    }

    public final boolean preventLogForLevel$android_release(int i10) {
        return level > i10;
    }

    public static final void d(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (INSTANCE.preventLogForLevel$android_release(3)) {
            return;
        }
        android.util.Log.d(TAG, message, th);
    }

    public static final void e(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (INSTANCE.preventLogForLevel$android_release(6)) {
            return;
        }
        android.util.Log.e(TAG, message, th);
    }

    public static final void i(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (INSTANCE.preventLogForLevel$android_release(4)) {
            return;
        }
        android.util.Log.i(TAG, message, th);
    }

    public static final void v(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (INSTANCE.preventLogForLevel$android_release(2)) {
            return;
        }
        android.util.Log.v(TAG, message, th);
    }

    public static final void w(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (INSTANCE.preventLogForLevel$android_release(5)) {
            return;
        }
        android.util.Log.w(TAG, message, th);
    }
}
