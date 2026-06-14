package androidx.compose.ui.draw;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.RenderEffectKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class BlurKt {
    @Stable
    @NotNull
    /* JADX INFO: renamed from: blur-1fqS-gw, reason: not valid java name */
    public static final Modifier m1500blur1fqSgw(@NotNull Modifier blur, final float f10, final float f11, @NotNull final Shape shape) {
        final boolean z10;
        final int iM2156getDecal3opZhB0;
        Intrinsics.checkNotNullParameter(blur, "$this$blur");
        if (shape != null) {
            iM2156getDecal3opZhB0 = TileMode.Companion.m2155getClamp3opZhB0();
            z10 = true;
        } else {
            z10 = false;
            iM2156getDecal3opZhB0 = TileMode.Companion.m2156getDecal3opZhB0();
        }
        float f12 = 0;
        return ((Dp.m4064compareTo0680j_4(f10, Dp.m4065constructorimpl(f12)) <= 0 || Dp.m4064compareTo0680j_4(f11, Dp.m4065constructorimpl(f12)) <= 0) && !z10) ? blur : GraphicsLayerModifierKt.graphicsLayer(blur, new l() { // from class: androidx.compose.ui.draw.BlurKt$blur$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GraphicsLayerScope) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull GraphicsLayerScope graphicsLayer) {
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                float fMo353toPx0680j_4 = graphicsLayer.mo353toPx0680j_4(f10);
                float fMo353toPx0680j_42 = graphicsLayer.mo353toPx0680j_4(f11);
                graphicsLayer.setRenderEffect((fMo353toPx0680j_4 <= 0.0f || fMo353toPx0680j_42 <= 0.0f) ? null : RenderEffectKt.m2099BlurEffect3YTHUZs(fMo353toPx0680j_4, fMo353toPx0680j_42, iM2156getDecal3opZhB0));
                Shape rectangleShape = shape;
                if (rectangleShape == null) {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                graphicsLayer.setShape(rectangleShape);
                graphicsLayer.setClip(z10);
            }
        });
    }

    /* JADX INFO: renamed from: blur-1fqS-gw$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1501blur1fqSgw$default(Modifier modifier, float f10, float f11, BlurredEdgeTreatment blurredEdgeTreatment, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            blurredEdgeTreatment = BlurredEdgeTreatment.m1504boximpl(BlurredEdgeTreatment.Companion.m1511getRectangleGoahg());
        }
        return m1500blur1fqSgw(modifier, f10, f11, blurredEdgeTreatment.m1510unboximpl());
    }

    @Stable
    @NotNull
    /* JADX INFO: renamed from: blur-F8QBwvs, reason: not valid java name */
    public static final Modifier m1502blurF8QBwvs(@NotNull Modifier blur, float f10, @NotNull Shape shape) {
        Intrinsics.checkNotNullParameter(blur, "$this$blur");
        return m1500blur1fqSgw(blur, f10, f10, shape);
    }

    /* JADX INFO: renamed from: blur-F8QBwvs$default, reason: not valid java name */
    public static /* synthetic */ Modifier m1503blurF8QBwvs$default(Modifier modifier, float f10, BlurredEdgeTreatment blurredEdgeTreatment, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            blurredEdgeTreatment = BlurredEdgeTreatment.m1504boximpl(BlurredEdgeTreatment.Companion.m1511getRectangleGoahg());
        }
        return m1502blurF8QBwvs(modifier, f10, blurredEdgeTreatment.m1510unboximpl());
    }
}
