package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class w implements e, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f10856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f10857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f10858c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile b f10859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f10860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile g.a f10861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile c f10862h;

    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.a f10863a;

        a(g.a aVar) {
            this.f10863a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void onDataReady(@Nullable Object obj) {
            if (w.this.c(this.f10863a)) {
                w.this.d(this.f10863a, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void onLoadFailed(@NonNull Exception exc) {
            if (w.this.c(this.f10863a)) {
                w.this.e(this.f10863a, exc);
            }
        }
    }

    w(f fVar, e.a aVar) {
        this.f10856a = fVar;
        this.f10857b = aVar;
    }

    private boolean a(Object obj) throws Throwable {
        long logTime = LogTime.getLogTime();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e eVarO = this.f10856a.o(obj);
            Object objRewindAndGet = eVarO.rewindAndGet();
            s.a aVarQ = this.f10856a.q(objRewindAndGet);
            d dVar = new d(aVarQ, objRewindAndGet, this.f10856a.k());
            c cVar = new c(this.f10861g.f10909a, this.f10856a.p());
            com.bumptech.glide.load.engine.cache.a aVarD = this.f10856a.d();
            aVarD.put(cVar, dVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + cVar + ", data: " + obj + ", encoder: " + aVarQ + ", duration: " + LogTime.getElapsedMillis(logTime));
            }
            if (aVarD.get(cVar) != null) {
                this.f10862h = cVar;
                this.f10859e = new b(Collections.singletonList(this.f10861g.f10909a), this.f10856a, this);
                this.f10861g.f10911c.cleanup();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f10862h + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f10857b.onDataFetcherReady(this.f10861g.f10909a, eVarO.rewindAndGet(), this.f10861g.f10911c, this.f10861g.f10911c.getDataSource(), this.f10861g.f10909a);
                return false;
            } catch (Throwable th) {
                th = th;
                z10 = true;
                if (!z10) {
                    this.f10861g.f10911c.cleanup();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean b() {
        return this.f10858c < this.f10856a.g().size();
    }

    private void f(g.a aVar) {
        this.f10861g.f10911c.loadData(this.f10856a.l(), new a(aVar));
    }

    boolean c(g.a aVar) {
        g.a aVar2 = this.f10861g;
        return aVar2 != null && aVar2 == aVar;
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        g.a aVar = this.f10861g;
        if (aVar != null) {
            aVar.f10911c.cancel();
        }
    }

    void d(g.a aVar, Object obj) {
        h hVarE = this.f10856a.e();
        if (obj != null && hVarE.isDataCacheable(aVar.f10911c.getDataSource())) {
            this.f10860f = obj;
            this.f10857b.reschedule();
        } else {
            e.a aVar2 = this.f10857b;
            s.b bVar = aVar.f10909a;
            com.bumptech.glide.load.data.d dVar = aVar.f10911c;
            aVar2.onDataFetcherReady(bVar, obj, dVar, dVar.getDataSource(), this.f10862h);
        }
    }

    void e(g.a aVar, Exception exc) {
        e.a aVar2 = this.f10857b;
        c cVar = this.f10862h;
        com.bumptech.glide.load.data.d dVar = aVar.f10911c;
        aVar2.onDataFetcherFailed(cVar, exc, dVar, dVar.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void onDataFetcherFailed(s.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource) {
        this.f10857b.onDataFetcherFailed(bVar, exc, dVar, this.f10861g.f10911c.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void onDataFetcherReady(s.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, s.b bVar2) {
        this.f10857b.onDataFetcherReady(bVar, obj, dVar, this.f10861g.f10911c.getDataSource(), bVar);
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void reschedule() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean startNext() {
        if (this.f10860f != null) {
            Object obj = this.f10860f;
            this.f10860f = null;
            try {
                if (!a(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f10859e != null && this.f10859e.startNext()) {
            return true;
        }
        this.f10859e = null;
        this.f10861g = null;
        boolean z10 = false;
        while (!z10 && b()) {
            List listG = this.f10856a.g();
            int i10 = this.f10858c;
            this.f10858c = i10 + 1;
            this.f10861g = (g.a) listG.get(i10);
            if (this.f10861g != null && (this.f10856a.e().isDataCacheable(this.f10861g.f10911c.getDataSource()) || this.f10856a.u(this.f10861g.f10911c.getDataClass()))) {
                f(this.f10861g);
                z10 = true;
            }
        }
        return z10;
    }
}
