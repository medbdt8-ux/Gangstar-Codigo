package androidx.graphics.shapes;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class MutableCubic extends Cubic {
    public MutableCubic() {
        super(null, 1, null);
    }

    private final void transformOnePoint(PointTransformer pointTransformer, int i10) {
        int i11 = i10 + 1;
        long jMo4354transformXgqJiTY = pointTransformer.mo4354transformXgqJiTY(getPoints$graphics_shapes_release()[i10], getPoints$graphics_shapes_release()[i11]);
        getPoints$graphics_shapes_release()[i10] = Float.intBitsToFloat((int) (jMo4354transformXgqJiTY >> 32));
        getPoints$graphics_shapes_release()[i11] = Float.intBitsToFloat((int) (jMo4354transformXgqJiTY & 4294967295L));
    }

    public final void interpolate(@NotNull Cubic c12, @NotNull Cubic c22, float f10) {
        Intrinsics.checkNotNullParameter(c12, "c1");
        Intrinsics.checkNotNullParameter(c22, "c2");
        for (int i10 = 0; i10 < 8; i10++) {
            getPoints$graphics_shapes_release()[i10] = Utils.interpolate(c12.getPoints$graphics_shapes_release()[i10], c22.getPoints$graphics_shapes_release()[i10], f10);
        }
    }

    public final void transform(@NotNull PointTransformer f10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        transformOnePoint(f10, 0);
        transformOnePoint(f10, 2);
        transformOnePoint(f10, 4);
        transformOnePoint(f10, 6);
    }
}
