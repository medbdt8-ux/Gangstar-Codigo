package io.ktor.client.plugins.observer;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ResponseObserverContextJvmKt {
    @Nullable
    public static final Object getResponseObserverContext(@NotNull jc.c<? super CoroutineContext> cVar) {
        wc.a aVar = (wc.a) cVar.getContext().get(wc.a.f83170f);
        return aVar != null ? aVar : EmptyCoroutineContext.f77715a;
    }
}
