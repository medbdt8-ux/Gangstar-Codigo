package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CoroutineScopeKt {
    @NotNull
    public static final s CoroutineScope(@NotNull CoroutineContext coroutineContext) {
        if (coroutineContext.get(Job.Q8) == null) {
            coroutineContext = coroutineContext.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
        }
        return new kotlinx.coroutines.internal.c(coroutineContext);
    }

    @NotNull
    public static final s MainScope() {
        return new kotlinx.coroutines.internal.c(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    }

    public static final void cancel(@NotNull s sVar, @Nullable CancellationException cancellationException) {
        Job job = (Job) sVar.getCoroutineContext().get(Job.Q8);
        if (job != null) {
            job.cancel(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + sVar).toString());
    }

    public static /* synthetic */ void cancel$default(s sVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        cancel(sVar, cancellationException);
    }

    @Nullable
    public static final <R> Object coroutineScope(@NotNull oc.p pVar, @NotNull jc.c<? super R> cVar) {
        kotlinx.coroutines.internal.s sVar = new kotlinx.coroutines.internal.s(cVar.getContext(), cVar);
        Object objStartUndispatchedOrReturn = UndispatchedKt.startUndispatchedOrReturn(sVar, sVar, pVar);
        if (objStartUndispatchedOrReturn == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return objStartUndispatchedOrReturn;
    }

    @Nullable
    public static final Object currentCoroutineContext(@NotNull jc.c<? super CoroutineContext> cVar) {
        return cVar.getContext();
    }

    public static final void ensureActive(@NotNull s sVar) {
        JobKt.ensureActive(sVar.getCoroutineContext());
    }

    public static final boolean isActive(@NotNull s sVar) {
        Job job = (Job) sVar.getCoroutineContext().get(Job.Q8);
        if (job != null) {
            return job.isActive();
        }
        return true;
    }

    public static /* synthetic */ void isActive$annotations(s sVar) {
    }

    @NotNull
    public static final s plus(@NotNull s sVar, @NotNull CoroutineContext coroutineContext) {
        return new kotlinx.coroutines.internal.c(sVar.getCoroutineContext().plus(coroutineContext));
    }

    public static /* synthetic */ void cancel$default(s sVar, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        cancel(sVar, str, th);
    }

    public static final void cancel(@NotNull s sVar, @NotNull String str, @Nullable Throwable th) {
        cancel(sVar, ExceptionsKt.CancellationException(str, th));
    }
}
