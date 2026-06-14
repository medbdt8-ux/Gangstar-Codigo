package coil.compose;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.draw.DrawModifier;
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
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentPainterModifier extends InspectorValueInfo implements LayoutModifier, DrawModifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Painter f5395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Alignment f5396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentScale f5397c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f5398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ColorFilter f5399f;

    public ContentPainterModifier(@NotNull final Painter painter, @NotNull final Alignment alignment, @NotNull final ContentScale contentScale, final float f10, @Nullable final ColorFilter colorFilter) {
        super(InspectableValueKt.isDebugInspectorInfoEnabled() ? new l() { // from class: coil.compose.ContentPainterModifier$special$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InspectorInfo) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull InspectorInfo inspectorInfo) {
                Intrinsics.checkNotNullParameter(inspectorInfo, "$this$null");
                inspectorInfo.setName("content");
                inspectorInfo.getProperties().set("painter", painter);
                inspectorInfo.getProperties().set("alignment", alignment);
                inspectorInfo.getProperties().set("contentScale", contentScale);
                inspectorInfo.getProperties().set("alpha", Float.valueOf(f10));
                inspectorInfo.getProperties().set("colorFilter", colorFilter);
            }
        } : InspectableValueKt.getNoInspectorInfo());
        this.f5395a = painter;
        this.f5396b = alignment;
        this.f5397c = contentScale;
        this.f5398e = f10;
        this.f5399f = colorFilter;
    }

    /* JADX INFO: renamed from: calculateScaledSize-E7KxVPU, reason: not valid java name */
    private final long m4410calculateScaledSizeE7KxVPU(long j10) {
        if (Size.m1666isEmptyimpl(j10)) {
            return Size.Companion.m1673getZeroNHjbRc();
        }
        long jMo2394getIntrinsicSizeNHjbRc = this.f5395a.mo2394getIntrinsicSizeNHjbRc();
        if (jMo2394getIntrinsicSizeNHjbRc == Size.Companion.m1672getUnspecifiedNHjbRc()) {
            return j10;
        }
        float fM1664getWidthimpl = Size.m1664getWidthimpl(jMo2394getIntrinsicSizeNHjbRc);
        if (Float.isInfinite(fM1664getWidthimpl) || Float.isNaN(fM1664getWidthimpl)) {
            fM1664getWidthimpl = Size.m1664getWidthimpl(j10);
        }
        float fM1661getHeightimpl = Size.m1661getHeightimpl(jMo2394getIntrinsicSizeNHjbRc);
        if (Float.isInfinite(fM1661getHeightimpl) || Float.isNaN(fM1661getHeightimpl)) {
            fM1661getHeightimpl = Size.m1661getHeightimpl(j10);
        }
        long jSize = SizeKt.Size(fM1664getWidthimpl, fM1661getHeightimpl);
        return ScaleFactorKt.m3403timesUQTWf7w(jSize, this.f5397c.mo3318computeScaleFactorH7hwNQA(jSize, j10));
    }

    public static /* synthetic */ ContentPainterModifier copy$default(ContentPainterModifier contentPainterModifier, Painter painter, Alignment alignment, ContentScale contentScale, float f10, ColorFilter colorFilter, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            painter = contentPainterModifier.f5395a;
        }
        if ((i10 & 2) != 0) {
            alignment = contentPainterModifier.f5396b;
        }
        Alignment alignment2 = alignment;
        if ((i10 & 4) != 0) {
            contentScale = contentPainterModifier.f5397c;
        }
        ContentScale contentScale2 = contentScale;
        if ((i10 & 8) != 0) {
            f10 = contentPainterModifier.f5398e;
        }
        float f11 = f10;
        if ((i10 & 16) != 0) {
            colorFilter = contentPainterModifier.f5399f;
        }
        return contentPainterModifier.copy(painter, alignment2, contentScale2, f11, colorFilter);
    }

    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    private final long m4411modifyConstraintsZezNO4M(long j10) {
        float fM4023getMinWidthimpl;
        int iM4022getMinHeightimpl;
        float fM4429constrainHeightK40F9xA;
        boolean zM4019getHasFixedWidthimpl = Constraints.m4019getHasFixedWidthimpl(j10);
        boolean zM4018getHasFixedHeightimpl = Constraints.m4018getHasFixedHeightimpl(j10);
        if (zM4019getHasFixedWidthimpl && zM4018getHasFixedHeightimpl) {
            return j10;
        }
        boolean z10 = Constraints.m4017getHasBoundedWidthimpl(j10) && Constraints.m4016getHasBoundedHeightimpl(j10);
        long jMo2394getIntrinsicSizeNHjbRc = this.f5395a.mo2394getIntrinsicSizeNHjbRc();
        if (jMo2394getIntrinsicSizeNHjbRc == Size.Companion.m1672getUnspecifiedNHjbRc()) {
            return z10 ? Constraints.m4012copyZbe2FdA$default(j10, Constraints.m4021getMaxWidthimpl(j10), 0, Constraints.m4020getMaxHeightimpl(j10), 0, 10, null) : j10;
        }
        if (z10 && (zM4019getHasFixedWidthimpl || zM4018getHasFixedHeightimpl)) {
            fM4023getMinWidthimpl = Constraints.m4021getMaxWidthimpl(j10);
            iM4022getMinHeightimpl = Constraints.m4020getMaxHeightimpl(j10);
        } else {
            float fM1664getWidthimpl = Size.m1664getWidthimpl(jMo2394getIntrinsicSizeNHjbRc);
            float fM1661getHeightimpl = Size.m1661getHeightimpl(jMo2394getIntrinsicSizeNHjbRc);
            fM4023getMinWidthimpl = (Float.isInfinite(fM1664getWidthimpl) || Float.isNaN(fM1664getWidthimpl)) ? Constraints.m4023getMinWidthimpl(j10) : UtilsKt.m4430constrainWidthK40F9xA(j10, fM1664getWidthimpl);
            if (!Float.isInfinite(fM1661getHeightimpl) && !Float.isNaN(fM1661getHeightimpl)) {
                fM4429constrainHeightK40F9xA = UtilsKt.m4429constrainHeightK40F9xA(j10, fM1661getHeightimpl);
                long jM4410calculateScaledSizeE7KxVPU = m4410calculateScaledSizeE7KxVPU(SizeKt.Size(fM4023getMinWidthimpl, fM4429constrainHeightK40F9xA));
                return Constraints.m4012copyZbe2FdA$default(j10, ConstraintsKt.m4035constrainWidthK40F9xA(j10, kotlin.math.b.roundToInt(Size.m1664getWidthimpl(jM4410calculateScaledSizeE7KxVPU))), 0, ConstraintsKt.m4034constrainHeightK40F9xA(j10, kotlin.math.b.roundToInt(Size.m1661getHeightimpl(jM4410calculateScaledSizeE7KxVPU))), 0, 10, null);
            }
            iM4022getMinHeightimpl = Constraints.m4022getMinHeightimpl(j10);
        }
        fM4429constrainHeightK40F9xA = iM4022getMinHeightimpl;
        long jM4410calculateScaledSizeE7KxVPU2 = m4410calculateScaledSizeE7KxVPU(SizeKt.Size(fM4023getMinWidthimpl, fM4429constrainHeightK40F9xA));
        return Constraints.m4012copyZbe2FdA$default(j10, ConstraintsKt.m4035constrainWidthK40F9xA(j10, kotlin.math.b.roundToInt(Size.m1664getWidthimpl(jM4410calculateScaledSizeE7KxVPU2))), 0, ConstraintsKt.m4034constrainHeightK40F9xA(j10, kotlin.math.b.roundToInt(Size.m1661getHeightimpl(jM4410calculateScaledSizeE7KxVPU2))), 0, 10, null);
    }

    @NotNull
    public final ContentPainterModifier copy(@NotNull Painter painter, @NotNull Alignment alignment, @NotNull ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter) {
        return new ContentPainterModifier(painter, alignment, contentScale, f10, colorFilter);
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public void draw(@NotNull ContentDrawScope contentDrawScope) {
        long jM4410calculateScaledSizeE7KxVPU = m4410calculateScaledSizeE7KxVPU(contentDrawScope.mo2325getSizeNHjbRc());
        long jMo1498alignKFBX0sM = this.f5396b.mo1498alignKFBX0sM(UtilsKt.m4431toIntSizeuvyYCjk(jM4410calculateScaledSizeE7KxVPU), UtilsKt.m4431toIntSizeuvyYCjk(contentDrawScope.mo2325getSizeNHjbRc()), contentDrawScope.getLayoutDirection());
        float fM4175component1impl = IntOffset.m4175component1impl(jMo1498alignKFBX0sM);
        float fM4176component2impl = IntOffset.m4176component2impl(jMo1498alignKFBX0sM);
        contentDrawScope.getDrawContext().getTransform().translate(fM4175component1impl, fM4176component2impl);
        this.f5395a.m2400drawx_KDEd0(contentDrawScope, jM4410calculateScaledSizeE7KxVPU, this.f5398e, this.f5399f);
        contentDrawScope.getDrawContext().getTransform().translate(-fM4175component1impl, -fM4176component2impl);
        contentDrawScope.drawContent();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPainterModifier)) {
            return false;
        }
        ContentPainterModifier contentPainterModifier = (ContentPainterModifier) obj;
        return Intrinsics.areEqual(this.f5395a, contentPainterModifier.f5395a) && Intrinsics.areEqual(this.f5396b, contentPainterModifier.f5396b) && Intrinsics.areEqual(this.f5397c, contentPainterModifier.f5397c) && Intrinsics.areEqual((Object) Float.valueOf(this.f5398e), (Object) Float.valueOf(contentPainterModifier.f5398e)) && Intrinsics.areEqual(this.f5399f, contentPainterModifier.f5399f);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f5395a.hashCode() * 31) + this.f5396b.hashCode()) * 31) + this.f5397c.hashCode()) * 31) + Float.hashCode(this.f5398e)) * 31;
        ColorFilter colorFilter = this.f5399f;
        return iHashCode + (colorFilter == null ? 0 : colorFilter.hashCode());
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (this.f5395a.mo2394getIntrinsicSizeNHjbRc() == Size.Companion.m1672getUnspecifiedNHjbRc()) {
            return intrinsicMeasurable.maxIntrinsicHeight(i10);
        }
        int iMaxIntrinsicHeight = intrinsicMeasurable.maxIntrinsicHeight(Constraints.m4021getMaxWidthimpl(m4411modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i10, 0, 0, 13, null))));
        return Math.max(kotlin.math.b.roundToInt(Size.m1661getHeightimpl(m4410calculateScaledSizeE7KxVPU(SizeKt.Size(i10, iMaxIntrinsicHeight)))), iMaxIntrinsicHeight);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (this.f5395a.mo2394getIntrinsicSizeNHjbRc() == Size.Companion.m1672getUnspecifiedNHjbRc()) {
            return intrinsicMeasurable.maxIntrinsicWidth(i10);
        }
        int iMaxIntrinsicWidth = intrinsicMeasurable.maxIntrinsicWidth(Constraints.m4020getMaxHeightimpl(m4411modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i10, 7, null))));
        return Math.max(kotlin.math.b.roundToInt(Size.m1664getWidthimpl(m4410calculateScaledSizeE7KxVPU(SizeKt.Size(iMaxIntrinsicWidth, i10)))), iMaxIntrinsicWidth);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo55measure3p2s80s(@NotNull MeasureScope measureScope, @NotNull Measurable measurable, long j10) {
        final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(m4411modifyConstraintsZezNO4M(j10));
        return MeasureScope.layout$default(measureScope, placeableMo3327measureBRTryo0.getWidth(), placeableMo3327measureBRTryo0.getHeight(), null, new l() { // from class: coil.compose.ContentPainterModifier$measure$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Placeable.PlacementScope) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3327measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (this.f5395a.mo2394getIntrinsicSizeNHjbRc() == Size.Companion.m1672getUnspecifiedNHjbRc()) {
            return intrinsicMeasurable.minIntrinsicHeight(i10);
        }
        int iMinIntrinsicHeight = intrinsicMeasurable.minIntrinsicHeight(Constraints.m4021getMaxWidthimpl(m4411modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i10, 0, 0, 13, null))));
        return Math.max(kotlin.math.b.roundToInt(Size.m1661getHeightimpl(m4410calculateScaledSizeE7KxVPU(SizeKt.Size(i10, iMinIntrinsicHeight)))), iMinIntrinsicHeight);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (this.f5395a.mo2394getIntrinsicSizeNHjbRc() == Size.Companion.m1672getUnspecifiedNHjbRc()) {
            return intrinsicMeasurable.minIntrinsicWidth(i10);
        }
        int iMinIntrinsicWidth = intrinsicMeasurable.minIntrinsicWidth(Constraints.m4020getMaxHeightimpl(m4411modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i10, 7, null))));
        return Math.max(kotlin.math.b.roundToInt(Size.m1664getWidthimpl(m4410calculateScaledSizeE7KxVPU(SizeKt.Size(iMinIntrinsicWidth, i10)))), iMinIntrinsicWidth);
    }

    @NotNull
    public String toString() {
        return "ContentPainterModifier(painter=" + this.f5395a + ", alignment=" + this.f5396b + ", contentScale=" + this.f5397c + ", alpha=" + this.f5398e + ", colorFilter=" + this.f5399f + ')';
    }
}
