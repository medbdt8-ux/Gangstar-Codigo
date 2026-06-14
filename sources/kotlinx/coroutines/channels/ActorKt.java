package kotlinx.coroutines.channels;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ActorKt {
    @NotNull
    public static final <E> SendChannel actor(@NotNull s sVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull CoroutineStart coroutineStart, @Nullable oc.l lVar, @NotNull oc.p pVar) {
        CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(sVar, coroutineContext);
        Channel channelChannel$default = ChannelKt.Channel$default(i10, null, null, 6, null);
        g lazyActorCoroutine = coroutineStart.isLazy() ? new LazyActorCoroutine(coroutineContextNewCoroutineContext, channelChannel$default, pVar) : new a(coroutineContextNewCoroutineContext, channelChannel$default, true);
        if (lVar != null) {
            lazyActorCoroutine.invokeOnCompletion(lVar);
        }
        lazyActorCoroutine.start(coroutineStart, lazyActorCoroutine, pVar);
        return lazyActorCoroutine;
    }

    public static /* synthetic */ SendChannel actor$default(s sVar, CoroutineContext coroutineContext, int i10, CoroutineStart coroutineStart, oc.l lVar, oc.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            coroutineStart = CoroutineStart.f78395a;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        if ((i11 & 8) != 0) {
            lVar = null;
        }
        return actor(sVar, coroutineContext2, i12, coroutineStart2, lVar, pVar);
    }
}
