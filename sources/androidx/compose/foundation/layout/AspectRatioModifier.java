package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class AspectRatioModifier extends InspectorValueInfo implements LayoutModifier {
    private final float aspectRatio;
    private final boolean matchHeightConstraintsFirst;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioModifier(float f10, boolean z10, @NotNull l inspectorInfo) {
        super(inspectorInfo);
        Intrinsics.checkNotNullParameter(inspectorInfo, "inspectorInfo");
        this.aspectRatio = f10;
        this.matchHeightConstraintsFirst = z10;
        if (f10 > 0.0f) {
            return;
        }
        throw new IllegalArgumentException(("aspectRatio " + f10 + " must be > 0").toString());
    }

    /* JADX INFO: renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m420findSizeToXhtMw(long j10) {
        if (this.matchHeightConstraintsFirst) {
            long jM422tryMaxHeightJN0ABg$default = m422tryMaxHeightJN0ABg$default(this, j10, false, 1, null);
            IntSize.Companion companion = IntSize.Companion;
            if (!IntSize.m4223equalsimpl0(jM422tryMaxHeightJN0ABg$default, companion.m4230getZeroYbymL2g())) {
                return jM422tryMaxHeightJN0ABg$default;
            }
            long jM424tryMaxWidthJN0ABg$default = m424tryMaxWidthJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m4223equalsimpl0(jM424tryMaxWidthJN0ABg$default, companion.m4230getZeroYbymL2g())) {
                return jM424tryMaxWidthJN0ABg$default;
            }
            long jM426tryMinHeightJN0ABg$default = m426tryMinHeightJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m4223equalsimpl0(jM426tryMinHeightJN0ABg$default, companion.m4230getZeroYbymL2g())) {
                return jM426tryMinHeightJN0ABg$default;
            }
            long jM428tryMinWidthJN0ABg$default = m428tryMinWidthJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m4223equalsimpl0(jM428tryMinWidthJN0ABg$default, companion.m4230getZeroYbymL2g())) {
                return jM428tryMinWidthJN0ABg$default;
            }
            long jM421tryMaxHeightJN0ABg = m421tryMaxHeightJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM421tryMaxHeightJN0ABg, companion.m4230getZeroYbymL2g())) {
                return jM421tryMaxHeightJN0ABg;
            }
            long jM423tryMaxWidthJN0ABg = m423tryMaxWidthJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM423tryMaxWidthJN0ABg, companion.m4230getZeroYbymL2g())) {
                return jM423tryMaxWidthJN0ABg;
            }
            long jM425tryMinHeightJN0ABg = m425tryMinHeightJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM425tryMinHeightJN0ABg, companion.m4230getZeroYbymL2g())) {
                return jM425tryMinHeightJN0ABg;
            }
            long jM427tryMinWidthJN0ABg = m427tryMinWidthJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM427tryMinWidthJN0ABg, companion.m4230getZeroYbymL2g())) {
                return jM427tryMinWidthJN0ABg;
            }
        } else {
            long jM424tryMaxWidthJN0ABg$default2 = m424tryMaxWidthJN0ABg$default(this, j10, false, 1, null);
            IntSize.Companion companion2 = IntSize.Companion;
            if (!IntSize.m4223equalsimpl0(jM424tryMaxWidthJN0ABg$default2, companion2.m4230getZeroYbymL2g())) {
                return jM424tryMaxWidthJN0ABg$default2;
            }
            long jM422tryMaxHeightJN0ABg$default2 = m422tryMaxHeightJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m4223equalsimpl0(jM422tryMaxHeightJN0ABg$default2, companion2.m4230getZeroYbymL2g())) {
                return jM422tryMaxHeightJN0ABg$default2;
            }
            long jM428tryMinWidthJN0ABg$default2 = m428tryMinWidthJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m4223equalsimpl0(jM428tryMinWidthJN0ABg$default2, companion2.m4230getZeroYbymL2g())) {
                return jM428tryMinWidthJN0ABg$default2;
            }
            long jM426tryMinHeightJN0ABg$default2 = m426tryMinHeightJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m4223equalsimpl0(jM426tryMinHeightJN0ABg$default2, companion2.m4230getZeroYbymL2g())) {
                return jM426tryMinHeightJN0ABg$default2;
            }
            long jM423tryMaxWidthJN0ABg2 = m423tryMaxWidthJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM423tryMaxWidthJN0ABg2, companion2.m4230getZeroYbymL2g())) {
                return jM423tryMaxWidthJN0ABg2;
            }
            long jM421tryMaxHeightJN0ABg2 = m421tryMaxHeightJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM421tryMaxHeightJN0ABg2, companion2.m4230getZeroYbymL2g())) {
                return jM421tryMaxHeightJN0ABg2;
            }
            long jM427tryMinWidthJN0ABg2 = m427tryMinWidthJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM427tryMinWidthJN0ABg2, companion2.m4230getZeroYbymL2g())) {
                return jM427tryMinWidthJN0ABg2;
            }
            long jM425tryMinHeightJN0ABg2 = m425tryMinHeightJN0ABg(j10, false);
            if (!IntSize.m4223equalsimpl0(jM425tryMinHeightJN0ABg2, companion2.m4230getZeroYbymL2g())) {
                return jM425tryMinHeightJN0ABg2;
            }
        }
        return IntSize.Companion.m4230getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m421tryMaxHeightJN0ABg(long j10, boolean z10) {
        int iRoundToInt;
        int iM4020getMaxHeightimpl = Constraints.m4020getMaxHeightimpl(j10);
        if (iM4020getMaxHeightimpl != Integer.MAX_VALUE && (iRoundToInt = kotlin.math.b.roundToInt(iM4020getMaxHeightimpl * this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iRoundToInt, iM4020getMaxHeightimpl);
            if (!z10 || ConstraintsKt.m4036isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m4230getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m422tryMaxHeightJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioModifier.m421tryMaxHeightJN0ABg(j10, z10);
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m423tryMaxWidthJN0ABg(long j10, boolean z10) {
        int iRoundToInt;
        int iM4021getMaxWidthimpl = Constraints.m4021getMaxWidthimpl(j10);
        if (iM4021getMaxWidthimpl != Integer.MAX_VALUE && (iRoundToInt = kotlin.math.b.roundToInt(iM4021getMaxWidthimpl / this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iM4021getMaxWidthimpl, iRoundToInt);
            if (!z10 || ConstraintsKt.m4036isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m4230getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m424tryMaxWidthJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioModifier.m423tryMaxWidthJN0ABg(j10, z10);
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m425tryMinHeightJN0ABg(long j10, boolean z10) {
        int iM4022getMinHeightimpl = Constraints.m4022getMinHeightimpl(j10);
        int iRoundToInt = kotlin.math.b.roundToInt(iM4022getMinHeightimpl * this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = IntSizeKt.IntSize(iRoundToInt, iM4022getMinHeightimpl);
            if (!z10 || ConstraintsKt.m4036isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m4230getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m426tryMinHeightJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioModifier.m425tryMinHeightJN0ABg(j10, z10);
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m427tryMinWidthJN0ABg(long j10, boolean z10) {
        int iM4023getMinWidthimpl = Constraints.m4023getMinWidthimpl(j10);
        int iRoundToInt = kotlin.math.b.roundToInt(iM4023getMinWidthimpl / this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = IntSizeKt.IntSize(iM4023getMinWidthimpl, iRoundToInt);
            if (!z10 || ConstraintsKt.m4036isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m4230getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m428tryMinWidthJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioModifier.m427tryMinWidthJN0ABg(j10, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioModifier aspectRatioModifier = obj instanceof AspectRatioModifier ? (AspectRatioModifier) obj : null;
        if (aspectRatioModifier == null) {
            return false;
        }
        return this.aspectRatio == aspectRatioModifier.aspectRatio && this.matchHeightConstraintsFirst == ((AspectRatioModifier) obj).matchHeightConstraintsFirst;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    public int hashCode() {
        return (Float.hashCode(this.aspectRatio) * 31) + Boolean.hashCode(this.matchHeightConstraintsFirst);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        return i10 != Integer.MAX_VALUE ? kotlin.math.b.roundToInt(i10 / this.aspectRatio) : measurable.maxIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        return i10 != Integer.MAX_VALUE ? kotlin.math.b.roundToInt(i10 * this.aspectRatio) : measurable.maxIntrinsicWidth(i10);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull MeasureScope measure, @NotNull Measurable measurable, long j10) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long jM420findSizeToXhtMw = m420findSizeToXhtMw(j10);
        if (!IntSize.m4223equalsimpl0(jM420findSizeToXhtMw, IntSize.Companion.m4230getZeroYbymL2g())) {
            j10 = Constraints.Companion.m4029fixedJhjzzOo(IntSize.m4225getWidthimpl(jM420findSizeToXhtMw), IntSize.m4224getHeightimpl(jM420findSizeToXhtMw));
        }
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(j10);
        return MeasureScope.layout$default(measure, placeableMo3327measureBRTryo0.getWidth(), placeableMo3327measureBRTryo0.getHeight(), null, new l() { // from class: androidx.compose.foundation.layout.AspectRatioModifier$measure$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Placeable.PlacementScope) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull Placeable.PlacementScope layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Placeable.PlacementScope.placeRelative$default(layout, placeableMo3327measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        return i10 != Integer.MAX_VALUE ? kotlin.math.b.roundToInt(i10 / this.aspectRatio) : measurable.minIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        return i10 != Integer.MAX_VALUE ? kotlin.math.b.roundToInt(i10 * this.aspectRatio) : measurable.minIntrinsicWidth(i10);
    }

    @NotNull
    public String toString() {
        return "AspectRatioModifier(aspectRatio=" + this.aspectRatio + ')';
    }
}
