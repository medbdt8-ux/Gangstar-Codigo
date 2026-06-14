package kotlinx.coroutines;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class BuildersKt__Builders_commonKt {
    @NotNull
    public static final <T> Deferred async(@NotNull s sVar, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull oc.p pVar) {
        CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(sVar, coroutineContext);
        u p0Var = coroutineStart.isLazy() ? new p0(coroutineContextNewCoroutineContext, pVar) : new u(coroutineContextNewCoroutineContext, true);
        p0Var.start(coroutineStart, p0Var, pVar);
        return p0Var;
    }

    public static /* synthetic */ Deferred async$default(s sVar, CoroutineContext coroutineContext, CoroutineStart coroutineStart, oc.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.f78395a;
        }
        return BuildersKt.async(sVar, coroutineContext, coroutineStart, pVar);
    }

    @Nullable
    public static final <T> Object invoke(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull oc.p pVar, @NotNull jc.c<? super T> cVar) {
        return BuildersKt.withContext(coroutineDispatcher, pVar, cVar);
    }

    @NotNull
    public static final Job launch(@NotNull s sVar, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull oc.p pVar) {
        CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(sVar, coroutineContext);
        AbstractCoroutine q0Var = coroutineStart.isLazy() ? new q0(coroutineContextNewCoroutineContext, pVar) : new z0(coroutineContextNewCoroutineContext, true);
        q0Var.start(coroutineStart, q0Var, pVar);
        return q0Var;
    }

    public static /* synthetic */ Job launch$default(s sVar, CoroutineContext coroutineContext, CoroutineStart coroutineStart, oc.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.f78395a;
        }
        return BuildersKt.launch(sVar, coroutineContext, coroutineStart, pVar);
    }

    @Nullable
    public static final <T> Object withContext(@NotNull CoroutineContext coroutineContext, @NotNull oc.p pVar, @NotNull jc.c<? super T> cVar) {
        Object result$kotlinx_coroutines_core;
        CoroutineContext context = cVar.getContext();
        CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(context, coroutineContext);
        JobKt.ensureActive(coroutineContextNewCoroutineContext);
        if (coroutineContextNewCoroutineContext == context) {
            kotlinx.coroutines.internal.s sVar = new kotlinx.coroutines.internal.s(coroutineContextNewCoroutineContext, cVar);
            result$kotlinx_coroutines_core = UndispatchedKt.startUndispatchedOrReturn(sVar, sVar, pVar);
        } else {
            ContinuationInterceptor.a aVar = ContinuationInterceptor.O8;
            if (Intrinsics.areEqual(coroutineContextNewCoroutineContext.get(aVar), context.get(aVar))) {
                h1 h1Var = new h1(coroutineContextNewCoroutineContext, cVar);
                CoroutineContext context2 = h1Var.getContext();
                Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context2, null);
                try {
                    Object objStartUndispatchedOrReturn = UndispatchedKt.startUndispatchedOrReturn(h1Var, h1Var, pVar);
                    ThreadContextKt.restoreThreadContext(context2, objUpdateThreadContext);
                    result$kotlinx_coroutines_core = objStartUndispatchedOrReturn;
                } catch (Throwable th) {
                    ThreadContextKt.restoreThreadContext(context2, objUpdateThreadContext);
                    throw th;
                }
            } else {
                v vVar = new v(coroutineContextNewCoroutineContext, cVar);
                CancellableKt.startCoroutineCancellable(pVar, vVar, vVar);
                result$kotlinx_coroutines_core = vVar.getResult$kotlinx_coroutines_core();
            }
        }
        if (result$kotlinx_coroutines_core == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result$kotlinx_coroutines_core;
    }
}
