package b9;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt;

/* JADX INFO: loaded from: classes9.dex */
public interface k {
    @NonNull
    @Deprecated
    Object setClickRate(@Nullable @FloatRange(from = 0.0d, to = TextSelectionMouseDetectorKt.ClicksSlop) Float f10);

    @NonNull
    @Deprecated
    Object setCompletionRate(@Nullable @FloatRange(from = 0.0d, to = TextSelectionMouseDetectorKt.ClicksSlop) Float f10);

    @NonNull
    @Deprecated
    Object setImpressionCount(@IntRange(from = 0) @Nullable Integer num);

    @NonNull
    @Deprecated
    Object setIsUserClickedOnLastAd(@Nullable Boolean bool);

    @NonNull
    Object setSessionDuration(@IntRange(from = 0) @Nullable Integer num);
}
