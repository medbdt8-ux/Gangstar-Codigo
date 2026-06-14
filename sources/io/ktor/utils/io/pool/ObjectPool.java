package io.ktor.utils.io.pool;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface ObjectPool extends AutoCloseable {

    public static final class DefaultImpls {
        public static <T> void close(@NotNull ObjectPool objectPool) {
            objectPool.dispose();
        }
    }

    @NotNull
    Object borrow();

    @Override // java.lang.AutoCloseable
    void close();

    void dispose();

    int getCapacity();

    void recycle(@NotNull Object obj);
}
