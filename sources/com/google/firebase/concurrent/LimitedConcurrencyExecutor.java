package com.google.firebase.concurrent;

import com.google.firebase.components.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes5.dex */
class LimitedConcurrencyExecutor implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Semaphore f28627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedBlockingQueue f28628c = new LinkedBlockingQueue();

    LimitedConcurrencyExecutor(Executor executor, int i10) {
        Preconditions.checkArgument(i10 > 0, "concurrency must be positive.");
        this.f28626a = executor;
        this.f28627b = new Semaphore(i10, true);
    }

    private Runnable b(final Runnable runnable) {
        return new Runnable() { // from class: com.google.firebase.concurrent.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f28696a.c(runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Runnable runnable) {
        try {
            runnable.run();
        } finally {
            this.f28627b.release();
            d();
        }
    }

    private void d() {
        while (this.f28627b.tryAcquire()) {
            Runnable runnable = (Runnable) this.f28628c.poll();
            if (runnable == null) {
                this.f28627b.release();
                return;
            }
            this.f28626a.execute(b(runnable));
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f28628c.offer(runnable);
        d();
    }
}
