package io.bidmachine.rendering.utils;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.util.ViewUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UiUtilsKt {
    public static final void applyInsets(@NotNull Activity activity, @NotNull View contentView, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        if (Build.VERSION.SDK_INT >= 35) {
            Window window = activity.getWindow();
            View decorView = window != null ? window.getDecorView() : null;
            if (decorView == null) {
                decorView = contentView;
            }
            contentView.setPadding(0, 0, 0, 0);
            ViewUtils.setInsetsChanger(decorView);
            if (z10) {
                decorView.requestApplyInsets();
            }
        }
    }

    public static /* synthetic */ void applyInsets$default(Activity activity, View view, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        applyInsets(activity, view, z10);
    }

    public static final void setupActivityOrientation(@NotNull Activity activity, @Nullable Orientation orientation) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        activity.setRequestedOrientation(orientation != null ? orientation.getActivityOrientation() : 4);
    }
}
