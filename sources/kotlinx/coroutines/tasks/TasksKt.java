package kotlinx.coroutines.tasks;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.m;
import kotlin.sequences.f;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.ChildJob;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.d;
import kotlinx.coroutines.tasks.TasksKt;
import kotlinx.coroutines.z;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TasksKt {

    public static final class a implements Deferred {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ CompletableDeferred f79142a;

        a(CompletableDeferred completableDeferred) {
            this.f79142a = completableDeferred;
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public ChildHandle attachChild(ChildJob childJob) {
            return this.f79142a.attachChild(childJob);
        }

        @Override // kotlinx.coroutines.Deferred
        public Object await(jc.c<Object> cVar) {
            return this.f79142a.await(cVar);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public /* synthetic */ void cancel() {
            this.f79142a.cancel();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <R> R fold(R r10, p pVar) {
            return (R) this.f79142a.fold(r10, pVar);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <E extends CoroutineContext.Element> E get(CoroutineContext.a aVar) {
            return (E) this.f79142a.get(aVar);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public CancellationException getCancellationException() {
            return this.f79142a.getCancellationException();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public f getChildren() {
            return this.f79142a.getChildren();
        }

        @Override // kotlinx.coroutines.Deferred
        public Object getCompleted() {
            return this.f79142a.getCompleted();
        }

        @Override // kotlinx.coroutines.Deferred
        public Throwable getCompletionExceptionOrNull() {
            return this.f79142a.getCompletionExceptionOrNull();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element
        public CoroutineContext.a getKey() {
            return this.f79142a.getKey();
        }

        @Override // kotlinx.coroutines.Deferred
        public d getOnAwait() {
            return this.f79142a.getOnAwait();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public kotlinx.coroutines.selects.b getOnJoin() {
            return this.f79142a.getOnJoin();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public Job getParent() {
            return this.f79142a.getParent();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public z invokeOnCompletion(l lVar) {
            return this.f79142a.invokeOnCompletion(lVar);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job, kotlinx.coroutines.ChildJob, kotlinx.coroutines.ParentJob
        public boolean isActive() {
            return this.f79142a.isActive();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public boolean isCancelled() {
            return this.f79142a.isCancelled();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public boolean isCompleted() {
            return this.f79142a.isCompleted();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public Object join(jc.c<? super m> cVar) {
            return this.f79142a.join(cVar);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext minusKey(CoroutineContext.a aVar) {
            return this.f79142a.minusKey(aVar);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext plus(CoroutineContext coroutineContext) {
            return this.f79142a.plus(coroutineContext);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public boolean start() {
            return this.f79142a.start();
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public void cancel(CancellationException cancellationException) {
            this.f79142a.cancel(cancellationException);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public z invokeOnCompletion(boolean z10, boolean z11, l lVar) {
            return this.f79142a.invokeOnCompletion(z10, z11, lVar);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public Job plus(Job job) {
            return this.f79142a.plus(job);
        }

        @Override // kotlinx.coroutines.Deferred, kotlinx.coroutines.Job
        public /* synthetic */ boolean cancel(Throwable th) {
            return this.f79142a.cancel(th);
        }
    }

    static final class b implements OnCompleteListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f79143a;

        b(CancellableContinuation cancellableContinuation) {
            this.f79143a = cancellableContinuation;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<Object> task) {
            Exception exception = task.getException();
            if (exception != null) {
                CancellableContinuation cancellableContinuation = this.f79143a;
                Result.a aVar = Result.f77513a;
                cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(exception)));
            } else {
                if (task.isCanceled()) {
                    CancellableContinuation.DefaultImpls.cancel$default(this.f79143a, null, 1, null);
                    return;
                }
                CancellableContinuation cancellableContinuation2 = this.f79143a;
                Result.a aVar2 = Result.f77513a;
                cancellableContinuation2.resumeWith(Result.m8231constructorimpl(task.getResult()));
            }
        }
    }

    static final class c implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CancellationTokenSource f79144a;

        c(CancellationTokenSource cancellationTokenSource) {
            this.f79144a = cancellationTokenSource;
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return m.f77947a;
        }

        public final void invoke(Throwable th) {
            this.f79144a.cancel();
        }
    }

    @NotNull
    public static final <T> Deferred asDeferred(@NotNull Task<T> task) {
        return d(task, null);
    }

    @NotNull
    public static final <T> Task<T> asTask(@NotNull final Deferred deferred) {
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        deferred.invokeOnCompletion(new l() { // from class: xc.c
            @Override // oc.l
            public final Object invoke(Object obj) {
                return TasksKt.g(cancellationTokenSource, deferred, taskCompletionSource, (Throwable) obj);
            }
        });
        return taskCompletionSource.getTask();
    }

    @Nullable
    public static final <T> Object await(@NotNull Task<T> task, @NotNull jc.c<? super T> cVar) {
        return h(task, null, cVar);
    }

    private static final Deferred d(Task task, final CancellationTokenSource cancellationTokenSource) {
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception != null) {
                completableDeferredCompletableDeferred$default.completeExceptionally(exception);
            } else if (task.isCanceled()) {
                Job.DefaultImpls.cancel$default((Job) completableDeferredCompletableDeferred$default, (CancellationException) null, 1, (Object) null);
            } else {
                completableDeferredCompletableDeferred$default.complete(task.getResult());
            }
        } else {
            task.addOnCompleteListener(kotlinx.coroutines.tasks.a.f79145a, new OnCompleteListener() { // from class: xc.a
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    TasksKt.e(completableDeferredCompletableDeferred$default, task2);
                }
            });
        }
        if (cancellationTokenSource != null) {
            completableDeferredCompletableDeferred$default.invokeOnCompletion(new l() { // from class: xc.b
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return TasksKt.f(cancellationTokenSource, (Throwable) obj);
                }
            });
        }
        return new a(completableDeferredCompletableDeferred$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(CompletableDeferred completableDeferred, Task task) {
        Exception exception = task.getException();
        if (exception != null) {
            completableDeferred.completeExceptionally(exception);
        } else if (task.isCanceled()) {
            Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
        } else {
            completableDeferred.complete(task.getResult());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m f(CancellationTokenSource cancellationTokenSource, Throwable th) {
        cancellationTokenSource.cancel();
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m g(CancellationTokenSource cancellationTokenSource, Deferred deferred, TaskCompletionSource taskCompletionSource, Throwable th) {
        if (th instanceof CancellationException) {
            cancellationTokenSource.cancel();
            return m.f77947a;
        }
        Throwable completionExceptionOrNull = deferred.getCompletionExceptionOrNull();
        if (completionExceptionOrNull == null) {
            taskCompletionSource.setResult(deferred.getCompleted());
        } else {
            Exception runtimeExecutionException = completionExceptionOrNull instanceof Exception ? (Exception) completionExceptionOrNull : null;
            if (runtimeExecutionException == null) {
                runtimeExecutionException = new RuntimeExecutionException(completionExceptionOrNull);
            }
            taskCompletionSource.setException(runtimeExecutionException);
        }
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(Task task, CancellationTokenSource cancellationTokenSource, jc.c cVar) throws Exception {
        if (!task.isComplete()) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
            cancellableContinuationImpl.initCancellability();
            task.addOnCompleteListener(kotlinx.coroutines.tasks.a.f79145a, new b(cancellableContinuationImpl));
            if (cancellationTokenSource != null) {
                cancellableContinuationImpl.invokeOnCancellation(new c(cancellationTokenSource));
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return result;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    @NotNull
    public static final <T> Deferred asDeferred(@NotNull Task<T> task, @NotNull CancellationTokenSource cancellationTokenSource) {
        return d(task, cancellationTokenSource);
    }

    @Nullable
    public static final <T> Object await(@NotNull Task<T> task, @NotNull CancellationTokenSource cancellationTokenSource, @NotNull jc.c<? super T> cVar) {
        return h(task, cancellationTokenSource, cVar);
    }
}
