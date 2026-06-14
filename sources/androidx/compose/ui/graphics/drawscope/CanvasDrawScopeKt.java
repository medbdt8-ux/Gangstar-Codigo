package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScopeKt {

    @NotNull
    private static final Density DefaultDensity = DensityKt.Density(1.0f, 1.0f);

    /* JADX INFO: Access modifiers changed from: private */
    public static final DrawTransform asDrawTransform(final DrawContext drawContext) {
        return new DrawTransform() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt.asDrawTransform.1
            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: clipPath-mtrdD-E, reason: not valid java name */
            public void mo2252clipPathmtrdDE(@NotNull Path path, int i10) {
                Intrinsics.checkNotNullParameter(path, "path");
                drawContext.getCanvas().mo1689clipPathmtrdDE(path, i10);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: clipRect-N_I0leg, reason: not valid java name */
            public void mo2253clipRectN_I0leg(float f10, float f11, float f12, float f13, int i10) {
                drawContext.getCanvas().mo1690clipRectN_I0leg(f10, f11, f12, f13, i10);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
            public long mo2254getCenterF1C5BW0() {
                return SizeKt.m1674getCenteruvyYCjk(mo2255getSizeNHjbRc());
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
            public long mo2255getSizeNHjbRc() {
                return drawContext.mo2250getSizeNHjbRc();
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public void inset(float f10, float f11, float f12, float f13) {
                Canvas canvas = drawContext.getCanvas();
                DrawContext drawContext2 = drawContext;
                long jSize = SizeKt.Size(Size.m1664getWidthimpl(mo2255getSizeNHjbRc()) - (f12 + f10), Size.m1661getHeightimpl(mo2255getSizeNHjbRc()) - (f13 + f11));
                if (Size.m1664getWidthimpl(jSize) < 0.0f || Size.m1661getHeightimpl(jSize) < 0.0f) {
                    throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
                }
                drawContext2.mo2251setSizeuvyYCjk(jSize);
                canvas.translate(f10, f11);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: rotate-Uv8p0NA, reason: not valid java name */
            public void mo2256rotateUv8p0NA(float f10, long j10) {
                Canvas canvas = drawContext.getCanvas();
                canvas.translate(Offset.m1595getXimpl(j10), Offset.m1596getYimpl(j10));
                canvas.rotate(f10);
                canvas.translate(-Offset.m1595getXimpl(j10), -Offset.m1596getYimpl(j10));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
            public void mo2257scale0AR0LA0(float f10, float f11, long j10) {
                Canvas canvas = drawContext.getCanvas();
                canvas.translate(Offset.m1595getXimpl(j10), Offset.m1596getYimpl(j10));
                canvas.scale(f10, f11);
                canvas.translate(-Offset.m1595getXimpl(j10), -Offset.m1596getYimpl(j10));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
            public void mo2258transform58bKbWc(@NotNull float[] matrix) {
                Intrinsics.checkNotNullParameter(matrix, "matrix");
                drawContext.getCanvas().mo1691concat58bKbWc(matrix);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public void translate(float f10, float f11) {
                drawContext.getCanvas().translate(f10, f11);
            }
        };
    }
}
