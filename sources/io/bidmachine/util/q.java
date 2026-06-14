package io.bidmachine.util;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f64996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup.LayoutParams f64997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64998c = -1;

    public final void clear() {
        WeakReference weakReference = this.f64996a;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f64996a = null;
        this.f64997b = null;
        this.f64998c = -1;
    }

    public final void restoreViewShowState(@NotNull View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference weakReference = this.f64996a;
        if (weakReference != null && (viewGroup = (ViewGroup) weakReference.get()) != null) {
            ViewUtilsKt.addViewSafely(viewGroup, view, this.f64998c, this.f64997b);
        }
        clear();
    }

    public final void saveViewShowState(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        this.f64996a = new WeakReference(viewGroup);
        this.f64997b = view.getLayoutParams();
        viewGroup.indexOfChild(view);
    }
}
