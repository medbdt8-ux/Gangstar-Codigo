package androidx.compose.ui.window;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AlignmentOffsetPositionProvider implements PopupPositionProvider {

    @NotNull
    private final Alignment alignment;
    private final long offset;

    public /* synthetic */ AlignmentOffsetPositionProvider(Alignment alignment, long j10, l lVar) {
        this(alignment, j10);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo826calculatePositionllwVHH4(@NotNull IntRect anchorBounds, long j10, @NotNull LayoutDirection layoutDirection, long j11) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        long jIntOffset = IntOffsetKt.IntOffset(0, 0);
        Alignment alignment = this.alignment;
        IntSize.Companion companion = IntSize.Companion;
        long jMo1498alignKFBX0sM = alignment.mo1498alignKFBX0sM(companion.m4230getZeroYbymL2g(), IntSizeKt.IntSize(anchorBounds.getWidth(), anchorBounds.getHeight()), layoutDirection);
        long jMo1498alignKFBX0sM2 = this.alignment.mo1498alignKFBX0sM(companion.m4230getZeroYbymL2g(), IntSizeKt.IntSize(IntSize.m4225getWidthimpl(j11), IntSize.m4224getHeightimpl(j11)), layoutDirection);
        long jIntOffset2 = IntOffsetKt.IntOffset(anchorBounds.getLeft(), anchorBounds.getTop());
        long jIntOffset3 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jIntOffset2), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jIntOffset2));
        long jIntOffset4 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset3) + IntOffset.m4183getXimpl(jMo1498alignKFBX0sM), IntOffset.m4184getYimpl(jIntOffset3) + IntOffset.m4184getYimpl(jMo1498alignKFBX0sM));
        long jIntOffset5 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jMo1498alignKFBX0sM2), IntOffset.m4184getYimpl(jMo1498alignKFBX0sM2));
        long jIntOffset6 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset4) - IntOffset.m4183getXimpl(jIntOffset5), IntOffset.m4184getYimpl(jIntOffset4) - IntOffset.m4184getYimpl(jIntOffset5));
        long jIntOffset7 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(this.offset) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1), IntOffset.m4184getYimpl(this.offset));
        return IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset6) + IntOffset.m4183getXimpl(jIntOffset7), IntOffset.m4184getYimpl(jIntOffset6) + IntOffset.m4184getYimpl(jIntOffset7));
    }

    @NotNull
    public final Alignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: getOffset-nOcc-ac, reason: not valid java name */
    public final long m4307getOffsetnOccac() {
        return this.offset;
    }

    private AlignmentOffsetPositionProvider(Alignment alignment, long j10) {
        this.alignment = alignment;
        this.offset = j10;
    }
}
