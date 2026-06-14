package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class l extends JobSupport implements CompletableDeferred {
    public l(@Nullable Job job) {
        super(true);
        s(job);
    }

    @Override // kotlinx.coroutines.CompletableDeferred, kotlinx.coroutines.Deferred
    @Nullable
    public Object await(@NotNull jc.c<Object> cVar) throws Throwable {
        Object objC = c(cVar);
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        return objC;
    }

    @Override // kotlinx.coroutines.CompletableDeferred
    public boolean complete(Object obj) {
        return makeCompleting$kotlinx_coroutines_core(obj);
    }

    @Override // kotlinx.coroutines.CompletableDeferred
    public boolean completeExceptionally(@NotNull Throwable th) {
        return makeCompleting$kotlinx_coroutines_core(new m(th, false, 2, null));
    }

    @Override // kotlinx.coroutines.CompletableDeferred, kotlinx.coroutines.Deferred
    public Object getCompleted() {
        return getCompletedInternal$kotlinx_coroutines_core();
    }

    @Override // kotlinx.coroutines.CompletableDeferred, kotlinx.coroutines.Deferred
    @NotNull
    public kotlinx.coroutines.selects.d getOnAwait() {
        kotlinx.coroutines.selects.d dVarN = n();
        Intrinsics.checkNotNull(dVarN, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.CompletableDeferredImpl>");
        return dVarN;
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }
}
