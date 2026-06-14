package bd;

import kotlinx.io.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface a extends b {
    @Override // bd.b
    /* synthetic */ byte getUnchecked(@NotNull Segment segment, int i10);

    @Nullable
    Segment next(@NotNull Segment segment);
}
