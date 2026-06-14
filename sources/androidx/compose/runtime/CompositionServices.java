package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface CompositionServices {
    @Nullable
    <T> T getCompositionService(@NotNull CompositionServiceKey<T> compositionServiceKey);
}
