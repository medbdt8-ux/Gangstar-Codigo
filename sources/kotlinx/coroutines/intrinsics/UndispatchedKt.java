package kotlinx.coroutines.intrinsics;

import jc.c;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.internal.s;
import kotlinx.coroutines.m;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UndispatchedKt {
    private static final Void a(s sVar, DispatchException dispatchException) throws Throwable {
        sVar.makeCompleting$kotlinx_coroutines_core(new m(dispatchException.getCause(), false, 2, null));
        throw dispatchException.getCause();
    }

    private static final boolean b(s sVar, Throwable th) {
        return ((th instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th).f78452a == sVar) ? false : true;
    }

    private static final Object c(s sVar, boolean z10, Object obj, p pVar) throws Throwable {
        Object mVar;
        try {
            mVar = !(pVar instanceof BaseContinuationImpl) ? a.wrapWithContinuationImpl(pVar, obj, sVar) : ((p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(obj, sVar);
        } catch (DispatchException e10) {
            a(sVar, e10);
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            mVar = new m(th, false, 2, null);
        }
        if (mVar == a.getCOROUTINE_SUSPENDED()) {
            return a.getCOROUTINE_SUSPENDED();
        }
        Object objMakeCompletingOnce$kotlinx_coroutines_core = sVar.makeCompletingOnce$kotlinx_coroutines_core(mVar);
        if (objMakeCompletingOnce$kotlinx_coroutines_core == JobSupportKt.f78445b) {
            return a.getCOROUTINE_SUSPENDED();
        }
        sVar.afterCompletionUndispatched();
        if (!(objMakeCompletingOnce$kotlinx_coroutines_core instanceof m)) {
            return JobSupportKt.unboxState(objMakeCompletingOnce$kotlinx_coroutines_core);
        }
        if (z10 || b(sVar, ((m) objMakeCompletingOnce$kotlinx_coroutines_core).f79006a)) {
            throw ((m) objMakeCompletingOnce$kotlinx_coroutines_core).f79006a;
        }
        if (mVar instanceof m) {
            throw ((m) mVar).f79006a;
        }
        return mVar;
    }

    public static final <R, T> void startCoroutineUndispatched(@NotNull p pVar, R r10, @NotNull c<? super T> cVar) {
        c cVarProbeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(cVar);
        try {
            CoroutineContext context = cVarProbeCoroutineCreated.getContext();
            Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, null);
            try {
                DebugProbesKt.probeCoroutineResumed(cVarProbeCoroutineCreated);
                Object objWrapWithContinuationImpl = !(pVar instanceof BaseContinuationImpl) ? a.wrapWithContinuationImpl(pVar, r10, cVarProbeCoroutineCreated) : ((p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(r10, cVarProbeCoroutineCreated);
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
                if (objWrapWithContinuationImpl != a.getCOROUTINE_SUSPENDED()) {
                    cVarProbeCoroutineCreated.resumeWith(Result.m8231constructorimpl(objWrapWithContinuationImpl));
                }
            } catch (Throwable th) {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).getCause();
            }
            Result.a aVar = Result.f77513a;
            cVarProbeCoroutineCreated.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(th)));
        }
    }

    @Nullable
    public static final <T, R> Object startUndispatchedOrReturn(@NotNull s sVar, R r10, @NotNull p pVar) {
        return c(sVar, true, r10, pVar);
    }

    @Nullable
    public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(@NotNull s sVar, R r10, @NotNull p pVar) {
        return c(sVar, false, r10, pVar);
    }
}
