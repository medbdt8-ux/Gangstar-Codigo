package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface SelectionAdjustment {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final SelectionAdjustment None = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$None$1
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: adjust-ZXO7KMw */
            public long mo837adjustZXO7KMw(@NotNull TextLayoutResult textLayoutResult, long j10, int i10, boolean z10, @Nullable TextRange textRange) {
                Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
                return j10;
            }
        };

        @NotNull
        private static final SelectionAdjustment Character = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Character$1
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: adjust-ZXO7KMw */
            public long mo837adjustZXO7KMw(@NotNull TextLayoutResult textLayoutResult, long j10, int i10, boolean z10, @Nullable TextRange textRange) {
                Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
                if (TextRange.m3707getCollapsedimpl(j10)) {
                    return SelectionAdjustmentKt.ensureAtLeastOneChar(TextRange.m3713getStartimpl(j10), j.getLastIndex(textLayoutResult.getLayoutInput().getText()), z10, textRange != null ? TextRange.m3712getReversedimpl(textRange.m3717unboximpl()) : false);
                }
                return j10;
            }
        };

        @NotNull
        private static final SelectionAdjustment Word = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Word$1
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: adjust-ZXO7KMw */
            public long mo837adjustZXO7KMw(@NotNull TextLayoutResult textLayoutResult, long j10, int i10, boolean z10, @Nullable TextRange textRange) {
                Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
                return SelectionAdjustment.Companion.$$INSTANCE.m839adjustByBoundaryDvylE(textLayoutResult, j10, new SelectionAdjustment$Companion$Word$1$adjust$1(textLayoutResult));
            }
        };

        @NotNull
        private static final SelectionAdjustment Paragraph = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Paragraph$1
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: adjust-ZXO7KMw */
            public long mo837adjustZXO7KMw(@NotNull TextLayoutResult textLayoutResult, long j10, int i10, boolean z10, @Nullable TextRange textRange) {
                Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
                return SelectionAdjustment.Companion.$$INSTANCE.m839adjustByBoundaryDvylE(textLayoutResult, j10, new SelectionAdjustment$Companion$Paragraph$1$adjust$boundaryFun$1(textLayoutResult.getLayoutInput().getText()));
            }
        };

        @NotNull
        private static final SelectionAdjustment CharacterWithWordAccelerate = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$CharacterWithWordAccelerate$1
            private final boolean isAtWordBoundary(TextLayoutResult textLayoutResult, int i10) {
                long jM3700getWordBoundaryjx7JFs = textLayoutResult.m3700getWordBoundaryjx7JFs(i10);
                return i10 == TextRange.m3713getStartimpl(jM3700getWordBoundaryjx7JFs) || i10 == TextRange.m3708getEndimpl(jM3700getWordBoundaryjx7JFs);
            }

            private final boolean isExpanding(int i10, int i11, boolean z10, boolean z11) {
                if (i11 == -1) {
                    return true;
                }
                if (i10 == i11) {
                    return false;
                }
                if (z10 ^ z11) {
                    if (i10 < i11) {
                        return true;
                    }
                } else if (i10 > i11) {
                    return true;
                }
                return false;
            }

            private final int snapToWordBoundary(TextLayoutResult textLayoutResult, int i10, int i11, int i12, boolean z10, boolean z11) {
                long jM3700getWordBoundaryjx7JFs = textLayoutResult.m3700getWordBoundaryjx7JFs(i10);
                int iM3713getStartimpl = textLayoutResult.getLineForOffset(TextRange.m3713getStartimpl(jM3700getWordBoundaryjx7JFs)) == i11 ? TextRange.m3713getStartimpl(jM3700getWordBoundaryjx7JFs) : textLayoutResult.getLineStart(i11);
                int iM3708getEndimpl = textLayoutResult.getLineForOffset(TextRange.m3708getEndimpl(jM3700getWordBoundaryjx7JFs)) == i11 ? TextRange.m3708getEndimpl(jM3700getWordBoundaryjx7JFs) : TextLayoutResult.getLineEnd$default(textLayoutResult, i11, false, 2, null);
                if (iM3713getStartimpl == i12) {
                    return iM3708getEndimpl;
                }
                if (iM3708getEndimpl == i12) {
                    return iM3713getStartimpl;
                }
                int i13 = (iM3713getStartimpl + iM3708getEndimpl) / 2;
                if (z10 ^ z11) {
                    if (i10 <= i13) {
                        return iM3713getStartimpl;
                    }
                } else if (i10 < i13) {
                    return iM3713getStartimpl;
                }
                return iM3708getEndimpl;
            }

            private final int updateSelectionBoundary(TextLayoutResult textLayoutResult, int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
                if (i10 == i11) {
                    return i12;
                }
                int lineForOffset = textLayoutResult.getLineForOffset(i10);
                return lineForOffset != textLayoutResult.getLineForOffset(i12) ? snapToWordBoundary(textLayoutResult, i10, lineForOffset, i13, z10, z11) : (isExpanding(i10, i11, z10, z11) && isAtWordBoundary(textLayoutResult, i12)) ? snapToWordBoundary(textLayoutResult, i10, lineForOffset, i13, z10, z11) : i10;
            }

            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            /* JADX INFO: renamed from: adjust-ZXO7KMw */
            public long mo837adjustZXO7KMw(@NotNull TextLayoutResult textLayoutResult, long j10, int i10, boolean z10, @Nullable TextRange textRange) {
                int iUpdateSelectionBoundary;
                int iUpdateSelectionBoundary2;
                Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
                if (textRange == null) {
                    return SelectionAdjustment.Companion.$$INSTANCE.getWord().mo837adjustZXO7KMw(textLayoutResult, j10, i10, z10, textRange);
                }
                if (TextRange.m3707getCollapsedimpl(j10)) {
                    return SelectionAdjustmentKt.ensureAtLeastOneChar(TextRange.m3713getStartimpl(j10), j.getLastIndex(textLayoutResult.getLayoutInput().getText()), z10, TextRange.m3712getReversedimpl(textRange.m3717unboximpl()));
                }
                if (z10) {
                    iUpdateSelectionBoundary2 = updateSelectionBoundary(textLayoutResult, TextRange.m3713getStartimpl(j10), i10, TextRange.m3713getStartimpl(textRange.m3717unboximpl()), TextRange.m3708getEndimpl(j10), true, TextRange.m3712getReversedimpl(j10));
                    iUpdateSelectionBoundary = TextRange.m3708getEndimpl(j10);
                } else {
                    int iM3713getStartimpl = TextRange.m3713getStartimpl(j10);
                    iUpdateSelectionBoundary = updateSelectionBoundary(textLayoutResult, TextRange.m3708getEndimpl(j10), i10, TextRange.m3708getEndimpl(textRange.m3717unboximpl()), TextRange.m3713getStartimpl(j10), false, TextRange.m3712getReversedimpl(j10));
                    iUpdateSelectionBoundary2 = iM3713getStartimpl;
                }
                return TextRangeKt.TextRange(iUpdateSelectionBoundary2, iUpdateSelectionBoundary);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: adjustByBoundary--Dv-ylE, reason: not valid java name */
        public final long m839adjustByBoundaryDvylE(TextLayoutResult textLayoutResult, long j10, l lVar) {
            if (textLayoutResult.getLayoutInput().getText().length() == 0) {
                return TextRange.Companion.m3718getZerod9O1mEE();
            }
            int lastIndex = j.getLastIndex(textLayoutResult.getLayoutInput().getText());
            long jM3717unboximpl = ((TextRange) lVar.invoke(Integer.valueOf(m.coerceIn(TextRange.m3713getStartimpl(j10), 0, lastIndex)))).m3717unboximpl();
            long jM3717unboximpl2 = ((TextRange) lVar.invoke(Integer.valueOf(m.coerceIn(TextRange.m3708getEndimpl(j10), 0, lastIndex)))).m3717unboximpl();
            return TextRangeKt.TextRange(TextRange.m3712getReversedimpl(j10) ? TextRange.m3708getEndimpl(jM3717unboximpl) : TextRange.m3713getStartimpl(jM3717unboximpl), TextRange.m3712getReversedimpl(j10) ? TextRange.m3713getStartimpl(jM3717unboximpl2) : TextRange.m3708getEndimpl(jM3717unboximpl2));
        }

        @NotNull
        public final SelectionAdjustment getCharacter() {
            return Character;
        }

        @NotNull
        public final SelectionAdjustment getCharacterWithWordAccelerate() {
            return CharacterWithWordAccelerate;
        }

        @NotNull
        public final SelectionAdjustment getNone() {
            return None;
        }

        @NotNull
        public final SelectionAdjustment getParagraph() {
            return Paragraph;
        }

        @NotNull
        public final SelectionAdjustment getWord() {
            return Word;
        }
    }

    /* JADX INFO: renamed from: adjust-ZXO7KMw, reason: not valid java name */
    long mo837adjustZXO7KMw(@NotNull TextLayoutResult textLayoutResult, long j10, int i10, boolean z10, @Nullable TextRange textRange);
}
