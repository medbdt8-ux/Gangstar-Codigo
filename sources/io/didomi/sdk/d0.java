package io.didomi.sdk;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d0 f65518a = new d0();

    private d0() {
    }

    private final boolean c(String str) {
        return new Regex("^#([0-9a-f]{6}|[0-9a-f]{3})$", RegexOption.f78253a).matches(str);
    }

    @NotNull
    public final String a(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        return (c(color) && ColorUtils.calculateContrast(b(color), ViewCompat.MEASURED_STATE_MASK) < 4.5d) ? "#ffffff" : "#000000";
    }

    @ColorInt
    public final int b(@NotNull String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            return Color.parseColor(new Regex("#[0-9a-f][0-9a-f][0-9a-f]", RegexOption.f78253a).matches(colorString) ? new Regex("#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])").replace(colorString, "#$1$1$2$2$3$3") : c(colorString) ? colorString : "#05687b");
        } catch (Exception e10) {
            Log.e("Error parsing color " + colorString, e10);
            return Color.parseColor("#05687b");
        }
    }
}
