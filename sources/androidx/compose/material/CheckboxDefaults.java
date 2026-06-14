package androidx.compose.material;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class CheckboxDefaults {
    public static final int $stable = 0;

    @NotNull
    public static final CheckboxDefaults INSTANCE = new CheckboxDefaults();

    private CheckboxDefaults() {
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: colors-zjMxDiM, reason: not valid java name */
    public final CheckboxColors m993colorszjMxDiM(long j10, long j11, long j12, long j13, long j14, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(469524104);
        long jM1031getSecondary0d7_KjU = (i11 & 1) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1031getSecondary0d7_KjU() : j10;
        long jM1830copywmQWz5c$default = (i11 & 2) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jM1033getSurface0d7_KjU = (i11 & 4) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1033getSurface0d7_KjU() : j12;
        long jM1830copywmQWz5c$default2 = (i11 & 8) != 0 ? Color.m1830copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(composer, 6).m1028getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        long jM1830copywmQWz5c$default3 = (i11 & 16) != 0 ? Color.m1830copywmQWz5c$default(jM1031getSecondary0d7_KjU, ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j14;
        Object[] objArr = {Color.m1821boximpl(jM1031getSecondary0d7_KjU), Color.m1821boximpl(jM1830copywmQWz5c$default), Color.m1821boximpl(jM1033getSurface0d7_KjU), Color.m1821boximpl(jM1830copywmQWz5c$default2), Color.m1821boximpl(jM1830copywmQWz5c$default3)};
        composer.startReplaceableGroup(-568225417);
        boolean zChanged = false;
        for (int i12 = 0; i12 < 5; i12++) {
            zChanged |= composer.changed(objArr[i12]);
        }
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new DefaultCheckboxColors(jM1033getSurface0d7_KjU, Color.m1830copywmQWz5c$default(jM1033getSurface0d7_KjU, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), jM1031getSecondary0d7_KjU, Color.m1830copywmQWz5c$default(jM1031getSecondary0d7_KjU, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), jM1830copywmQWz5c$default2, Color.m1830copywmQWz5c$default(jM1830copywmQWz5c$default2, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), jM1830copywmQWz5c$default3, jM1031getSecondary0d7_KjU, jM1830copywmQWz5c$default, jM1830copywmQWz5c$default2, jM1830copywmQWz5c$default3, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        DefaultCheckboxColors defaultCheckboxColors = (DefaultCheckboxColors) objRememberedValue;
        composer.endReplaceableGroup();
        return defaultCheckboxColors;
    }
}
