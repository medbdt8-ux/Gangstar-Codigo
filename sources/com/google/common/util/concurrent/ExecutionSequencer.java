package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ExecutionSequencer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f28258a = new AtomicReference(Futures.immediateVoidFuture());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f28259b = new c(null);

    enum RunningState {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class TaskNonReentrantExecutor extends AtomicReference<RunningState> implements Executor, Runnable {
        Executor delegate;
        ExecutionSequencer sequencer;
        Thread submitting;
        Runnable task;

        /* synthetic */ TaskNonReentrantExecutor(Executor executor, ExecutionSequencer executionSequencer, a aVar) {
            this(executor, executionSequencer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            return compareAndSet(RunningState.NOT_RUN, RunningState.CANCELLED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            return compareAndSet(RunningState.NOT_RUN, RunningState.STARTED);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (get() == RunningState.CANCELLED) {
                this.delegate = null;
                this.sequencer = null;
                return;
            }
            this.submitting = Thread.currentThread();
            try {
                ExecutionSequencer executionSequencer = this.sequencer;
                Objects.requireNonNull(executionSequencer);
                c cVar = executionSequencer.f28259b;
                if (cVar.f28269a == this.submitting) {
                    this.sequencer = null;
                    Preconditions.checkState(cVar.f28270b == null);
                    cVar.f28270b = runnable;
                    Executor executor = this.delegate;
                    Objects.requireNonNull(executor);
                    cVar.f28271c = executor;
                    this.delegate = null;
                } else {
                    Executor executor2 = this.delegate;
                    Objects.requireNonNull(executor2);
                    this.delegate = null;
                    this.task = runnable;
                    executor2.execute(this);
                }
                this.submitting = null;
            } catch (Throwable th) {
                this.submitting = null;
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            Thread threadCurrentThread = Thread.currentThread();
            Thread thread = null;
            Object[] objArr = 0;
            if (threadCurrentThread != this.submitting) {
                Runnable runnable = this.task;
                Objects.requireNonNull(runnable);
                this.task = null;
                runnable.run();
                return;
            }
            c cVar = new c(objArr == true ? 1 : 0);
            cVar.f28269a = threadCurrentThread;
            ExecutionSequencer executionSequencer = this.sequencer;
            Objects.requireNonNull(executionSequencer);
            executionSequencer.f28259b = cVar;
            this.sequencer = null;
            try {
                Runnable runnable2 = this.task;
                Objects.requireNonNull(runnable2);
                this.task = null;
                runnable2.run();
                while (true) {
                    Runnable runnable3 = cVar.f28270b;
                    if (runnable3 == null || (executor = cVar.f28271c) == null) {
                        break;
                    }
                    cVar.f28270b = null;
                    cVar.f28271c = null;
                    executor.execute(runnable3);
                }
            } finally {
                cVar.f28269a = null;
            }
        }

        private TaskNonReentrantExecutor(Executor executor, ExecutionSequencer executionSequencer) {
            super(RunningState.NOT_RUN);
            this.delegate = executor;
            this.sequencer = executionSequencer;
        }
    }

    class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f28264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExecutionSequencer f28265b;

        a(ExecutionSequencer executionSequencer, Callable callable) {
            this.f28264a = callable;
            this.f28265b = executionSequencer;
        }

        @Override // com.google.common.util.concurrent.k
        public k0 call() throws Exception {
            return Futures.immediateFuture(this.f28264a.call());
        }

        public String toString() {
            return this.f28264a.toString();
        }
    }

    class b implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TaskNonReentrantExecutor f28266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f28267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ExecutionSequencer f28268c;

        b(ExecutionSequencer executionSequencer, TaskNonReentrantExecutor taskNonReentrantExecutor, k kVar) {
            this.f28266a = taskNonReentrantExecutor;
            this.f28267b = kVar;
            this.f28268c = executionSequencer;
        }

        @Override // com.google.common.util.concurrent.k
        public k0 call() throws Exception {
            return !this.f28266a.g() ? Futures.immediateCancelledFuture() : this.f28267b.call();
        }

        public String toString() {
            return this.f28267b.toString();
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Thread f28269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Runnable f28270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Executor f28271c;

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private ExecutionSequencer() {
    }

    public static ExecutionSequencer create() {
        return new ExecutionSequencer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(TrustedListenableFutureTask trustedListenableFutureTask, SettableFuture settableFuture, k0 k0Var, k0 k0Var2, TaskNonReentrantExecutor taskNonReentrantExecutor) {
        if (trustedListenableFutureTask.isDone()) {
            settableFuture.setFuture(k0Var);
        } else if (k0Var2.isCancelled() && taskNonReentrantExecutor.d()) {
            trustedListenableFutureTask.cancel(false);
        }
    }

    public <T> k0 submit(Callable<T> callable, Executor executor) {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(executor);
        return submitAsync(new a(this, callable), executor);
    }

    public <T> k0 submitAsync(k kVar, Executor executor) {
        Preconditions.checkNotNull(kVar);
        Preconditions.checkNotNull(executor);
        final TaskNonReentrantExecutor taskNonReentrantExecutor = new TaskNonReentrantExecutor(executor, this, null);
        b bVar = new b(this, taskNonReentrantExecutor, kVar);
        final SettableFuture settableFutureCreate = SettableFuture.create();
        final k0 k0Var = (k0) this.f28258a.getAndSet(settableFutureCreate);
        final TrustedListenableFutureTask trustedListenableFutureTaskC = TrustedListenableFutureTask.C(bVar);
        k0Var.addListener(trustedListenableFutureTaskC, taskNonReentrantExecutor);
        final k0 k0VarNonCancellationPropagating = Futures.nonCancellationPropagating(trustedListenableFutureTaskC);
        Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.t
            @Override // java.lang.Runnable
            public final void run() {
                ExecutionSequencer.d(trustedListenableFutureTaskC, settableFutureCreate, k0Var, k0VarNonCancellationPropagating, taskNonReentrantExecutor);
            }
        };
        k0VarNonCancellationPropagating.addListener(runnable, MoreExecutors.directExecutor());
        trustedListenableFutureTaskC.addListener(runnable, MoreExecutors.directExecutor());
        return k0VarNonCancellationPropagating;
    }
}
