package io.odeeo.internal.k2;

import android.view.View;
import android.widget.PopupWindow;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import io.odeeo.sdk.AdPosition;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c0 {
    @NotNull
    public static final Pair<Integer, Integer> positionByAdPosition(int i10, int i11, int i12, int i13, @NotNull AdPosition adPosition, int i14, int i15, @Nullable WindowInsetsCompat windowInsetsCompat, boolean z10) {
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Pair pair;
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        Insets insets = windowInsetsCompat == null ? null : windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        if (insets == null) {
            insets = Insets.NONE;
        }
        Intrinsics.checkNotNullExpressionValue(insets, "insets?.getInsets(Window…yCutout()) ?: Insets.NONE");
        int i21 = insets.left;
        if (i21 < 0 || (i16 = insets.top) < 0 || (i17 = insets.right) < 0 || (i18 = insets.bottom) < 0) {
            return TuplesKt.to(0, 0);
        }
        if (z10) {
            i21 = 0;
        }
        if (z10) {
            i16 = 0;
        }
        if (z10) {
            i17 = 0;
        }
        if (z10) {
            i18 = 0;
        }
        int i22 = (i10 - i21) - i17;
        int i23 = (i11 - i16) - i18;
        if (z10) {
            i19 = i14;
            i20 = i15;
        } else {
            i19 = i14 <= i21 ? 0 : i14 - i21;
            i20 = i15 <= i16 ? 0 : i15 - i16;
        }
        int i24 = (z10 || i21 <= 0 || i14 <= i21) ? i21 : 0;
        int i25 = (z10 || i16 <= 0 || i15 <= i16) ? i16 : 0;
        if (adPosition == AdPosition.IconPosition.TopLeft) {
            pair = TuplesKt.to(Integer.valueOf(i24), Integer.valueOf(i25));
        } else if (adPosition == AdPosition.IconPosition.TopCenter) {
            pair = TuplesKt.to(Integer.valueOf(i21 + ((i22 - i12) / 2)), Integer.valueOf(i25));
        } else if (adPosition == AdPosition.IconPosition.TopRight) {
            i19 = -i14;
            pair = TuplesKt.to(Integer.valueOf((i10 - i17) - i12), Integer.valueOf(i25));
        } else if (adPosition == AdPosition.IconPosition.CenterLeft) {
            i20 = -i15;
            pair = TuplesKt.to(Integer.valueOf(i24), Integer.valueOf(i16 + ((i23 - i13) / 2)));
        } else if (adPosition == AdPosition.IconPosition.Centered) {
            i20 = -i15;
            pair = TuplesKt.to(Integer.valueOf(i21 + ((i22 - i12) / 2)), Integer.valueOf(i16 + ((i23 - i13) / 2)));
        } else if (adPosition == AdPosition.IconPosition.CenterRight) {
            i19 = -i14;
            i20 = -i15;
            pair = TuplesKt.to(Integer.valueOf((i10 - i17) - i12), Integer.valueOf(i16 + ((i23 - i13) / 2)));
        } else if (adPosition == AdPosition.IconPosition.BottomLeft) {
            i20 = -i15;
            pair = TuplesKt.to(Integer.valueOf(i24), Integer.valueOf((i11 - i18) - i13));
        } else if (adPosition == AdPosition.IconPosition.BottomCenter) {
            i20 = -i15;
            pair = TuplesKt.to(Integer.valueOf(i21 + ((i22 - i12) / 2)), Integer.valueOf((i11 - i18) - i13));
        } else if (adPosition == AdPosition.IconPosition.BottomRight) {
            i19 = -i14;
            i20 = -i15;
            pair = TuplesKt.to(Integer.valueOf((i10 - i17) - i12), Integer.valueOf((i11 - i18) - i13));
        } else {
            if (adPosition == AdPosition.BannerPosition.TopCenter) {
                pair = TuplesKt.to(Integer.valueOf(i21 + ((i22 - i12) / 2)), Integer.valueOf(i25));
            } else {
                if (adPosition != AdPosition.BannerPosition.BottomCenter) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(Integer.valueOf(i21 + ((i22 - i12) / 2)), Integer.valueOf((i11 - i18) - i13));
            }
            i19 = 0;
            i20 = 0;
        }
        return TuplesKt.to(Integer.valueOf(kotlin.ranges.m.coerceIn(((Number) pair.component1()).intValue() + i19, 0, kotlin.ranges.m.coerceAtLeast(i10 - i12, 0))), Integer.valueOf(kotlin.ranges.m.coerceIn(((Number) pair.component2()).intValue() + i20, 0, kotlin.ranges.m.coerceAtLeast(i11 - i13, 0))));
    }

    public static final void reposition(@NotNull PopupWindow popupWindow, int i10, int i11, @NotNull AdPosition iconPosition, int i12, int i13, @Nullable WindowInsetsCompat windowInsetsCompat, boolean z10) {
        Intrinsics.checkNotNullParameter(popupWindow, "<this>");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        if (popupWindow.getContentView().isAttachedToWindow()) {
            if (!popupWindow.isShowing()) {
                popupWindow.getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                popupWindow.setWidth(popupWindow.getContentView().getMeasuredWidth());
                popupWindow.setHeight(popupWindow.getContentView().getMeasuredHeight());
            }
            int width = popupWindow.getWidth() > 0 ? popupWindow.getWidth() : popupWindow.getContentView().getMeasuredWidth();
            int height = popupWindow.getHeight() > 0 ? popupWindow.getHeight() : popupWindow.getContentView().getMeasuredHeight();
            Pair<Integer, Integer> pairPositionByAdPosition = positionByAdPosition(i10, i11, width, height, iconPosition, i12, i13, windowInsetsCompat, z10);
            popupWindow.update(pairPositionByAdPosition.component1().intValue(), pairPositionByAdPosition.component2().intValue(), width, height);
        }
    }
}
