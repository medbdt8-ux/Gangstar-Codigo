package io.bidmachine.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.annotation.RequiresApi;
import io.bidmachine.util.ViewUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewUtils f64827a = new ViewUtils();

    private ViewUtils() {
    }

    public static final void addSingleViewSafely(@NotNull ViewGroup container, @NotNull View view) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(view, "view");
        addSingleViewSafely(container, view, null);
    }

    public static /* synthetic */ void addSingleViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            layoutParams = null;
        }
        addSingleViewSafely(viewGroup, view, layoutParams);
    }

    public static final void addViewSafely(@NotNull ViewGroup container, @NotNull View view) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(view, "view");
        addViewSafely(container, view, null);
    }

    public static /* synthetic */ void addViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            layoutParams = null;
        }
        addViewSafely(viewGroup, view, layoutParams);
    }

    public static final boolean belongTo(@NotNull View child, @NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return ViewUtilsKt.belongTo(child, parent);
    }

    @NotNull
    public static final ViewGroup.LayoutParams createMatchParentParams() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    public static final void doOnLayout(@NotNull View view, @NotNull oc.l action) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new ViewUtilsKt.b(action));
        } else {
            action.invoke(view);
        }
    }

    @Nullable
    public static final View findContentOrRootView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return ViewUtilsKt.findContentOrRootView(view);
    }

    @Nullable
    public static final <T extends View> T findViewByClassName(@NotNull ViewGroup parent, @NotNull Class<T> viewClass) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        return (T) ViewUtilsKt.findViewByClassName(parent, viewClass);
    }

    public static final int generateViewId() {
        return View.generateViewId();
    }

    @NotNull
    public static final Rect getLocationInWindow(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return ViewUtilsKt.getLocationInWindow(view);
    }

    public static final void hideViewSafely(@Nullable View view) {
        ViewUtilsKt.hideViewSafely(view);
    }

    public static final boolean isViewTransparent(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return ViewUtilsKt.isViewTransparent(view);
    }

    public static final boolean isViewVisible(int i10) {
        return i10 == 0;
    }

    @Nullable
    public static final kotlin.m removeFromParent(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return ViewUtilsKt.removeFromParent(view);
    }

    public static final void setBackgroundColorSafely(@Nullable View view, @Nullable Integer num) {
        ViewUtilsKt.setBackgroundColorSafely(view, num);
    }

    @RequiresApi(api = 30)
    public static final void setInsetsChanger(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setInsetsChanger(view, WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
    }

    public static /* synthetic */ void setInsetsChanger$default(View view, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
        }
        setInsetsChanger(view, i10);
    }

    public static final void showViewSafely(@Nullable View view) {
        ViewUtilsKt.showViewSafely(view);
    }

    @NotNull
    public static final String visibilityToString(int i10) {
        return i10 != 0 ? i10 != 4 ? i10 != 8 ? "unknown" : "GONE" : "INVISIBLE" : "VISIBLE";
    }

    public static final void addSingleViewSafely(@NotNull ViewGroup container, @NotNull View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(view, "view");
        ViewUtilsKt.addSingleViewSafely(container, view, layoutParams);
    }

    public static final void addViewSafely(@NotNull ViewGroup container, @NotNull View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(view, "view");
        ViewUtilsKt.addViewSafely$default(container, view, 0, layoutParams, 2, null);
    }

    public static final boolean isViewVisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return ViewUtilsKt.isViewVisible(view);
    }

    @RequiresApi(api = 30)
    public static final void setInsetsChanger(@NotNull View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewUtilsKt.setInsetsChanger(view, i10);
    }
}
