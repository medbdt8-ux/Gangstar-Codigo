package androidx.compose.material;

import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialTextSelectionColorsKt {
    private static final float DefaultSelectionBackgroundAlpha = 0.4f;
    private static final float DesiredContrastRatio = 4.5f;
    private static final float MinimumSelectionBackgroundAlpha = 0.2f;

    /* JADX INFO: renamed from: binarySearchForAccessibleSelectionColorAlpha-ysEtTa8, reason: not valid java name */
    private static final float m1138binarySearchForAccessibleSelectionColorAlphaysEtTa8(long j10, long j11, long j12) {
        float f10 = 0.2f;
        float f11 = 0.4f;
        float f12 = 0.4f;
        for (int i10 = 0; i10 < 7; i10++) {
            float fM1140calculateContrastRationb2GgbA = (m1140calculateContrastRationb2GgbA(j10, f11, j11, j12) / DesiredContrastRatio) - 1.0f;
            if (0.0f <= fM1140calculateContrastRationb2GgbA && fM1140calculateContrastRationb2GgbA <= 0.01f) {
                break;
            }
            if (fM1140calculateContrastRationb2GgbA < 0.0f) {
                f12 = f11;
            } else {
                f10 = f11;
            }
            f11 = (f12 + f10) / 2.0f;
        }
        return f11;
    }

    /* JADX INFO: renamed from: calculateContrastRatio--OWjLjI, reason: not valid java name */
    public static final float m1139calculateContrastRatioOWjLjI(long j10, long j11) {
        float fM1884luminance8_81llA = ColorKt.m1884luminance8_81llA(j10) + 0.05f;
        float fM1884luminance8_81llA2 = ColorKt.m1884luminance8_81llA(j11) + 0.05f;
        return Math.max(fM1884luminance8_81llA, fM1884luminance8_81llA2) / Math.min(fM1884luminance8_81llA, fM1884luminance8_81llA2);
    }

    /* JADX INFO: renamed from: calculateContrastRatio-nb2GgbA, reason: not valid java name */
    private static final float m1140calculateContrastRationb2GgbA(long j10, float f10, long j11, long j12) {
        long jM1877compositeOverOWjLjI = ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(j10, f10, 0.0f, 0.0f, 0.0f, 14, null), j12);
        return m1139calculateContrastRatioOWjLjI(ColorKt.m1877compositeOverOWjLjI(j11, jM1877compositeOverOWjLjI), jM1877compositeOverOWjLjI);
    }

    /* JADX INFO: renamed from: calculateSelectionBackgroundColor-ysEtTa8, reason: not valid java name */
    public static final long m1141calculateSelectionBackgroundColorysEtTa8(long j10, long j11, long j12) {
        return Color.m1830copywmQWz5c$default(j10, m1140calculateContrastRationb2GgbA(j10, DefaultSelectionBackgroundAlpha, j11, j12) >= DesiredContrastRatio ? DefaultSelectionBackgroundAlpha : m1140calculateContrastRationb2GgbA(j10, 0.2f, j11, j12) < DesiredContrastRatio ? 0.2f : m1138binarySearchForAccessibleSelectionColorAlphaysEtTa8(j10, j11, j12), 0.0f, 0.0f, 0.0f, 14, null);
    }

    @Composable
    @NotNull
    public static final TextSelectionColors rememberTextSelectionColors(@NotNull Colors colors, @Nullable Composer composer, int i10) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        composer.startReplaceableGroup(-721696685);
        long jM1029getPrimary0d7_KjU = colors.m1029getPrimary0d7_KjU();
        long jM1022getBackground0d7_KjU = colors.m1022getBackground0d7_KjU();
        composer.startReplaceableGroup(35572910);
        long jM1046contentColorFor4WTKRHQ = ColorsKt.m1046contentColorFor4WTKRHQ(colors, jM1022getBackground0d7_KjU);
        if (jM1046contentColorFor4WTKRHQ == Color.Companion.m1867getUnspecified0d7_KjU()) {
            jM1046contentColorFor4WTKRHQ = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).m1841unboximpl();
        }
        long j10 = jM1046contentColorFor4WTKRHQ;
        composer.endReplaceableGroup();
        long jM1830copywmQWz5c$default = Color.m1830copywmQWz5c$default(j10, ContentAlpha.INSTANCE.getMedium(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        Color colorM1821boximpl = Color.m1821boximpl(jM1029getPrimary0d7_KjU);
        Color colorM1821boximpl2 = Color.m1821boximpl(jM1022getBackground0d7_KjU);
        Color colorM1821boximpl3 = Color.m1821boximpl(jM1830copywmQWz5c$default);
        composer.startReplaceableGroup(1618982084);
        boolean zChanged = composer.changed(colorM1821boximpl) | composer.changed(colorM1821boximpl2) | composer.changed(colorM1821boximpl3);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new TextSelectionColors(colors.m1029getPrimary0d7_KjU(), m1141calculateSelectionBackgroundColorysEtTa8(jM1029getPrimary0d7_KjU, jM1830copywmQWz5c$default, jM1022getBackground0d7_KjU), null);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        TextSelectionColors textSelectionColors = (TextSelectionColors) objRememberedValue;
        composer.endReplaceableGroup();
        return textSelectionColors;
    }
}
