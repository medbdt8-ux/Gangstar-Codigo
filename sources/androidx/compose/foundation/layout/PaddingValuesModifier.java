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
final class PaddingValuesModifier extends InspectorValueInfo implements LayoutModifier {

    @NotNull
    private final PaddingValues paddingValues;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaddingValuesModifier(@NotNull PaddingValues paddingValues, @NotNull l inspectorInfo) {
        super(inspectorInfo);
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        Intrinsics.checkNotNullParameter(inspectorInfo, "inspectorInfo");
        this.paddingValues = paddingValues;
    }

    public boolean equals(@Nullable Object obj) {
        PaddingValuesModifier paddingValuesModifier = obj instanceof PaddingValuesModifier ? (PaddingValuesModifier) obj : null;
        if (paddingValuesModifier == null) {
            return false;
        }
        return Intrinsics.areEqual(this.paddingValues, paddingValuesModifier.paddingValues);
    }

    @NotNull
    public final PaddingValues getPaddingValues() {
        return this.paddingValues;
    }

    public int hashCode() {
        return this.paddingValues.hashCode();
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull final MeasureScope measure, @NotNull Measurable measurable, long j10) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        float f10 = 0;
        if (Dp.m4064compareTo0680j_4(this.paddingValues.mo439calculateLeftPaddingu2uoSUM(measure.getLayoutDirection()), Dp.m4065constructorimpl(f10)) < 0 || Dp.m4064compareTo0680j_4(this.paddingValues.mo441calculateTopPaddingD9Ej5fM(), Dp.m4065constructorimpl(f10)) < 0 || Dp.m4064compareTo0680j_4(this.paddingValues.mo440calculateRightPaddingu2uoSUM(measure.getLayoutDirection()), Dp.m4065constructorimpl(f10)) < 0 || Dp.m4064compareTo0680j_4(this.paddingValues.mo438calculateBottomPaddingD9Ej5fM(), Dp.m4065constructorimpl(f10)) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iMo347roundToPx0680j_4 = measure.mo347roundToPx0680j_4(this.paddingValues.mo439calculateLeftPaddingu2uoSUM(measure.getLayoutDirection())) + measure.mo347roundToPx0680j_4(this.paddingValues.mo440calculateRightPaddingu2uoSUM(measure.getLayoutDirection()));
        int iMo347roundToPx0680j_42 = measure.mo347roundToPx0680j_4(this.paddingValues.mo441calculateTopPaddingD9Ej5fM()) + measure.mo347roundToPx0680j_4(this.paddingValues.mo438calculateBottomPaddingD9Ej5fM());
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(ConstraintsKt.m4037offsetNN6EwU(j10, -iMo347roundToPx0680j_4, -iMo347roundToPx0680j_42));
        return MeasureScope.layout$default(measure, ConstraintsKt.m4035constrainWidthK40F9xA(j10, placeableMo3327measureBRTryo0.getWidth() + iMo347roundToPx0680j_4), ConstraintsKt.m4034constrainHeightK40F9xA(j10, placeableMo3327measureBRTryo0.getHeight() + iMo347roundToPx0680j_42), null, new l() { // from class: androidx.compose.foundation.layout.PaddingValuesModifier$measure$2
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
                Placeable.PlacementScope.place$default(layout, placeableMo3327measureBRTryo0, measure.mo347roundToPx0680j_4(this.getPaddingValues().mo439calculateLeftPaddingu2uoSUM(measure.getLayoutDirection())), measure.mo347roundToPx0680j_4(this.getPaddingValues().mo441calculateTopPaddingD9Ej5fM()), 0.0f, 4, null);
            }
        }, 4, null);
    }
}
