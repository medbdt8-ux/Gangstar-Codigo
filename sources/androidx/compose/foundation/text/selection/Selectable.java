package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface Selectable {
    /* JADX INFO: renamed from: updateSelection-qCDeeow$default, reason: not valid java name */
    static /* synthetic */ Pair m835updateSelectionqCDeeow$default(Selectable selectable, long j10, long j11, Offset offset, boolean z10, LayoutCoordinates layoutCoordinates, SelectionAdjustment selectionAdjustment, Selection selection, int i10, Object obj) {
        if (obj == null) {
            return selectable.mo829updateSelectionqCDeeow(j10, j11, offset, (i10 & 8) != 0 ? true : z10, layoutCoordinates, selectionAdjustment, (i10 & 64) != 0 ? null : selection);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSelection-qCDeeow");
    }

    @NotNull
    Rect getBoundingBox(int i10);

    /* JADX INFO: renamed from: getHandlePosition-dBAh8RU */
    long mo827getHandlePositiondBAh8RU(@NotNull Selection selection, boolean z10);

    @Nullable
    LayoutCoordinates getLayoutCoordinates();

    /* JADX INFO: renamed from: getRangeOfLineContaining--jx7JFs */
    long mo828getRangeOfLineContainingjx7JFs(int i10);

    @Nullable
    Selection getSelectAllSelection();

    long getSelectableId();

    @NotNull
    AnnotatedString getText();

    @NotNull
    /* JADX INFO: renamed from: updateSelection-qCDeeow */
    Pair<Selection, Boolean> mo829updateSelectionqCDeeow(long j10, long j11, @Nullable Offset offset, boolean z10, @NotNull LayoutCoordinates layoutCoordinates, @NotNull SelectionAdjustment selectionAdjustment, @Nullable Selection selection);
}
