package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f10657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f10658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue f10659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n.a f10660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f10661f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0154a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        class RunnableC0155a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f10662a;

            RunnableC0155a(Runnable runnable) {
                this.f10662a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f10662a.run();
            }
        }

        ThreadFactoryC0154a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0155a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    static final class c extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final s.b f10665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f10666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        s f10667c;

        c(s.b bVar, n nVar, ReferenceQueue referenceQueue, boolean z10) {
            super(nVar, referenceQueue);
            this.f10665a = (s.b) Preconditions.checkNotNull(bVar);
            this.f10667c = (nVar.c() && z10) ? (s) Preconditions.checkNotNull(nVar.b()) : null;
            this.f10666b = nVar.c();
        }

        void a() {
            this.f10667c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0154a()));
    }

    synchronized void a(s.b bVar, n nVar) {
        c cVar = (c) this.f10658c.put(bVar, new c(bVar, nVar, this.f10659d, this.f10656a));
        if (cVar != null) {
            cVar.a();
        }
    }

    void b() {
        while (!this.f10661f) {
            try {
                c((c) this.f10659d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        s sVar;
        synchronized (this) {
            this.f10658c.remove(cVar.f10665a);
            if (cVar.f10666b && (sVar = cVar.f10667c) != null) {
                this.f10660e.onResourceReleased(cVar.f10665a, new n(sVar, true, false, cVar.f10665a, this.f10660e));
            }
        }
    }

    synchronized void d(s.b bVar) {
        c cVar = (c) this.f10658c.remove(bVar);
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    synchronized n e(s.b bVar) {
        c cVar = (c) this.f10658c.get(bVar);
        if (cVar == null) {
            return null;
        }
        n nVar = (n) cVar.get();
        if (nVar == null) {
            c(cVar);
        }
        return nVar;
    }

    void f(n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f10660e = aVar;
            }
        }
    }

    void g() {
        this.f10661f = true;
        Executor executor = this.f10657b;
        if (executor instanceof ExecutorService) {
            com.bumptech.glide.util.Executors.shutdownAndAwaitTermination((ExecutorService) executor);
        }
    }

    a(boolean z10, Executor executor) {
        this.f10658c = new HashMap();
        this.f10659d = new ReferenceQueue();
        this.f10656a = z10;
        this.f10657b = executor;
        executor.execute(new b());
    }
}
