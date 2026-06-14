package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class u extends AbstractCoroutine implements Deferred {
    public u(@NotNull CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    static /* synthetic */ Object S(u uVar, jc.c cVar) throws Throwable {
        Object objC = uVar.c(cVar);
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        return objC;
    }

    @Override // kotlinx.coroutines.Deferred
    @Nullable
    public Object await(@NotNull jc.c<Object> cVar) {
        return S(this, cVar);
    }

    @Override // kotlinx.coroutines.Deferred
    public Object getCompleted() {
        return getCompletedInternal$kotlinx_coroutines_core();
    }

    @Override // kotlinx.coroutines.Deferred
    @NotNull
    public kotlinx.coroutines.selects.d getOnAwait() {
        kotlinx.coroutines.selects.d dVarN = n();
        Intrinsics.checkNotNull(dVarN, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.DeferredCoroutine>");
        return dVarN;
    }
}
