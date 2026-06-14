package androidx.compose.ui.graphics;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ShadowKt {
    @Stable
    @NotNull
    public static final Shadow lerp(@NotNull Shadow start, @NotNull Shadow stop, float f10) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(stop, "stop");
        return new Shadow(ColorKt.m1883lerpjxsXWHM(start.m2115getColor0d7_KjU(), stop.m2115getColor0d7_KjU(), f10), OffsetKt.m1618lerpWko1d7g(start.m2116getOffsetF1C5BW0(), stop.m2116getOffsetF1C5BW0(), f10), MathHelpersKt.lerp(start.getBlurRadius(), stop.getBlurRadius(), f10), null);
    }
}
