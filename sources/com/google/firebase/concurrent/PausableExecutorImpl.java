package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
final class PausableExecutorImpl implements PausableExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f28630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f28631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LinkedBlockingQueue f28632c = new LinkedBlockingQueue();

    PausableExecutorImpl(boolean z10, Executor executor) {
        this.f28630a = z10;
        this.f28631b = executor;
    }

    private void a() {
        if (this.f28630a) {
            return;
        }
        Runnable runnable = (Runnable) this.f28632c.poll();
        while (runnable != null) {
            this.f28631b.execute(runnable);
            runnable = !this.f28630a ? (Runnable) this.f28632c.poll() : null;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f28632c.offer(runnable);
        a();
    }

    @Override // com.google.firebase.concurrent.PausableExecutor
    public boolean isPaused() {
        return this.f28630a;
    }

    @Override // com.google.firebase.concurrent.PausableExecutor
    public void pause() {
        this.f28630a = true;
    }

    @Override // com.google.firebase.concurrent.PausableExecutor
    public void resume() {
        this.f28630a = false;
        a();
    }
}
