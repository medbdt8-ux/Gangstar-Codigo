package io.didomi.sdk;

import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h7 {
    public static final void a(@NotNull FrameLayout frameLayout, @ColorInt int i10) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(frameLayout.getResources().getDisplayMetrics().density * 5.0f);
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke((int) (frameLayout.getResources().getDisplayMetrics().density * 1.0f), i10);
        frameLayout.setBackground(gradientDrawable);
    }
}
