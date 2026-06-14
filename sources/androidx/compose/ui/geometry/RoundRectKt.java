package androidx.compose.ui.geometry;

import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class RoundRectKt {
    @NotNull
    public static final RoundRect RoundRect(float f10, float f11, float f12, float f13, float f14, float f15) {
        long jCornerRadius = CornerRadiusKt.CornerRadius(f14, f15);
        return new RoundRect(f10, f11, f12, f13, jCornerRadius, jCornerRadius, jCornerRadius, jCornerRadius, null);
    }

    @NotNull
    /* JADX INFO: renamed from: RoundRect-ZAM2FJo, reason: not valid java name */
    public static final RoundRect m1647RoundRectZAM2FJo(@NotNull Rect rect, long j10, long j11, long j12, long j13) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return new RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), j10, j11, j12, j13, null);
    }

    @NotNull
    /* JADX INFO: renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final RoundRect m1649RoundRectgG7oq9Y(float f10, float f11, float f12, float f13, long j10) {
        return RoundRect(f10, f11, f12, f13, CornerRadius.m1570getXimpl(j10), CornerRadius.m1571getYimpl(j10));
    }

    @NotNull
    /* JADX INFO: renamed from: RoundRect-sniSvfs, reason: not valid java name */
    public static final RoundRect m1650RoundRectsniSvfs(@NotNull Rect rect, long j10) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return RoundRect(rect, CornerRadius.m1570getXimpl(j10), CornerRadius.m1571getYimpl(j10));
    }

    @NotNull
    public static final Rect getBoundingRect(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return new Rect(roundRect.getLeft(), roundRect.getTop(), roundRect.getRight(), roundRect.getBottom());
    }

    public static final long getCenter(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return OffsetKt.Offset(roundRect.getLeft() + (roundRect.getWidth() / 2.0f), roundRect.getTop() + (roundRect.getHeight() / 2.0f));
    }

    public static final float getMaxDimension(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return Math.max(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    public static final float getMinDimension(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return Math.min(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    @NotNull
    public static final Rect getSafeInnerRect(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return new Rect(roundRect.getLeft() + (Math.max(CornerRadius.m1570getXimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs()), CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getTop() + (Math.max(CornerRadius.m1571getYimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()), CornerRadius.m1571getYimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getRight() - (Math.max(CornerRadius.m1570getXimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()), CornerRadius.m1570getXimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getBottom() - (Math.max(CornerRadius.m1571getYimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()), CornerRadius.m1571getYimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs())) * 0.29289323f));
    }

    public static final boolean isCircle(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return roundRect.getWidth() == roundRect.getHeight() && isEllipse(roundRect);
    }

    public static final boolean isEllipse(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1570getXimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1571getYimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1571getYimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) == CornerRadius.m1570getXimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1571getYimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) == CornerRadius.m1571getYimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) == CornerRadius.m1570getXimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs()) && CornerRadius.m1571getYimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) == CornerRadius.m1571getYimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs()) && ((double) roundRect.getWidth()) <= ((double) CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs())) * 2.0d && ((double) roundRect.getHeight()) <= ((double) CornerRadius.m1571getYimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs())) * 2.0d;
    }

    public static final boolean isEmpty(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return roundRect.getLeft() >= roundRect.getRight() || roundRect.getTop() >= roundRect.getBottom();
    }

    public static final boolean isFinite(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        float left = roundRect.getLeft();
        if (!Float.isInfinite(left) && !Float.isNaN(left)) {
            float top = roundRect.getTop();
            if (!Float.isInfinite(top) && !Float.isNaN(top)) {
                float right = roundRect.getRight();
                if (!Float.isInfinite(right) && !Float.isNaN(right)) {
                    float bottom = roundRect.getBottom();
                    if (!Float.isInfinite(bottom) && !Float.isNaN(bottom)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean isRect(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return (CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == 0.0f || CornerRadius.m1571getYimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == 0.0f) && (CornerRadius.m1570getXimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) == 0.0f || CornerRadius.m1571getYimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) == 0.0f) && ((CornerRadius.m1570getXimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs()) == 0.0f || CornerRadius.m1571getYimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs()) == 0.0f) && (CornerRadius.m1570getXimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) == 0.0f || CornerRadius.m1571getYimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) == 0.0f));
    }

    public static final boolean isSimple(@NotNull RoundRect roundRect) {
        Intrinsics.checkNotNullParameter(roundRect, "<this>");
        return CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1571getYimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1570getXimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1571getYimpl(roundRect.m1646getTopRightCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1570getXimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1571getYimpl(roundRect.m1644getBottomRightCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1570getXimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs()) && CornerRadius.m1570getXimpl(roundRect.m1645getTopLeftCornerRadiuskKHJgLs()) == CornerRadius.m1571getYimpl(roundRect.m1643getBottomLeftCornerRadiuskKHJgLs());
    }

    @NotNull
    public static final RoundRect lerp(@NotNull RoundRect start, @NotNull RoundRect stop, float f10) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(stop, "stop");
        return new RoundRect(MathHelpersKt.lerp(start.getLeft(), stop.getLeft(), f10), MathHelpersKt.lerp(start.getTop(), stop.getTop(), f10), MathHelpersKt.lerp(start.getRight(), stop.getRight(), f10), MathHelpersKt.lerp(start.getBottom(), stop.getBottom(), f10), CornerRadiusKt.m1581lerp3Ry4LBc(start.m1645getTopLeftCornerRadiuskKHJgLs(), stop.m1645getTopLeftCornerRadiuskKHJgLs(), f10), CornerRadiusKt.m1581lerp3Ry4LBc(start.m1646getTopRightCornerRadiuskKHJgLs(), stop.m1646getTopRightCornerRadiuskKHJgLs(), f10), CornerRadiusKt.m1581lerp3Ry4LBc(start.m1644getBottomRightCornerRadiuskKHJgLs(), stop.m1644getBottomRightCornerRadiuskKHJgLs(), f10), CornerRadiusKt.m1581lerp3Ry4LBc(start.m1643getBottomLeftCornerRadiuskKHJgLs(), stop.m1643getBottomLeftCornerRadiuskKHJgLs(), f10), null);
    }

    @NotNull
    /* JADX INFO: renamed from: translate-Uv8p0NA, reason: not valid java name */
    public static final RoundRect m1651translateUv8p0NA(@NotNull RoundRect translate, long j10) {
        Intrinsics.checkNotNullParameter(translate, "$this$translate");
        return new RoundRect(translate.getLeft() + Offset.m1595getXimpl(j10), translate.getTop() + Offset.m1596getYimpl(j10), translate.getRight() + Offset.m1595getXimpl(j10), translate.getBottom() + Offset.m1596getYimpl(j10), translate.m1645getTopLeftCornerRadiuskKHJgLs(), translate.m1646getTopRightCornerRadiuskKHJgLs(), translate.m1644getBottomRightCornerRadiuskKHJgLs(), translate.m1643getBottomLeftCornerRadiuskKHJgLs(), null);
    }

    @NotNull
    public static final RoundRect RoundRect(@NotNull Rect rect, float f10, float f11) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), f10, f11);
    }
}
