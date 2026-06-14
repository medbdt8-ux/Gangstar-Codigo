package androidx.graphics.shapes;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface Measurer {
    float findCubicCutPoint(@NotNull Cubic cubic, float f10);

    float measureCubic(@NotNull Cubic cubic);
}
