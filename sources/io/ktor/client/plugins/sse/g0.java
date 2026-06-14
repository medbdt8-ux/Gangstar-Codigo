package io.ktor.client.plugins.sse;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface g0 extends kotlinx.coroutines.s {
    @Override // kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();

    @NotNull
    kotlinx.coroutines.flow.e getIncoming();
}
