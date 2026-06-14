package io.ktor.utils.io.pool;

import io.ktor.utils.io.pool.ObjectPool;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b implements ObjectPool {
    @Override // io.ktor.utils.io.pool.ObjectPool
    @NotNull
    public abstract /* synthetic */ Object borrow();

    @Override // io.ktor.utils.io.pool.ObjectPool, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.close(this);
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public void dispose() {
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public int getCapacity() {
        return 0;
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public void recycle(@NotNull Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }
}
