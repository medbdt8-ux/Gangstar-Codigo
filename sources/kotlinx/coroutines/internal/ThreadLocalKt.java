package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ThreadLocalKt {
    @NotNull
    public static final <T> ThreadLocal<T> commonThreadLocal(@NotNull u uVar) {
        return new ThreadLocal<>();
    }
}
