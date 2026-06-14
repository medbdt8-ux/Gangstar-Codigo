package androidx.compose.ui.geometry;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class OffsetKt {
    @Stable
    public static final long Offset(float f10, float f11) {
        return Offset.m1587constructorimpl((((long) Float.floatToIntBits(f11)) & 4294967295L) | (Float.floatToIntBits(f10) << 32));
    }

    /* JADX INFO: renamed from: isFinite-k-4lQ0M, reason: not valid java name */
    public static final boolean m1612isFinitek4lQ0M(long j10) {
        float fM1595getXimpl = Offset.m1595getXimpl(j10);
        if (!Float.isInfinite(fM1595getXimpl) && !Float.isNaN(fM1595getXimpl)) {
            float fM1596getYimpl = Offset.m1596getYimpl(j10);
            if (!Float.isInfinite(fM1596getYimpl) && !Float.isNaN(fM1596getYimpl)) {
                return true;
            }
        }
        return false;
    }

    @Stable
    /* JADX INFO: renamed from: isFinite-k-4lQ0M$annotations, reason: not valid java name */
    public static /* synthetic */ void m1613isFinitek4lQ0M$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isSpecified-k-4lQ0M, reason: not valid java name */
    public static final boolean m1614isSpecifiedk4lQ0M(long j10) {
        return j10 != Offset.Companion.m1610getUnspecifiedF1C5BW0();
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-k-4lQ0M$annotations, reason: not valid java name */
    public static /* synthetic */ void m1615isSpecifiedk4lQ0M$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-k-4lQ0M, reason: not valid java name */
    public static final boolean m1616isUnspecifiedk4lQ0M(long j10) {
        return j10 == Offset.Companion.m1610getUnspecifiedF1C5BW0();
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-k-4lQ0M$annotations, reason: not valid java name */
    public static /* synthetic */ void m1617isUnspecifiedk4lQ0M$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-Wko1d7g, reason: not valid java name */
    public static final long m1618lerpWko1d7g(long j10, long j11, float f10) {
        return Offset(MathHelpersKt.lerp(Offset.m1595getXimpl(j10), Offset.m1595getXimpl(j11), f10), MathHelpersKt.lerp(Offset.m1596getYimpl(j10), Offset.m1596getYimpl(j11), f10));
    }

    /* JADX INFO: renamed from: takeOrElse-3MmeM6k, reason: not valid java name */
    public static final long m1619takeOrElse3MmeM6k(long j10, @NotNull a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return m1614isSpecifiedk4lQ0M(j10) ? j10 : ((Offset) block.invoke()).m1605unboximpl();
    }
}
