package androidx.compose.ui.text.style;

import androidx.compose.ui.text.SpanStyleKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextIndentKt {
    @NotNull
    public static final TextIndent lerp(@NotNull TextIndent start, @NotNull TextIndent stop, float f10) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(stop, "stop");
        return new TextIndent(SpanStyleKt.m3691lerpTextUnitInheritableC3pnCVY(start.m3994getFirstLineXSAIIZE(), stop.m3994getFirstLineXSAIIZE(), f10), SpanStyleKt.m3691lerpTextUnitInheritableC3pnCVY(start.m3995getRestLineXSAIIZE(), stop.m3995getRestLineXSAIIZE(), f10), null);
    }
}
