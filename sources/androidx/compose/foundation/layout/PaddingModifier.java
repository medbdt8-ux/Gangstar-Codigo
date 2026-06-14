package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class PaddingModifier extends InspectorValueInfo implements LayoutModifier {
    private final float bottom;
    private final float end;
    private final boolean rtlAware;
    private final float start;
    private final float top;

    public /* synthetic */ PaddingModifier(float f10, float f11, float f12, float f13, boolean z10, l lVar, kotlin.jvm.internal.l lVar2) {
        this(f10, f11, f12, f13, z10, lVar);
    }

    public boolean equals(@Nullable Object obj) {
        PaddingModifier paddingModifier = obj instanceof PaddingModifier ? (PaddingModifier) obj : null;
        return paddingModifier != null && Dp.m4070equalsimpl0(this.start, paddingModifier.start) && Dp.m4070equalsimpl0(this.top, paddingModifier.top) && Dp.m4070equalsimpl0(this.end, paddingModifier.end) && Dp.m4070equalsimpl0(this.bottom, paddingModifier.bottom) && this.rtlAware == paddingModifier.rtlAware;
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m463getBottomD9Ej5fM() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m464getEndD9Ej5fM() {
        return this.end;
    }

    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m465getStartD9Ej5fM() {
        return this.start;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m466getTopD9Ej5fM() {
        return this.top;
    }

    public int hashCode() {
        return (((((((Dp.m4071hashCodeimpl(this.start) * 31) + Dp.m4071hashCodeimpl(this.top)) * 31) + Dp.m4071hashCodeimpl(this.end)) * 31) + Dp.m4071hashCodeimpl(this.bottom)) * 31) + Boolean.hashCode(this.rtlAware);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull final MeasureScope measure, @NotNull Measurable measurable, long j10) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int iMo347roundToPx0680j_4 = measure.mo347roundToPx0680j_4(this.start) + measure.mo347roundToPx0680j_4(this.end);
        int iMo347roundToPx0680j_42 = measure.mo347roundToPx0680j_4(this.top) + measure.mo347roundToPx0680j_4(this.bottom);
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(ConstraintsKt.m4037offsetNN6EwU(j10, -iMo347roundToPx0680j_4, -iMo347roundToPx0680j_42));
        return MeasureScope.layout$default(measure, ConstraintsKt.m4035constrainWidthK40F9xA(j10, placeableMo3327measureBRTryo0.getWidth() + iMo347roundToPx0680j_4), ConstraintsKt.m4034constrainHeightK40F9xA(j10, placeableMo3327measureBRTryo0.getHeight() + iMo347roundToPx0680j_42), null, new l() { // from class: androidx.compose.foundation.layout.PaddingModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (this.this$0.getRtlAware()) {
                    Placeable.PlacementScope.placeRelative$default(layout, placeableMo3327measureBRTryo0, measure.mo347roundToPx0680j_4(this.this$0.m465getStartD9Ej5fM()), measure.mo347roundToPx0680j_4(this.this$0.m466getTopD9Ej5fM()), 0.0f, 4, null);
                } else {
                    Placeable.PlacementScope.place$default(layout, placeableMo3327measureBRTryo0, measure.mo347roundToPx0680j_4(this.this$0.m465getStartD9Ej5fM()), measure.mo347roundToPx0680j_4(this.this$0.m466getTopD9Ej5fM()), 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    private PaddingModifier(float f10, float f11, float f12, float f13, boolean z10, l lVar) {
        super(lVar);
        this.start = f10;
        this.top = f11;
        this.end = f12;
        this.bottom = f13;
        this.rtlAware = z10;
        if ((f10 < 0.0f && !Dp.m4070equalsimpl0(f10, Dp.Companion.m4085getUnspecifiedD9Ej5fM())) || ((f11 < 0.0f && !Dp.m4070equalsimpl0(f11, Dp.Companion.m4085getUnspecifiedD9Ej5fM())) || ((f12 < 0.0f && !Dp.m4070equalsimpl0(f12, Dp.Companion.m4085getUnspecifiedD9Ej5fM())) || (f13 < 0.0f && !Dp.m4070equalsimpl0(f13, Dp.Companion.m4085getUnspecifiedD9Ej5fM()))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    public /* synthetic */ PaddingModifier(float f10, float f11, float f12, float f13, boolean z10, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this((i10 & 1) != 0 ? Dp.m4065constructorimpl(0) : f10, (i10 & 2) != 0 ? Dp.m4065constructorimpl(0) : f11, (i10 & 4) != 0 ? Dp.m4065constructorimpl(0) : f12, (i10 & 8) != 0 ? Dp.m4065constructorimpl(0) : f13, z10, lVar, null);
    }
}
