package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class DpKt {
    @Stable
    /* JADX INFO: renamed from: DpOffset-YgX7TsA, reason: not valid java name */
    public static final long m4086DpOffsetYgX7TsA(float f10, float f11) {
        return DpOffset.m4121constructorimpl((((long) Float.floatToIntBits(f11)) & 4294967295L) | (Float.floatToIntBits(f10) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: DpSize-YgX7TsA, reason: not valid java name */
    public static final long m4087DpSizeYgX7TsA(float f10, float f11) {
        return DpSize.m4154constructorimpl((((long) Float.floatToIntBits(f11)) & 4294967295L) | (Float.floatToIntBits(f10) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: coerceAtLeast-YgX7TsA, reason: not valid java name */
    public static final float m4088coerceAtLeastYgX7TsA(float f10, float f11) {
        return Dp.m4065constructorimpl(m.coerceAtLeast(f10, f11));
    }

    @Stable
    /* JADX INFO: renamed from: coerceAtMost-YgX7TsA, reason: not valid java name */
    public static final float m4089coerceAtMostYgX7TsA(float f10, float f11) {
        return Dp.m4065constructorimpl(m.coerceAtMost(f10, f11));
    }

    @Stable
    /* JADX INFO: renamed from: coerceIn-2z7ARbQ, reason: not valid java name */
    public static final float m4090coerceIn2z7ARbQ(float f10, float f11, float f12) {
        return Dp.m4065constructorimpl(m.coerceIn(f10, f11, f12));
    }

    /* JADX INFO: renamed from: getCenter-EaSLcWc, reason: not valid java name */
    public static final long m4091getCenterEaSLcWc(long j10) {
        return m4086DpOffsetYgX7TsA(Dp.m4065constructorimpl(DpSize.m4163getWidthD9Ej5fM(j10) / 2.0f), Dp.m4065constructorimpl(DpSize.m4161getHeightD9Ej5fM(j10) / 2.0f));
    }

    @Stable
    /* JADX INFO: renamed from: getCenter-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m4092getCenterEaSLcWc$annotations(long j10) {
    }

    public static final float getDp(int i10) {
        return Dp.m4065constructorimpl(i10);
    }

    @Stable
    public static /* synthetic */ void getDp$annotations(double d10) {
    }

    public static final float getHeight(@NotNull DpRect dpRect) {
        Intrinsics.checkNotNullParameter(dpRect, "<this>");
        return Dp.m4065constructorimpl(dpRect.m4147getBottomD9Ej5fM() - dpRect.m4150getTopD9Ej5fM());
    }

    @Stable
    public static /* synthetic */ void getHeight$annotations(DpRect dpRect) {
    }

    public static final long getSize(@NotNull DpRect dpRect) {
        Intrinsics.checkNotNullParameter(dpRect, "<this>");
        return m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(dpRect.m4149getRightD9Ej5fM() - dpRect.m4148getLeftD9Ej5fM()), Dp.m4065constructorimpl(dpRect.m4147getBottomD9Ej5fM() - dpRect.m4150getTopD9Ej5fM()));
    }

    @Stable
    public static /* synthetic */ void getSize$annotations(DpRect dpRect) {
    }

    public static final float getWidth(@NotNull DpRect dpRect) {
        Intrinsics.checkNotNullParameter(dpRect, "<this>");
        return Dp.m4065constructorimpl(dpRect.m4149getRightD9Ej5fM() - dpRect.m4148getLeftD9Ej5fM());
    }

    @Stable
    public static /* synthetic */ void getWidth$annotations(DpRect dpRect) {
    }

    /* JADX INFO: renamed from: isFinite-0680j_4, reason: not valid java name */
    public static final boolean m4093isFinite0680j_4(float f10) {
        return !(f10 == Float.POSITIVE_INFINITY);
    }

    @Stable
    /* JADX INFO: renamed from: isFinite-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m4094isFinite0680j_4$annotations(float f10) {
    }

    /* JADX INFO: renamed from: isSpecified-0680j_4, reason: not valid java name */
    public static final boolean m4095isSpecified0680j_4(float f10) {
        return !Float.isNaN(f10);
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m4096isSpecified0680j_4$annotations(float f10) {
    }

    /* JADX INFO: renamed from: isSpecified-EaSLcWc, reason: not valid java name */
    public static final boolean m4097isSpecifiedEaSLcWc(long j10) {
        return j10 != DpSize.Companion.m4172getUnspecifiedMYxV2XQ();
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m4098isSpecifiedEaSLcWc$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isSpecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m4099isSpecifiedjoFl9I(long j10) {
        return j10 != DpOffset.Companion.m4135getUnspecifiedRKDOV3M();
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m4100isSpecifiedjoFl9I$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-0680j_4, reason: not valid java name */
    public static final boolean m4101isUnspecified0680j_4(float f10) {
        return Float.isNaN(f10);
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m4102isUnspecified0680j_4$annotations(float f10) {
    }

    /* JADX INFO: renamed from: isUnspecified-EaSLcWc, reason: not valid java name */
    public static final boolean m4103isUnspecifiedEaSLcWc(long j10) {
        return j10 == DpSize.Companion.m4172getUnspecifiedMYxV2XQ();
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m4104isUnspecifiedEaSLcWc$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m4105isUnspecifiedjoFl9I(long j10) {
        return j10 == DpOffset.Companion.m4135getUnspecifiedRKDOV3M();
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m4106isUnspecifiedjoFl9I$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-IDex15A, reason: not valid java name */
    public static final long m4107lerpIDex15A(long j10, long j11, float f10) {
        return m4087DpSizeYgX7TsA(m4108lerpMdfbLM(DpSize.m4163getWidthD9Ej5fM(j10), DpSize.m4163getWidthD9Ej5fM(j11), f10), m4108lerpMdfbLM(DpSize.m4161getHeightD9Ej5fM(j10), DpSize.m4161getHeightD9Ej5fM(j11), f10));
    }

    @Stable
    /* JADX INFO: renamed from: lerp-Md-fbLM, reason: not valid java name */
    public static final float m4108lerpMdfbLM(float f10, float f11, float f12) {
        return Dp.m4065constructorimpl(MathHelpersKt.lerp(f10, f11, f12));
    }

    @Stable
    /* JADX INFO: renamed from: lerp-xhh869w, reason: not valid java name */
    public static final long m4109lerpxhh869w(long j10, long j11, float f10) {
        return m4086DpOffsetYgX7TsA(m4108lerpMdfbLM(DpOffset.m4126getXD9Ej5fM(j10), DpOffset.m4126getXD9Ej5fM(j11), f10), m4108lerpMdfbLM(DpOffset.m4128getYD9Ej5fM(j10), DpOffset.m4128getYD9Ej5fM(j11), f10));
    }

    @Stable
    /* JADX INFO: renamed from: max-YgX7TsA, reason: not valid java name */
    public static final float m4110maxYgX7TsA(float f10, float f11) {
        return Dp.m4065constructorimpl(Math.max(f10, f11));
    }

    @Stable
    /* JADX INFO: renamed from: min-YgX7TsA, reason: not valid java name */
    public static final float m4111minYgX7TsA(float f10, float f11) {
        return Dp.m4065constructorimpl(Math.min(f10, f11));
    }

    /* JADX INFO: renamed from: takeOrElse-D5KLDUw, reason: not valid java name */
    public static final float m4112takeOrElseD5KLDUw(float f10, @NotNull a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return !Float.isNaN(f10) ? f10 : ((Dp) block.invoke()).m4079unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-gVKV90s, reason: not valid java name */
    public static final long m4113takeOrElsegVKV90s(long j10, @NotNull a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return j10 != DpOffset.Companion.m4135getUnspecifiedRKDOV3M() ? j10 : ((DpOffset) block.invoke()).m4134unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-itqla9I, reason: not valid java name */
    public static final long m4114takeOrElseitqla9I(long j10, @NotNull a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return j10 != DpSize.Companion.m4172getUnspecifiedMYxV2XQ() ? j10 : ((DpSize) block.invoke()).m4171unboximpl();
    }

    @Stable
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m4116times3ABfNKs(float f10, float f11) {
        return Dp.m4065constructorimpl(f10 * f11);
    }

    @Stable
    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m4119times6HolHcs(int i10, long j10) {
        return DpSize.m4169timesGh9hcWk(j10, i10);
    }

    public static final float getDp(double d10) {
        return Dp.m4065constructorimpl((float) d10);
    }

    @Stable
    public static /* synthetic */ void getDp$annotations(float f10) {
    }

    @Stable
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m4115times3ABfNKs(double d10, float f10) {
        return Dp.m4065constructorimpl(((float) d10) * f10);
    }

    @Stable
    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m4118times6HolHcs(float f10, long j10) {
        return DpSize.m4168timesGh9hcWk(j10, f10);
    }

    public static final float getDp(float f10) {
        return Dp.m4065constructorimpl(f10);
    }

    @Stable
    public static /* synthetic */ void getDp$annotations(int i10) {
    }

    @Stable
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m4117times3ABfNKs(int i10, float f10) {
        return Dp.m4065constructorimpl(i10 * f10);
    }
}
