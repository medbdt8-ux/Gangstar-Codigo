package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.model.g;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b implements e, d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f10669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f10670c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s.b f10672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f10673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile g.a f10675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private File f10676j;

    b(f fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    private boolean a() {
        return this.f10674h < this.f10673g.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        g.a aVar = this.f10675i;
        if (aVar != null) {
            aVar.f10911c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void onDataReady(Object obj) {
        this.f10670c.onDataFetcherReady(this.f10672f, obj, this.f10675i.f10911c, DataSource.DATA_DISK_CACHE, this.f10672f);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void onLoadFailed(@NonNull Exception exc) {
        this.f10670c.onDataFetcherFailed(this.f10672f, exc, this.f10675i.f10911c, DataSource.DATA_DISK_CACHE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (a() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.f10673g;
        r3 = r7.f10674h;
        r7.f10674h = r3 + 1;
        r7.f10675i = ((com.bumptech.glide.load.model.g) r0.get(r3)).buildLoadData(r7.f10676j, r7.f10669b.t(), r7.f10669b.f(), r7.f10669b.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.f10675i == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.f10669b.u(r7.f10675i.f10911c.getDataClass()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.f10675i.f10911c.loadData(r7.f10669b.l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.f10675i = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r2 != false) goto L40;
     */
    @Override // com.bumptech.glide.load.engine.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startNext() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            com.bumptech.glide.util.pool.GlideTrace.beginSection(r0)
        L5:
            java.util.List r0 = r7.f10673g     // Catch: java.lang.Throwable -> L68
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L6e
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L12
            goto L6e
        L12:
            r0 = 0
            r7.f10675i = r0     // Catch: java.lang.Throwable -> L68
        L15:
            if (r2 != 0) goto L6a
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L6a
            java.util.List r0 = r7.f10673g     // Catch: java.lang.Throwable -> L68
            int r3 = r7.f10674h     // Catch: java.lang.Throwable -> L68
            int r4 = r3 + 1
            r7.f10674h = r4     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.g r0 = (com.bumptech.glide.load.model.g) r0     // Catch: java.lang.Throwable -> L68
            java.io.File r3 = r7.f10676j     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r4 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            int r4 = r4.t()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r5 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            int r5 = r5.f()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r6 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            s.d r6 = r6.k()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.g$a r0 = r0.buildLoadData(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L68
            r7.f10675i = r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.g$a r0 = r7.f10675i     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            com.bumptech.glide.load.engine.f r0 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.g$a r3 = r7.f10675i     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.d r3 = r3.f10911c     // Catch: java.lang.Throwable -> L68
            java.lang.Class r3 = r3.getDataClass()     // Catch: java.lang.Throwable -> L68
            boolean r0 = r0.u(r3)     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            com.bumptech.glide.load.model.g$a r0 = r7.f10675i     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.d r0 = r0.f10911c     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r2 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.Priority r2 = r2.l()     // Catch: java.lang.Throwable -> L68
            r0.loadData(r2, r7)     // Catch: java.lang.Throwable -> L68
            r2 = r1
            goto L15
        L68:
            r0 = move-exception
            goto Lb0
        L6a:
            com.bumptech.glide.util.pool.GlideTrace.endSection()
            return r2
        L6e:
            int r0 = r7.f10671e     // Catch: java.lang.Throwable -> L68
            int r0 = r0 + r1
            r7.f10671e = r0     // Catch: java.lang.Throwable -> L68
            java.util.List r1 = r7.f10668a     // Catch: java.lang.Throwable -> L68
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L68
            if (r0 < r1) goto L7f
            com.bumptech.glide.util.pool.GlideTrace.endSection()
            return r2
        L7f:
            java.util.List r0 = r7.f10668a     // Catch: java.lang.Throwable -> L68
            int r1 = r7.f10671e     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L68
            s.b r0 = (s.b) r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.c r1 = new com.bumptech.glide.load.engine.c     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r3 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            s.b r3 = r3.p()     // Catch: java.lang.Throwable -> L68
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r3 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.cache.a r3 = r3.d()     // Catch: java.lang.Throwable -> L68
            java.io.File r1 = r3.get(r1)     // Catch: java.lang.Throwable -> L68
            r7.f10676j = r1     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L5
            r7.f10672f = r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r0 = r7.f10669b     // Catch: java.lang.Throwable -> L68
            java.util.List r0 = r0.j(r1)     // Catch: java.lang.Throwable -> L68
            r7.f10673g = r0     // Catch: java.lang.Throwable -> L68
            r7.f10674h = r2     // Catch: java.lang.Throwable -> L68
            goto L5
        Lb0:
            com.bumptech.glide.util.pool.GlideTrace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.b.startNext():boolean");
    }

    b(List list, f fVar, e.a aVar) {
        this.f10671e = -1;
        this.f10668a = list;
        this.f10669b = fVar;
        this.f10670c = aVar;
    }
}
