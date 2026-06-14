package com.google.common.util.concurrent;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.h0;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.google.common.util.concurrent.q;
import com.ironsource.C3411b4;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class Futures extends g0 {

    class a implements Future {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Future f28272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.d f28273b;

        a(Future future, com.google.common.base.d dVar) {
            this.f28272a = future;
            this.f28273b = dVar;
        }

        private Object a(Object obj) throws ExecutionException {
            try {
                return this.f28273b.apply(obj);
            } catch (Throwable th) {
                throw new ExecutionException(th);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return this.f28272a.cancel(z10);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [O, java.lang.Object] */
        @Override // java.util.concurrent.Future
        public O get() throws ExecutionException, InterruptedException {
            return a(this.f28272a.get());
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f28272a.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f28272a.isDone();
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [O, java.lang.Object] */
        @Override // java.util.concurrent.Future
        public O get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return a(this.f28272a.get(j10, timeUnit));
        }
    }

    private static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future f28274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final z f28275b;

        b(Future future, z zVar) {
            this.f28274a = future;
            this.f28275b = zVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thTryInternalFastPathGetFailure;
            Object obj = this.f28274a;
            if ((obj instanceof com.google.common.util.concurrent.internal.a) && (thTryInternalFastPathGetFailure = InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.a) obj)) != null) {
                this.f28275b.onFailure(thTryInternalFastPathGetFailure);
                return;
            }
            try {
                this.f28275b.onSuccess(Futures.getDone(this.f28274a));
            } catch (ExecutionException e10) {
                this.f28275b.onFailure(e10.getCause());
            } catch (Throwable th) {
                this.f28275b.onFailure(th);
            }
        }

        public String toString() {
            return MoreObjects.toStringHelper(this).addValue(this.f28275b).toString();
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f28276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImmutableList f28277b;

        class a implements Callable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f28278a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f28279b;

            a(c cVar, Runnable runnable) {
                this.f28278a = runnable;
                this.f28279b = cVar;
            }

            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                this.f28278a.run();
                return null;
            }
        }

        /* synthetic */ c(boolean z10, ImmutableList immutableList, a aVar) {
            this(z10, immutableList);
        }

        public <C> k0 call(Callable<C> callable, Executor executor) {
            return new CombinedFuture(this.f28277b, this.f28276a, executor, callable);
        }

        public <C> k0 callAsync(k kVar, Executor executor) {
            return new CombinedFuture(this.f28277b, this.f28276a, executor, kVar);
        }

        public k0 run(Runnable runnable, Executor executor) {
            return call(new a(this, runnable), executor);
        }

        private c(boolean z10, ImmutableList immutableList) {
            this.f28276a = z10;
            this.f28277b = immutableList;
        }
    }

    private static final class d extends AbstractFuture {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private e f28280i;

        /* synthetic */ d(e eVar, a aVar) {
            this(eVar);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            e eVar = this.f28280i;
            if (!super.cancel(z10)) {
                return false;
            }
            Objects.requireNonNull(eVar);
            eVar.g(z10);
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected void m() {
            this.f28280i = null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected String y() {
            e eVar = this.f28280i;
            if (eVar == null) {
                return null;
            }
            return "inputCount=[" + eVar.f28284d.length + "], remaining=[" + eVar.f28283c.get() + C3411b4.j.f36702e;
        }

        private d(e eVar) {
            this.f28280i = eVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f28281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f28282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicInteger f28283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final k0[] f28284d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile int f28285e;

        /* synthetic */ e(k0[] k0VarArr, a aVar) {
            this(k0VarArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void d(e eVar, ImmutableList immutableList, int i10) {
            eVar.f(immutableList, i10);
        }

        private void e() {
            if (this.f28283c.decrementAndGet() == 0 && this.f28281a) {
                for (k0 k0Var : this.f28284d) {
                    if (k0Var != null) {
                        k0Var.cancel(this.f28282b);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void f(ImmutableList immutableList, int i10) {
            k0 k0Var = this.f28284d[i10];
            Objects.requireNonNull(k0Var);
            k0 k0Var2 = k0Var;
            this.f28284d[i10] = null;
            for (int i11 = this.f28285e; i11 < immutableList.size(); i11++) {
                if (((AbstractFuture) immutableList.get(i11)).setFuture(k0Var2)) {
                    e();
                    this.f28285e = i11 + 1;
                    return;
                }
            }
            this.f28285e = immutableList.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(boolean z10) {
            this.f28281a = true;
            if (!z10) {
                this.f28282b = false;
            }
            e();
        }

        private e(k0[] k0VarArr) {
            this.f28281a = false;
            this.f28282b = true;
            this.f28285e = 0;
            this.f28284d = k0VarArr;
            this.f28283c = new AtomicInteger(k0VarArr.length);
        }
    }

    private static final class f extends AbstractFuture.i implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private k0 f28286i;

        f(k0 k0Var) {
            this.f28286i = k0Var;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected void m() {
            this.f28286i = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            k0 k0Var = this.f28286i;
            if (k0Var != null) {
                setFuture(k0Var);
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected String y() {
            k0 k0Var = this.f28286i;
            if (k0Var == null) {
                return null;
            }
            return "delegate=[" + k0Var + C3411b4.j.f36702e;
        }
    }

    public static <V> void addCallback(k0 k0Var, z zVar, Executor executor) {
        Preconditions.checkNotNull(zVar);
        k0Var.addListener(new b(k0Var, zVar), executor);
    }

    @SafeVarargs
    public static <V> k0 allAsList(k0... k0VarArr) {
        return new q.a(ImmutableList.copyOf(k0VarArr), true);
    }

    private static k0[] c(Iterable iterable) {
        return (k0[]) (iterable instanceof Collection ? (Collection) iterable : ImmutableList.copyOf(iterable)).toArray(new k0[0]);
    }

    public static <V, X extends Throwable> k0 catching(k0 k0Var, Class<X> cls, com.google.common.base.d dVar, Executor executor) {
        return com.google.common.util.concurrent.a.C(k0Var, cls, dVar, executor);
    }

    public static <V, X extends Throwable> k0 catchingAsync(k0 k0Var, Class<X> cls, l lVar, Executor executor) {
        return com.google.common.util.concurrent.a.D(k0Var, cls, lVar, executor);
    }

    private static void f(Throwable th) {
        if (!(th instanceof Error)) {
            throw new UncheckedExecutionException(th);
        }
        throw new ExecutionError((Error) th);
    }

    public static <V, X extends Exception> V getChecked(Future<V> future, Class<X> cls) throws Exception {
        return (V) FuturesGetChecked.g(future, cls);
    }

    public static <V> V getDone(Future<V> future) throws ExecutionException {
        Preconditions.checkState(future.isDone(), "Future was expected to be done: %s", future);
        return (V) Uninterruptibles.getUninterruptibly(future);
    }

    public static <V> V getUnchecked(Future<V> future) {
        Preconditions.checkNotNull(future);
        try {
            return (V) Uninterruptibles.getUninterruptibly(future);
        } catch (ExecutionException e10) {
            f(e10.getCause());
            throw new AssertionError();
        }
    }

    public static <V> k0 immediateCancelledFuture() {
        h0.a aVar = h0.a.f28392i;
        return aVar != null ? aVar : new h0.a();
    }

    public static <V> k0 immediateFailedFuture(Throwable th) {
        Preconditions.checkNotNull(th);
        return new h0.b(th);
    }

    public static <V> k0 immediateFuture(V v10) {
        return v10 == null ? h0.f28389b : new h0(v10);
    }

    public static k0 immediateVoidFuture() {
        return h0.f28389b;
    }

    public static <T> ImmutableList<k0> inCompletionOrder(Iterable<? extends k0> iterable) {
        k0[] k0VarArrC = c(iterable);
        a aVar = null;
        final e eVar = new e(k0VarArrC, aVar);
        ImmutableList.a aVarBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(k0VarArrC.length);
        for (int i10 = 0; i10 < k0VarArrC.length; i10++) {
            aVarBuilderWithExpectedSize.add((Object) new d(eVar, aVar));
        }
        final ImmutableList immutableListBuild = aVarBuilderWithExpectedSize.build();
        for (final int i11 = 0; i11 < k0VarArrC.length; i11++) {
            k0VarArrC[i11].addListener(new Runnable() { // from class: com.google.common.util.concurrent.a0
                @Override // java.lang.Runnable
                public final void run() {
                    Futures.e.d(eVar, immutableListBuild, i11);
                }
            }, MoreExecutors.directExecutor());
        }
        return immutableListBuild;
    }

    public static <I, O> Future<O> lazyTransform(Future<I> future, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(future);
        Preconditions.checkNotNull(dVar);
        return new a(future, dVar);
    }

    public static <V> k0 nonCancellationPropagating(k0 k0Var) {
        if (k0Var.isDone()) {
            return k0Var;
        }
        f fVar = new f(k0Var);
        k0Var.addListener(fVar, MoreExecutors.directExecutor());
        return fVar;
    }

    public static <O> k0 scheduleAsync(k kVar, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        TrustedListenableFutureTask trustedListenableFutureTaskC = TrustedListenableFutureTask.C(kVar);
        final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(trustedListenableFutureTaskC, j10, timeUnit);
        trustedListenableFutureTaskC.addListener(new Runnable() { // from class: com.google.common.util.concurrent.b0
            @Override // java.lang.Runnable
            public final void run() {
                scheduledFutureSchedule.cancel(false);
            }
        }, MoreExecutors.directExecutor());
        return trustedListenableFutureTaskC;
    }

    public static <O> k0 submit(Callable<O> callable, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskE = TrustedListenableFutureTask.E(callable);
        executor.execute(trustedListenableFutureTaskE);
        return trustedListenableFutureTaskE;
    }

    public static <O> k0 submitAsync(k kVar, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskC = TrustedListenableFutureTask.C(kVar);
        executor.execute(trustedListenableFutureTaskC);
        return trustedListenableFutureTaskC;
    }

    @SafeVarargs
    public static <V> k0 successfulAsList(k0... k0VarArr) {
        return new q.a(ImmutableList.copyOf(k0VarArr), false);
    }

    public static <I, O> k0 transform(k0 k0Var, com.google.common.base.d dVar, Executor executor) {
        return g.C(k0Var, dVar, executor);
    }

    public static <I, O> k0 transformAsync(k0 k0Var, l lVar, Executor executor) {
        return g.D(k0Var, lVar, executor);
    }

    @SafeVarargs
    public static <V> c whenAllComplete(k0... k0VarArr) {
        return new c(false, ImmutableList.copyOf(k0VarArr), null);
    }

    @SafeVarargs
    public static <V> c whenAllSucceed(k0... k0VarArr) {
        return new c(true, ImmutableList.copyOf(k0VarArr), null);
    }

    public static <V> k0 withTimeout(k0 k0Var, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return k0Var.isDone() ? k0Var : TimeoutFuture.F(k0Var, j10, timeUnit, scheduledExecutorService);
    }

    public static <V, X extends Exception> V getChecked(Future<V> future, Class<X> cls, long j10, TimeUnit timeUnit) throws Exception {
        return (V) FuturesGetChecked.h(future, cls, j10, timeUnit);
    }

    public static <V> k0 successfulAsList(Iterable<? extends k0> iterable) {
        return new q.a(ImmutableList.copyOf(iterable), false);
    }

    public static <V> c whenAllComplete(Iterable<? extends k0> iterable) {
        return new c(false, ImmutableList.copyOf(iterable), null);
    }

    public static <V> c whenAllSucceed(Iterable<? extends k0> iterable) {
        return new c(true, ImmutableList.copyOf(iterable), null);
    }

    public static <V> k0 allAsList(Iterable<? extends k0> iterable) {
        return new q.a(ImmutableList.copyOf(iterable), true);
    }

    public static k0 submit(Runnable runnable, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskD = TrustedListenableFutureTask.D(runnable, null);
        executor.execute(trustedListenableFutureTaskD);
        return trustedListenableFutureTaskD;
    }
}
