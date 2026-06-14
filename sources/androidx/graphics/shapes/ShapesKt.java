package androidx.graphics.shapes;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.collection.FloatFloatPair;
import androidx.graphics.shapes.RoundedPolygon;
import com.google.android.material.color.utilities.Contrast;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ShapesKt {
    @NotNull
    public static final RoundedPolygon circle(@NotNull RoundedPolygon.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return circle$default(companion, 0, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public static /* synthetic */ RoundedPolygon circle$default(RoundedPolygon.Companion companion, int i10, float f10, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8;
        }
        if ((i11 & 2) != 0) {
            f10 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f12 = 0.0f;
        }
        return circle(companion, i10, f10, f11, f12);
    }

    @NotNull
    public static final RoundedPolygon pill(@NotNull RoundedPolygon.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pill$default(companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
    }

    public static /* synthetic */ RoundedPolygon pill$default(RoundedPolygon.Companion companion, float f10, float f11, float f12, float f13, float f14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 2.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1.0f;
        }
        return pill(companion, f10, f11, (i10 & 4) != 0 ? 0.0f : f12, (i10 & 8) != 0 ? 0.0f : f13, (i10 & 16) == 0 ? f14 : 0.0f);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pillStar$default(companion, 0.0f, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2047, null);
    }

    public static /* synthetic */ RoundedPolygon pillStar$default(RoundedPolygon.Companion companion, float f10, float f11, int i10, float f12, CornerRounding cornerRounding, CornerRounding cornerRounding2, List list, float f13, float f14, float f15, float f16, int i11, Object obj) {
        return pillStar(companion, (i11 & 1) != 0 ? 2.0f : f10, (i11 & 2) != 0 ? 1.0f : f11, (i11 & 4) != 0 ? 8 : i10, (i11 & 8) != 0 ? 0.5f : f12, (i11 & 16) != 0 ? CornerRounding.Unrounded : cornerRounding, (i11 & 32) != 0 ? null : cornerRounding2, (i11 & 64) == 0 ? list : null, (i11 & 128) == 0 ? f13 : 0.5f, (i11 & 256) != 0 ? 0.0f : f14, (i11 & 512) != 0 ? 0.0f : f15, (i11 & 1024) == 0 ? f16 : 0.0f);
    }

    private static final float[] pillStarVerticesFromNumVerts(int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float f17;
        float f18;
        float f19;
        long j10;
        long jM14constructorimpl;
        float f20 = f12;
        float fMin = Math.min(f10, f11);
        float fCoerceAtLeast = m.coerceAtLeast(f11 - f10, 0.0f);
        float fCoerceAtLeast2 = m.coerceAtLeast(f10 - f11, 0.0f);
        float f21 = 2;
        float f22 = fCoerceAtLeast / f21;
        float f23 = fCoerceAtLeast2 / f21;
        float twoPi = Utils.getTwoPi() * fMin * Utils.interpolate(f20, 1.0f, f13);
        float f24 = (f21 * fCoerceAtLeast2) + (f21 * fCoerceAtLeast) + twoPi;
        float f25 = twoPi / 4;
        float f26 = f22 + f25;
        float f27 = f26 + fCoerceAtLeast2;
        float f28 = f27 + f25;
        float f29 = f28 + fCoerceAtLeast;
        float f30 = f29 + f25;
        float f31 = f30 + fCoerceAtLeast2;
        float f32 = f31 + f25;
        float[] fArr = {0.0f, f22, f26, f27, f28, f29, f30, f31, f32, f32 + f22, f24};
        int i11 = i10 * 2;
        float f33 = f24 / i11;
        float f34 = f14 * f24;
        float[] fArr2 = new float[i10 * 4];
        long jM14constructorimpl2 = FloatFloatPair.m14constructorimpl(f23, f22);
        float f35 = -f23;
        long jM14constructorimpl3 = FloatFloatPair.m14constructorimpl(f35, f22);
        float f36 = -f22;
        long j11 = jM14constructorimpl2;
        long jM14constructorimpl4 = FloatFloatPair.m14constructorimpl(f35, f36);
        long jM14constructorimpl5 = FloatFloatPair.m14constructorimpl(f23, f36);
        float f37 = f22;
        int i12 = 0;
        float f38 = 0.0f;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        while (i12 < i11) {
            float f39 = f34 % f24;
            if (f39 < f38) {
                i13 = 0;
            }
            while (true) {
                int i15 = (i13 + 1) % 11;
                float f40 = fArr[i15];
                if (f39 >= f40) {
                    f37 = fArr[(i15 + 1) % 11];
                    i13 = i15;
                    f38 = f40;
                } else {
                    float f41 = (f39 - f38) / (f37 - f38);
                    float f42 = z10 ? fMin * f20 : fMin;
                    switch (i13) {
                        case 0:
                            f17 = fMin;
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            j10 = j11;
                            jM14constructorimpl = FloatFloatPair.m14constructorimpl(f42, f41 * f22);
                            break;
                        case 1:
                            f17 = fMin;
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            j10 = j11;
                            jM14constructorimpl = PointKt.m4349plusybeJwSQ(Utils.m4365radialToCartesianL6JJ3z0$default(f42, (f41 * Utils.getFloatPi()) / f21, 0L, 4, null), j10);
                            break;
                        case 2:
                            f17 = fMin;
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            jM14constructorimpl = FloatFloatPair.m14constructorimpl(f23 - (f41 * fCoerceAtLeast2), f42);
                            j10 = j11;
                            break;
                        case 3:
                            f17 = fMin;
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            jM14constructorimpl = PointKt.m4349plusybeJwSQ(Utils.m4365radialToCartesianL6JJ3z0$default(f42, (Utils.getFloatPi() / f21) + ((f41 * Utils.getFloatPi()) / f21), 0L, 4, null), jM14constructorimpl3);
                            j10 = j11;
                            break;
                        case 4:
                            f17 = fMin;
                            jM14constructorimpl = FloatFloatPair.m14constructorimpl(-f42, f22 - (f41 * fCoerceAtLeast));
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            j10 = j11;
                            break;
                        case 5:
                            f17 = fMin;
                            jM14constructorimpl = PointKt.m4349plusybeJwSQ(Utils.m4365radialToCartesianL6JJ3z0$default(f42, Utils.getFloatPi() + ((f41 * Utils.getFloatPi()) / f21), 0L, 4, null), jM14constructorimpl4);
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            j10 = j11;
                            break;
                        case 6:
                            f17 = fMin;
                            jM14constructorimpl = FloatFloatPair.m14constructorimpl(f35 + (f41 * fCoerceAtLeast2), -f42);
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            j10 = j11;
                            break;
                        case 7:
                            f17 = fMin;
                            jM14constructorimpl = PointKt.m4349plusybeJwSQ(Utils.m4365radialToCartesianL6JJ3z0$default(f42, (Utils.getFloatPi() * 1.5f) + ((f41 * Utils.getFloatPi()) / f21), 0L, 4, null), jM14constructorimpl5);
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            j10 = j11;
                            break;
                        default:
                            f17 = fMin;
                            jM14constructorimpl = FloatFloatPair.m14constructorimpl(f42, f36 + (f41 * f22));
                            f18 = fCoerceAtLeast;
                            f19 = f35;
                            j10 = j11;
                            break;
                    }
                    int i16 = i14 + 1;
                    fArr2[i14] = PointKt.m4345getXDnnuFBc(jM14constructorimpl) + f15;
                    i14 += 2;
                    fArr2[i16] = PointKt.m4346getYDnnuFBc(jM14constructorimpl) + f16;
                    f34 += f33;
                    z10 = !z10;
                    i12++;
                    f20 = f12;
                    j11 = j10;
                    fMin = f17;
                    fCoerceAtLeast = f18;
                    f35 = f19;
                }
            }
        }
        return fArr2;
    }

    @NotNull
    public static final RoundedPolygon rectangle(@NotNull RoundedPolygon.Companion companion, float f10, float f11, @NotNull CornerRounding rounding, @Nullable List<CornerRounding> list, float f12, float f13) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        float f14 = 2;
        float f15 = f10 / f14;
        float f16 = f12 - f15;
        float f17 = f11 / f14;
        float f18 = f13 - f17;
        float f19 = f15 + f12;
        float f20 = f17 + f13;
        return RoundedPolygonKt.RoundedPolygon(new float[]{f19, f20, f16, f20, f16, f18, f19, f18}, rounding, list, f12, f13);
    }

    public static /* synthetic */ RoundedPolygon rectangle$default(RoundedPolygon.Companion companion, float f10, float f11, CornerRounding cornerRounding, List list, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 2.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 2.0f;
        }
        if ((i10 & 4) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        if ((i10 & 8) != 0) {
            list = null;
        }
        if ((i10 & 16) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 32) != 0) {
            f13 = 0.0f;
        }
        return rectangle(companion, f10, f11, cornerRounding, list, f12, f13);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return star$default(companion, i10, 0.0f, 0.0f, null, null, null, 0.0f, 0.0f, 254, null);
    }

    public static /* synthetic */ RoundedPolygon star$default(RoundedPolygon.Companion companion, int i10, float f10, float f11, CornerRounding cornerRounding, CornerRounding cornerRounding2, List list, float f12, float f13, int i11, Object obj) {
        return star(companion, i10, (i11 & 2) != 0 ? 1.0f : f10, (i11 & 4) != 0 ? 0.5f : f11, (i11 & 8) != 0 ? CornerRounding.Unrounded : cornerRounding, (i11 & 16) != 0 ? null : cornerRounding2, (i11 & 32) == 0 ? list : null, (i11 & 64) != 0 ? 0.0f : f12, (i11 & 128) == 0 ? f13 : 0.0f);
    }

    private static final float[] starVerticesFromNumVerts(int i10, float f10, float f11, float f12, float f13) {
        float[] fArr = new float[i10 * 4];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f14 = i10;
            long jM4365radialToCartesianL6JJ3z0$default = Utils.m4365radialToCartesianL6JJ3z0$default(f10, (Utils.getFloatPi() / f14) * 2 * i12, 0L, 4, null);
            fArr[i11] = PointKt.m4345getXDnnuFBc(jM4365radialToCartesianL6JJ3z0$default) + f12;
            fArr[i11 + 1] = PointKt.m4346getYDnnuFBc(jM4365radialToCartesianL6JJ3z0$default) + f13;
            long jM4365radialToCartesianL6JJ3z0$default2 = Utils.m4365radialToCartesianL6JJ3z0$default(f11, (Utils.getFloatPi() / f14) * ((i12 * 2) + 1), 0L, 4, null);
            int i13 = i11 + 3;
            fArr[i11 + 2] = PointKt.m4345getXDnnuFBc(jM4365radialToCartesianL6JJ3z0$default2) + f12;
            i11 += 4;
            fArr[i13] = PointKt.m4346getYDnnuFBc(jM4365radialToCartesianL6JJ3z0$default2) + f13;
        }
        return fArr;
    }

    @NotNull
    public static final RoundedPolygon circle(@NotNull RoundedPolygon.Companion companion, @IntRange(from = 3) int i10) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return circle$default(companion, i10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    @NotNull
    public static final RoundedPolygon pill(@NotNull RoundedPolygon.Companion companion, float f10) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pill$default(companion, f10, 0.0f, 0.0f, 0.0f, 0.0f, 30, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pillStar$default(companion, f10, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2046, null);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10, float f10) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return star$default(companion, i10, f10, 0.0f, null, null, null, 0.0f, 0.0f, 252, null);
    }

    @NotNull
    public static final RoundedPolygon circle(@NotNull RoundedPolygon.Companion companion, @IntRange(from = 3) int i10, float f10) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return circle$default(companion, i10, f10, 0.0f, 0.0f, 12, null);
    }

    @NotNull
    public static final RoundedPolygon pill(@NotNull RoundedPolygon.Companion companion, float f10, float f11) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pill$default(companion, f10, f11, 0.0f, 0.0f, 0.0f, 28, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pillStar$default(companion, f10, f11, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2044, null);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10, float f10, float f11) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return star$default(companion, i10, f10, f11, null, null, null, 0.0f, 0.0f, 248, null);
    }

    @NotNull
    public static final RoundedPolygon circle(@NotNull RoundedPolygon.Companion companion, @IntRange(from = 3) int i10, float f10, float f11) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return circle$default(companion, i10, f10, f11, 0.0f, 8, null);
    }

    @NotNull
    public static final RoundedPolygon pill(@NotNull RoundedPolygon.Companion companion, float f10, float f11, float f12) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pill$default(companion, f10, f11, f12, 0.0f, 0.0f, 24, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pillStar$default(companion, f10, f11, i10, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10, float f10, float f11, @NotNull CornerRounding rounding) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return star$default(companion, i10, f10, f11, rounding, null, null, 0.0f, 0.0f, 240, null);
    }

    @NotNull
    public static final RoundedPolygon circle(@NotNull RoundedPolygon.Companion companion, @IntRange(from = 3) int i10, float f10, float f11, float f12) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        if (i10 >= 3) {
            return RoundedPolygonKt.RoundedPolygon$default(i10, f10 / ((float) Math.cos(Utils.getFloatPi() / i10)), f11, f12, new CornerRounding(f10, 0.0f, 2, null), null, 32, null);
        }
        throw new IllegalArgumentException("Circle must have at least three vertices");
    }

    @NotNull
    public static final RoundedPolygon pill(@NotNull RoundedPolygon.Companion companion, float f10, float f11, float f12, float f13) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pill$default(companion, f10, f11, f12, f13, 0.0f, 16, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return pillStar$default(companion, f10, f11, i10, f12, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2032, null);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10, float f10, float f11, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return star$default(companion, i10, f10, f11, rounding, cornerRounding, null, 0.0f, 0.0f, 224, null);
    }

    @NotNull
    public static final RoundedPolygon pill(@NotNull RoundedPolygon.Companion companion, float f10, float f11, float f12, float f13, float f14) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        if (f10 > 0.0f && f11 > 0.0f) {
            float f15 = 2;
            float f16 = f10 / f15;
            float f17 = f11 / f15;
            float f18 = f16 + f13;
            float f19 = f17 + f14;
            float f20 = (-f16) + f13;
            float f21 = (-f17) + f14;
            return RoundedPolygonKt.RoundedPolygon$default(new float[]{f18, f19, f20, f19, f20, f21, f18, f21}, new CornerRounding(Math.min(f16, f17), f12), null, f13, f14, 4, null);
        }
        throw new IllegalArgumentException("Pill shapes must have positive width and height");
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12, @NotNull CornerRounding rounding) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return pillStar$default(companion, f10, f11, i10, f12, rounding, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2016, null);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10, float f10, float f11, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return star$default(companion, i10, f10, f11, rounding, cornerRounding, list, 0.0f, 0.0f, 192, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return pillStar$default(companion, f10, f11, i10, f12, rounding, cornerRounding, null, 0.0f, 0.0f, 0.0f, 0.0f, 1984, null);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10, float f10, float f11, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list, float f12) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return star$default(companion, i10, f10, f11, rounding, cornerRounding, list, f12, 0.0f, 128, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return pillStar$default(companion, f10, f11, i10, f12, rounding, cornerRounding, list, 0.0f, 0.0f, 0.0f, 0.0f, 1920, null);
    }

    @NotNull
    public static final RoundedPolygon star(@NotNull RoundedPolygon.Companion companion, int i10, float f10, float f11, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list, float f12, float f13) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        if (f10 <= 0.0f || f11 <= 0.0f) {
            throw new IllegalArgumentException("Star radii must both be greater than 0");
        }
        if (f11 < f10) {
            if (list == null && cornerRounding != null) {
                kotlin.ranges.IntRange intRangeUntil = m.until(0, i10);
                list = new ArrayList<>();
                Iterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    ((k0) it).nextInt();
                    b0.addAll(list, b0.listOf((Object[]) new CornerRounding[]{rounding, cornerRounding}));
                }
            }
            return RoundedPolygonKt.RoundedPolygon(starVerticesFromNumVerts(i10, f10, f11, f12, f13), rounding, list, f12, f13);
        }
        throw new IllegalArgumentException("innerRadius must be less than radius");
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f13) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return pillStar$default(companion, f10, f11, i10, f12, rounding, cornerRounding, list, f13, 0.0f, 0.0f, 0.0f, 1792, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f13, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f14) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return pillStar$default(companion, f10, f11, i10, f12, rounding, cornerRounding, list, f13, f14, 0.0f, 0.0f, 1536, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f13, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f14, float f15) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return pillStar$default(companion, f10, f11, i10, f12, rounding, cornerRounding, list, f13, f14, f15, 0.0f, 1024, null);
    }

    @NotNull
    public static final RoundedPolygon pillStar(@NotNull RoundedPolygon.Companion companion, float f10, float f11, int i10, @FloatRange(from = 0.0d, fromInclusive = false, to = Contrast.RATIO_MIN, toInclusive = false) float f12, @NotNull CornerRounding rounding, @Nullable CornerRounding cornerRounding, @Nullable List<CornerRounding> list, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f13, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f14, float f15, float f16) {
        List<CornerRounding> list2;
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        if (f10 <= 0.0f || f11 <= 0.0f) {
            throw new IllegalArgumentException("Pill shapes must have positive width and height");
        }
        if (f12 > 0.0f && f12 <= 1.0f) {
            if (list != null || cornerRounding == null) {
                list2 = list;
            } else {
                kotlin.ranges.IntRange intRangeUntil = m.until(0, i10);
                ArrayList arrayList = new ArrayList();
                Iterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    ((k0) it).nextInt();
                    b0.addAll(arrayList, b0.listOf((Object[]) new CornerRounding[]{rounding, cornerRounding}));
                }
                list2 = arrayList;
            }
            return RoundedPolygonKt.RoundedPolygon(pillStarVerticesFromNumVerts(i10, f10, f11, f12, f13, f14, f15, f16), rounding, list2, f15, f16);
        }
        throw new IllegalArgumentException("innerRadius must be between 0 and 1");
    }
}
