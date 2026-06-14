package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class WhitePoint {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f3549x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f3550y;

    public WhitePoint(float f10, float f11) {
        this.f3549x = f10;
        this.f3550y = f11;
    }

    public static /* synthetic */ WhitePoint copy$default(WhitePoint whitePoint, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = whitePoint.f3549x;
        }
        if ((i10 & 2) != 0) {
            f11 = whitePoint.f3550y;
        }
        return whitePoint.copy(f10, f11);
    }

    public final float component1() {
        return this.f3549x;
    }

    public final float component2() {
        return this.f3550y;
    }

    @NotNull
    public final WhitePoint copy(float f10, float f11) {
        return new WhitePoint(f10, f11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WhitePoint)) {
            return false;
        }
        WhitePoint whitePoint = (WhitePoint) obj;
        return Intrinsics.areEqual((Object) Float.valueOf(this.f3549x), (Object) Float.valueOf(whitePoint.f3549x)) && Intrinsics.areEqual((Object) Float.valueOf(this.f3550y), (Object) Float.valueOf(whitePoint.f3550y));
    }

    public final float getX() {
        return this.f3549x;
    }

    public final float getY() {
        return this.f3550y;
    }

    public int hashCode() {
        return (Float.hashCode(this.f3549x) * 31) + Float.hashCode(this.f3550y);
    }

    @NotNull
    public String toString() {
        return "WhitePoint(x=" + this.f3549x + ", y=" + this.f3550y + ')';
    }

    @NotNull
    public final float[] toXyz$ui_graphics_release() {
        float f10 = this.f3549x;
        float f11 = this.f3550y;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public WhitePoint(float f10, float f11, float f12) {
        this(f10, f11, f12, f10 + f11 + f12);
    }

    private WhitePoint(float f10, float f11, float f12, float f13) {
        this(f10 / f13, f11 / f13);
    }
}
