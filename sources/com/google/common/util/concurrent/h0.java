package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
class h0 implements k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final k0 f28389b = new h0(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j0 f28390c = new j0(h0.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28391a;

    static final class a extends AbstractFuture.i {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final a f28392i;

        static {
            f28392i = AbstractFuture.f28136e ? null : new a();
        }

        a() {
            cancel(false);
        }
    }

    static final class b extends AbstractFuture.i {
        b(Throwable th) {
            setException(th);
        }
    }

    h0(Object obj) {
        this.f28391a = obj;
    }

    @Override // com.google.common.util.concurrent.k0
    public void addListener(Runnable runnable, Executor executor) {
        Preconditions.checkNotNull(runnable, "Runnable was null.");
        Preconditions.checkNotNull(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f28390c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f28391a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f28391a + "]]";
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException {
        Preconditions.checkNotNull(timeUnit);
        return get();
    }
}
