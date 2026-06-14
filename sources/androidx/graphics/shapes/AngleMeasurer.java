package androidx.graphics.shapes;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AngleMeasurer implements Measurer {
    private final float centerX;
    private final float centerY;

    public AngleMeasurer(float f10, float f11) {
        this.centerX = f10;
        this.centerY = f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float findCubicCutPoint$lambda$1(Cubic c10, AngleMeasurer this$0, float f10, float f11, float f12) {
        Intrinsics.checkNotNullParameter(c10, "$c");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        long jM4333pointOnCurveOOQOV4g$graphics_shapes_release = c10.m4333pointOnCurveOOQOV4g$graphics_shapes_release(f12);
        return Math.abs(Utils.positiveModulo(Utils.angle(PointKt.m4345getXDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release) - this$0.centerX, PointKt.m4346getYDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release) - this$0.centerY) - f10, Utils.getTwoPi()) - f11);
    }

    @Override // androidx.graphics.shapes.Measurer
    public float findCubicCutPoint(@NotNull final Cubic c10, final float f10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        final float fAngle = Utils.angle(c10.getAnchor0X() - this.centerX, c10.getAnchor0Y() - this.centerY);
        return Utils.findMinimum(0.0f, 1.0f, 1.0E-5f, new FindMinimumFunction() { // from class: androidx.graphics.shapes.a
            @Override // androidx.graphics.shapes.FindMinimumFunction
            public final float invoke(float f11) {
                return AngleMeasurer.findCubicCutPoint$lambda$1(c10, this, fAngle, f10, f11);
            }
        });
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    @Override // androidx.graphics.shapes.Measurer
    public float measureCubic(@NotNull Cubic c10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        float fPositiveModulo = Utils.positiveModulo(Utils.angle(c10.getAnchor1X() - this.centerX, c10.getAnchor1Y() - this.centerY) - Utils.angle(c10.getAnchor0X() - this.centerX, c10.getAnchor0Y() - this.centerY), Utils.getTwoPi());
        if (fPositiveModulo > Utils.getTwoPi() - 1.0E-4f) {
            return 0.0f;
        }
        return fPositiveModulo;
    }
}
