package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.math.b;

/* JADX INFO: loaded from: classes.dex */
public final class IntOffsetKt {
    @Stable
    public static final long IntOffset(int i10, int i11) {
        return IntOffset.m4177constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: lerp-81ZRxRo, reason: not valid java name */
    public static final long m4194lerp81ZRxRo(long j10, long j11, float f10) {
        return IntOffset(MathHelpersKt.lerp(IntOffset.m4183getXimpl(j10), IntOffset.m4183getXimpl(j11), f10), MathHelpersKt.lerp(IntOffset.m4184getYimpl(j10), IntOffset.m4184getYimpl(j11), f10));
    }

    @Stable
    /* JADX INFO: renamed from: minus-Nv-tHpc, reason: not valid java name */
    public static final long m4195minusNvtHpc(long j10, long j11) {
        return OffsetKt.Offset(Offset.m1595getXimpl(j10) - IntOffset.m4183getXimpl(j11), Offset.m1596getYimpl(j10) - IntOffset.m4184getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: minus-oCl6YwE, reason: not valid java name */
    public static final long m4196minusoCl6YwE(long j10, long j11) {
        return OffsetKt.Offset(IntOffset.m4183getXimpl(j10) - Offset.m1595getXimpl(j11), IntOffset.m4184getYimpl(j10) - Offset.m1596getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: plus-Nv-tHpc, reason: not valid java name */
    public static final long m4197plusNvtHpc(long j10, long j11) {
        return OffsetKt.Offset(Offset.m1595getXimpl(j10) + IntOffset.m4183getXimpl(j11), Offset.m1596getYimpl(j10) + IntOffset.m4184getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: plus-oCl6YwE, reason: not valid java name */
    public static final long m4198plusoCl6YwE(long j10, long j11) {
        return OffsetKt.Offset(IntOffset.m4183getXimpl(j10) + Offset.m1595getXimpl(j11), IntOffset.m4184getYimpl(j10) + Offset.m1596getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: round-k-4lQ0M, reason: not valid java name */
    public static final long m4199roundk4lQ0M(long j10) {
        return IntOffset(b.roundToInt(Offset.m1595getXimpl(j10)), b.roundToInt(Offset.m1596getYimpl(j10)));
    }

    @Stable
    /* JADX INFO: renamed from: toOffset--gyyYBs, reason: not valid java name */
    public static final long m4200toOffsetgyyYBs(long j10) {
        return OffsetKt.Offset(IntOffset.m4183getXimpl(j10), IntOffset.m4184getYimpl(j10));
    }
}
