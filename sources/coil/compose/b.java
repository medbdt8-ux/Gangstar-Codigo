package coil.compose;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface b extends BoxScope {
    @NotNull
    Alignment getAlignment();

    float getAlpha();

    @Nullable
    ColorFilter getColorFilter();

    @Nullable
    String getContentDescription();

    @NotNull
    ContentScale getContentScale();

    @NotNull
    AsyncImagePainter getPainter();
}
