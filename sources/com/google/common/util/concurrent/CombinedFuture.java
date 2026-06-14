package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.util.concurrent.AggregateFuture;
import com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes5.dex */
final class CombinedFuture extends AggregateFuture {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CombinedFutureInterruptibleTask f28241q;

    private final class AsyncCallableInterruptibleTask extends CombinedFutureInterruptibleTask<k0> {
        private final k callable;

        AsyncCallableInterruptibleTask(k kVar, Executor executor) {
            super(executor);
            this.callable = (k) Preconditions.checkNotNull(kVar);
        }

        String i() {
            return this.callable.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public k0 h() {
            return (k0) Preconditions.checkNotNull(this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void l(k0 k0Var) {
            CombinedFuture.this.setFuture(k0Var);
        }
    }

    private final class CallableInterruptibleTask extends CombinedFutureInterruptibleTask<Object> {
        private final Callable<Object> callable;

        CallableInterruptibleTask(Callable callable, Executor executor) {
            super(executor);
            this.callable = (Callable) Preconditions.checkNotNull(callable);
        }

        Object h() {
            return this.callable.call();
        }

        String i() {
            return this.callable.toString();
        }

        void l(Object obj) {
            CombinedFuture.this.set(obj);
        }
    }

    private abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {
        private final Executor listenerExecutor;

        CombinedFutureInterruptibleTask(Executor executor) {
            this.listenerExecutor = (Executor) Preconditions.checkNotNull(executor);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final void a(Throwable th) {
            CombinedFuture.this.f28241q = null;
            if (th instanceof ExecutionException) {
                CombinedFuture.this.setException(((ExecutionException) th).getCause());
            } else if (th instanceof CancellationException) {
                CombinedFuture.this.cancel(false);
            } else {
                CombinedFuture.this.setException(th);
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final void b(Object obj) {
            CombinedFuture.this.f28241q = null;
            l(obj);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final boolean g() {
            return CombinedFuture.this.isDone();
        }

        final void k() {
            try {
                this.listenerExecutor.execute(this);
            } catch (RejectedExecutionException e10) {
                CombinedFuture.this.setException(e10);
            }
        }

        abstract void l(Object obj);
    }

    CombinedFuture(ImmutableCollection immutableCollection, boolean z10, Executor executor, k kVar) {
        super(immutableCollection, z10, false);
        this.f28241q = new AsyncCallableInterruptibleTask(kVar, executor);
        R();
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void M(int i10, Object obj) {
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void P() {
        CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.f28241q;
        if (combinedFutureInterruptibleTask != null) {
            combinedFutureInterruptibleTask.k();
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void X(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.X(releaseResourcesReason);
        if (releaseResourcesReason == AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE) {
            this.f28241q = null;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected void w() {
        CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.f28241q;
        if (combinedFutureInterruptibleTask != null) {
            combinedFutureInterruptibleTask.d();
        }
    }

    CombinedFuture(ImmutableCollection immutableCollection, boolean z10, Executor executor, Callable callable) {
        super(immutableCollection, z10, false);
        this.f28241q = new CallableInterruptibleTask(callable, executor);
        R();
    }
}
