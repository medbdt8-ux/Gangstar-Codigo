package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class FillModifier extends InspectorValueInfo implements LayoutModifier {

    @NotNull
    private final Direction direction;
    private final float fraction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FillModifier(@NotNull Direction direction, float f10, @NotNull l inspectorInfo) {
        super(inspectorInfo);
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(inspectorInfo, "inspectorInfo");
        this.direction = direction;
        this.fraction = f10;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof FillModifier) {
            FillModifier fillModifier = (FillModifier) obj;
            if (this.direction == fillModifier.direction && this.fraction == fillModifier.fraction) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.direction.hashCode() * 31) + Float.hashCode(this.fraction);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull MeasureScope measure, @NotNull Measurable measurable, long j10) {
        int iM4023getMinWidthimpl;
        int iM4021getMaxWidthimpl;
        int iM4020getMaxHeightimpl;
        int iCoerceIn;
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (!Constraints.m4017getHasBoundedWidthimpl(j10) || this.direction == Direction.Vertical) {
            iM4023getMinWidthimpl = Constraints.m4023getMinWidthimpl(j10);
            iM4021getMaxWidthimpl = Constraints.m4021getMaxWidthimpl(j10);
        } else {
            iM4023getMinWidthimpl = m.coerceIn(kotlin.math.b.roundToInt(Constraints.m4021getMaxWidthimpl(j10) * this.fraction), Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(j10));
            iM4021getMaxWidthimpl = iM4023getMinWidthimpl;
        }
        if (!Constraints.m4016getHasBoundedHeightimpl(j10) || this.direction == Direction.Horizontal) {
            int iM4022getMinHeightimpl = Constraints.m4022getMinHeightimpl(j10);
            iM4020getMaxHeightimpl = Constraints.m4020getMaxHeightimpl(j10);
            iCoerceIn = iM4022getMinHeightimpl;
        } else {
            iCoerceIn = m.coerceIn(kotlin.math.b.roundToInt(Constraints.m4020getMaxHeightimpl(j10) * this.fraction), Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(j10));
            iM4020getMaxHeightimpl = iCoerceIn;
        }
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(ConstraintsKt.Constraints(iM4023getMinWidthimpl, iM4021getMaxWidthimpl, iCoerceIn, iM4020getMaxHeightimpl));
        return MeasureScope.layout$default(measure, placeableMo3327measureBRTryo0.getWidth(), placeableMo3327measureBRTryo0.getHeight(), null, new l() { // from class: androidx.compose.foundation.layout.FillModifier$measure$1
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
}
