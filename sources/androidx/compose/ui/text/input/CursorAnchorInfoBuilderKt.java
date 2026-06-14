package androidx.compose.ui.text.input;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class CursorAnchorInfoBuilderKt {
    @NotNull
    public static final CursorAnchorInfo build(@NotNull CursorAnchorInfo.Builder builder, @NotNull TextFieldValue textFieldValue, @NotNull TextLayoutResult textLayoutResult, @NotNull Matrix matrix) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(textFieldValue, "textFieldValue");
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        builder.reset();
        builder.setMatrix(matrix);
        int iM3711getMinimpl = TextRange.m3711getMinimpl(textFieldValue.m3890getSelectiond9O1mEE());
        builder.setSelectionRange(iM3711getMinimpl, TextRange.m3710getMaximpl(textFieldValue.m3890getSelectiond9O1mEE()));
        setInsertionMarker(builder, iM3711getMinimpl, textLayoutResult);
        TextRange textRangeM3889getCompositionMzsxiRA = textFieldValue.m3889getCompositionMzsxiRA();
        int iM3711getMinimpl2 = textRangeM3889getCompositionMzsxiRA != null ? TextRange.m3711getMinimpl(textRangeM3889getCompositionMzsxiRA.m3717unboximpl()) : -1;
        TextRange textRangeM3889getCompositionMzsxiRA2 = textFieldValue.m3889getCompositionMzsxiRA();
        int iM3710getMaximpl = textRangeM3889getCompositionMzsxiRA2 != null ? TextRange.m3710getMaximpl(textRangeM3889getCompositionMzsxiRA2.m3717unboximpl()) : -1;
        if (iM3711getMinimpl2 >= 0 && iM3711getMinimpl2 < iM3710getMaximpl) {
            builder.setComposingText(iM3711getMinimpl2, textFieldValue.getText().subSequence(iM3711getMinimpl2, iM3710getMaximpl));
        }
        CursorAnchorInfo cursorAnchorInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(cursorAnchorInfoBuild, "build()");
        return cursorAnchorInfoBuild;
    }

    private static final CursorAnchorInfo.Builder setInsertionMarker(CursorAnchorInfo.Builder builder, int i10, TextLayoutResult textLayoutResult) {
        if (i10 < 0) {
            return builder;
        }
        Rect cursorRect = textLayoutResult.getCursorRect(i10);
        builder.setInsertionMarkerLocation(cursorRect.getLeft(), cursorRect.getTop(), cursorRect.getBottom(), cursorRect.getBottom(), textLayoutResult.getBidiRunDirection(i10) == ResolvedTextDirection.Rtl ? 4 : 0);
        return builder;
    }
}
