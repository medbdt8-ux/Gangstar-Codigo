package io.ktor.network.util;

import io.ktor.utils.io.pool.ObjectPool;
import org.jetbrains.annotations.NotNull;
import wa.b;

/* JADX INFO: loaded from: classes10.dex */
public final class PoolsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ObjectPool f69778a = new b(4096, 4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ObjectPool f69779b = new b(2048, 65535);

    @NotNull
    public static final ObjectPool getDefaultByteBufferPool() {
        return f69778a;
    }

    @NotNull
    public static final ObjectPool getDefaultDatagramByteBufferPool() {
        return f69779b;
    }
}
