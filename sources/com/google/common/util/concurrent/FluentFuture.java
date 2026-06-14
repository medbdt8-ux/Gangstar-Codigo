package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FluentFuture<V> extends f0 {

    static abstract class a extends FluentFuture implements AbstractFuture.h {
        a() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.k0
        public final void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get() throws ExecutionException, InterruptedException {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return super.get(j10, timeUnit);
        }
    }

    FluentFuture() {
    }

    public static <V> FluentFuture<V> from(k0 k0Var) {
        return k0Var instanceof FluentFuture ? (FluentFuture) k0Var : new v(k0Var);
    }

    public final void addCallback(z zVar, Executor executor) {
        Futures.addCallback(this, zVar, executor);
    }

    public final <X extends Throwable> FluentFuture<V> catching(Class<X> cls, com.google.common.base.d dVar, Executor executor) {
        return (FluentFuture) Futures.catching(this, cls, dVar, executor);
    }

    public final <X extends Throwable> FluentFuture<V> catchingAsync(Class<X> cls, l lVar, Executor executor) {
        return (FluentFuture) Futures.catchingAsync(this, cls, lVar, executor);
    }

    public final <T> FluentFuture<T> transform(com.google.common.base.d dVar, Executor executor) {
        return (FluentFuture) Futures.transform(this, dVar, executor);
    }

    public final <T> FluentFuture<T> transformAsync(l lVar, Executor executor) {
        return (FluentFuture) Futures.transformAsync(this, lVar, executor);
    }

    public final FluentFuture<V> withTimeout(long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return (FluentFuture) Futures.withTimeout(this, j10, timeUnit, scheduledExecutorService);
    }

    @Deprecated
    public static <V> FluentFuture<V> from(FluentFuture<V> fluentFuture) {
        return (FluentFuture) Preconditions.checkNotNull(fluentFuture);
    }
}
