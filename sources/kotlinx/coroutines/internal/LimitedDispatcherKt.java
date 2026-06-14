package kotlinx.coroutines.internal;

import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class LimitedDispatcherKt {
    public static final void checkParallelism(int i10) {
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i10).toString());
    }

    @NotNull
    public static final CoroutineDispatcher namedOrThis(@NotNull CoroutineDispatcher coroutineDispatcher, @Nullable String str) {
        return str != null ? new p(coroutineDispatcher, str) : coroutineDispatcher;
    }
}
