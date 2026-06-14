package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ButtonDefaults {
    public static final int $stable = 0;
    private static final float ButtonHorizontalPadding;
    private static final float ButtonVerticalPadding;

    @NotNull
    private static final PaddingValues ContentPadding;

    @NotNull
    public static final ButtonDefaults INSTANCE = new ButtonDefaults();
    private static final float IconSize;
    private static final float IconSpacing;
    private static final float MinHeight;
    private static final float MinWidth;
    public static final float OutlinedBorderOpacity = 0.12f;
    private static final float OutlinedBorderSize;

    @NotNull
    private static final PaddingValues TextButtonContentPadding;
    private static final float TextButtonHorizontalPadding;

    static {
        float fM4065constructorimpl = Dp.m4065constructorimpl(16);
        ButtonHorizontalPadding = fM4065constructorimpl;
        float f10 = 8;
        float fM4065constructorimpl2 = Dp.m4065constructorimpl(f10);
        ButtonVerticalPadding = fM4065constructorimpl2;
        PaddingValues paddingValuesM454PaddingValuesa9UjIt4 = PaddingKt.m454PaddingValuesa9UjIt4(fM4065constructorimpl, fM4065constructorimpl2, fM4065constructorimpl, fM4065constructorimpl2);
        ContentPadding = paddingValuesM454PaddingValuesa9UjIt4;
        MinWidth = Dp.m4065constructorimpl(64);
        MinHeight = Dp.m4065constructorimpl(36);
        IconSize = Dp.m4065constructorimpl(18);
        IconSpacing = Dp.m4065constructorimpl(f10);
        OutlinedBorderSize = Dp.m4065constructorimpl(1);
        float fM4065constructorimpl3 = Dp.m4065constructorimpl(f10);
        TextButtonHorizontalPadding = fM4065constructorimpl3;
        TextButtonContentPadding = PaddingKt.m454PaddingValuesa9UjIt4(fM4065constructorimpl3, paddingValuesM454PaddingValuesa9UjIt4.mo441calculateTopPaddingD9Ej5fM(), fM4065constructorimpl3, paddingValuesM454PaddingValuesa9UjIt4.mo438calculateBottomPaddingD9Ej5fM());
    }

    private ButtonDefaults() {
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: buttonColors-ro_MJ88, reason: not valid java name */
    public final ButtonColors m978buttonColorsro_MJ88(long j10, long j11, long j12, long j13, @Nullable Composer composer, int i10, int i11) {
        long jM1877compositeOverOWjLjI;
        composer.startReplaceableGroup(1870371134);
        long jM1029getPrimary0d7_KjU = (i11 & 1) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1029getPrimary0d7_KjU() : j10;
        long jM1047contentColorForek8zF_U = (i11 & 2) != 0 ? ColorsKt.m1047contentColorForek8zF_U(jM1029getPrimary0d7_KjU, composer, i10 & 14) : j11;
        if ((i11 & 4) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            jM1877compositeOverOWjLjI = ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(materialTheme.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme.getColors(composer, 6).m1033getSurface0d7_KjU());
        } else {
            jM1877compositeOverOWjLjI = j12;
        }
        DefaultButtonColors defaultButtonColors = new DefaultButtonColors(jM1029getPrimary0d7_KjU, jM1047contentColorForek8zF_U, jM1877compositeOverOWjLjI, (i11 & 8) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j13, null);
        composer.endReplaceableGroup();
        return defaultButtonColors;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: elevation-R_JCAzs, reason: not valid java name */
    public final ButtonElevation m979elevationR_JCAzs(float f10, float f11, float f12, float f13, float f14, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(-737170518);
        if ((i11 & 1) != 0) {
            f10 = Dp.m4065constructorimpl(2);
        }
        float f15 = f10;
        if ((i11 & 2) != 0) {
            f11 = Dp.m4065constructorimpl(8);
        }
        float f16 = f11;
        if ((i11 & 4) != 0) {
            f12 = Dp.m4065constructorimpl(0);
        }
        float f17 = f12;
        if ((i11 & 8) != 0) {
            f13 = Dp.m4065constructorimpl(4);
        }
        float f18 = f13;
        if ((i11 & 16) != 0) {
            f14 = Dp.m4065constructorimpl(4);
        }
        float f19 = f14;
        Object[] objArr = {Dp.m4063boximpl(f15), Dp.m4063boximpl(f16), Dp.m4063boximpl(f17), Dp.m4063boximpl(f18), Dp.m4063boximpl(f19)};
        composer.startReplaceableGroup(-568225417);
        boolean zChanged = false;
        for (int i12 = 0; i12 < 5; i12++) {
            zChanged |= composer.changed(objArr[i12]);
        }
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new DefaultButtonElevation(f15, f16, f17, f18, f19, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        DefaultButtonElevation defaultButtonElevation = (DefaultButtonElevation) objRememberedValue;
        composer.endReplaceableGroup();
        return defaultButtonElevation;
    }

    @Composable
    /* JADX INFO: renamed from: elevation-yajeYGU, reason: not valid java name */
    public final /* synthetic */ ButtonElevation m980elevationyajeYGU(float f10, float f11, float f12, Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(1428576874);
        if ((i11 & 1) != 0) {
            f10 = Dp.m4065constructorimpl(2);
        }
        float f13 = f10;
        if ((i11 & 2) != 0) {
            f11 = Dp.m4065constructorimpl(8);
        }
        float f14 = f11;
        if ((i11 & 4) != 0) {
            f12 = Dp.m4065constructorimpl(0);
        }
        float f15 = 4;
        ButtonElevation buttonElevationM979elevationR_JCAzs = m979elevationR_JCAzs(f13, f14, f12, Dp.m4065constructorimpl(f15), Dp.m4065constructorimpl(f15), composer, (i10 & 14) | 27648 | (i10 & 112) | (i10 & 896) | ((i10 << 6) & 458752), 0);
        composer.endReplaceableGroup();
        return buttonElevationM979elevationR_JCAzs;
    }

    @NotNull
    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m981getIconSizeD9Ej5fM() {
        return IconSize;
    }

    /* JADX INFO: renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m982getIconSpacingD9Ej5fM() {
        return IconSpacing;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m983getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m984getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    @Composable
    @NotNull
    public final BorderStroke getOutlinedBorder(@Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-2091313033);
        BorderStroke borderStrokeM216BorderStrokecXLIe8U = BorderStrokeKt.m216BorderStrokecXLIe8U(OutlinedBorderSize, Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        composer.endReplaceableGroup();
        return borderStrokeM216BorderStrokecXLIe8U;
    }

    /* JADX INFO: renamed from: getOutlinedBorderSize-D9Ej5fM, reason: not valid java name */
    public final float m985getOutlinedBorderSizeD9Ej5fM() {
        return OutlinedBorderSize;
    }

    @NotNull
    public final PaddingValues getTextButtonContentPadding() {
        return TextButtonContentPadding;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: outlinedButtonColors-RGew2ao, reason: not valid java name */
    public final ButtonColors m986outlinedButtonColorsRGew2ao(long j10, long j11, long j12, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(-2124406093);
        long jM1033getSurface0d7_KjU = (i11 & 1) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1033getSurface0d7_KjU() : j10;
        DefaultButtonColors defaultButtonColors = new DefaultButtonColors(jM1033getSurface0d7_KjU, (i11 & 2) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1029getPrimary0d7_KjU() : j11, jM1033getSurface0d7_KjU, (i11 & 4) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j12, null);
        composer.endReplaceableGroup();
        return defaultButtonColors;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: textButtonColors-RGew2ao, reason: not valid java name */
    public final ButtonColors m987textButtonColorsRGew2ao(long j10, long j11, long j12, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(182742216);
        long jM1866getTransparent0d7_KjU = (i11 & 1) != 0 ? Color.Companion.m1866getTransparent0d7_KjU() : j10;
        DefaultButtonColors defaultButtonColors = new DefaultButtonColors(jM1866getTransparent0d7_KjU, (i11 & 2) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1029getPrimary0d7_KjU() : j11, jM1866getTransparent0d7_KjU, (i11 & 4) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j12, null);
        composer.endReplaceableGroup();
        return defaultButtonColors;
    }
}
