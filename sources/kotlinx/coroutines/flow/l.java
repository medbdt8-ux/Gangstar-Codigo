package kotlinx.coroutines.flow;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface l extends q, f {
    @Override // kotlinx.coroutines.flow.q, kotlinx.coroutines.flow.e
    @Nullable
    /* synthetic */ Object collect(@NotNull f fVar, @NotNull jc.c cVar);

    @Nullable
    Object emit(Object obj, @NotNull jc.c<? super kotlin.m> cVar);

    @Override // kotlinx.coroutines.flow.q
    @NotNull
    /* synthetic */ List getReplayCache();

    @NotNull
    u getSubscriptionCount();

    void resetReplayCache();

    boolean tryEmit(Object obj);
}
