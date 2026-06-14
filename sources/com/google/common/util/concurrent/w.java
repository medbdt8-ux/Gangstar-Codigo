package com.google.common.util.concurrent;

import com.google.common.collect.m3;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class w extends m3 implements Future {
    protected w() {
    }

    public boolean cancel(boolean z10) {
        return d().cancel(z10);
    }

    protected abstract Future d();

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        return d().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return d().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return d().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return d().get(j10, timeUnit);
    }
}
