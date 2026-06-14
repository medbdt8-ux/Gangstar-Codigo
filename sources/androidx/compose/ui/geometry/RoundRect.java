package androidx.compose.ui.geometry;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class RoundRect {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final RoundRect Zero = RoundRectKt.m1649RoundRectgG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, CornerRadius.Companion.m1580getZerokKHJgLs());

    @Nullable
    private RoundRect _scaledRadiiRect;
    private final float bottom;
    private final long bottomLeftCornerRadius;
    private final long bottomRightCornerRadius;
    private final float left;
    private final float right;
    private final float top;
    private final long topLeftCornerRadius;
    private final long topRightCornerRadius;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        public static /* synthetic */ void getZero$annotations() {
        }

        @NotNull
        public final RoundRect getZero() {
            return RoundRect.Zero;
        }

        private Companion() {
        }
    }

    public /* synthetic */ RoundRect(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, l lVar) {
        this(f10, f11, f12, f13, j10, j11, j12, j13);
    }

    @NotNull
    public static final RoundRect getZero() {
        return Companion.getZero();
    }

    private final float minRadius(float f10, float f11, float f12, float f13) {
        float f14 = f11 + f12;
        return (f14 <= f13 || f14 == 0.0f) ? f10 : Math.min(f10, f13 / f14);
    }

    private final RoundRect scaledRadiiRect() {
        RoundRect roundRect = this._scaledRadiiRect;
        if (roundRect != null) {
            return roundRect;
        }
        float fMinRadius = minRadius(minRadius(minRadius(minRadius(1.0f, CornerRadius.m1571getYimpl(this.bottomLeftCornerRadius), CornerRadius.m1571getYimpl(this.topLeftCornerRadius), getHeight()), CornerRadius.m1570getXimpl(this.topLeftCornerRadius), CornerRadius.m1570getXimpl(this.topRightCornerRadius), getWidth()), CornerRadius.m1571getYimpl(this.topRightCornerRadius), CornerRadius.m1571getYimpl(this.bottomRightCornerRadius), getHeight()), CornerRadius.m1570getXimpl(this.bottomRightCornerRadius), CornerRadius.m1570getXimpl(this.bottomLeftCornerRadius), getWidth());
        RoundRect roundRect2 = new RoundRect(this.left * fMinRadius, this.top * fMinRadius, this.right * fMinRadius, this.bottom * fMinRadius, CornerRadiusKt.CornerRadius(CornerRadius.m1570getXimpl(this.topLeftCornerRadius) * fMinRadius, CornerRadius.m1571getYimpl(this.topLeftCornerRadius) * fMinRadius), CornerRadiusKt.CornerRadius(CornerRadius.m1570getXimpl(this.topRightCornerRadius) * fMinRadius, CornerRadius.m1571getYimpl(this.topRightCornerRadius) * fMinRadius), CornerRadiusKt.CornerRadius(CornerRadius.m1570getXimpl(this.bottomRightCornerRadius) * fMinRadius, CornerRadius.m1571getYimpl(this.bottomRightCornerRadius) * fMinRadius), CornerRadiusKt.CornerRadius(CornerRadius.m1570getXimpl(this.bottomLeftCornerRadius) * fMinRadius, CornerRadius.m1571getYimpl(this.bottomLeftCornerRadius) * fMinRadius), null);
        this._scaledRadiiRect = roundRect2;
        return roundRect2;
    }

    public final float component1() {
        return this.left;
    }

    public final float component2() {
        return this.top;
    }

    public final float component3() {
        return this.right;
    }

    public final float component4() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component5-kKHJgLs, reason: not valid java name */
    public final long m1637component5kKHJgLs() {
        return this.topLeftCornerRadius;
    }

    /* JADX INFO: renamed from: component6-kKHJgLs, reason: not valid java name */
    public final long m1638component6kKHJgLs() {
        return this.topRightCornerRadius;
    }

    /* JADX INFO: renamed from: component7-kKHJgLs, reason: not valid java name */
    public final long m1639component7kKHJgLs() {
        return this.bottomRightCornerRadius;
    }

    /* JADX INFO: renamed from: component8-kKHJgLs, reason: not valid java name */
    public final long m1640component8kKHJgLs() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m1641containsk4lQ0M(long j10) {
        float fM1595getXimpl;
        float fM1596getYimpl;
        float fM1570getXimpl;
        float fM1571getYimpl;
        if (Offset.m1595getXimpl(j10) < this.left || Offset.m1595getXimpl(j10) >= this.right || Offset.m1596getYimpl(j10) < this.top || Offset.m1596getYimpl(j10) >= this.bottom) {
            return false;
        }
        RoundRect roundRectScaledRadiiRect = scaledRadiiRect();
        if (Offset.m1595getXimpl(j10) < this.left + CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.topLeftCornerRadius) && Offset.m1596getYimpl(j10) < this.top + CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.topLeftCornerRadius)) {
            fM1595getXimpl = (Offset.m1595getXimpl(j10) - this.left) - CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
            fM1596getYimpl = (Offset.m1596getYimpl(j10) - this.top) - CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
            fM1570getXimpl = CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
            fM1571getYimpl = CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
        } else if (Offset.m1595getXimpl(j10) > this.right - CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.topRightCornerRadius) && Offset.m1596getYimpl(j10) < this.top + CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.topRightCornerRadius)) {
            fM1595getXimpl = (Offset.m1595getXimpl(j10) - this.right) + CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.topRightCornerRadius);
            fM1596getYimpl = (Offset.m1596getYimpl(j10) - this.top) - CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.topRightCornerRadius);
            fM1570getXimpl = CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.topRightCornerRadius);
            fM1571getYimpl = CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.topRightCornerRadius);
        } else if (Offset.m1595getXimpl(j10) > this.right - CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.bottomRightCornerRadius) && Offset.m1596getYimpl(j10) > this.bottom - CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.bottomRightCornerRadius)) {
            fM1595getXimpl = (Offset.m1595getXimpl(j10) - this.right) + CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
            fM1596getYimpl = (Offset.m1596getYimpl(j10) - this.bottom) + CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
            fM1570getXimpl = CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
            fM1571getYimpl = CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
        } else {
            if (Offset.m1595getXimpl(j10) >= this.left + CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius) || Offset.m1596getYimpl(j10) <= this.bottom - CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius)) {
                return true;
            }
            fM1595getXimpl = (Offset.m1595getXimpl(j10) - this.left) - CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
            fM1596getYimpl = (Offset.m1596getYimpl(j10) - this.bottom) + CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
            fM1570getXimpl = CornerRadius.m1570getXimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
            fM1571getYimpl = CornerRadius.m1571getYimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
        }
        float f10 = fM1595getXimpl / fM1570getXimpl;
        float f11 = fM1596getYimpl / fM1571getYimpl;
        return (f10 * f10) + (f11 * f11) <= 1.0f;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-MDFrsts, reason: not valid java name */
    public final RoundRect m1642copyMDFrsts(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        return new RoundRect(f10, f11, f12, f13, j10, j11, j12, j13, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) obj;
        return Intrinsics.areEqual((Object) Float.valueOf(this.left), (Object) Float.valueOf(roundRect.left)) && Intrinsics.areEqual((Object) Float.valueOf(this.top), (Object) Float.valueOf(roundRect.top)) && Intrinsics.areEqual((Object) Float.valueOf(this.right), (Object) Float.valueOf(roundRect.right)) && Intrinsics.areEqual((Object) Float.valueOf(this.bottom), (Object) Float.valueOf(roundRect.bottom)) && CornerRadius.m1569equalsimpl0(this.topLeftCornerRadius, roundRect.topLeftCornerRadius) && CornerRadius.m1569equalsimpl0(this.topRightCornerRadius, roundRect.topRightCornerRadius) && CornerRadius.m1569equalsimpl0(this.bottomRightCornerRadius, roundRect.bottomRightCornerRadius) && CornerRadius.m1569equalsimpl0(this.bottomLeftCornerRadius, roundRect.bottomLeftCornerRadius);
    }

    public final float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getBottomLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1643getBottomLeftCornerRadiuskKHJgLs() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX INFO: renamed from: getBottomRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1644getBottomRightCornerRadiuskKHJgLs() {
        return this.bottomRightCornerRadius;
    }

    public final float getHeight() {
        return this.bottom - this.top;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: getTopLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1645getTopLeftCornerRadiuskKHJgLs() {
        return this.topLeftCornerRadius;
    }

    /* JADX INFO: renamed from: getTopRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1646getTopRightCornerRadiuskKHJgLs() {
        return this.topRightCornerRadius;
    }

    public final float getWidth() {
        return this.right - this.left;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.right)) * 31) + Float.hashCode(this.bottom)) * 31) + CornerRadius.m1572hashCodeimpl(this.topLeftCornerRadius)) * 31) + CornerRadius.m1572hashCodeimpl(this.topRightCornerRadius)) * 31) + CornerRadius.m1572hashCodeimpl(this.bottomRightCornerRadius)) * 31) + CornerRadius.m1572hashCodeimpl(this.bottomLeftCornerRadius);
    }

    @NotNull
    public String toString() {
        long j10 = this.topLeftCornerRadius;
        long j11 = this.topRightCornerRadius;
        long j12 = this.bottomRightCornerRadius;
        long j13 = this.bottomLeftCornerRadius;
        String str = GeometryUtilsKt.toStringAsFixed(this.left, 1) + ", " + GeometryUtilsKt.toStringAsFixed(this.top, 1) + ", " + GeometryUtilsKt.toStringAsFixed(this.right, 1) + ", " + GeometryUtilsKt.toStringAsFixed(this.bottom, 1);
        if (!CornerRadius.m1569equalsimpl0(j10, j11) || !CornerRadius.m1569equalsimpl0(j11, j12) || !CornerRadius.m1569equalsimpl0(j12, j13)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) CornerRadius.m1576toStringimpl(j10)) + ", topRight=" + ((Object) CornerRadius.m1576toStringimpl(j11)) + ", bottomRight=" + ((Object) CornerRadius.m1576toStringimpl(j12)) + ", bottomLeft=" + ((Object) CornerRadius.m1576toStringimpl(j13)) + ')';
        }
        if (CornerRadius.m1570getXimpl(j10) == CornerRadius.m1571getYimpl(j10)) {
            return "RoundRect(rect=" + str + ", radius=" + GeometryUtilsKt.toStringAsFixed(CornerRadius.m1570getXimpl(j10), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + GeometryUtilsKt.toStringAsFixed(CornerRadius.m1570getXimpl(j10), 1) + ", y=" + GeometryUtilsKt.toStringAsFixed(CornerRadius.m1571getYimpl(j10), 1) + ')';
    }

    private RoundRect(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.left = f10;
        this.top = f11;
        this.right = f12;
        this.bottom = f13;
        this.topLeftCornerRadius = j10;
        this.topRightCornerRadius = j11;
        this.bottomRightCornerRadius = j12;
        this.bottomLeftCornerRadius = j13;
    }

    public /* synthetic */ RoundRect(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, int i10, l lVar) {
        this(f10, f11, f12, f13, (i10 & 16) != 0 ? CornerRadius.Companion.m1580getZerokKHJgLs() : j10, (i10 & 32) != 0 ? CornerRadius.Companion.m1580getZerokKHJgLs() : j11, (i10 & 64) != 0 ? CornerRadius.Companion.m1580getZerokKHJgLs() : j12, (i10 & 128) != 0 ? CornerRadius.Companion.m1580getZerokKHJgLs() : j13, null);
    }
}
