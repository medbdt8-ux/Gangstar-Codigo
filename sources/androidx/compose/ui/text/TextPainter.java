package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextPainter {

    @NotNull
    public static final TextPainter INSTANCE = new TextPainter();

    private TextPainter() {
    }

    public final void paint(@NotNull Canvas canvas, @NotNull TextLayoutResult textLayoutResult) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        boolean z10 = textLayoutResult.getHasVisualOverflow() && TextOverflow.m3999equalsimpl0(textLayoutResult.getLayoutInput().m3695getOverflowgIe3tQ8(), TextOverflow.Companion.m4006getClipgIe3tQ8());
        if (z10) {
            Rect rectM1635Recttz77jQw = RectKt.m1635Recttz77jQw(Offset.Companion.m1611getZeroF1C5BW0(), SizeKt.Size(IntSize.m4225getWidthimpl(textLayoutResult.m3699getSizeYbymL2g()), IntSize.m4224getHeightimpl(textLayoutResult.m3699getSizeYbymL2g())));
            canvas.save();
            Canvas.m1804clipRectmtrdDE$default(canvas, rectM1635Recttz77jQw, 0, 2, null);
        }
        try {
            Brush brush = textLayoutResult.getLayoutInput().getStyle().getBrush();
            if (brush != null) {
                textLayoutResult.getMultiParagraph().paint(canvas, brush, textLayoutResult.getLayoutInput().getStyle().getShadow(), textLayoutResult.getLayoutInput().getStyle().getTextDecoration());
            } else {
                textLayoutResult.getMultiParagraph().m3630paintRPmYEkk(canvas, textLayoutResult.getLayoutInput().getStyle().m3729getColor0d7_KjU(), textLayoutResult.getLayoutInput().getStyle().getShadow(), textLayoutResult.getLayoutInput().getStyle().getTextDecoration());
            }
            if (z10) {
                canvas.restore();
            }
        } catch (Throwable th) {
            if (z10) {
                canvas.restore();
            }
            throw th;
        }
    }
}
