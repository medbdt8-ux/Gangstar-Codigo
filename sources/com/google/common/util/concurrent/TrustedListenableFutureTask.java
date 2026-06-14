package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import com.ironsource.C3411b4;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes5.dex */
class TrustedListenableFutureTask extends FluentFuture.a implements RunnableFuture {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile InterruptibleTask f28362i;

    private final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<k0> {
        private final k callable;

        TrustedFutureInterruptibleAsyncTask(k kVar) {
            this.callable = (k) Preconditions.checkNotNull(kVar);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        void a(Throwable th) {
            TrustedListenableFutureTask.this.setException(th);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final boolean g() {
            return TrustedListenableFutureTask.this.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        String i() {
            return this.callable.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void b(k0 k0Var) {
            TrustedListenableFutureTask.this.setFuture(k0Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public k0 h() {
            return (k0) Preconditions.checkNotNull(this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
        }
    }

    private final class TrustedFutureInterruptibleTask extends InterruptibleTask<Object> {
        private final Callable<Object> callable;

        TrustedFutureInterruptibleTask(Callable callable) {
            this.callable = (Callable) Preconditions.checkNotNull(callable);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        void a(Throwable th) {
            TrustedListenableFutureTask.this.setException(th);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        void b(Object obj) {
            TrustedListenableFutureTask.this.set(obj);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final boolean g() {
            return TrustedListenableFutureTask.this.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        Object h() {
            return this.callable.call();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        String i() {
            return this.callable.toString();
        }
    }

    TrustedListenableFutureTask(Callable callable) {
        this.f28362i = new TrustedFutureInterruptibleTask(callable);
    }

    static TrustedListenableFutureTask C(k kVar) {
        return new TrustedListenableFutureTask(kVar);
    }

    static TrustedListenableFutureTask D(Runnable runnable, Object obj) {
        return new TrustedListenableFutureTask(Executors.callable(runnable, obj));
    }

    static TrustedListenableFutureTask E(Callable callable) {
        return new TrustedListenableFutureTask(callable);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected void m() {
        InterruptibleTask interruptibleTask;
        super.m();
        if (B() && (interruptibleTask = this.f28362i) != null) {
            interruptibleTask.d();
        }
        this.f28362i = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        InterruptibleTask interruptibleTask = this.f28362i;
        if (interruptibleTask != null) {
            interruptibleTask.run();
        }
        this.f28362i = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected String y() {
        InterruptibleTask interruptibleTask = this.f28362i;
        if (interruptibleTask == null) {
            return super.y();
        }
        return "task=[" + interruptibleTask + C3411b4.j.f36702e;
    }

    TrustedListenableFutureTask(k kVar) {
        this.f28362i = new TrustedFutureInterruptibleAsyncTask(kVar);
    }
}
