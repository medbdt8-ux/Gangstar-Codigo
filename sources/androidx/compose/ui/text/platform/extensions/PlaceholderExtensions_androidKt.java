package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class PlaceholderExtensions_androidKt {
    /* JADX INFO: renamed from: getSpanUnit--R2X_6o, reason: not valid java name */
    private static final int m3908getSpanUnitR2X_6o(long j10) {
        long jM4245getTypeUIouoOA = TextUnit.m4245getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA())) {
            return 0;
        }
        return TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA()) ? 1 : 2;
    }

    /* JADX INFO: renamed from: getSpanUnit--R2X_6o$annotations, reason: not valid java name */
    private static /* synthetic */ void m3909getSpanUnitR2X_6o$annotations(long j10) {
    }

    /* JADX INFO: renamed from: getSpanVerticalAlign-do9X-Gg, reason: not valid java name */
    private static final int m3910getSpanVerticalAligndo9XGg(int i10) {
        PlaceholderVerticalAlign.Companion companion = PlaceholderVerticalAlign.Companion;
        if (PlaceholderVerticalAlign.m3657equalsimpl0(i10, companion.m3661getAboveBaselineJ6kI3mc())) {
            return 0;
        }
        if (PlaceholderVerticalAlign.m3657equalsimpl0(i10, companion.m3667getTopJ6kI3mc())) {
            return 1;
        }
        if (PlaceholderVerticalAlign.m3657equalsimpl0(i10, companion.m3662getBottomJ6kI3mc())) {
            return 2;
        }
        if (PlaceholderVerticalAlign.m3657equalsimpl0(i10, companion.m3663getCenterJ6kI3mc())) {
            return 3;
        }
        if (PlaceholderVerticalAlign.m3657equalsimpl0(i10, companion.m3666getTextTopJ6kI3mc())) {
            return 4;
        }
        if (PlaceholderVerticalAlign.m3657equalsimpl0(i10, companion.m3664getTextBottomJ6kI3mc())) {
            return 5;
        }
        if (PlaceholderVerticalAlign.m3657equalsimpl0(i10, companion.m3665getTextCenterJ6kI3mc())) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    /* JADX INFO: renamed from: getSpanVerticalAlign-do9X-Gg$annotations, reason: not valid java name */
    private static /* synthetic */ void m3911getSpanVerticalAligndo9XGg$annotations(int i10) {
    }

    private static final void setPlaceholder(Spannable spannable, Placeholder placeholder, int i10, int i11, Density density) {
        SpannableExtensions_androidKt.setSpan(spannable, new PlaceholderSpan(TextUnit.m4246getValueimpl(placeholder.m3653getWidthXSAIIZE()), m3908getSpanUnitR2X_6o(placeholder.m3653getWidthXSAIIZE()), TextUnit.m4246getValueimpl(placeholder.m3651getHeightXSAIIZE()), m3908getSpanUnitR2X_6o(placeholder.m3651getHeightXSAIIZE()), density.getFontScale() * density.getDensity(), m3910getSpanVerticalAligndo9XGg(placeholder.m3652getPlaceholderVerticalAlignJ6kI3mc())), i10, i11);
    }

    public static final void setPlaceholders(@NotNull Spannable spannable, @NotNull List<AnnotatedString.Range<Placeholder>> placeholders, @NotNull Density density) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        Intrinsics.checkNotNullParameter(placeholders, "placeholders");
        Intrinsics.checkNotNullParameter(density, "density");
        int size = placeholders.size();
        for (int i10 = 0; i10 < size; i10++) {
            AnnotatedString.Range<Placeholder> range = placeholders.get(i10);
            setPlaceholder(spannable, range.component1(), range.component2(), range.component3(), density);
        }
    }
}
