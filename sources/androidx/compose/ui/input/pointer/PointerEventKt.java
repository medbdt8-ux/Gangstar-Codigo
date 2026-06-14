package androidx.compose.ui.input.pointer;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class PointerEventKt {
    public static final boolean anyChangeConsumed(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return pointerInputChange.isConsumed();
    }

    public static final boolean changedToDown(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return (pointerInputChange.isConsumed() || pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) ? false : true;
    }

    public static final boolean changedToDownIgnoreConsumed(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return !pointerInputChange.getPreviousPressed() && pointerInputChange.getPressed();
    }

    public static final boolean changedToUp(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return (pointerInputChange.isConsumed() || !pointerInputChange.getPreviousPressed() || pointerInputChange.getPressed()) ? false : true;
    }

    public static final boolean changedToUpIgnoreConsumed(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return pointerInputChange.getPreviousPressed() && !pointerInputChange.getPressed();
    }

    public static final void consumeAllChanges(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        pointerInputChange.consume();
    }

    public static final void consumeDownChange(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        if (pointerInputChange.getPressed() != pointerInputChange.getPreviousPressed()) {
            pointerInputChange.consume();
        }
    }

    public static final void consumePositionChange(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        if (Offset.m1592equalsimpl0(positionChange(pointerInputChange), Offset.Companion.m1611getZeroF1C5BW0())) {
            return;
        }
        pointerInputChange.consume();
    }

    /* JADX INFO: renamed from: isOutOfBounds-O0kMr_c, reason: not valid java name */
    public static final boolean m3149isOutOfBoundsO0kMr_c(@NotNull PointerInputChange isOutOfBounds, long j10) {
        Intrinsics.checkNotNullParameter(isOutOfBounds, "$this$isOutOfBounds");
        long jM3200getPositionF1C5BW0 = isOutOfBounds.m3200getPositionF1C5BW0();
        float fM1595getXimpl = Offset.m1595getXimpl(jM3200getPositionF1C5BW0);
        float fM1596getYimpl = Offset.m1596getYimpl(jM3200getPositionF1C5BW0);
        return fM1595getXimpl < 0.0f || fM1595getXimpl > ((float) IntSize.m4225getWidthimpl(j10)) || fM1596getYimpl < 0.0f || fM1596getYimpl > ((float) IntSize.m4224getHeightimpl(j10));
    }

    /* JADX INFO: renamed from: isOutOfBounds-jwHxaWs, reason: not valid java name */
    public static final boolean m3150isOutOfBoundsjwHxaWs(@NotNull PointerInputChange isOutOfBounds, long j10, long j11) {
        Intrinsics.checkNotNullParameter(isOutOfBounds, "$this$isOutOfBounds");
        if (!PointerType.m3271equalsimpl0(isOutOfBounds.m3203getTypeT8wyACA(), PointerType.Companion.m3278getTouchT8wyACA())) {
            return m3149isOutOfBoundsO0kMr_c(isOutOfBounds, j10);
        }
        long jM3200getPositionF1C5BW0 = isOutOfBounds.m3200getPositionF1C5BW0();
        float fM1595getXimpl = Offset.m1595getXimpl(jM3200getPositionF1C5BW0);
        float fM1596getYimpl = Offset.m1596getYimpl(jM3200getPositionF1C5BW0);
        return fM1595getXimpl < (-Size.m1664getWidthimpl(j11)) || fM1595getXimpl > ((float) IntSize.m4225getWidthimpl(j10)) + Size.m1664getWidthimpl(j11) || fM1596getYimpl < (-Size.m1661getHeightimpl(j11)) || fM1596getYimpl > ((float) IntSize.m4224getHeightimpl(j10)) + Size.m1661getHeightimpl(j11);
    }

    public static final long positionChange(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return positionChangeInternal(pointerInputChange, false);
    }

    public static final boolean positionChangeConsumed(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return pointerInputChange.isConsumed();
    }

    public static final long positionChangeIgnoreConsumed(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return positionChangeInternal(pointerInputChange, true);
    }

    private static final long positionChangeInternal(PointerInputChange pointerInputChange, boolean z10) {
        long jM1599minusMKHz9U = Offset.m1599minusMKHz9U(pointerInputChange.m3200getPositionF1C5BW0(), pointerInputChange.m3201getPreviousPositionF1C5BW0());
        return (z10 || !pointerInputChange.isConsumed()) ? jM1599minusMKHz9U : Offset.Companion.m1611getZeroF1C5BW0();
    }

    static /* synthetic */ long positionChangeInternal$default(PointerInputChange pointerInputChange, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return positionChangeInternal(pointerInputChange, z10);
    }

    public static final boolean positionChanged(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return !Offset.m1592equalsimpl0(positionChangeInternal(pointerInputChange, false), Offset.Companion.m1611getZeroF1C5BW0());
    }

    public static final boolean positionChangedIgnoreConsumed(@NotNull PointerInputChange pointerInputChange) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<this>");
        return !Offset.m1592equalsimpl0(positionChangeInternal(pointerInputChange, true), Offset.Companion.m1611getZeroF1C5BW0());
    }
}
