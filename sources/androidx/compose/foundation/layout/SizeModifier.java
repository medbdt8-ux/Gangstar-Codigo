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
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class SizeModifier extends InspectorValueInfo implements LayoutModifier {
    private final boolean enforceIncoming;
    private final float maxHeight;
    private final float maxWidth;
    private final float minHeight;
    private final float minWidth;

    public /* synthetic */ SizeModifier(float f10, float f11, float f12, float f13, boolean z10, l lVar, kotlin.jvm.internal.l lVar2) {
        this(f10, f11, f12, f13, z10, lVar);
    }

    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    private final long m510getTargetConstraintsOenEA2s(Density density) {
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        float f10 = this.maxWidth;
        Dp.Companion companion = Dp.Companion;
        int i10 = 0;
        int iMo347roundToPx0680j_4 = !Dp.m4070equalsimpl0(f10, companion.m4085getUnspecifiedD9Ej5fM()) ? density.mo347roundToPx0680j_4(((Dp) m.coerceAtLeast(Dp.m4063boximpl(this.maxWidth), Dp.m4063boximpl(Dp.m4065constructorimpl(0)))).m4079unboximpl()) : Integer.MAX_VALUE;
        int iMo347roundToPx0680j_42 = !Dp.m4070equalsimpl0(this.maxHeight, companion.m4085getUnspecifiedD9Ej5fM()) ? density.mo347roundToPx0680j_4(((Dp) m.coerceAtLeast(Dp.m4063boximpl(this.maxHeight), Dp.m4063boximpl(Dp.m4065constructorimpl(0)))).m4079unboximpl()) : Integer.MAX_VALUE;
        if (Dp.m4070equalsimpl0(this.minWidth, companion.m4085getUnspecifiedD9Ej5fM()) || (iCoerceAtLeast = m.coerceAtLeast(m.coerceAtMost(density.mo347roundToPx0680j_4(this.minWidth), iMo347roundToPx0680j_4), 0)) == Integer.MAX_VALUE) {
            iCoerceAtLeast = 0;
        }
        if (!Dp.m4070equalsimpl0(this.minHeight, companion.m4085getUnspecifiedD9Ej5fM()) && (iCoerceAtLeast2 = m.coerceAtLeast(m.coerceAtMost(density.mo347roundToPx0680j_4(this.minHeight), iMo347roundToPx0680j_42), 0)) != Integer.MAX_VALUE) {
            i10 = iCoerceAtLeast2;
        }
        return ConstraintsKt.Constraints(iCoerceAtLeast, iMo347roundToPx0680j_4, i10, iMo347roundToPx0680j_42);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SizeModifier)) {
            return false;
        }
        SizeModifier sizeModifier = (SizeModifier) obj;
        return Dp.m4070equalsimpl0(this.minWidth, sizeModifier.minWidth) && Dp.m4070equalsimpl0(this.minHeight, sizeModifier.minHeight) && Dp.m4070equalsimpl0(this.maxWidth, sizeModifier.maxWidth) && Dp.m4070equalsimpl0(this.maxHeight, sizeModifier.maxHeight) && this.enforceIncoming == sizeModifier.enforceIncoming;
    }

    public int hashCode() {
        return ((((((Dp.m4071hashCodeimpl(this.minWidth) * 31) + Dp.m4071hashCodeimpl(this.minHeight)) * 31) + Dp.m4071hashCodeimpl(this.maxWidth)) * 31) + Dp.m4071hashCodeimpl(this.maxHeight)) * 31;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long jM510getTargetConstraintsOenEA2s = m510getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4018getHasFixedHeightimpl(jM510getTargetConstraintsOenEA2s) ? Constraints.m4020getMaxHeightimpl(jM510getTargetConstraintsOenEA2s) : ConstraintsKt.m4034constrainHeightK40F9xA(jM510getTargetConstraintsOenEA2s, measurable.maxIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long jM510getTargetConstraintsOenEA2s = m510getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4019getHasFixedWidthimpl(jM510getTargetConstraintsOenEA2s) ? Constraints.m4021getMaxWidthimpl(jM510getTargetConstraintsOenEA2s) : ConstraintsKt.m4035constrainWidthK40F9xA(jM510getTargetConstraintsOenEA2s, measurable.maxIntrinsicWidth(i10));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull MeasureScope measure, @NotNull Measurable measurable, long j10) {
        long jConstraints;
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long jM510getTargetConstraintsOenEA2s = m510getTargetConstraintsOenEA2s(measure);
        if (this.enforceIncoming) {
            jConstraints = ConstraintsKt.m4033constrainN9IONVI(j10, jM510getTargetConstraintsOenEA2s);
        } else {
            float f10 = this.minWidth;
            Dp.Companion companion = Dp.Companion;
            jConstraints = ConstraintsKt.Constraints(!Dp.m4070equalsimpl0(f10, companion.m4085getUnspecifiedD9Ej5fM()) ? Constraints.m4023getMinWidthimpl(jM510getTargetConstraintsOenEA2s) : m.coerceAtMost(Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(jM510getTargetConstraintsOenEA2s)), !Dp.m4070equalsimpl0(this.maxWidth, companion.m4085getUnspecifiedD9Ej5fM()) ? Constraints.m4021getMaxWidthimpl(jM510getTargetConstraintsOenEA2s) : m.coerceAtLeast(Constraints.m4021getMaxWidthimpl(j10), Constraints.m4023getMinWidthimpl(jM510getTargetConstraintsOenEA2s)), !Dp.m4070equalsimpl0(this.minHeight, companion.m4085getUnspecifiedD9Ej5fM()) ? Constraints.m4022getMinHeightimpl(jM510getTargetConstraintsOenEA2s) : m.coerceAtMost(Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(jM510getTargetConstraintsOenEA2s)), !Dp.m4070equalsimpl0(this.maxHeight, companion.m4085getUnspecifiedD9Ej5fM()) ? Constraints.m4020getMaxHeightimpl(jM510getTargetConstraintsOenEA2s) : m.coerceAtLeast(Constraints.m4020getMaxHeightimpl(j10), Constraints.m4022getMinHeightimpl(jM510getTargetConstraintsOenEA2s)));
        }
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(jConstraints);
        return MeasureScope.layout$default(measure, placeableMo3327measureBRTryo0.getWidth(), placeableMo3327measureBRTryo0.getHeight(), null, new l() { // from class: androidx.compose.foundation.layout.SizeModifier$measure$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Placeable.PlacementScope) obj);
                return kotlin.m.f77947a;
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
        long jM510getTargetConstraintsOenEA2s = m510getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4018getHasFixedHeightimpl(jM510getTargetConstraintsOenEA2s) ? Constraints.m4020getMaxHeightimpl(jM510getTargetConstraintsOenEA2s) : ConstraintsKt.m4034constrainHeightK40F9xA(jM510getTargetConstraintsOenEA2s, measurable.minIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long jM510getTargetConstraintsOenEA2s = m510getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4019getHasFixedWidthimpl(jM510getTargetConstraintsOenEA2s) ? Constraints.m4021getMaxWidthimpl(jM510getTargetConstraintsOenEA2s) : ConstraintsKt.m4035constrainWidthK40F9xA(jM510getTargetConstraintsOenEA2s, measurable.minIntrinsicWidth(i10));
    }

    public /* synthetic */ SizeModifier(float f10, float f11, float f12, float f13, boolean z10, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this((i10 & 1) != 0 ? Dp.Companion.m4085getUnspecifiedD9Ej5fM() : f10, (i10 & 2) != 0 ? Dp.Companion.m4085getUnspecifiedD9Ej5fM() : f11, (i10 & 4) != 0 ? Dp.Companion.m4085getUnspecifiedD9Ej5fM() : f12, (i10 & 8) != 0 ? Dp.Companion.m4085getUnspecifiedD9Ej5fM() : f13, z10, lVar, null);
    }

    private SizeModifier(float f10, float f11, float f12, float f13, boolean z10, l lVar) {
        super(lVar);
        this.minWidth = f10;
        this.minHeight = f11;
        this.maxWidth = f12;
        this.maxHeight = f13;
        this.enforceIncoming = z10;
    }
}
