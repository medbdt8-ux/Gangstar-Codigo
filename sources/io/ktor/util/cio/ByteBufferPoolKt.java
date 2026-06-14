package io.ktor.util.cio;

import androidx.core.view.InputDeviceCompat;
import io.ktor.utils.io.pool.ObjectPool;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteBufferPoolKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ObjectPool f69848a = new wa.a(2048, InputDeviceCompat.SOURCE_TOUCHSCREEN);

    @NotNull
    public static final ObjectPool getKtorDefaultPool() {
        return f69848a;
    }
}
