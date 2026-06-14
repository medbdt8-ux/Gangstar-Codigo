package com.moloco.sdk.internal.scheduling;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    @NotNull
    CoroutineContext getDefault();

    @NotNull
    CoroutineContext getIo();

    @NotNull
    CoroutineContext getMain();

    @NotNull
    CoroutineContext getMainImmediate();

    @NotNull
    CoroutineContext getUnconfined();
}
