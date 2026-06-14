package androidx.compose.material;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ReadOnlyComposable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ColorsKt {

    @NotNull
    private static final ProvidableCompositionLocal<Colors> LocalColors = CompositionLocalKt.staticCompositionLocalOf(new a() { // from class: androidx.compose.material.ColorsKt$LocalColors$1
        @Override // oc.a
        @NotNull
        public final Colors invoke() {
            return ColorsKt.m1050lightColors2qZNXz8((4095 & 1) != 0 ? ColorKt.Color(4284612846L) : 0L, (4095 & 2) != 0 ? ColorKt.Color(4281794739L) : 0L, (4095 & 4) != 0 ? ColorKt.Color(4278442694L) : 0L, (4095 & 8) != 0 ? ColorKt.Color(4278290310L) : 0L, (4095 & 16) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L, (4095 & 32) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L, (4095 & 64) != 0 ? ColorKt.Color(4289724448L) : 0L, (4095 & 128) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L, (4095 & 256) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (4095 & 512) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (4095 & 1024) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (4095 & 2048) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L);
        }
    });

    /* JADX INFO: renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m1046contentColorFor4WTKRHQ(@NotNull Colors contentColorFor, long j10) {
        Intrinsics.checkNotNullParameter(contentColorFor, "$this$contentColorFor");
        return Color.m1832equalsimpl0(j10, contentColorFor.m1029getPrimary0d7_KjU()) ? contentColorFor.m1026getOnPrimary0d7_KjU() : Color.m1832equalsimpl0(j10, contentColorFor.m1030getPrimaryVariant0d7_KjU()) ? contentColorFor.m1026getOnPrimary0d7_KjU() : Color.m1832equalsimpl0(j10, contentColorFor.m1031getSecondary0d7_KjU()) ? contentColorFor.m1027getOnSecondary0d7_KjU() : Color.m1832equalsimpl0(j10, contentColorFor.m1032getSecondaryVariant0d7_KjU()) ? contentColorFor.m1027getOnSecondary0d7_KjU() : Color.m1832equalsimpl0(j10, contentColorFor.m1022getBackground0d7_KjU()) ? contentColorFor.m1024getOnBackground0d7_KjU() : Color.m1832equalsimpl0(j10, contentColorFor.m1033getSurface0d7_KjU()) ? contentColorFor.m1028getOnSurface0d7_KjU() : Color.m1832equalsimpl0(j10, contentColorFor.m1023getError0d7_KjU()) ? contentColorFor.m1025getOnError0d7_KjU() : Color.Companion.m1867getUnspecified0d7_KjU();
    }

    @Composable
    @ReadOnlyComposable
    /* JADX INFO: renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m1047contentColorForek8zF_U(long j10, @Nullable Composer composer, int i10) {
        long jM1046contentColorFor4WTKRHQ = m1046contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColors(composer, 6), j10);
        return jM1046contentColorFor4WTKRHQ != Color.Companion.m1867getUnspecified0d7_KjU() ? jM1046contentColorFor4WTKRHQ : ((Color) composer.consume(ContentColorKt.getLocalContentColor())).m1841unboximpl();
    }

    @NotNull
    /* JADX INFO: renamed from: darkColors-2qZNXz8, reason: not valid java name */
    public static final Colors m1048darkColors2qZNXz8(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new Colors(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, false, null);
    }

    /* JADX INFO: renamed from: darkColors-2qZNXz8$default, reason: not valid java name */
    public static /* synthetic */ Colors m1049darkColors2qZNXz8$default(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, int i10, Object obj) {
        long jColor = (i10 & 1) != 0 ? ColorKt.Color(4290479868L) : j10;
        long jColor2 = (i10 & 2) != 0 ? ColorKt.Color(4281794739L) : j11;
        long jColor3 = (i10 & 4) != 0 ? ColorKt.Color(4278442694L) : j12;
        return m1048darkColors2qZNXz8(jColor, jColor2, jColor3, (i10 & 8) != 0 ? jColor3 : j13, (i10 & 16) != 0 ? ColorKt.Color(4279374354L) : j14, (i10 & 32) != 0 ? ColorKt.Color(4279374354L) : j15, (i10 & 64) != 0 ? ColorKt.Color(4291782265L) : j16, (i10 & 128) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : j17, (i10 & 256) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : j18, (i10 & 512) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : j19, (i10 & 1024) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : j20, (i10 & 2048) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : j21);
    }

    @NotNull
    public static final ProvidableCompositionLocal<Colors> getLocalColors() {
        return LocalColors;
    }

    public static final long getPrimarySurface(@NotNull Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return colors.isLight() ? colors.m1029getPrimary0d7_KjU() : colors.m1033getSurface0d7_KjU();
    }

    @NotNull
    /* JADX INFO: renamed from: lightColors-2qZNXz8, reason: not valid java name */
    public static final Colors m1050lightColors2qZNXz8(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new Colors(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, true, null);
    }

    public static final void updateColorsFrom(@NotNull Colors colors, @NotNull Colors other) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        colors.m1041setPrimary8_81llA$material_release(other.m1029getPrimary0d7_KjU());
        colors.m1042setPrimaryVariant8_81llA$material_release(other.m1030getPrimaryVariant0d7_KjU());
        colors.m1043setSecondary8_81llA$material_release(other.m1031getSecondary0d7_KjU());
        colors.m1044setSecondaryVariant8_81llA$material_release(other.m1032getSecondaryVariant0d7_KjU());
        colors.m1034setBackground8_81llA$material_release(other.m1022getBackground0d7_KjU());
        colors.m1045setSurface8_81llA$material_release(other.m1033getSurface0d7_KjU());
        colors.m1035setError8_81llA$material_release(other.m1023getError0d7_KjU());
        colors.m1038setOnPrimary8_81llA$material_release(other.m1026getOnPrimary0d7_KjU());
        colors.m1039setOnSecondary8_81llA$material_release(other.m1027getOnSecondary0d7_KjU());
        colors.m1036setOnBackground8_81llA$material_release(other.m1024getOnBackground0d7_KjU());
        colors.m1040setOnSurface8_81llA$material_release(other.m1028getOnSurface0d7_KjU());
        colors.m1037setOnError8_81llA$material_release(other.m1025getOnError0d7_KjU());
        colors.setLight$material_release(other.isLight());
    }
}
