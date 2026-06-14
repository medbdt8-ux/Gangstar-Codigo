package com.mbridge.msdk.tracker.network;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ThreadPoolExecutor f45844a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.mbridge.msdk.tracker.network.b f45849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f45850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f45851h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f45845b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<t<?>> f45846c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<t<?>> f45847d = new PriorityBlockingQueue<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<c> f45852i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45853j = false;

    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "NetworkDispatcher");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                new n(u.this.f45847d, u.this.f45850g, u.this.f45849f, u.this.f45851h).run();
            } catch (Throwable unused) {
            }
        }
    }

    public interface c {
        void a(t<?> tVar, int i10);
    }

    public u(m mVar, w wVar, int i10, com.mbridge.msdk.tracker.network.b bVar) {
        this.f45848e = i10;
        this.f45849f = bVar;
        this.f45850g = mVar;
        this.f45851h = wVar;
    }

    private void a(int i10) {
        if (this.f45844a != null) {
            return;
        }
        try {
            b(i10);
        } catch (Throwable unused) {
            try {
                b(5);
            } catch (Exception unused2) {
                this.f45844a = null;
            }
        }
    }

    public void b() {
        if (!this.f45853j || this.f45844a == null) {
            a(this.f45848e);
            this.f45853j = true;
        }
    }

    <T> void c(t<T> tVar) {
        synchronized (this.f45846c) {
            this.f45846c.remove(tVar);
        }
        a(tVar, 5);
    }

    <T> void d(t<T> tVar) {
        this.f45847d.add(tVar);
    }

    private void b(int i10) {
        this.f45844a = new ThreadPoolExecutor(i10, i10, 100L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public int a() {
        return this.f45845b.incrementAndGet();
    }

    <T> void b(t<T> tVar) {
        d(tVar);
    }

    public <T> t<T> a(t<T> tVar) {
        tVar.a(this);
        synchronized (this.f45846c) {
            this.f45846c.add(tVar);
        }
        tVar.b(a());
        tVar.a("add-to-queue");
        a(tVar, 0);
        b(tVar);
        if (this.f45844a == null) {
            a(this.f45848e);
        }
        if (!this.f45844a.isShutdown()) {
            this.f45844a.execute(new b());
        }
        return tVar;
    }

    void a(t<?> tVar, int i10) {
        synchronized (this.f45852i) {
            try {
                Iterator<c> it = this.f45852i.iterator();
                while (it.hasNext()) {
                    it.next().a(tVar, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
