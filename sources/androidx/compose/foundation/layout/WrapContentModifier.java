package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class WrapContentModifier extends InspectorValueInfo implements LayoutModifier {

    @NotNull
    private final Object align;

    @NotNull
    private final p alignmentCallback;

    @NotNull
    private final Direction direction;
    private final boolean unbounded;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapContentModifier(@NotNull Direction direction, boolean z10, @NotNull p alignmentCallback, @NotNull Object align, @NotNull l inspectorInfo) {
        super(inspectorInfo);
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(alignmentCallback, "alignmentCallback");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(inspectorInfo, "inspectorInfo");
        this.direction = direction;
        this.unbounded = z10;
        this.alignmentCallback = alignmentCallback;
        this.align = align;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof WrapContentModifier)) {
            return false;
        }
        WrapContentModifier wrapContentModifier = (WrapContentModifier) obj;
        return this.direction == wrapContentModifier.direction && this.unbounded == wrapContentModifier.unbounded && Intrinsics.areEqual(this.align, wrapContentModifier.align);
    }

    public int hashCode() {
        return (((this.direction.hashCode() * 31) + Boolean.hashCode(this.unbounded)) * 31) + this.align.hashCode();
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull final MeasureScope measure, @NotNull Measurable measurable, long j10) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        Direction direction = this.direction;
        Direction direction2 = Direction.Vertical;
        int iM4023getMinWidthimpl = direction != direction2 ? 0 : Constraints.m4023getMinWidthimpl(j10);
        Direction direction3 = this.direction;
        Direction direction4 = Direction.Horizontal;
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(ConstraintsKt.Constraints(iM4023getMinWidthimpl, (this.direction == direction2 || !this.unbounded) ? Constraints.m4021getMaxWidthimpl(j10) : Integer.MAX_VALUE, direction3 == direction4 ? Constraints.m4022getMinHeightimpl(j10) : 0, (this.direction == direction4 || !this.unbounded) ? Constraints.m4020getMaxHeightimpl(j10) : Integer.MAX_VALUE));
        final int iCoerceIn = m.coerceIn(placeableMo3327measureBRTryo0.getWidth(), Constraints.m4023getMinWidthimpl(j10), Constraints.m4021getMaxWidthimpl(j10));
        final int iCoerceIn2 = m.coerceIn(placeableMo3327measureBRTryo0.getHeight(), Constraints.m4022getMinHeightimpl(j10), Constraints.m4020getMaxHeightimpl(j10));
        return MeasureScope.layout$default(measure, iCoerceIn, iCoerceIn2, null, new l() { // from class: androidx.compose.foundation.layout.WrapContentModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                Placeable.PlacementScope.m3369place70tqf50$default(layout, placeableMo3327measureBRTryo0, ((IntOffset) this.this$0.alignmentCallback.invoke(IntSize.m4217boximpl(IntSizeKt.IntSize(iCoerceIn - placeableMo3327measureBRTryo0.getWidth(), iCoerceIn2 - placeableMo3327measureBRTryo0.getHeight())), measure.getLayoutDirection())).m4192unboximpl(), 0.0f, 2, null);
            }
        }, 4, null);
    }
}
