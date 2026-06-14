package io.ktor.http.cio.internals;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TokenizerKt {
    public static final int findSpaceOrEnd(@NotNull CharSequence text, @NotNull e range) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(range, "range");
        int start = range.getStart();
        int end = range.getEnd();
        if (start < end && !kotlin.text.b.isWhitespace(text.charAt(start))) {
            do {
                start++;
                if (start >= end) {
                    break;
                }
            } while (!kotlin.text.b.isWhitespace(text.charAt(start)));
        }
        return start;
    }

    @NotNull
    public static final CharSequence nextToken(@NotNull CharSequence text, @NotNull e range) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(range, "range");
        int iFindSpaceOrEnd = findSpaceOrEnd(text, range);
        CharSequence charSequenceSubSequence = text.subSequence(range.getStart(), iFindSpaceOrEnd);
        range.setStart(iFindSpaceOrEnd);
        return charSequenceSubSequence;
    }

    public static final void skipSpaces(@NotNull CharSequence text, @NotNull e range) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(range, "range");
        int start = range.getStart();
        int end = range.getEnd();
        if (start >= end || !kotlin.text.b.isWhitespace(text.charAt(start))) {
            return;
        }
        do {
            start++;
            if (start >= end) {
                break;
            }
        } while (kotlin.text.b.isWhitespace(text.charAt(start)));
        range.setStart(start);
    }

    public static final int skipSpacesAndHorizontalTabs(@NotNull CharArrayBuilder text, int i10, int i11) {
        Intrinsics.checkNotNullParameter(text, "text");
        while (i10 < i11) {
            char cCharAt = text.charAt(i10);
            if (!kotlin.text.b.isWhitespace(cCharAt) && cCharAt != '\t') {
                break;
            }
            i10++;
        }
        return i10;
    }
}
