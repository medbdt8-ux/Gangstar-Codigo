package com.google.common.util.concurrent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
final class r extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28411a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28412b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28413c = false;

    r() {
    }

    private void a() {
        synchronized (this.f28411a) {
            try {
                int i10 = this.f28412b - 1;
                this.f28412b = i10;
                if (i10 == 0) {
                    this.f28411a.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b() {
        synchronized (this.f28411a) {
            try {
                if (this.f28413c) {
                    throw new RejectedExecutionException("Executor already shutdown");
                }
                this.f28412b++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j10);
        synchronized (this.f28411a) {
            while (true) {
                try {
                    if (this.f28413c && this.f28412b == 0) {
                        return true;
                    }
                    if (nanos <= 0) {
                        return false;
                    }
                    long jNanoTime = System.nanoTime();
                    TimeUnit.NANOSECONDS.timedWait(this.f28411a, nanos);
                    nanos -= System.nanoTime() - jNanoTime;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        b();
        try {
            runnable.run();
        } finally {
            a();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        boolean z10;
        synchronized (this.f28411a) {
            z10 = this.f28413c;
        }
        return z10;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        boolean z10;
        synchronized (this.f28411a) {
            try {
                z10 = this.f28413c && this.f28412b == 0;
            } finally {
            }
        }
        return z10;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        synchronized (this.f28411a) {
            try {
                this.f28413c = true;
                if (this.f28412b == 0) {
                    this.f28411a.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        shutdown();
        return Collections.emptyList();
    }
}
