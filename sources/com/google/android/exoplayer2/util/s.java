package com.google.android.exoplayer2.util;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s implements RunnableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f25357a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f25358b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f25359c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f25360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f25361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Thread f25362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25363h;

    protected s() {
    }

    private Object c() throws ExecutionException {
        if (this.f25363h) {
            throw new CancellationException();
        }
        if (this.f25360e == null) {
            return this.f25361f;
        }
        throw new ExecutionException(this.f25360e);
    }

    protected abstract void a();

    protected abstract Object b();

    public final void blockUntilFinished() {
        this.f25358b.blockUninterruptible();
    }

    public final void blockUntilStarted() {
        this.f25357a.blockUninterruptible();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        synchronized (this.f25359c) {
            try {
                if (!this.f25363h && !this.f25358b.isOpen()) {
                    this.f25363h = true;
                    a();
                    Thread thread = this.f25362g;
                    if (thread == null) {
                        this.f25357a.open();
                        this.f25358b.open();
                    } else if (z10) {
                        thread.interrupt();
                    }
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        this.f25358b.block();
        return c();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f25363h;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f25358b.isOpen();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f25359c) {
            try {
                if (this.f25363h) {
                    return;
                }
                this.f25362g = Thread.currentThread();
                this.f25357a.open();
                try {
                    try {
                        this.f25361f = b();
                        synchronized (this.f25359c) {
                            this.f25358b.open();
                            this.f25362g = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f25359c) {
                            this.f25358b.open();
                            this.f25362g = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e10) {
                    this.f25360e = e10;
                    synchronized (this.f25359c) {
                        this.f25358b.open();
                        this.f25362g = null;
                        Thread.interrupted();
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f25358b.block(TimeUnit.MILLISECONDS.convert(j10, timeUnit))) {
            return c();
        }
        throw new TimeoutException();
    }
}
