package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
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
@ExperimentalMaterialApi
public final class ChipDefaults {
    public static final int $stable = 0;
    public static final float ContentOpacity = 0.87f;
    public static final float LeadingIconOpacity = 0.54f;
    public static final float OutlinedBorderOpacity = 0.12f;

    @NotNull
    public static final ChipDefaults INSTANCE = new ChipDefaults();
    private static final float MinHeight = Dp.m4065constructorimpl(32);
    private static final float OutlinedBorderSize = Dp.m4065constructorimpl(1);
    private static final float LeadingIconSize = Dp.m4065constructorimpl(20);
    private static final float SelectedIconSize = Dp.m4065constructorimpl(18);

    private ChipDefaults() {
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: chipColors-5tl4gsc, reason: not valid java name */
    public final ChipColors m1009chipColors5tl4gsc(long j10, long j11, long j12, long j13, long j14, long j15, @Nullable Composer composer, int i10, int i11) {
        long jM1877compositeOverOWjLjI;
        long jM1877compositeOverOWjLjI2;
        composer.startReplaceableGroup(1838505436);
        if ((i11 & 1) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            jM1877compositeOverOWjLjI = ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(materialTheme.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme.getColors(composer, 6).m1033getSurface0d7_KjU());
        } else {
            jM1877compositeOverOWjLjI = j10;
        }
        long jM1830copywmQWz5c$default = (i11 & 2) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jM1830copywmQWz5c$default2 = (i11 & 4) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if ((i11 & 8) != 0) {
            MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
            jM1877compositeOverOWjLjI2 = ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(materialTheme2.getColors(composer, 6).m1028getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme2.getColors(composer, 6).m1033getSurface0d7_KjU());
        } else {
            jM1877compositeOverOWjLjI2 = j13;
        }
        DefaultChipColors defaultChipColors = new DefaultChipColors(jM1877compositeOverOWjLjI, jM1830copywmQWz5c$default, jM1830copywmQWz5c$default2, jM1877compositeOverOWjLjI2, (i11 & 16) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j14, (i11 & 32) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default2, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15, null);
        composer.endReplaceableGroup();
        return defaultChipColors;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: filterChipColors-J08w3-E, reason: not valid java name */
    public final SelectableChipColors m1010filterChipColorsJ08w3E(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, @Nullable Composer composer, int i10, int i11) {
        long jM1877compositeOverOWjLjI;
        long jM1877compositeOverOWjLjI2;
        composer.startReplaceableGroup(830140629);
        if ((i11 & 1) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            jM1877compositeOverOWjLjI = ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(materialTheme.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme.getColors(composer, 6).m1033getSurface0d7_KjU());
        } else {
            jM1877compositeOverOWjLjI = j10;
        }
        long jM1830copywmQWz5c$default = (i11 & 2) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jM1830copywmQWz5c$default2 = (i11 & 4) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if ((i11 & 8) != 0) {
            MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
            jM1877compositeOverOWjLjI2 = ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(materialTheme2.getColors(composer, 6).m1028getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme2.getColors(composer, 6).m1033getSurface0d7_KjU());
        } else {
            jM1877compositeOverOWjLjI2 = j13;
        }
        DefaultSelectableChipColors defaultSelectableChipColors = new DefaultSelectableChipColors(jM1877compositeOverOWjLjI, jM1830copywmQWz5c$default, jM1830copywmQWz5c$default2, jM1877compositeOverOWjLjI2, (i11 & 16) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j14, (i11 & 32) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default2, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15, (i11 & 64) != 0 ? ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), jM1877compositeOverOWjLjI) : j16, (i11 & 128) != 0 ? ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jM1830copywmQWz5c$default) : j17, (i11 & 256) != 0 ? ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jM1830copywmQWz5c$default2) : j18, null);
        composer.endReplaceableGroup();
        return defaultSelectableChipColors;
    }

    /* JADX INFO: renamed from: getLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1011getLeadingIconSizeD9Ej5fM() {
        return LeadingIconSize;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1012getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    @Composable
    @NotNull
    public final BorderStroke getOutlinedBorder(@Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-1650225597);
        BorderStroke borderStrokeM216BorderStrokecXLIe8U = BorderStrokeKt.m216BorderStrokecXLIe8U(OutlinedBorderSize, Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        composer.endReplaceableGroup();
        return borderStrokeM216BorderStrokecXLIe8U;
    }

    /* JADX INFO: renamed from: getOutlinedBorderSize-D9Ej5fM, reason: not valid java name */
    public final float m1013getOutlinedBorderSizeD9Ej5fM() {
        return OutlinedBorderSize;
    }

    /* JADX INFO: renamed from: getSelectedIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1014getSelectedIconSizeD9Ej5fM() {
        return SelectedIconSize;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: outlinedChipColors-5tl4gsc, reason: not valid java name */
    public final ChipColors m1015outlinedChipColors5tl4gsc(long j10, long j11, long j12, long j13, long j14, long j15, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(-1763922662);
        long jM1033getSurface0d7_KjU = (i11 & 1) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1033getSurface0d7_KjU() : j10;
        long jM1830copywmQWz5c$default = (i11 & 2) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jM1830copywmQWz5c$default2 = (i11 & 4) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        ChipColors chipColorsM1009chipColors5tl4gsc = m1009chipColors5tl4gsc(jM1033getSurface0d7_KjU, jM1830copywmQWz5c$default, jM1830copywmQWz5c$default2, (i11 & 8) != 0 ? jM1033getSurface0d7_KjU : j13, (i11 & 16) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j14, (i11 & 32) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default2, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15, composer, i10 & 4194302, 0);
        composer.endReplaceableGroup();
        return chipColorsM1009chipColors5tl4gsc;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: outlinedFilterChipColors-J08w3-E, reason: not valid java name */
    public final SelectableChipColors m1016outlinedFilterChipColorsJ08w3E(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(346878099);
        long jM1033getSurface0d7_KjU = (i11 & 1) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1033getSurface0d7_KjU() : j10;
        long jM1830copywmQWz5c$default = (i11 & 2) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jM1830copywmQWz5c$default2 = (i11 & 4) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        DefaultSelectableChipColors defaultSelectableChipColors = new DefaultSelectableChipColors(jM1033getSurface0d7_KjU, jM1830copywmQWz5c$default, jM1830copywmQWz5c$default2, (i11 & 8) != 0 ? jM1033getSurface0d7_KjU : j13, (i11 & 16) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j14, (i11 & 32) != 0 ? Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default2, ContentAlpha.INSTANCE.getDisabled(composer, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15, (i11 & 64) != 0 ? ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jM1033getSurface0d7_KjU) : j16, (i11 & 128) != 0 ? ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jM1830copywmQWz5c$default) : j17, (i11 & 256) != 0 ? ColorKt.m1877compositeOverOWjLjI(Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jM1830copywmQWz5c$default2) : j18, null);
        composer.endReplaceableGroup();
        return defaultSelectableChipColors;
    }
}
