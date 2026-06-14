package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class OffsetModifier extends InspectorValueInfo implements LayoutModifier {
    private final boolean rtlAware;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f3528x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f3529y;

    public /* synthetic */ OffsetModifier(float f10, float f11, boolean z10, l lVar, kotlin.jvm.internal.l lVar2) {
        this(f10, f11, z10, lVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetModifier offsetModifier = obj instanceof OffsetModifier ? (OffsetModifier) obj : null;
        if (offsetModifier == null) {
            return false;
        }
        return Dp.m4070equalsimpl0(this.f3528x, offsetModifier.f3528x) && Dp.m4070equalsimpl0(this.f3529y, offsetModifier.f3529y) && this.rtlAware == offsetModifier.rtlAware;
    }

    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public final float m448getXD9Ej5fM() {
        return this.f3528x;
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public final float m449getYD9Ej5fM() {
        return this.f3529y;
    }

    public int hashCode() {
        return (((Dp.m4071hashCodeimpl(this.f3528x) * 31) + Dp.m4071hashCodeimpl(this.f3529y)) * 31) + Boolean.hashCode(this.rtlAware);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull final MeasureScope measure, @NotNull Measurable measurable, long j10) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(j10);
        return MeasureScope.layout$default(measure, placeableMo3327measureBRTryo0.getWidth(), placeableMo3327measureBRTryo0.getHeight(), null, new l() { // from class: androidx.compose.foundation.layout.OffsetModifier$measure$1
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
                    Placeable.PlacementScope.placeRelative$default(layout, placeableMo3327measureBRTryo0, measure.mo347roundToPx0680j_4(this.this$0.m448getXD9Ej5fM()), measure.mo347roundToPx0680j_4(this.this$0.m449getYD9Ej5fM()), 0.0f, 4, null);
                } else {
                    Placeable.PlacementScope.place$default(layout, placeableMo3327measureBRTryo0, measure.mo347roundToPx0680j_4(this.this$0.m448getXD9Ej5fM()), measure.mo347roundToPx0680j_4(this.this$0.m449getYD9Ej5fM()), 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    @NotNull
    public String toString() {
        return "OffsetModifier(x=" + ((Object) Dp.m4076toStringimpl(this.f3528x)) + ", y=" + ((Object) Dp.m4076toStringimpl(this.f3529y)) + ", rtlAware=" + this.rtlAware + ')';
    }

    private OffsetModifier(float f10, float f11, boolean z10, l lVar) {
        super(lVar);
        this.f3528x = f10;
        this.f3529y = f11;
        this.rtlAware = z10;
    }
}
