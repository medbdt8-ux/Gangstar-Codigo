package io.odeeo.internal.k2;

import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface g {
    @NotNull
    CoroutineDispatcher getDefault();

    @NotNull
    CoroutineDispatcher getIo();

    @NotNull
    CoroutineDispatcher getMain();

    @NotNull
    CoroutineDispatcher getMainImmediate();

    @NotNull
    CoroutineDispatcher getUnconfined();
}
