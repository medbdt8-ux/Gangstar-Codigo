package io.bidmachine.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Insets;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import androidx.annotation.CallSuper;
import androidx.annotation.RequiresApi;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewUtilsKt {

    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f64828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f64829b;

        a(View view, CancellableContinuation cancellableContinuation) {
            this.f64828a = view;
            this.f64829b = cancellableContinuation;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(@NotNull View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f64828a.removeOnLayoutChangeListener(this);
            this.f64829b.resumeWith(Result.m8231constructorimpl(view));
        }
    }

    public static final class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.l f64830a;

        public b(oc.l lVar) {
            this.f64830a = lVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(@NotNull View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.removeOnLayoutChangeListener(this);
            this.f64830a.invoke(view);
        }
    }

    public static final class c implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f64831a;

        c(View view) {
            this.f64831a = view;
        }

        @Override // io.bidmachine.util.n
        public void onRun() {
            this.f64831a.setVisibility(8);
        }

        @Override // io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(@NotNull Throwable th) throws Throwable {
            super.onThrows(th);
        }

        @Override // io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class d implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f64832a;

        d(View view) {
            this.f64832a = view;
        }

        @Override // io.bidmachine.util.n
        public void onRun() {
            this.f64832a.setVisibility(0);
        }

        @Override // io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(@NotNull Throwable th) throws Throwable {
            super.onThrows(th);
        }

        @Override // io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final void addPadding(@NotNull View view, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setPadding(view.getPaddingLeft() + i10, view.getPaddingTop() + i11, view.getPaddingRight() + i12, view.getPaddingBottom() + i13);
    }

    public static final void addSingleViewSafely(@NotNull ViewGroup viewGroup, @NotNull View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            viewGroup.removeAllViews();
            kotlin.m mVar = kotlin.m.f77947a;
        } catch (Throwable unused) {
        }
        addViewSafely$default(viewGroup, view, 0, layoutParams, 2, null);
    }

    public static /* synthetic */ void addSingleViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            layoutParams = null;
        }
        addSingleViewSafely(viewGroup, view, layoutParams);
    }

    public static final void addViewSafely(@NotNull ViewGroup viewGroup, @NotNull View view, int i10, @Nullable ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            removeFromParent(view);
            if (layoutParams != null) {
                viewGroup.addView(view, i10, layoutParams);
            } else {
                viewGroup.addView(view, i10);
            }
            kotlin.m mVar = kotlin.m.f77947a;
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void addViewSafely$default(ViewGroup viewGroup, View view, int i10, ViewGroup.LayoutParams layoutParams, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        if ((i11 & 4) != 0) {
            layoutParams = null;
        }
        addViewSafely(viewGroup, view, i10, layoutParams);
    }

    @Nullable
    public static final Object awaitLayout(@NotNull final View view, @NotNull jc.c<? super View> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            final a aVar = new a(view, cancellableContinuationImpl);
            cancellableContinuationImpl.invokeOnCancellation(new oc.l() { // from class: io.bidmachine.util.ViewUtilsKt$awaitLayout$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f77947a;
                }

                public final void invoke(@Nullable Throwable th) {
                    view.removeOnLayoutChangeListener(aVar);
                }
            });
            view.addOnLayoutChangeListener(aVar);
        } else {
            cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(view));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets b(int i10, View selfView, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(selfView, "selfView");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(i10);
        Intrinsics.checkNotNullExpressionValue(insets, "windowInsets.getInsets(typeInsets)");
        selfView.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsets;
    }

    public static final boolean belongTo(@NotNull View view, @NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object parent2 = view.getParent();
        if (parent2 instanceof ViewGroup) {
            return Intrinsics.areEqual(parent2, parent) || belongTo((View) parent2, parent);
        }
        return false;
    }

    public static final void doOnLayout(@NotNull View view, @NotNull oc.l action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new b(action));
        } else {
            action.invoke(view);
        }
    }

    @Nullable
    public static final Activity findActivity(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        View viewFindContentOrRootView = findContentOrRootView(view);
        Context context = viewFindContentOrRootView != null ? viewFindContentOrRootView.getContext() : null;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return UtilsKt.findActivity$default((ContextWrapper) context, 0, 1, null);
        }
        return null;
    }

    @Nullable
    public static final View findContentOrRootView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (isContentView(view)) {
            return view;
        }
        ViewParent parent = view.getParent();
        View view2 = null;
        while (parent instanceof View) {
            view2 = (View) parent;
            if (isContentView(view2)) {
                break;
            }
            parent = view2.getParent();
        }
        return view2;
    }

    @Nullable
    public static final <T extends View> T findViewByClassName(@NotNull ViewGroup viewGroup, @NotNull Class<T> viewClass) {
        T t10;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        try {
            if (Intrinsics.areEqual(viewGroup.getClass(), viewClass)) {
                return viewGroup;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if ((childAt instanceof ViewGroup) && (t10 = (T) findViewByClassName((ViewGroup) childAt, viewClass)) != null) {
                    return t10;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static final Window findWindow(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Activity activityFindActivity = findActivity(view);
        if (activityFindActivity != null) {
            return activityFindActivity.getWindow();
        }
        return null;
    }

    @NotNull
    public static final Rect getLocationInWindow(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return new Rect(iArr[0], iArr[1], view.getWidth() + iArr[0], view.getHeight() + iArr[1]);
    }

    public static final void hideViewSafely(@Nullable View view) {
        if (view == null) {
            return;
        }
        UiUtils.onUiThread(new c(view));
    }

    public static final boolean isContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getId() == 16908290;
    }

    public static final boolean isViewTransparent(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getAlpha() == 0.0f;
    }

    public static final boolean isViewVisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return ViewUtils.isViewVisible(view.getVisibility());
    }

    @Nullable
    public static final kotlin.m removeFromParent(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        viewGroup.removeView(view);
        return kotlin.m.f77947a;
    }

    public static final void setBackgroundColorSafely(@Nullable View view, @Nullable Integer num) {
        if (view == null || num == null) {
            return;
        }
        try {
            view.setBackgroundColor(num.intValue());
            kotlin.m mVar = kotlin.m.f77947a;
        } catch (Throwable unused) {
        }
    }

    @RequiresApi(api = 30)
    public static final void setInsetsChanger(@NotNull View view, final int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: io.bidmachine.util.r
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return ViewUtilsKt.b(i10, view2, windowInsets);
            }
        });
    }

    public static /* synthetic */ void setInsetsChanger$default(View view, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
        }
        setInsetsChanger(view, i10);
    }

    public static final void showViewSafely(@Nullable View view) {
        if (view == null) {
            return;
        }
        UiUtils.onUiThread(new d(view));
    }
}
