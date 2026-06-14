package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class JdkFutureAdapters {

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends w implements k0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ThreadFactory f28295f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Executor f28296g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f28297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s f28298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f28299c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Future f28300e;

        static {
            ThreadFactory threadFactoryBuild = new b1().setDaemon(true).setNameFormat("ListenableFutureAdapter-thread-%d").build();
            f28295f = threadFactoryBuild;
            f28296g = Executors.newCachedThreadPool(threadFactoryBuild);
        }

        a(Future future) {
            this(future, f28296g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            try {
                Uninterruptibles.getUninterruptibly(this.f28300e);
            } catch (Throwable unused) {
            }
            this.f28298b.execute();
        }

        @Override // com.google.common.util.concurrent.k0
        public void addListener(Runnable runnable, Executor executor) {
            this.f28298b.add(runnable, executor);
            if (this.f28299c.compareAndSet(false, true)) {
                if (this.f28300e.isDone()) {
                    this.f28298b.execute();
                } else {
                    this.f28297a.execute(new Runnable() { // from class: com.google.common.util.concurrent.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f28395a.g();
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Future d() {
            return this.f28300e;
        }

        a(Future future, Executor executor) {
            this.f28298b = new s();
            this.f28299c = new AtomicBoolean(false);
            this.f28300e = (Future) Preconditions.checkNotNull(future);
            this.f28297a = (Executor) Preconditions.checkNotNull(executor);
        }
    }

    public static <V> k0 listenInPoolThread(Future<V> future) {
        return future instanceof k0 ? (k0) future : new a(future);
    }

    public static <V> k0 listenInPoolThread(Future<V> future, Executor executor) {
        Preconditions.checkNotNull(executor);
        if (future instanceof k0) {
            return (k0) future;
        }
        return new a(future, executor);
    }
}
