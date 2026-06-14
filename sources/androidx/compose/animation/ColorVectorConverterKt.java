package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ColorVectorConverterKt {

    @NotNull
    private static final l ColorToVector = new l() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1
        @Override // oc.l
        @NotNull
        public final TwoWayConverter<Color, AnimationVector4D> invoke(@NotNull final ColorSpace colorSpace) {
            Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
            return VectorConvertersKt.TwoWayConverter(new l() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.1
                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m71invoke8_81llA(((Color) obj).m1841unboximpl());
                }

                @NotNull
                /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
                public final AnimationVector4D m71invoke8_81llA(long j10) {
                    long jM1828convertvNxB06k = Color.m1828convertvNxB06k(j10, ColorSpaces.INSTANCE.getCieXyz());
                    float fM1837getRedimpl = Color.m1837getRedimpl(jM1828convertvNxB06k);
                    float fM1836getGreenimpl = Color.m1836getGreenimpl(jM1828convertvNxB06k);
                    float fM1834getBlueimpl = Color.m1834getBlueimpl(jM1828convertvNxB06k);
                    double d10 = 0.33333334f;
                    return new AnimationVector4D(Color.m1833getAlphaimpl(j10), (float) Math.pow(ColorVectorConverterKt.multiplyColumn(0, fM1837getRedimpl, fM1836getGreenimpl, fM1834getBlueimpl, ColorVectorConverterKt.M1), d10), (float) Math.pow(ColorVectorConverterKt.multiplyColumn(1, fM1837getRedimpl, fM1836getGreenimpl, fM1834getBlueimpl, ColorVectorConverterKt.M1), d10), (float) Math.pow(ColorVectorConverterKt.multiplyColumn(2, fM1837getRedimpl, fM1836getGreenimpl, fM1834getBlueimpl, ColorVectorConverterKt.M1), d10));
                }
            }, new l() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.2
                {
                    super(1);
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return Color.m1821boximpl(m72invokevNxB06k((AnimationVector4D) obj));
                }

                /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
                public final long m72invokevNxB06k(@NotNull AnimationVector4D it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    double d10 = 3.0f;
                    float fPow = (float) Math.pow(it.getV2(), d10);
                    float fPow2 = (float) Math.pow(it.getV3(), d10);
                    float fPow3 = (float) Math.pow(it.getV4(), d10);
                    return Color.m1828convertvNxB06k(ColorKt.Color(m.coerceIn(ColorVectorConverterKt.multiplyColumn(0, fPow, fPow2, fPow3, ColorVectorConverterKt.InverseM1), -2.0f, 2.0f), m.coerceIn(ColorVectorConverterKt.multiplyColumn(1, fPow, fPow2, fPow3, ColorVectorConverterKt.InverseM1), -2.0f, 2.0f), m.coerceIn(ColorVectorConverterKt.multiplyColumn(2, fPow, fPow2, fPow3, ColorVectorConverterKt.InverseM1), -2.0f, 2.0f), m.coerceIn(it.getV1(), 0.0f, 1.0f), ColorSpaces.INSTANCE.getCieXyz()), colorSpace);
                }
            });
        }
    };

    @NotNull
    private static final float[] M1 = {0.80405736f, 0.026893456f, 0.04586542f, 0.3188387f, 0.9319606f, 0.26299807f, -0.11419419f, 0.05105356f, 0.83999807f};

    @NotNull
    private static final float[] InverseM1 = {1.2485008f, -0.032856926f, -0.057883114f, -0.48331892f, 1.1044513f, -0.3194066f, 0.19910365f, -0.07159331f, 1.202023f};

    @NotNull
    public static final l getVectorConverter(@NotNull Color.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return ColorToVector;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float multiplyColumn(int i10, float f10, float f11, float f12, float[] fArr) {
        return (f10 * fArr[i10]) + (f11 * fArr[i10 + 3]) + (f12 * fArr[i10 + 6]);
    }
}
