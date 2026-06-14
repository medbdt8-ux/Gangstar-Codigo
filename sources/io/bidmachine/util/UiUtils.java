package io.bidmachine.util;

import android.app.Activity;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Window;
import androidx.annotation.ColorInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UiUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UiUtils f64815a = new UiUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ca.d f64816b = new da.c();

    private UiUtils() {
    }

    public static final void applyFullscreenActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        applyFullscreenActivity(activity, true);
    }

    public static /* synthetic */ void applyFullscreenActivity$default(Activity activity, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        applyFullscreenActivity(activity, z10);
    }

    public static final void applySystemUiVisibility(@NotNull Window window, boolean z10) {
        Intrinsics.checkNotNullParameter(window, "window");
        UiUtilsKt.applySystemUiVisibility(window, z10);
    }

    public static final void cancelOnUiThread(@Nullable Runnable runnable) {
        if (runnable == null) {
            return;
        }
        f64816b.cancel(runnable);
    }

    public static final int defineOrientationBySize(int i10, int i11) {
        return i10 > i11 ? 2 : 1;
    }

    public static final void finishActivityWithoutAnimation(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UiUtilsKt.finishActivityWithoutAnimation(activity);
    }

    @Nullable
    public static final Boolean hideKeyboard(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return UiUtilsKt.hideKeyboard(activity);
    }

    public static final boolean isUiThread() {
        return Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
    }

    @NotNull
    public static final MotionEvent obtainMotionEvent(int i10, int i11, int i12) {
        MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), i10, i11, i12, 0);
        Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(\n            Syst…,\n            0\n        )");
        return motionEventObtain;
    }

    public static final boolean onUiThread(@Nullable Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        return f64816b.executeSafely(runnable);
    }

    @NotNull
    public static final String orientationToString(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? "UNKNOWN" : "LANDSCAPE" : "PORTRAIT" : "UNDEFINED";
    }

    @Nullable
    public static final kotlin.m setActivityBackgroundColor(@NotNull Activity activity, @ColorInt int i10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return UiUtilsKt.setActivityBackgroundColor(activity, i10);
    }

    public static final void setNoActivityTransition(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UiUtilsKt.setNoActivityTransition(activity);
    }

    @Nullable
    public static final kotlin.m setWindowBackgroundColor(@Nullable Window window, @ColorInt int i10) {
        return UiUtilsKt.setWindowBackgroundColor(window, i10);
    }

    public static final void applyFullscreenActivity(@NotNull Activity activity, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UiUtilsKt.applyFullscreenActivity(activity, z10);
    }

    public static final boolean onUiThread(@Nullable Runnable runnable, long j10) {
        if (runnable == null) {
            return false;
        }
        return f64816b.scheduleSafely(runnable, j10);
    }
}
