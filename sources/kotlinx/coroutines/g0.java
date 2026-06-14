package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.internal.ConcurrentKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g0 extends f0 implements Delay {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f78907f;

    public g0(@NotNull Executor executor) {
        this.f78907f = executor;
        ConcurrentKt.removeFutureOnCancel(getExecutor());
    }

    private final void a(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        JobKt.cancel(coroutineContext, ExceptionsKt.CancellationException("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture b(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            a(coroutineContext, e10);
            return null;
        }
    }

    @Override // kotlinx.coroutines.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executor = getExecutor();
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.Delay
    @Nullable
    public Object delay(long j10, @NotNull jc.c<? super kotlin.m> cVar) {
        return Delay.DefaultImpls.delay(this, j10, cVar);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: dispatch */
    public void mo8874dispatch(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        Runnable runnableWrapTask;
        try {
            Executor executor = getExecutor();
            a aVar = AbstractTimeSourceKt.f78370a;
            if (aVar == null || (runnableWrapTask = aVar.wrapTask(runnable)) == null) {
                runnableWrapTask = runnable;
            }
            executor.execute(runnableWrapTask);
        } catch (RejectedExecutionException e10) {
            a aVar2 = AbstractTimeSourceKt.f78370a;
            if (aVar2 != null) {
                aVar2.unTrackTask();
            }
            a(coroutineContext, e10);
            Dispatchers.getIO().mo8874dispatch(coroutineContext, runnable);
        }
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof g0) && ((g0) obj).getExecutor() == getExecutor();
    }

    @Override // kotlinx.coroutines.f0
    @NotNull
    public Executor getExecutor() {
        return this.f78907f;
    }

    public int hashCode() {
        return System.identityHashCode(getExecutor());
    }

    @Override // kotlinx.coroutines.Delay
    @NotNull
    public z invokeOnTimeout(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        Executor executor = getExecutor();
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        ScheduledFuture scheduledFutureB = scheduledExecutorService != null ? b(scheduledExecutorService, runnable, coroutineContext, j10) : null;
        return scheduledFutureB != null ? new y(scheduledFutureB) : t.f79139k.invokeOnTimeout(j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo8875scheduleResumeAfterDelay(long j10, @NotNull CancellableContinuation cancellableContinuation) {
        Executor executor = getExecutor();
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        ScheduledFuture scheduledFutureB = scheduledExecutorService != null ? b(scheduledExecutorService, new y0(this, cancellableContinuation), cancellableContinuation.getContext(), j10) : null;
        if (scheduledFutureB != null) {
            CancellableContinuationKt.invokeOnCancellation(cancellableContinuation, new e(scheduledFutureB));
        } else {
            t.f79139k.mo8875scheduleResumeAfterDelay(j10, cancellableContinuation);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return getExecutor().toString();
    }
}
