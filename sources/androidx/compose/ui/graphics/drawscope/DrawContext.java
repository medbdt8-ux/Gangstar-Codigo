package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.Canvas;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface DrawContext {
    @NotNull
    Canvas getCanvas();

    /* JADX INFO: renamed from: getSize-NH-jbRc */
    long mo2250getSizeNHjbRc();

    @NotNull
    DrawTransform getTransform();

    /* JADX INFO: renamed from: setSize-uvyYCjk */
    void mo2251setSizeuvyYCjk(long j10);
}
