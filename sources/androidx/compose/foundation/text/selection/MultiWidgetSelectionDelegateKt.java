package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class MultiWidgetSelectionDelegateKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAssembledSelectionInfo-vJH6DeI, reason: not valid java name */
    public static final Selection m831getAssembledSelectionInfovJH6DeI(long j10, boolean z10, long j11, TextLayoutResult textLayoutResult) {
        return new Selection(new Selection.AnchorInfo(textLayoutResult.getBidiRunDirection(TextRange.m3713getStartimpl(j10)), TextRange.m3713getStartimpl(j10), j11), new Selection.AnchorInfo(textLayoutResult.getBidiRunDirection(Math.max(TextRange.m3708getEndimpl(j10) - 1, 0)), TextRange.m3708getEndimpl(j10), j11), z10);
    }

    /* JADX INFO: renamed from: getOffsetForPosition-0AR0LA0, reason: not valid java name */
    public static final int m832getOffsetForPosition0AR0LA0(@NotNull TextLayoutResult textLayoutResult, @NotNull Rect bounds, long j10) {
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        int length = textLayoutResult.getLayoutInput().getText().length();
        if (bounds.m1621containsk4lQ0M(j10)) {
            return m.coerceIn(textLayoutResult.m3698getOffsetForPositionk4lQ0M(j10), 0, length);
        }
        if (SelectionMode.Vertical.mo898compare3MmeM6k$foundation_release(j10, bounds) < 0) {
            return 0;
        }
        return length;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    @org.jetbrains.annotations.NotNull
    /* JADX INFO: renamed from: getTextSelectionInfo-yM0VcXU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<androidx.compose.foundation.text.selection.Selection, java.lang.Boolean> m833getTextSelectionInfoyM0VcXU(@org.jetbrains.annotations.NotNull androidx.compose.ui.text.TextLayoutResult r15, long r16, long r18, @org.jetbrains.annotations.Nullable androidx.compose.ui.geometry.Offset r20, long r21, @org.jetbrains.annotations.NotNull androidx.compose.foundation.text.selection.SelectionAdjustment r23, @org.jetbrains.annotations.Nullable androidx.compose.foundation.text.selection.Selection r24, boolean r25) {
        /*
            r7 = r15
            r8 = r24
            java.lang.String r0 = "textLayoutResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "adjustment"
            r1 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            long r2 = r15.m3699getSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m4225getWidthimpl(r2)
            float r2 = (float) r2
            long r3 = r15.m3699getSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m4224getHeightimpl(r3)
            float r3 = (float) r3
            r4 = 0
            r0.<init>(r4, r4, r2, r3)
            androidx.compose.foundation.text.selection.SelectionMode r9 = androidx.compose.foundation.text.selection.SelectionMode.Vertical
            r10 = r0
            r11 = r16
            r13 = r18
            boolean r2 = r9.m899isSelected2x9bVx0$foundation_release(r10, r11, r13)
            r3 = 0
            if (r2 != 0) goto L3d
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.<init>(r3, r1)
            return r0
        L3d:
            r4 = r16
            int r9 = m832getOffsetForPosition0AR0LA0(r15, r0, r4)
            r4 = r18
            int r10 = m832getOffsetForPosition0AR0LA0(r15, r0, r4)
            if (r20 == 0) goto L55
            long r4 = r20.m1605unboximpl()
            int r0 = m832getOffsetForPosition0AR0LA0(r15, r0, r4)
        L53:
            r11 = r0
            goto L57
        L55:
            r0 = -1
            goto L53
        L57:
            long r4 = androidx.compose.ui.text.TextRangeKt.TextRange(r9, r10)
            if (r8 == 0) goto L67
            long r2 = r24.m836toTextRanged9O1mEE()
            androidx.compose.ui.text.TextRange r0 = androidx.compose.ui.text.TextRange.m3701boximpl(r2)
            r6 = r0
            goto L68
        L67:
            r6 = r3
        L68:
            r0 = r23
            r1 = r15
            r2 = r4
            r4 = r11
            r5 = r25
            long r0 = r0.mo837adjustZXO7KMw(r1, r2, r4, r5, r6)
            boolean r2 = androidx.compose.ui.text.TextRange.m3712getReversedimpl(r0)
            r3 = r21
            r5 = r15
            androidx.compose.foundation.text.selection.Selection r0 = m831getAssembledSelectionInfovJH6DeI(r0, r2, r3, r5)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r25 == 0) goto L87
            if (r9 == r11) goto L8a
            goto L8c
        L87:
            if (r10 == r11) goto L8a
            goto L8c
        L8a:
            if (r1 != 0) goto L8e
        L8c:
            r1 = 1
            goto L8f
        L8e:
            r1 = 0
        L8f:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.<init>(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegateKt.m833getTextSelectionInfoyM0VcXU(androidx.compose.ui.text.TextLayoutResult, long, long, androidx.compose.ui.geometry.Offset, long, androidx.compose.foundation.text.selection.SelectionAdjustment, androidx.compose.foundation.text.selection.Selection, boolean):kotlin.Pair");
    }
}
