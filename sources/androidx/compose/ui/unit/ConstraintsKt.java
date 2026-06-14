package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import kotlin.ranges.m;

/* JADX INFO: loaded from: classes.dex */
public final class ConstraintsKt {
    @Stable
    public static final long Constraints(int i10, int i11, int i12, int i13) {
        if (i11 < i10) {
            throw new IllegalArgumentException(("maxWidth(" + i11 + ") must be >= than minWidth(" + i10 + ')').toString());
        }
        if (i13 < i12) {
            throw new IllegalArgumentException(("maxHeight(" + i13 + ") must be >= than minHeight(" + i12 + ')').toString());
        }
        if (i10 >= 0 && i12 >= 0) {
            return Constraints.Companion.m4028createConstraintsZbe2FdA$ui_unit_release(i10, i11, i12, i13);
        }
        throw new IllegalArgumentException(("minWidth(" + i10 + ") and minHeight(" + i12 + ") must be >= 0").toString());
    }

    public static /* synthetic */ long Constraints$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return Constraints(i10, i11, i12, i13);
    }

    private static final int addMaxWithMinimum(int i10, int i11) {
        return i10 == Integer.MAX_VALUE ? i10 : m.coerceAtLeast(i10 + i11, 0);
    }

    @Stable
    /* JADX INFO: renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m4032constrain4WqzIAM(long j10, long j11) {
        return IntSizeKt.IntSize(m.coerceIn(IntSize.m4225getWidthimpl(j11), Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(j10)), m.coerceIn(IntSize.m4224getHeightimpl(j11), Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(j10)));
    }

    /* JADX INFO: renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m4033constrainN9IONVI(long j10, long j11) {
        return Constraints(m.coerceIn(Constraints.m4023getMinWidthimpl(j11), Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(j10)), m.coerceIn(Constraints.m4021getMaxWidthimpl(j11), Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(j10)), m.coerceIn(Constraints.m4022getMinHeightimpl(j11), Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(j10)), m.coerceIn(Constraints.m4020getMaxHeightimpl(j11), Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(j10)));
    }

    @Stable
    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m4034constrainHeightK40F9xA(long j10, int i10) {
        return m.coerceIn(i10, Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(j10));
    }

    @Stable
    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m4035constrainWidthK40F9xA(long j10, int i10) {
        return m.coerceIn(i10, Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(j10));
    }

    @Stable
    /* JADX INFO: renamed from: isSatisfiedBy-4WqzIAM, reason: not valid java name */
    public static final boolean m4036isSatisfiedBy4WqzIAM(long j10, long j11) {
        int iM4023getMinWidthimpl = Constraints.m4023getMinWidthimpl(j10);
        int iM4021getMaxWidthimpl = Constraints.m4021getMaxWidthimpl(j10);
        int iM4225getWidthimpl = IntSize.m4225getWidthimpl(j11);
        if (iM4023getMinWidthimpl <= iM4225getWidthimpl && iM4225getWidthimpl <= iM4021getMaxWidthimpl) {
            int iM4022getMinHeightimpl = Constraints.m4022getMinHeightimpl(j10);
            int iM4020getMaxHeightimpl = Constraints.m4020getMaxHeightimpl(j10);
            int iM4224getHeightimpl = IntSize.m4224getHeightimpl(j11);
            if (iM4022getMinHeightimpl <= iM4224getHeightimpl && iM4224getHeightimpl <= iM4020getMaxHeightimpl) {
                return true;
            }
        }
        return false;
    }

    @Stable
    /* JADX INFO: renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m4037offsetNN6EwU(long j10, int i10, int i11) {
        return Constraints(m.coerceAtLeast(Constraints.m4023getMinWidthimpl(j10) + i10, 0), addMaxWithMinimum(Constraints.m4021getMaxWidthimpl(j10), i10), m.coerceAtLeast(Constraints.m4022getMinHeightimpl(j10) + i11, 0), addMaxWithMinimum(Constraints.m4020getMaxHeightimpl(j10), i11));
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ long m4038offsetNN6EwU$default(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m4037offsetNN6EwU(j10, i10, i11);
    }
}
