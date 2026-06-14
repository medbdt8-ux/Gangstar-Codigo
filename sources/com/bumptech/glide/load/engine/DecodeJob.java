package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class DecodeJob implements e.a, Runnable, Comparable, FactoryPools.f {
    private Object A;
    private DataSource B;
    private com.bumptech.glide.load.data.d C;
    private volatile com.bumptech.glide.load.engine.e D;
    private volatile boolean E;
    private volatile boolean F;
    private boolean G;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f10609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Pools.Pool f10610f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.b f10613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private s.b f10614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Priority f10615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f10616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f10617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h f10619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private s.d f10620p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f10621q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10622r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Stage f10623s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private RunReason f10624t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f10625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f10626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f10627w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Thread f10628x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private s.b f10629y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private s.b f10630z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.f f10606a = new com.bumptech.glide.load.engine.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f10607b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StateVerifier f10608c = StateVerifier.newInstance();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f10611g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f10612h = new f();

    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f10644c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f10644c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10644c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f10643b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10643b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10643b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10643b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10643b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f10642a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10642a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10642a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b {
        void onLoadFailed(GlideException glideException);

        void onResourceReady(s sVar, DataSource dataSource, boolean z10);

        void reschedule(DecodeJob decodeJob);
    }

    private final class c implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSource f10645a;

        c(DataSource dataSource) {
            this.f10645a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.g.a
        @NonNull
        public s onResourceDecoded(@NonNull s sVar) {
            return DecodeJob.this.p(this.f10645a, sVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s.b f10647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s.f f10648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r f10649c;

        d() {
        }

        void a() {
            this.f10647a = null;
            this.f10648b = null;
            this.f10649c = null;
        }

        void b(e eVar, s.d dVar) {
            GlideTrace.beginSection("DecodeJob.encode");
            try {
                eVar.getDiskCache().put(this.f10647a, new com.bumptech.glide.load.engine.d(this.f10648b, this.f10649c, dVar));
            } finally {
                this.f10649c.d();
                GlideTrace.endSection();
            }
        }

        boolean c() {
            return this.f10649c != null;
        }

        void d(s.b bVar, s.f fVar, r rVar) {
            this.f10647a = bVar;
            this.f10648b = fVar;
            this.f10649c = rVar;
        }
    }

    interface e {
        com.bumptech.glide.load.engine.cache.a getDiskCache();
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10652c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f10652c || z10 || this.f10651b) && this.f10650a;
        }

        synchronized boolean b() {
            this.f10651b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f10652c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f10650a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f10651b = false;
            this.f10650a = false;
            this.f10652c = false;
        }
    }

    DecodeJob(e eVar, Pools.Pool pool) {
        this.f10609e = eVar;
        this.f10610f = pool;
    }

    private s a(com.bumptech.glide.load.data.d dVar, Object obj, DataSource dataSource) {
        if (obj == null) {
            dVar.cleanup();
            return null;
        }
        try {
            long logTime = LogTime.getLogTime();
            s sVarB = b(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                i("Decoded result " + sVarB, logTime);
            }
            return sVarB;
        } finally {
            dVar.cleanup();
        }
    }

    private s b(Object obj, DataSource dataSource) {
        return u(obj, dataSource, this.f10606a.h(obj.getClass()));
    }

    private void c() {
        s sVarA;
        if (Log.isLoggable("DecodeJob", 2)) {
            j("Retrieved data", this.f10625u, "data: " + this.A + ", cache key: " + this.f10629y + ", fetcher: " + this.C);
        }
        try {
            sVarA = a(this.C, this.A, this.B);
        } catch (GlideException e10) {
            e10.f(this.f10630z, this.B);
            this.f10607b.add(e10);
            sVarA = null;
        }
        if (sVarA != null) {
            l(sVarA, this.B, this.G);
        } else {
            t();
        }
    }

    private com.bumptech.glide.load.engine.e d() {
        int i10 = a.f10643b[this.f10623s.ordinal()];
        if (i10 == 1) {
            return new t(this.f10606a, this);
        }
        if (i10 == 2) {
            return new com.bumptech.glide.load.engine.b(this.f10606a, this);
        }
        if (i10 == 3) {
            return new w(this.f10606a, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f10623s);
    }

    private Stage e(Stage stage) {
        int i10 = a.f10643b[stage.ordinal()];
        if (i10 == 1) {
            return this.f10619o.decodeCachedData() ? Stage.DATA_CACHE : e(Stage.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f10626v ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return Stage.FINISHED;
        }
        if (i10 == 5) {
            return this.f10619o.decodeCachedResource() ? Stage.RESOURCE_CACHE : e(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    private s.d f(DataSource dataSource) {
        s.d dVar = this.f10620p;
        if (Build.VERSION.SDK_INT < 26) {
            return dVar;
        }
        boolean z10 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f10606a.x();
        Option option = com.bumptech.glide.load.resource.bitmap.p.f11024j;
        Boolean bool = (Boolean) dVar.get(option);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return dVar;
        }
        s.d dVar2 = new s.d();
        dVar2.putAll(this.f10620p);
        dVar2.set(option, Boolean.valueOf(z10));
        return dVar2;
    }

    private int g() {
        return this.f10615k.ordinal();
    }

    private void i(String str, long j10) {
        j(str, j10, null);
    }

    private void j(String str, long j10, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(LogTime.getElapsedMillis(j10));
        sb2.append(", load key: ");
        sb2.append(this.f10616l);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void k(s sVar, DataSource dataSource, boolean z10) {
        w();
        this.f10621q.onResourceReady(sVar, dataSource, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l(s sVar, DataSource dataSource, boolean z10) {
        r rVar;
        GlideTrace.beginSection("DecodeJob.notifyEncodeAndRelease");
        try {
            if (sVar instanceof o) {
                ((o) sVar).initialize();
            }
            if (this.f10611g.c()) {
                sVar = r.b(sVar);
                rVar = sVar;
            } else {
                rVar = 0;
            }
            k(sVar, dataSource, z10);
            this.f10623s = Stage.ENCODE;
            try {
                if (this.f10611g.c()) {
                    this.f10611g.b(this.f10609e, this.f10620p);
                }
                n();
                GlideTrace.endSection();
            } finally {
                if (rVar != 0) {
                    rVar.d();
                }
            }
        } catch (Throwable th) {
            GlideTrace.endSection();
            throw th;
        }
    }

    private void m() {
        w();
        this.f10621q.onLoadFailed(new GlideException("Failed to load resource", new ArrayList(this.f10607b)));
        o();
    }

    private void n() {
        if (this.f10612h.b()) {
            r();
        }
    }

    private void o() {
        if (this.f10612h.c()) {
            r();
        }
    }

    private void r() {
        this.f10612h.e();
        this.f10611g.a();
        this.f10606a.a();
        this.E = false;
        this.f10613i = null;
        this.f10614j = null;
        this.f10620p = null;
        this.f10615k = null;
        this.f10616l = null;
        this.f10621q = null;
        this.f10623s = null;
        this.D = null;
        this.f10628x = null;
        this.f10629y = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.f10625u = 0L;
        this.F = false;
        this.f10627w = null;
        this.f10607b.clear();
        this.f10610f.release(this);
    }

    private void s(RunReason runReason) {
        this.f10624t = runReason;
        this.f10621q.reschedule(this);
    }

    private void t() {
        this.f10628x = Thread.currentThread();
        this.f10625u = LogTime.getLogTime();
        boolean zStartNext = false;
        while (!this.F && this.D != null && !(zStartNext = this.D.startNext())) {
            this.f10623s = e(this.f10623s);
            this.D = d();
            if (this.f10623s == Stage.SOURCE) {
                s(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f10623s == Stage.FINISHED || this.F) && !zStartNext) {
            m();
        }
    }

    private s u(Object obj, DataSource dataSource, q qVar) {
        s.d dVarF = f(dataSource);
        com.bumptech.glide.load.data.e rewinder = this.f10613i.getRegistry().getRewinder(obj);
        try {
            return qVar.load(rewinder, dVarF, this.f10617m, this.f10618n, new c(dataSource));
        } finally {
            rewinder.cleanup();
        }
    }

    private void v() {
        int i10 = a.f10642a[this.f10624t.ordinal()];
        if (i10 == 1) {
            this.f10623s = e(Stage.INITIALIZE);
            this.D = d();
            t();
        } else if (i10 == 2) {
            t();
        } else {
            if (i10 == 3) {
                c();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f10624t);
        }
    }

    private void w() {
        Throwable th;
        this.f10608c.throwIfRecycled();
        if (!this.E) {
            this.E = true;
            return;
        }
        if (this.f10607b.isEmpty()) {
            th = null;
        } else {
            List list = this.f10607b;
            th = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    public void cancel() {
        this.F = true;
        com.bumptech.glide.load.engine.e eVar = this.D;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.f
    @NonNull
    public StateVerifier getVerifier() {
        return this.f10608c;
    }

    DecodeJob h(com.bumptech.glide.b bVar, Object obj, l lVar, s.b bVar2, int i10, int i11, Class cls, Class cls2, Priority priority, h hVar, Map map, boolean z10, boolean z11, boolean z12, s.d dVar, b bVar3, int i12) {
        this.f10606a.v(bVar, obj, bVar2, i10, i11, hVar, cls, cls2, priority, dVar, map, z10, z11, this.f10609e);
        this.f10613i = bVar;
        this.f10614j = bVar2;
        this.f10615k = priority;
        this.f10616l = lVar;
        this.f10617m = i10;
        this.f10618n = i11;
        this.f10619o = hVar;
        this.f10626v = z12;
        this.f10620p = dVar;
        this.f10621q = bVar3;
        this.f10622r = i12;
        this.f10624t = RunReason.INITIALIZE;
        this.f10627w = obj;
        return this;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void onDataFetcherFailed(s.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource) {
        dVar.cleanup();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.g(bVar, dataSource, dVar.getDataClass());
        this.f10607b.add(glideException);
        if (Thread.currentThread() != this.f10628x) {
            s(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            t();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void onDataFetcherReady(s.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, s.b bVar2) {
        this.f10629y = bVar;
        this.A = obj;
        this.C = dVar;
        this.B = dataSource;
        this.f10630z = bVar2;
        this.G = bVar != this.f10606a.c().get(0);
        if (Thread.currentThread() != this.f10628x) {
            s(RunReason.DECODE_DATA);
            return;
        }
        GlideTrace.beginSection("DecodeJob.decodeFromRetrievedData");
        try {
            c();
        } finally {
            GlideTrace.endSection();
        }
    }

    s p(DataSource dataSource, s sVar) {
        s sVarTransform;
        s.g gVar;
        EncodeStrategy encodeStrategy;
        s.b cVar;
        Class<?> cls = sVar.get().getClass();
        s.f fVarN = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            s.g gVarS = this.f10606a.s(cls);
            gVar = gVarS;
            sVarTransform = gVarS.transform(this.f10613i, sVar, this.f10617m, this.f10618n);
        } else {
            sVarTransform = sVar;
            gVar = null;
        }
        if (!sVar.equals(sVarTransform)) {
            sVar.recycle();
        }
        if (this.f10606a.w(sVarTransform)) {
            fVarN = this.f10606a.n(sVarTransform);
            encodeStrategy = fVarN.getEncodeStrategy(this.f10620p);
        } else {
            encodeStrategy = EncodeStrategy.NONE;
        }
        s.f fVar = fVarN;
        if (!this.f10619o.isResourceCacheable(!this.f10606a.y(this.f10629y), dataSource, encodeStrategy)) {
            return sVarTransform;
        }
        if (fVar == null) {
            throw new Registry.NoResultEncoderAvailableException(sVarTransform.get().getClass());
        }
        int i10 = a.f10644c[encodeStrategy.ordinal()];
        if (i10 == 1) {
            cVar = new com.bumptech.glide.load.engine.c(this.f10629y, this.f10614j);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            cVar = new u(this.f10606a.b(), this.f10629y, this.f10614j, this.f10617m, this.f10618n, gVar, cls, this.f10620p);
        }
        r rVarB = r.b(sVarTransform);
        this.f10611g.d(cVar, fVar, rVarB);
        return rVarB;
    }

    void q(boolean z10) {
        if (this.f10612h.d(z10)) {
            r();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void reschedule() {
        s(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // java.lang.Runnable
    public void run() {
        GlideTrace.beginSectionFormat("DecodeJob#run(reason=%s, model=%s)", this.f10624t, this.f10627w);
        com.bumptech.glide.load.data.d dVar = this.C;
        try {
            try {
                if (this.F) {
                    m();
                    if (dVar != null) {
                        dVar.cleanup();
                    }
                    GlideTrace.endSection();
                    return;
                }
                v();
                if (dVar != null) {
                    dVar.cleanup();
                }
                GlideTrace.endSection();
            } catch (Throwable th) {
                if (dVar != null) {
                    dVar.cleanup();
                }
                GlideTrace.endSection();
                throw th;
            }
        } catch (CallbackException e10) {
            throw e10;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.F + ", stage: " + this.f10623s, th2);
            }
            if (this.f10623s != Stage.ENCODE) {
                this.f10607b.add(th2);
                m();
            }
            if (!this.F) {
                throw th2;
            }
            throw th2;
        }
    }

    boolean x() {
        Stage stageE = e(Stage.INITIALIZE);
        return stageE == Stage.RESOURCE_CACHE || stageE == Stage.DATA_CACHE;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull DecodeJob decodeJob) {
        int iG = g() - decodeJob.g();
        return iG == 0 ? this.f10622r - decodeJob.f10622r : iG;
    }
}
