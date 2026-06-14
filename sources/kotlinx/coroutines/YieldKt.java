package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class YieldKt {
    @Nullable
    public static final Object yield(@NotNull jc.c<? super kotlin.m> cVar) {
        Object coroutine_suspended;
        CoroutineContext context = cVar.getContext();
        JobKt.ensureActive(context);
        jc.c cVarIntercepted = kotlin.coroutines.intrinsics.a.intercepted(cVar);
        DispatchedContinuation dispatchedContinuation = cVarIntercepted instanceof DispatchedContinuation ? (DispatchedContinuation) cVarIntercepted : null;
        if (dispatchedContinuation == null) {
            coroutine_suspended = kotlin.m.f77947a;
        } else {
            if (DispatchedContinuationKt.safeIsDispatchNeeded(dispatchedContinuation.f78922e, context)) {
                dispatchedContinuation.dispatchYield$kotlinx_coroutines_core(context, kotlin.m.f77947a);
            } else {
                k1 k1Var = new k1();
                CoroutineContext coroutineContextPlus = context.plus(k1Var);
                kotlin.m mVar = kotlin.m.f77947a;
                dispatchedContinuation.dispatchYield$kotlinx_coroutines_core(coroutineContextPlus, mVar);
                coroutine_suspended = (!k1Var.f79002e || DispatchedContinuationKt.yieldUndispatched(dispatchedContinuation)) ? kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() : mVar;
            }
            coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? coroutine_suspended : kotlin.m.f77947a;
    }
}
