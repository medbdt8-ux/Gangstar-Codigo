package androidx.compose.ui.geometry;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SizeKt {
    @Stable
    public static final long Size(float f10, float f11) {
        return Size.m1655constructorimpl((((long) Float.floatToIntBits(f11)) & 4294967295L) | (Float.floatToIntBits(f10) << 32));
    }

    /* JADX INFO: renamed from: getCenter-uvyYCjk, reason: not valid java name */
    public static final long m1674getCenteruvyYCjk(long j10) {
        return OffsetKt.Offset(Size.m1664getWidthimpl(j10) / 2.0f, Size.m1661getHeightimpl(j10) / 2.0f);
    }

    @Stable
    /* JADX INFO: renamed from: getCenter-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m1675getCenteruvyYCjk$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isSpecified-uvyYCjk, reason: not valid java name */
    public static final boolean m1676isSpecifieduvyYCjk(long j10) {
        return j10 != Size.Companion.m1672getUnspecifiedNHjbRc();
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m1677isSpecifieduvyYCjk$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-uvyYCjk, reason: not valid java name */
    public static final boolean m1678isUnspecifieduvyYCjk(long j10) {
        return j10 == Size.Companion.m1672getUnspecifiedNHjbRc();
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m1679isUnspecifieduvyYCjk$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-VgWVRYQ, reason: not valid java name */
    public static final long m1680lerpVgWVRYQ(long j10, long j11, float f10) {
        return Size(MathHelpersKt.lerp(Size.m1664getWidthimpl(j10), Size.m1664getWidthimpl(j11), f10), MathHelpersKt.lerp(Size.m1661getHeightimpl(j10), Size.m1661getHeightimpl(j11), f10));
    }

    /* JADX INFO: renamed from: takeOrElse-TmRCtEA, reason: not valid java name */
    public static final long m1681takeOrElseTmRCtEA(long j10, @NotNull a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return j10 != Size.Companion.m1672getUnspecifiedNHjbRc() ? j10 : ((Size) block.invoke()).m1669unboximpl();
    }

    @Stable
    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m1684timesd16Qtg0(int i10, long j10) {
        return Size.m1667times7Ah8Wj8(j10, i10);
    }

    @Stable
    @NotNull
    /* JADX INFO: renamed from: toRect-uvyYCjk, reason: not valid java name */
    public static final Rect m1685toRectuvyYCjk(long j10) {
        return RectKt.m1635Recttz77jQw(Offset.Companion.m1611getZeroF1C5BW0(), j10);
    }

    @Stable
    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m1682timesd16Qtg0(double d10, long j10) {
        return Size.m1667times7Ah8Wj8(j10, (float) d10);
    }

    @Stable
    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m1683timesd16Qtg0(float f10, long j10) {
        return Size.m1667times7Ah8Wj8(j10, f10);
    }
}
