package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;
import u.b;

/* JADX INFO: loaded from: classes.dex */
public class i implements k, b.a, n.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f10750i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f10751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f10752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u.b f10753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f10754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f10755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f10756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f10757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f10758h;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DecodeJob.e f10759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Pools.Pool f10760b = FactoryPools.threadSafe(150, new C0157a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10761c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.i$a$a, reason: collision with other inner class name */
        class C0157a implements FactoryPools.d {
            C0157a() {
            }

            @Override // com.bumptech.glide.util.pool.FactoryPools.d
            public DecodeJob create() {
                a aVar = a.this;
                return new DecodeJob(aVar.f10759a, aVar.f10760b);
            }
        }

        a(DecodeJob.e eVar) {
            this.f10759a = eVar;
        }

        DecodeJob a(com.bumptech.glide.b bVar, Object obj, l lVar, s.b bVar2, int i10, int i11, Class cls, Class cls2, Priority priority, h hVar, Map map, boolean z10, boolean z11, boolean z12, s.d dVar, DecodeJob.b bVar3) {
            DecodeJob decodeJob = (DecodeJob) Preconditions.checkNotNull((DecodeJob) this.f10760b.acquire());
            int i12 = this.f10761c;
            this.f10761c = i12 + 1;
            return decodeJob.h(bVar, obj, lVar, bVar2, i10, i11, cls, cls2, priority, hVar, map, z10, z11, z12, dVar, bVar3, i12);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final GlideExecutor f10763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final GlideExecutor f10764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final GlideExecutor f10765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final GlideExecutor f10766d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final k f10767e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n.a f10768f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Pools.Pool f10769g = FactoryPools.threadSafe(150, new a());

        class a implements FactoryPools.d {
            a() {
            }

            @Override // com.bumptech.glide.util.pool.FactoryPools.d
            public j create() {
                b bVar = b.this;
                return new j(bVar.f10763a, bVar.f10764b, bVar.f10765c, bVar.f10766d, bVar.f10767e, bVar.f10768f, bVar.f10769g);
            }
        }

        b(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, k kVar, n.a aVar) {
            this.f10763a = glideExecutor;
            this.f10764b = glideExecutor2;
            this.f10765c = glideExecutor3;
            this.f10766d = glideExecutor4;
            this.f10767e = kVar;
            this.f10768f = aVar;
        }

        j a(s.b bVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((j) Preconditions.checkNotNull((j) this.f10769g.acquire())).h(bVar, z10, z11, z12, z13);
        }

        void b() {
            Executors.shutdownAndAwaitTermination(this.f10763a);
            Executors.shutdownAndAwaitTermination(this.f10764b);
            Executors.shutdownAndAwaitTermination(this.f10765c);
            Executors.shutdownAndAwaitTermination(this.f10766d);
        }
    }

    private static class c implements DecodeJob.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0156a f10771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile com.bumptech.glide.load.engine.cache.a f10772b;

        c(a.InterfaceC0156a interfaceC0156a) {
            this.f10771a = interfaceC0156a;
        }

        synchronized void a() {
            if (this.f10772b == null) {
                return;
            }
            this.f10772b.clear();
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public com.bumptech.glide.load.engine.cache.a getDiskCache() {
            if (this.f10772b == null) {
                synchronized (this) {
                    try {
                        if (this.f10772b == null) {
                            this.f10772b = this.f10771a.build();
                        }
                        if (this.f10772b == null) {
                            this.f10772b = new com.bumptech.glide.load.engine.cache.b();
                        }
                    } finally {
                    }
                }
            }
            return this.f10772b;
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f10773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.request.h f10774b;

        d(com.bumptech.glide.request.h hVar, j jVar) {
            this.f10774b = hVar;
            this.f10773a = jVar;
        }

        public void cancel() {
            synchronized (i.this) {
                this.f10773a.n(this.f10774b);
            }
        }
    }

    public i(u.b bVar, a.InterfaceC0156a interfaceC0156a, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, boolean z10) {
        this(bVar, interfaceC0156a, glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, null, null, null, null, null, null, z10);
    }

    private n a(s.b bVar) {
        s sVarRemove = this.f10753c.remove(bVar);
        if (sVarRemove == null) {
            return null;
        }
        return sVarRemove instanceof n ? (n) sVarRemove : new n(sVarRemove, true, true, bVar, this);
    }

    private n b(s.b bVar) {
        n nVarE = this.f10758h.e(bVar);
        if (nVarE != null) {
            nVarE.a();
        }
        return nVarE;
    }

    private n c(s.b bVar) {
        n nVarA = a(bVar);
        if (nVarA != null) {
            nVarA.a();
            this.f10758h.a(bVar, nVarA);
        }
        return nVarA;
    }

    private n d(l lVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        n nVarB = b(lVar);
        if (nVarB != null) {
            if (f10750i) {
                e("Loaded resource from active resources", j10, lVar);
            }
            return nVarB;
        }
        n nVarC = c(lVar);
        if (nVarC == null) {
            return null;
        }
        if (f10750i) {
            e("Loaded resource from cache", j10, lVar);
        }
        return nVarC;
    }

    private static void e(String str, long j10, s.b bVar) {
        Log.v("Engine", str + " in " + LogTime.getElapsedMillis(j10) + "ms, key: " + bVar);
    }

    private d f(com.bumptech.glide.b bVar, Object obj, s.b bVar2, int i10, int i11, Class cls, Class cls2, Priority priority, h hVar, Map map, boolean z10, boolean z11, s.d dVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.h hVar2, Executor executor, l lVar, long j10) {
        j jVarA = this.f10751a.a(lVar, z15);
        if (jVarA != null) {
            jVarA.a(hVar2, executor);
            if (f10750i) {
                e("Added to existing load", j10, lVar);
            }
            return new d(hVar2, jVarA);
        }
        j jVarA2 = this.f10754d.a(lVar, z12, z13, z14, z15);
        DecodeJob decodeJobA = this.f10757g.a(bVar, obj, lVar, bVar2, i10, i11, cls, cls2, priority, hVar, map, z10, z11, z15, dVar, jVarA2);
        this.f10751a.c(lVar, jVarA2);
        jVarA2.a(hVar2, executor);
        jVarA2.start(decodeJobA);
        if (f10750i) {
            e("Started new load", j10, lVar);
        }
        return new d(hVar2, jVarA2);
    }

    public void clearDiskCache() {
        this.f10756f.getDiskCache().clear();
    }

    public <R> d load(com.bumptech.glide.b bVar, Object obj, s.b bVar2, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, s.g> map, boolean z10, boolean z11, s.d dVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.h hVar2, Executor executor) {
        long logTime = f10750i ? LogTime.getLogTime() : 0L;
        l lVarA = this.f10752b.a(obj, bVar2, i10, i11, map, cls, cls2, dVar);
        synchronized (this) {
            try {
                n nVarD = d(lVarA, z12, logTime);
                if (nVarD == null) {
                    return f(bVar, obj, bVar2, i10, i11, cls, cls2, priority, hVar, map, z10, z11, dVar, z12, z13, z14, z15, hVar2, executor, lVarA, logTime);
                }
                hVar2.onResourceReady(nVarD, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void onEngineJobCancelled(j jVar, s.b bVar) {
        this.f10751a.d(bVar, jVar);
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void onEngineJobComplete(j jVar, s.b bVar, n nVar) {
        if (nVar != null) {
            try {
                if (nVar.c()) {
                    this.f10758h.a(bVar, nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10751a.d(bVar, jVar);
    }

    @Override // com.bumptech.glide.load.engine.n.a
    public void onResourceReleased(s.b bVar, n nVar) {
        this.f10758h.d(bVar);
        if (nVar.c()) {
            this.f10753c.put(bVar, nVar);
        } else {
            this.f10755e.a(nVar, false);
        }
    }

    @Override // u.b.a
    public void onResourceRemoved(@NonNull s sVar) {
        this.f10755e.a(sVar, true);
    }

    public void release(s sVar) {
        if (!(sVar instanceof n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((n) sVar).d();
    }

    @VisibleForTesting
    public void shutdown() {
        this.f10754d.b();
        this.f10756f.a();
        this.f10758h.g();
    }

    i(u.b bVar, a.InterfaceC0156a interfaceC0156a, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, p pVar, m mVar, com.bumptech.glide.load.engine.a aVar, b bVar2, a aVar2, v vVar, boolean z10) {
        this.f10753c = bVar;
        c cVar = new c(interfaceC0156a);
        this.f10756f = cVar;
        com.bumptech.glide.load.engine.a aVar3 = aVar == null ? new com.bumptech.glide.load.engine.a(z10) : aVar;
        this.f10758h = aVar3;
        aVar3.f(this);
        this.f10752b = mVar == null ? new m() : mVar;
        this.f10751a = pVar == null ? new p() : pVar;
        this.f10754d = bVar2 == null ? new b(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, this, this) : bVar2;
        this.f10757g = aVar2 == null ? new a(cVar) : aVar2;
        this.f10755e = vVar == null ? new v() : vVar;
        bVar.setResourceRemovedListener(this);
    }
}
