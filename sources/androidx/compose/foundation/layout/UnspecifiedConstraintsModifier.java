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
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsModifier extends InspectorValueInfo implements LayoutModifier {
    private final float minHeight;
    private final float minWidth;

    public /* synthetic */ UnspecifiedConstraintsModifier(float f10, float f11, l lVar, kotlin.jvm.internal.l lVar2) {
        this(f10, f11, lVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsModifier)) {
            return false;
        }
        UnspecifiedConstraintsModifier unspecifiedConstraintsModifier = (UnspecifiedConstraintsModifier) obj;
        return Dp.m4070equalsimpl0(this.minWidth, unspecifiedConstraintsModifier.minWidth) && Dp.m4070equalsimpl0(this.minHeight, unspecifiedConstraintsModifier.minHeight);
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m511getMinHeightD9Ej5fM() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m512getMinWidthD9Ej5fM() {
        return this.minWidth;
    }

    public int hashCode() {
        return (Dp.m4071hashCodeimpl(this.minWidth) * 31) + Dp.m4071hashCodeimpl(this.minHeight);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        return m.coerceAtLeast(measurable.maxIntrinsicHeight(i10), !Dp.m4070equalsimpl0(this.minHeight, Dp.Companion.m4085getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo347roundToPx0680j_4(this.minHeight) : 0);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        return m.coerceAtLeast(measurable.maxIntrinsicWidth(i10), !Dp.m4070equalsimpl0(this.minWidth, Dp.Companion.m4085getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo347roundToPx0680j_4(this.minWidth) : 0);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull MeasureScope measure, @NotNull Measurable measurable, long j10) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        float f10 = this.minWidth;
        Dp.Companion companion = Dp.Companion;
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(ConstraintsKt.Constraints((Dp.m4070equalsimpl0(f10, companion.m4085getUnspecifiedD9Ej5fM()) || Constraints.m4023getMinWidthimpl(j10) != 0) ? Constraints.m4023getMinWidthimpl(j10) : m.coerceAtLeast(m.coerceAtMost(measure.mo347roundToPx0680j_4(this.minWidth), Constraints.m4021getMaxWidthimpl(j10)), 0), Constraints.m4021getMaxWidthimpl(j10), (Dp.m4070equalsimpl0(this.minHeight, companion.m4085getUnspecifiedD9Ej5fM()) || Constraints.m4022getMinHeightimpl(j10) != 0) ? Constraints.m4022getMinHeightimpl(j10) : m.coerceAtLeast(m.coerceAtMost(measure.mo347roundToPx0680j_4(this.minHeight), Constraints.m4020getMaxHeightimpl(j10)), 0), Constraints.m4020getMaxHeightimpl(j10)));
        return MeasureScope.layout$default(measure, placeableMo3327measureBRTryo0.getWidth(), placeableMo3327measureBRTryo0.getHeight(), null, new l() { // from class: androidx.compose.foundation.layout.UnspecifiedConstraintsModifier$measure$1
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
        return m.coerceAtLeast(measurable.minIntrinsicHeight(i10), !Dp.m4070equalsimpl0(this.minHeight, Dp.Companion.m4085getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo347roundToPx0680j_4(this.minHeight) : 0);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        return m.coerceAtLeast(measurable.minIntrinsicWidth(i10), !Dp.m4070equalsimpl0(this.minWidth, Dp.Companion.m4085getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo347roundToPx0680j_4(this.minWidth) : 0);
    }

    public /* synthetic */ UnspecifiedConstraintsModifier(float f10, float f11, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this((i10 & 1) != 0 ? Dp.Companion.m4085getUnspecifiedD9Ej5fM() : f10, (i10 & 2) != 0 ? Dp.Companion.m4085getUnspecifiedD9Ej5fM() : f11, lVar, null);
    }

    private UnspecifiedConstraintsModifier(float f10, float f11, l lVar) {
        super(lVar);
        this.minWidth = f10;
        this.minHeight = f11;
    }
}
