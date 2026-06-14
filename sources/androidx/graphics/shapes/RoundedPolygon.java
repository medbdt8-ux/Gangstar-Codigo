package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RoundedPolygon {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final float centerX;
    private final float centerY;

    @NotNull
    private final List<Cubic> cubics;

    @NotNull
    private final List<Feature> features;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoundedPolygon(@NotNull List<? extends Feature> features, float f10, float f11) {
        List<Cubic> listMutableListOf;
        List<Cubic> listMutableListOf2;
        Cubic cubic;
        List<Cubic> cubics;
        Intrinsics.checkNotNullParameter(features, "features");
        this.features = features;
        this.centerX = f10;
        this.centerY = f11;
        List listCreateListBuilder = b0.createListBuilder();
        int i10 = 0;
        Cubic cubic2 = null;
        if (features.size() <= 0 || ((Feature) features.get(0)).getCubics().size() != 3) {
            listMutableListOf = null;
            listMutableListOf2 = null;
        } else {
            Pair<Cubic, Cubic> pairSplit = ((Feature) features.get(0)).getCubics().get(1).split(0.5f);
            Cubic cubicComponent1 = pairSplit.component1();
            Cubic cubicComponent2 = pairSplit.component2();
            listMutableListOf2 = b0.mutableListOf(((Feature) features.get(0)).getCubics().get(0), cubicComponent1);
            listMutableListOf = b0.mutableListOf(cubicComponent2, ((Feature) features.get(0)).getCubics().get(2));
        }
        int size = features.size();
        if (size >= 0) {
            int i11 = 0;
            Cubic cubic3 = null;
            while (true) {
                if (i11 == 0 && listMutableListOf != null) {
                    cubics = listMutableListOf;
                } else if (i11 != this.features.size()) {
                    cubics = this.features.get(i11).getCubics();
                } else if (listMutableListOf2 == null) {
                    break;
                } else {
                    cubics = listMutableListOf2;
                }
                int size2 = cubics.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    Cubic cubic4 = cubics.get(i12);
                    if (!cubic4.zeroLength$graphics_shapes_release()) {
                        if (cubic3 != null) {
                            listCreateListBuilder.add(cubic3);
                        }
                        if (cubic2 == null) {
                            cubic2 = cubic4;
                            cubic3 = cubic2;
                        } else {
                            cubic3 = cubic4;
                        }
                    } else if (cubic3 != null) {
                        cubic3.getPoints$graphics_shapes_release()[6] = cubic4.getAnchor1X();
                        cubic3.getPoints$graphics_shapes_release()[7] = cubic4.getAnchor1Y();
                    }
                }
                if (i11 == size) {
                    break;
                } else {
                    i11++;
                }
            }
            cubic = cubic2;
            cubic2 = cubic3;
        } else {
            cubic = null;
        }
        if (cubic2 != null && cubic != null) {
            listCreateListBuilder.add(CubicKt.Cubic(cubic2.getAnchor0X(), cubic2.getAnchor0Y(), cubic2.getControl0X(), cubic2.getControl0Y(), cubic2.getControl1X(), cubic2.getControl1Y(), cubic.getAnchor0X(), cubic.getAnchor0Y()));
        }
        List<Cubic> listBuild = b0.build(listCreateListBuilder);
        this.cubics = listBuild;
        Cubic cubic5 = listBuild.get(listBuild.size() - 1);
        int size3 = listBuild.size();
        while (i10 < size3) {
            Cubic cubic6 = this.cubics.get(i10);
            Cubic cubic7 = cubic5;
            if (Math.abs(cubic6.getAnchor0X() - cubic7.getAnchor1X()) > 1.0E-4f || Math.abs(cubic6.getAnchor0Y() - cubic7.getAnchor1Y()) > 1.0E-4f) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i10++;
            cubic5 = cubic6;
        }
    }

    public static /* synthetic */ float[] calculateBounds$default(RoundedPolygon roundedPolygon, float[] fArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return roundedPolygon.calculateBounds(fArr, z10);
    }

    public static /* synthetic */ float[] calculateMaxBounds$default(RoundedPolygon roundedPolygon, float[] fArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        return roundedPolygon.calculateMaxBounds(fArr);
    }

    @NotNull
    public final float[] calculateBounds() {
        return calculateBounds$default(this, null, false, 3, null);
    }

    @NotNull
    public final float[] calculateMaxBounds(@NotNull float[] bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (bounds.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.cubics.size();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < size; i10++) {
            Cubic cubic = this.cubics.get(i10);
            float fDistanceSquared = Utils.distanceSquared(cubic.getAnchor0X() - this.centerX, cubic.getAnchor0Y() - this.centerY);
            long jM4333pointOnCurveOOQOV4g$graphics_shapes_release = cubic.m4333pointOnCurveOOQOV4g$graphics_shapes_release(0.5f);
            fMax = Math.max(fMax, Math.max(fDistanceSquared, Utils.distanceSquared(PointKt.m4345getXDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release) - this.centerX, PointKt.m4346getYDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release) - this.centerY)));
        }
        float fSqrt = (float) Math.sqrt(fMax);
        float f10 = this.centerX;
        bounds[0] = f10 - fSqrt;
        float f11 = this.centerY;
        bounds[1] = f11 - fSqrt;
        bounds[2] = f10 + fSqrt;
        bounds[3] = f11 + fSqrt;
        return bounds;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoundedPolygon) {
            return Intrinsics.areEqual(this.features, ((RoundedPolygon) obj).features);
        }
        return false;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    @NotNull
    public final List<Cubic> getCubics() {
        return this.cubics;
    }

    @NotNull
    public final List<Feature> getFeatures$graphics_shapes_release() {
        return this.features;
    }

    public int hashCode() {
        return this.features.hashCode();
    }

    @NotNull
    public final RoundedPolygon normalized() {
        float[] fArrCalculateBounds$default = calculateBounds$default(this, null, false, 3, null);
        float f10 = fArrCalculateBounds$default[2] - fArrCalculateBounds$default[0];
        float f11 = fArrCalculateBounds$default[3] - fArrCalculateBounds$default[1];
        final float fMax = Math.max(f10, f11);
        float f12 = 2;
        final float f13 = ((fMax - f10) / f12) - fArrCalculateBounds$default[0];
        final float f14 = ((fMax - f11) / f12) - fArrCalculateBounds$default[1];
        return transformed(new PointTransformer() { // from class: androidx.graphics.shapes.RoundedPolygon.normalized.1
            @Override // androidx.graphics.shapes.PointTransformer
            /* JADX INFO: renamed from: transform-XgqJiTY */
            public final long mo4354transformXgqJiTY(float f15, float f16) {
                float f17 = f15 + f13;
                float f18 = fMax;
                return FloatFloatPair.m14constructorimpl(f17 / f18, (f16 + f14) / f18);
            }
        });
    }

    @NotNull
    public String toString() {
        return "[RoundedPolygon. Cubics = " + b0.joinToString$default(this.cubics, null, null, null, 0, null, null, 63, null) + " || Features = " + b0.joinToString$default(this.features, null, null, null, 0, null, null, 63, null) + " || Center = (" + this.centerX + ", " + this.centerY + ")]";
    }

    @NotNull
    public final RoundedPolygon transformed(@NotNull PointTransformer f10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        long jM4352transformedso9K2fw = PointKt.m4352transformedso9K2fw(FloatFloatPair.m14constructorimpl(this.centerX, this.centerY), f10);
        List listCreateListBuilder = b0.createListBuilder();
        int size = this.features.size();
        for (int i10 = 0; i10 < size; i10++) {
            listCreateListBuilder.add(this.features.get(i10).transformed$graphics_shapes_release(f10));
        }
        return new RoundedPolygon(b0.build(listCreateListBuilder), PointKt.m4345getXDnnuFBc(jM4352transformedso9K2fw), PointKt.m4346getYDnnuFBc(jM4352transformedso9K2fw));
    }

    @NotNull
    public final float[] calculateBounds(@NotNull float[] bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return calculateBounds$default(this, bounds, false, 2, null);
    }

    @NotNull
    public final float[] calculateBounds(@NotNull float[] bounds, boolean z10) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (bounds.length >= 4) {
            int size = this.cubics.size();
            float fMax = Float.MIN_VALUE;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = Float.MIN_VALUE;
            for (int i10 = 0; i10 < size; i10++) {
                this.cubics.get(i10).calculateBounds$graphics_shapes_release(bounds, z10);
                fMin = Math.min(fMin, bounds[0]);
                fMin2 = Math.min(fMin2, bounds[1]);
                fMax = Math.max(fMax, bounds[2]);
                fMax2 = Math.max(fMax2, bounds[3]);
            }
            bounds[0] = fMin;
            bounds[1] = fMin2;
            bounds[2] = fMax;
            bounds[3] = fMax2;
            return bounds;
        }
        throw new IllegalArgumentException("Required bounds size of 4");
    }
}
