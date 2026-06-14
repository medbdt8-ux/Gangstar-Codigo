package kotlinx.coroutines.flow;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface m extends u, l {
    @Override // kotlinx.coroutines.flow.u, kotlinx.coroutines.flow.q, kotlinx.coroutines.flow.e
    @Nullable
    /* synthetic */ Object collect(@NotNull f fVar, @NotNull jc.c cVar);

    boolean compareAndSet(Object obj, Object obj2);

    @Nullable
    /* synthetic */ Object emit(Object obj, @NotNull jc.c cVar);

    @Override // kotlinx.coroutines.flow.u, kotlinx.coroutines.flow.q
    @NotNull
    /* synthetic */ List getReplayCache();

    @Override // kotlinx.coroutines.flow.l
    @NotNull
    /* synthetic */ u getSubscriptionCount();

    @Override // kotlinx.coroutines.flow.u
    Object getValue();

    /* synthetic */ void resetReplayCache();

    void setValue(Object obj);

    /* synthetic */ boolean tryEmit(Object obj);
}
