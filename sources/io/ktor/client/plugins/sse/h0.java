package io.ktor.client.plugins.sse;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface h0 extends kotlinx.coroutines.s {
    @Override // kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();

    @NotNull
    oc.p getDeserializer();

    @NotNull
    kotlinx.coroutines.flow.e getIncoming();
}
