package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class ListenableFutureTask<V> extends FutureTask<V> implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f28301a;

    ListenableFutureTask(Callable callable) {
        super(callable);
        this.f28301a = new s();
    }

    public static <V> ListenableFutureTask<V> create(Callable<V> callable) {
        return new ListenableFutureTask<>(callable);
    }

    @Override // com.google.common.util.concurrent.k0
    public void addListener(Runnable runnable, Executor executor) {
        this.f28301a.add(runnable, executor);
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        this.f28301a.execute();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        return nanos <= 2147483647999999999L ? (V) super.get(j10, timeUnit) : (V) super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }

    public static <V> ListenableFutureTask<V> create(Runnable runnable, V v10) {
        return new ListenableFutureTask<>(runnable, v10);
    }

    ListenableFutureTask(Runnable runnable, Object obj) {
        super(runnable, obj);
        this.f28301a = new s();
    }
}
