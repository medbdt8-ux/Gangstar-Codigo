package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.math.b;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class PainterModifier extends InspectorValueInfo implements LayoutModifier, DrawModifier {

    @NotNull
    private final Alignment alignment;
    private final float alpha;

    @Nullable
    private final ColorFilter colorFilter;

    @NotNull
    private final ContentScale contentScale;

    @NotNull
    private final Painter painter;
    private final boolean sizeToIntrinsics;

    public /* synthetic */ PainterModifier(Painter painter, boolean z10, Alignment alignment, ContentScale contentScale, float f10, ColorFilter colorFilter, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(painter, z10, (i10 & 4) != 0 ? Alignment.Companion.getCenter() : alignment, (i10 & 8) != 0 ? ContentScale.Companion.getInside() : contentScale, (i10 & 16) != 0 ? 1.0f : f10, (i10 & 32) != 0 ? null : colorFilter, lVar);
    }

    /* JADX INFO: renamed from: calculateScaledSize-E7KxVPU, reason: not valid java name */
    private final long m1515calculateScaledSizeE7KxVPU(long j10) {
        if (!getUseIntrinsicSize()) {
            return j10;
        }
        long jSize = SizeKt.Size(!m1517hasSpecifiedAndFiniteWidthuvyYCjk(this.painter.mo2394getIntrinsicSizeNHjbRc()) ? Size.m1664getWidthimpl(j10) : Size.m1664getWidthimpl(this.painter.mo2394getIntrinsicSizeNHjbRc()), !m1516hasSpecifiedAndFiniteHeightuvyYCjk(this.painter.mo2394getIntrinsicSizeNHjbRc()) ? Size.m1661getHeightimpl(j10) : Size.m1661getHeightimpl(this.painter.mo2394getIntrinsicSizeNHjbRc()));
        return (Size.m1664getWidthimpl(j10) == 0.0f || Size.m1661getHeightimpl(j10) == 0.0f) ? Size.Companion.m1673getZeroNHjbRc() : ScaleFactorKt.m3403timesUQTWf7w(jSize, this.contentScale.mo3318computeScaleFactorH7hwNQA(jSize, j10));
    }

    private final boolean getUseIntrinsicSize() {
        return this.sizeToIntrinsics && this.painter.mo2394getIntrinsicSizeNHjbRc() != Size.Companion.m1672getUnspecifiedNHjbRc();
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    private final boolean m1516hasSpecifiedAndFiniteHeightuvyYCjk(long j10) {
        if (!Size.m1660equalsimpl0(j10, Size.Companion.m1672getUnspecifiedNHjbRc())) {
            float fM1661getHeightimpl = Size.m1661getHeightimpl(j10);
            if (!Float.isInfinite(fM1661getHeightimpl) && !Float.isNaN(fM1661getHeightimpl)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    private final boolean m1517hasSpecifiedAndFiniteWidthuvyYCjk(long j10) {
        if (!Size.m1660equalsimpl0(j10, Size.Companion.m1672getUnspecifiedNHjbRc())) {
            float fM1664getWidthimpl = Size.m1664getWidthimpl(j10);
            if (!Float.isInfinite(fM1664getWidthimpl) && !Float.isNaN(fM1664getWidthimpl)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    private final long m1518modifyConstraintsZezNO4M(long j10) {
        boolean z10 = false;
        boolean z11 = Constraints.m4017getHasBoundedWidthimpl(j10) && Constraints.m4016getHasBoundedHeightimpl(j10);
        if (Constraints.m4019getHasFixedWidthimpl(j10) && Constraints.m4018getHasFixedHeightimpl(j10)) {
            z10 = true;
        }
        if ((!getUseIntrinsicSize() && z11) || z10) {
            return Constraints.m4012copyZbe2FdA$default(j10, Constraints.m4021getMaxWidthimpl(j10), 0, Constraints.m4020getMaxHeightimpl(j10), 0, 10, null);
        }
        long jMo2394getIntrinsicSizeNHjbRc = this.painter.mo2394getIntrinsicSizeNHjbRc();
        long jM1515calculateScaledSizeE7KxVPU = m1515calculateScaledSizeE7KxVPU(SizeKt.Size(ConstraintsKt.m4035constrainWidthK40F9xA(j10, m1517hasSpecifiedAndFiniteWidthuvyYCjk(jMo2394getIntrinsicSizeNHjbRc) ? b.roundToInt(Size.m1664getWidthimpl(jMo2394getIntrinsicSizeNHjbRc)) : Constraints.m4023getMinWidthimpl(j10)), ConstraintsKt.m4034constrainHeightK40F9xA(j10, m1516hasSpecifiedAndFiniteHeightuvyYCjk(jMo2394getIntrinsicSizeNHjbRc) ? b.roundToInt(Size.m1661getHeightimpl(jMo2394getIntrinsicSizeNHjbRc)) : Constraints.m4022getMinHeightimpl(j10))));
        return Constraints.m4012copyZbe2FdA$default(j10, ConstraintsKt.m4035constrainWidthK40F9xA(j10, b.roundToInt(Size.m1664getWidthimpl(jM1515calculateScaledSizeE7KxVPU))), 0, ConstraintsKt.m4034constrainHeightK40F9xA(j10, b.roundToInt(Size.m1661getHeightimpl(jM1515calculateScaledSizeE7KxVPU))), 0, 10, null);
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public void draw(@NotNull ContentDrawScope contentDrawScope) {
        Intrinsics.checkNotNullParameter(contentDrawScope, "<this>");
        long jMo2394getIntrinsicSizeNHjbRc = this.painter.mo2394getIntrinsicSizeNHjbRc();
        long jSize = SizeKt.Size(m1517hasSpecifiedAndFiniteWidthuvyYCjk(jMo2394getIntrinsicSizeNHjbRc) ? Size.m1664getWidthimpl(jMo2394getIntrinsicSizeNHjbRc) : Size.m1664getWidthimpl(contentDrawScope.mo2325getSizeNHjbRc()), m1516hasSpecifiedAndFiniteHeightuvyYCjk(jMo2394getIntrinsicSizeNHjbRc) ? Size.m1661getHeightimpl(jMo2394getIntrinsicSizeNHjbRc) : Size.m1661getHeightimpl(contentDrawScope.mo2325getSizeNHjbRc()));
        long jM1673getZeroNHjbRc = (Size.m1664getWidthimpl(contentDrawScope.mo2325getSizeNHjbRc()) == 0.0f || Size.m1661getHeightimpl(contentDrawScope.mo2325getSizeNHjbRc()) == 0.0f) ? Size.Companion.m1673getZeroNHjbRc() : ScaleFactorKt.m3403timesUQTWf7w(jSize, this.contentScale.mo3318computeScaleFactorH7hwNQA(jSize, contentDrawScope.mo2325getSizeNHjbRc()));
        long jMo1498alignKFBX0sM = this.alignment.mo1498alignKFBX0sM(IntSizeKt.IntSize(b.roundToInt(Size.m1664getWidthimpl(jM1673getZeroNHjbRc)), b.roundToInt(Size.m1661getHeightimpl(jM1673getZeroNHjbRc))), IntSizeKt.IntSize(b.roundToInt(Size.m1664getWidthimpl(contentDrawScope.mo2325getSizeNHjbRc())), b.roundToInt(Size.m1661getHeightimpl(contentDrawScope.mo2325getSizeNHjbRc()))), contentDrawScope.getLayoutDirection());
        float fM4183getXimpl = IntOffset.m4183getXimpl(jMo1498alignKFBX0sM);
        float fM4184getYimpl = IntOffset.m4184getYimpl(jMo1498alignKFBX0sM);
        contentDrawScope.getDrawContext().getTransform().translate(fM4183getXimpl, fM4184getYimpl);
        this.painter.m2400drawx_KDEd0(contentDrawScope, jM1673getZeroNHjbRc, this.alpha, this.colorFilter);
        contentDrawScope.getDrawContext().getTransform().translate(-fM4183getXimpl, -fM4184getYimpl);
        contentDrawScope.drawContent();
    }

    public boolean equals(@Nullable Object obj) {
        PainterModifier painterModifier = obj instanceof PainterModifier ? (PainterModifier) obj : null;
        return painterModifier != null && Intrinsics.areEqual(this.painter, painterModifier.painter) && this.sizeToIntrinsics == painterModifier.sizeToIntrinsics && Intrinsics.areEqual(this.alignment, painterModifier.alignment) && Intrinsics.areEqual(this.contentScale, painterModifier.contentScale) && this.alpha == painterModifier.alpha && Intrinsics.areEqual(this.colorFilter, painterModifier.colorFilter);
    }

    @NotNull
    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    @Nullable
    public final ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    @NotNull
    public final ContentScale getContentScale() {
        return this.contentScale;
    }

    @NotNull
    public final Painter getPainter() {
        return this.painter;
    }

    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.painter.hashCode() * 31) + Boolean.hashCode(this.sizeToIntrinsics)) * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        ColorFilter colorFilter = this.colorFilter;
        return iHashCode + (colorFilter != null ? colorFilter.hashCode() : 0);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (!getUseIntrinsicSize()) {
            return measurable.maxIntrinsicHeight(i10);
        }
        long jM1518modifyConstraintsZezNO4M = m1518modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i10, 0, 0, 13, null));
        return Math.max(Constraints.m4022getMinHeightimpl(jM1518modifyConstraintsZezNO4M), measurable.maxIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (!getUseIntrinsicSize()) {
            return measurable.maxIntrinsicWidth(i10);
        }
        long jM1518modifyConstraintsZezNO4M = m1518modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i10, 7, null));
        return Math.max(Constraints.m4023getMinWidthimpl(jM1518modifyConstraintsZezNO4M), measurable.maxIntrinsicWidth(i10));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull MeasureScope measure, @NotNull Measurable measurable, long j10) {
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(m1518modifyConstraintsZezNO4M(j10));
        return MeasureScope.layout$default(measure, placeableMo3327measureBRTryo0.getWidth(), placeableMo3327measureBRTryo0.getHeight(), null, new l() { // from class: androidx.compose.ui.draw.PainterModifier$measure$1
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
        if (!getUseIntrinsicSize()) {
            return measurable.minIntrinsicHeight(i10);
        }
        long jM1518modifyConstraintsZezNO4M = m1518modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i10, 0, 0, 13, null));
        return Math.max(Constraints.m4022getMinHeightimpl(jM1518modifyConstraintsZezNO4M), measurable.minIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable measurable, int i10) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (!getUseIntrinsicSize()) {
            return measurable.minIntrinsicWidth(i10);
        }
        long jM1518modifyConstraintsZezNO4M = m1518modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i10, 7, null));
        return Math.max(Constraints.m4023getMinWidthimpl(jM1518modifyConstraintsZezNO4M), measurable.minIntrinsicWidth(i10));
    }

    @NotNull
    public String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PainterModifier(@NotNull Painter painter, boolean z10, @NotNull Alignment alignment, @NotNull ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter, @NotNull l inspectorInfo) {
        super(inspectorInfo);
        Intrinsics.checkNotNullParameter(painter, "painter");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(contentScale, "contentScale");
        Intrinsics.checkNotNullParameter(inspectorInfo, "inspectorInfo");
        this.painter = painter;
        this.sizeToIntrinsics = z10;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f10;
        this.colorFilter = colorFilter;
    }
}
