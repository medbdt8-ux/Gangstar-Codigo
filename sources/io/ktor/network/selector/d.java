package io.ktor.network.selector;

import java.io.Closeable;
import java.nio.channels.spi.SelectorProvider;
import kotlin.coroutines.CoroutineContext;
import kotlin.m;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d extends s, Closeable {
    @Override // kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();

    @NotNull
    SelectorProvider getProvider();

    void notifyClosed(@NotNull b bVar);

    @Nullable
    Object select(@NotNull b bVar, @NotNull SelectInterest selectInterest, @NotNull jc.c<? super m> cVar);
}
