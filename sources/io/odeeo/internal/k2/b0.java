package io.odeeo.internal.k2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b0 f72863a = new b0();

    public final float getCoveragePercentage(@NotNull View belowView, @NotNull View aboveView) {
        Intrinsics.checkNotNullParameter(belowView, "belowView");
        Intrinsics.checkNotNullParameter(aboveView, "aboveView");
        int[] iArr = new int[2];
        belowView.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        aboveView.getLocationOnScreen(iArr2);
        Rect rect = new Rect(iArr[0] + belowView.getPaddingLeft(), iArr[1] + belowView.getPaddingTop(), (iArr[0] + belowView.getWidth()) - belowView.getPaddingRight(), (iArr[1] + belowView.getHeight()) - belowView.getPaddingBottom());
        Rect rect2 = new Rect(iArr2[0] + aboveView.getPaddingLeft(), iArr2[1] + aboveView.getPaddingTop(), (iArr2[0] + aboveView.getWidth()) - aboveView.getPaddingRight(), (iArr2[1] + aboveView.getHeight()) - aboveView.getPaddingBottom());
        if (!new Rect().setIntersect(rect, rect2)) {
            return 0.0f;
        }
        float fWidth = (r11.width() * r11.height()) / (belowView.getWidth() * belowView.getHeight());
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("areaCovered: ", Float.valueOf(fWidth)));
        return fWidth * 100;
    }

    public final boolean isLikelyDialogOrInterstitial(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (view.getMeasuredWidth() < view.getResources().getDisplayMetrics().widthPixels || view.getMeasuredHeight() < view.getResources().getDisplayMetrics().heightPixels) && (layoutParams2 != null && layoutParams2.gravity == 17);
    }
}
