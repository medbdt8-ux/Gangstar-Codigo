package kotlinx.coroutines.future;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.function.BiFunction;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.future.FutureKt;
import kotlinx.coroutines.s;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FutureKt {

    static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CompletableFuture f78901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f78902b;

        a(CompletableFuture completableFuture, c cVar) {
            this.f78901a = completableFuture;
            this.f78902b = cVar;
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return m.f77947a;
        }

        public final void invoke(Throwable th) {
            this.f78901a.cancel(false);
            this.f78902b.cont = null;
        }
    }

    static final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Job f78903a;

        b(Job job) {
            this.f78903a = job;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(obj, (Throwable) obj2);
            return m.f77947a;
        }

        public final void invoke(Object obj, Throwable th) {
            Job job = this.f78903a;
            if (th != null) {
                CancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                if (CancellationException == null) {
                    CancellationException = ExceptionsKt.CancellationException("CompletableFuture was completed exceptionally", th);
                }
            }
            job.cancel(CancellationException);
        }
    }

    @NotNull
    public static final <T> CompletableFuture<T> asCompletableFuture(@NotNull final Deferred deferred) {
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        j(deferred, completableFuture);
        deferred.invokeOnCompletion(new l() { // from class: uc.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return FutureKt.f(completableFuture, deferred, (Throwable) obj);
            }
        });
        return completableFuture;
    }

    @NotNull
    public static final <T> Deferred asDeferred(@NotNull CompletionStage<T> completionStage) {
        Throwable cause;
        CompletableFuture<T> completableFuture = completionStage.toCompletableFuture();
        if (!completableFuture.isDone()) {
            final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            final p pVar = new p() { // from class: uc.b
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return FutureKt.h(completableDeferredCompletableDeferred$default, obj, (Throwable) obj2);
                }
            };
            completionStage.handle(new BiFunction() { // from class: uc.c
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return FutureKt.i(pVar, obj, (Throwable) obj2);
                }
            });
            JobKt__JobKt.invokeOnCompletion$default(completableDeferredCompletableDeferred$default, false, new kotlinx.coroutines.future.a(completableFuture), 1, null);
            return completableDeferredCompletableDeferred$default;
        }
        try {
            return CompletableDeferredKt.CompletableDeferred(completableFuture.get());
        } catch (Throwable th) {
            th = th;
            ExecutionException executionException = th instanceof ExecutionException ? (ExecutionException) th : null;
            if (executionException != null && (cause = executionException.getCause()) != null) {
                th = cause;
            }
            CompletableDeferred completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            completableDeferredCompletableDeferred$default2.completeExceptionally(th);
            return completableDeferredCompletableDeferred$default2;
        }
    }

    @Nullable
    public static final <T> Object await(@NotNull CompletionStage<T> completionStage, @NotNull jc.c<? super T> cVar) throws Throwable {
        CompletableFuture<T> completableFuture = completionStage.toCompletableFuture();
        if (completableFuture.isDone()) {
            try {
                return completableFuture.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    throw e10;
                }
                throw cause;
            }
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        c cVar2 = new c(cancellableContinuationImpl);
        completionStage.handle(cVar2);
        cancellableContinuationImpl.invokeOnCancellation(new a(completableFuture, cVar2));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m f(CompletableFuture completableFuture, Deferred deferred, Throwable th) {
        try {
            completableFuture.complete(deferred.getCompleted());
        } catch (Throwable th2) {
            completableFuture.completeExceptionally(th2);
        }
        return m.f77947a;
    }

    @NotNull
    public static final <T> CompletableFuture<T> future(@NotNull s sVar, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull p pVar) {
        if (coroutineStart.isLazy()) {
            throw new IllegalArgumentException((coroutineStart + " start is not supported").toString());
        }
        CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(sVar, coroutineContext);
        CompletableFuture<T> completableFuture = new CompletableFuture<>();
        kotlinx.coroutines.future.b bVar = new kotlinx.coroutines.future.b(coroutineContextNewCoroutineContext, completableFuture);
        completableFuture.handle((BiFunction) bVar);
        bVar.start(coroutineStart, bVar, pVar);
        return completableFuture;
    }

    public static /* synthetic */ CompletableFuture future$default(s sVar, CoroutineContext coroutineContext, CoroutineStart coroutineStart, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.f78395a;
        }
        return future(sVar, coroutineContext, coroutineStart, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m g(CompletableFuture completableFuture, Throwable th) {
        if (th == null) {
            completableFuture.complete(m.f77947a);
        } else {
            completableFuture.completeExceptionally(th);
        }
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(CompletableDeferred completableDeferred, Object obj, Throwable th) {
        boolean zCompleteExceptionally;
        Throwable cause;
        try {
            if (th == null) {
                zCompleteExceptionally = completableDeferred.complete(obj);
            } else {
                CompletionException completionException = th instanceof CompletionException ? (CompletionException) th : null;
                if (completionException != null && (cause = completionException.getCause()) != null) {
                    th = cause;
                }
                zCompleteExceptionally = completableDeferred.completeExceptionally(th);
            }
            return Boolean.valueOf(zCompleteExceptionally);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(EmptyCoroutineContext.f77715a, th2);
            return m.f77947a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(p pVar, Object obj, Throwable th) {
        return pVar.invoke(obj, th);
    }

    private static final void j(Job job, CompletableFuture completableFuture) {
        final b bVar = new b(job);
        completableFuture.handle(new BiFunction() { // from class: uc.e
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return FutureKt.k(bVar, obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m k(p pVar, Object obj, Throwable th) {
        return (m) pVar.invoke(obj, th);
    }

    @NotNull
    public static final CompletableFuture<m> asCompletableFuture(@NotNull Job job) {
        final CompletableFuture<m> completableFuture = new CompletableFuture<>();
        j(job, completableFuture);
        job.invokeOnCompletion(new l() { // from class: uc.d
            @Override // oc.l
            public final Object invoke(Object obj) {
                return FutureKt.g(completableFuture, (Throwable) obj);
            }
        });
        return completableFuture;
    }
}
