package io.bidmachine.media3.common.util;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class w implements RunnableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f58130a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f58131b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f58132c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f58133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f58134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Thread f58135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58136h;

    protected w() {
    }

    private Object c() throws ExecutionException {
        if (this.f58136h) {
            throw new CancellationException();
        }
        if (this.f58133e == null) {
            return this.f58134f;
        }
        throw new ExecutionException(this.f58133e);
    }

    protected void a() {
    }

    protected abstract Object b();

    public final void blockUntilFinished() {
        this.f58131b.blockUninterruptible();
    }

    public final void blockUntilStarted() {
        this.f58130a.blockUninterruptible();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        synchronized (this.f58132c) {
            try {
                if (!this.f58136h && !this.f58131b.isOpen()) {
                    this.f58136h = true;
                    a();
                    Thread thread = this.f58135g;
                    if (thread == null) {
                        this.f58130a.open();
                        this.f58131b.open();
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
        this.f58131b.block();
        return c();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f58136h;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f58131b.isOpen();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f58132c) {
            try {
                if (this.f58136h) {
                    return;
                }
                this.f58135g = Thread.currentThread();
                this.f58130a.open();
                try {
                    try {
                        this.f58134f = b();
                        synchronized (this.f58132c) {
                            this.f58131b.open();
                            this.f58135g = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th) {
                        synchronized (this.f58132c) {
                            this.f58131b.open();
                            this.f58135g = null;
                            Thread.interrupted();
                            throw th;
                        }
                    }
                } catch (Exception e10) {
                    this.f58133e = e10;
                    synchronized (this.f58132c) {
                        this.f58131b.open();
                        this.f58135g = null;
                        Thread.interrupted();
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f58131b.block(TimeUnit.MILLISECONDS.convert(j10, timeUnit))) {
            return c();
        }
        throw new TimeoutException();
    }
}
