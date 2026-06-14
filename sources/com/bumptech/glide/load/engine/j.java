package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class j implements DecodeJob.b, FactoryPools.f {
    private static final c A = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f10776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StateVerifier f10777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.a f10778c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Pools.Pool f10779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f10780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k f10781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final GlideExecutor f10782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final GlideExecutor f10783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final GlideExecutor f10784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final GlideExecutor f10785k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicInteger f10786l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private s.b f10787m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10788n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10789o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10790p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10791q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s f10792r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    DataSource f10793s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f10794t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    GlideException f10795u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f10796v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    n f10797w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private DecodeJob f10798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile boolean f10799y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f10800z;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.h f10801a;

        a(com.bumptech.glide.request.h hVar) {
            this.f10801a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f10801a.getLock()) {
                synchronized (j.this) {
                    try {
                        if (j.this.f10776a.b(this.f10801a)) {
                            j.this.b(this.f10801a);
                        }
                        j.this.e();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.h f10803a;

        b(com.bumptech.glide.request.h hVar) {
            this.f10803a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f10803a.getLock()) {
                synchronized (j.this) {
                    try {
                        if (j.this.f10776a.b(this.f10803a)) {
                            j.this.f10797w.a();
                            j.this.c(this.f10803a);
                            j.this.n(this.f10803a);
                        }
                        j.this.e();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    static class c {
        c() {
        }

        public <R> n build(s sVar, boolean z10, s.b bVar, n.a aVar) {
            return new n(sVar, z10, true, bVar, aVar);
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.request.h f10805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f10806b;

        d(com.bumptech.glide.request.h hVar, Executor executor) {
            this.f10805a = hVar;
            this.f10806b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f10805a.equals(((d) obj).f10805a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10805a.hashCode();
        }
    }

    static final class e implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f10807a;

        e() {
            this(new ArrayList(2));
        }

        private static d d(com.bumptech.glide.request.h hVar) {
            return new d(hVar, Executors.directExecutor());
        }

        void a(com.bumptech.glide.request.h hVar, Executor executor) {
            this.f10807a.add(new d(hVar, executor));
        }

        boolean b(com.bumptech.glide.request.h hVar) {
            return this.f10807a.contains(d(hVar));
        }

        e c() {
            return new e(new ArrayList(this.f10807a));
        }

        void clear() {
            this.f10807a.clear();
        }

        void e(com.bumptech.glide.request.h hVar) {
            this.f10807a.remove(d(hVar));
        }

        boolean isEmpty() {
            return this.f10807a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.f10807a.iterator();
        }

        int size() {
            return this.f10807a.size();
        }

        e(List list) {
            this.f10807a = list;
        }
    }

    j(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, k kVar, n.a aVar, Pools.Pool pool) {
        this(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, kVar, aVar, pool, A);
    }

    private GlideExecutor f() {
        return this.f10789o ? this.f10784j : this.f10790p ? this.f10785k : this.f10783i;
    }

    private boolean i() {
        return this.f10796v || this.f10794t || this.f10799y;
    }

    private synchronized void m() {
        if (this.f10787m == null) {
            throw new IllegalArgumentException();
        }
        this.f10776a.clear();
        this.f10787m = null;
        this.f10797w = null;
        this.f10792r = null;
        this.f10796v = false;
        this.f10799y = false;
        this.f10794t = false;
        this.f10800z = false;
        this.f10798x.q(false);
        this.f10798x = null;
        this.f10795u = null;
        this.f10793s = null;
        this.f10779e.release(this);
    }

    synchronized void a(com.bumptech.glide.request.h hVar, Executor executor) {
        try {
            this.f10777b.throwIfRecycled();
            this.f10776a.a(hVar, executor);
            if (this.f10794t) {
                g(1);
                executor.execute(new b(hVar));
            } else if (this.f10796v) {
                g(1);
                executor.execute(new a(hVar));
            } else {
                Preconditions.checkArgument(!this.f10799y, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void b(com.bumptech.glide.request.h hVar) {
        try {
            hVar.onLoadFailed(this.f10795u);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    void c(com.bumptech.glide.request.h hVar) {
        try {
            hVar.onResourceReady(this.f10797w, this.f10793s, this.f10800z);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    void d() {
        if (i()) {
            return;
        }
        this.f10799y = true;
        this.f10798x.cancel();
        this.f10781g.onEngineJobCancelled(this, this.f10787m);
    }

    void e() {
        n nVar;
        synchronized (this) {
            try {
                this.f10777b.throwIfRecycled();
                Preconditions.checkArgument(i(), "Not yet complete!");
                int iDecrementAndGet = this.f10786l.decrementAndGet();
                Preconditions.checkArgument(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    nVar = this.f10797w;
                    m();
                } else {
                    nVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVar != null) {
            nVar.d();
        }
    }

    synchronized void g(int i10) {
        n nVar;
        Preconditions.checkArgument(i(), "Not yet complete!");
        if (this.f10786l.getAndAdd(i10) == 0 && (nVar = this.f10797w) != null) {
            nVar.a();
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.f
    @NonNull
    public StateVerifier getVerifier() {
        return this.f10777b;
    }

    synchronized j h(s.b bVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f10787m = bVar;
        this.f10788n = z10;
        this.f10789o = z11;
        this.f10790p = z12;
        this.f10791q = z13;
        return this;
    }

    void j() {
        synchronized (this) {
            try {
                this.f10777b.throwIfRecycled();
                if (this.f10799y) {
                    m();
                    return;
                }
                if (this.f10776a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f10796v) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f10796v = true;
                s.b bVar = this.f10787m;
                e eVarC = this.f10776a.c();
                g(eVarC.size() + 1);
                this.f10781g.onEngineJobComplete(this, bVar, null);
                for (d dVar : eVarC) {
                    dVar.f10806b.execute(new a(dVar.f10805a));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k() {
        synchronized (this) {
            try {
                this.f10777b.throwIfRecycled();
                if (this.f10799y) {
                    this.f10792r.recycle();
                    m();
                    return;
                }
                if (this.f10776a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f10794t) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f10797w = this.f10780f.build(this.f10792r, this.f10788n, this.f10787m, this.f10778c);
                this.f10794t = true;
                e eVarC = this.f10776a.c();
                g(eVarC.size() + 1);
                this.f10781g.onEngineJobComplete(this, this.f10787m, this.f10797w);
                for (d dVar : eVarC) {
                    dVar.f10806b.execute(new b(dVar.f10805a));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean l() {
        return this.f10791q;
    }

    synchronized void n(com.bumptech.glide.request.h hVar) {
        try {
            this.f10777b.throwIfRecycled();
            this.f10776a.e(hVar);
            if (this.f10776a.isEmpty()) {
                d();
                if (this.f10794t || this.f10796v) {
                    if (this.f10786l.get() == 0) {
                        m();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void onLoadFailed(GlideException glideException) {
        synchronized (this) {
            this.f10795u = glideException;
        }
        j();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void onResourceReady(s sVar, DataSource dataSource, boolean z10) {
        synchronized (this) {
            this.f10792r = sVar;
            this.f10793s = dataSource;
            this.f10800z = z10;
        }
        k();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void reschedule(DecodeJob decodeJob) {
        f().execute(decodeJob);
    }

    public synchronized void start(DecodeJob decodeJob) {
        try {
            this.f10798x = decodeJob;
            (decodeJob.x() ? this.f10782h : f()).execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    j(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, k kVar, n.a aVar, Pools.Pool pool, c cVar) {
        this.f10776a = new e();
        this.f10777b = StateVerifier.newInstance();
        this.f10786l = new AtomicInteger();
        this.f10782h = glideExecutor;
        this.f10783i = glideExecutor2;
        this.f10784j = glideExecutor3;
        this.f10785k = glideExecutor4;
        this.f10781g = kVar;
        this.f10778c = aVar;
        this.f10779e = pool;
        this.f10780f = cVar;
    }
}
