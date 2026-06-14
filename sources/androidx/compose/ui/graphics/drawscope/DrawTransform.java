package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Path;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@DrawScopeMarker
public interface DrawTransform {

    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
        public static long m2381getCenterF1C5BW0(@NotNull DrawTransform drawTransform) {
            return DrawTransform.super.mo2254getCenterF1C5BW0();
        }
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E$default, reason: not valid java name */
    static /* synthetic */ void m2375clipPathmtrdDE$default(DrawTransform drawTransform, Path path, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = ClipOp.Companion.m1820getIntersectrtfAjoo();
        }
        drawTransform.mo2252clipPathmtrdDE(path, i10);
    }

    /* JADX INFO: renamed from: clipRect-N_I0leg$default, reason: not valid java name */
    static /* synthetic */ void m2376clipRectN_I0leg$default(DrawTransform drawTransform, float f10, float f11, float f12, float f13, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f12 = Size.m1664getWidthimpl(drawTransform.mo2255getSizeNHjbRc());
        }
        if ((i11 & 8) != 0) {
            f13 = Size.m1661getHeightimpl(drawTransform.mo2255getSizeNHjbRc());
        }
        if ((i11 & 16) != 0) {
            i10 = ClipOp.Companion.m1820getIntersectrtfAjoo();
        }
        drawTransform.mo2253clipRectN_I0leg(f10, f11, f12, f13, i10);
    }

    /* JADX INFO: renamed from: rotate-Uv8p0NA$default, reason: not valid java name */
    static /* synthetic */ void m2377rotateUv8p0NA$default(DrawTransform drawTransform, float f10, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rotate-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            j10 = drawTransform.mo2254getCenterF1C5BW0();
        }
        drawTransform.mo2256rotateUv8p0NA(f10, j10);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0$default, reason: not valid java name */
    static /* synthetic */ void m2378scale0AR0LA0$default(DrawTransform drawTransform, float f10, float f11, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale-0AR0LA0");
        }
        if ((i10 & 4) != 0) {
            j10 = drawTransform.mo2254getCenterF1C5BW0();
        }
        drawTransform.mo2257scale0AR0LA0(f10, f11, j10);
    }

    static /* synthetic */ void translate$default(DrawTransform drawTransform, float f10, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        drawTransform.translate(f10, f11);
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    void mo2252clipPathmtrdDE(@NotNull Path path, int i10);

    /* JADX INFO: renamed from: clipRect-N_I0leg */
    void mo2253clipRectN_I0leg(float f10, float f11, float f12, float f13, int i10);

    /* JADX INFO: renamed from: getCenter-F1C5BW0 */
    default long mo2254getCenterF1C5BW0() {
        float f10 = 2;
        return OffsetKt.Offset(Size.m1664getWidthimpl(mo2255getSizeNHjbRc()) / f10, Size.m1661getHeightimpl(mo2255getSizeNHjbRc()) / f10);
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc */
    long mo2255getSizeNHjbRc();

    void inset(float f10, float f11, float f12, float f13);

    /* JADX INFO: renamed from: rotate-Uv8p0NA */
    void mo2256rotateUv8p0NA(float f10, long j10);

    /* JADX INFO: renamed from: scale-0AR0LA0 */
    void mo2257scale0AR0LA0(float f10, float f11, long j10);

    /* JADX INFO: renamed from: transform-58bKbWc */
    void mo2258transform58bKbWc(@NotNull float[] fArr);

    void translate(float f10, float f11);
}
