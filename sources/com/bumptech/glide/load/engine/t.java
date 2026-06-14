package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.util.pool.GlideTrace;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class t implements e, d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f10835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f10836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10837c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10838e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s.b f10839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f10840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile g.a f10842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private File f10843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private u f10844k;

    t(f fVar, e.a aVar) {
        this.f10836b = fVar;
        this.f10835a = aVar;
    }

    private boolean a() {
        return this.f10841h < this.f10840g.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        g.a aVar = this.f10842i;
        if (aVar != null) {
            aVar.f10911c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void onDataReady(Object obj) {
        this.f10835a.onDataFetcherReady(this.f10839f, obj, this.f10842i.f10911c, DataSource.RESOURCE_DISK_CACHE, this.f10844k);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void onLoadFailed(@NonNull Exception exc) {
        this.f10835a.onDataFetcherFailed(this.f10844k, exc, this.f10842i.f10911c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean startNext() {
        GlideTrace.beginSection("ResourceCacheGenerator.startNext");
        try {
            List listC = this.f10836b.c();
            boolean z10 = false;
            if (listC.isEmpty()) {
                GlideTrace.endSection();
                return false;
            }
            List listM = this.f10836b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f10836b.r())) {
                    GlideTrace.endSection();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f10836b.i() + " to " + this.f10836b.r());
            }
            while (true) {
                if (this.f10840g != null && a()) {
                    this.f10842i = null;
                    while (!z10 && a()) {
                        List list = this.f10840g;
                        int i10 = this.f10841h;
                        this.f10841h = i10 + 1;
                        this.f10842i = ((com.bumptech.glide.load.model.g) list.get(i10)).buildLoadData(this.f10843j, this.f10836b.t(), this.f10836b.f(), this.f10836b.k());
                        if (this.f10842i != null && this.f10836b.u(this.f10842i.f10911c.getDataClass())) {
                            this.f10842i.f10911c.loadData(this.f10836b.l(), this);
                            z10 = true;
                        }
                    }
                    GlideTrace.endSection();
                    return z10;
                }
                int i11 = this.f10838e + 1;
                this.f10838e = i11;
                if (i11 >= listM.size()) {
                    int i12 = this.f10837c + 1;
                    this.f10837c = i12;
                    if (i12 >= listC.size()) {
                        GlideTrace.endSection();
                        return false;
                    }
                    this.f10838e = 0;
                }
                s.b bVar = (s.b) listC.get(this.f10837c);
                Class cls = (Class) listM.get(this.f10838e);
                this.f10844k = new u(this.f10836b.b(), bVar, this.f10836b.p(), this.f10836b.t(), this.f10836b.f(), this.f10836b.s(cls), cls, this.f10836b.k());
                File file = this.f10836b.d().get(this.f10844k);
                this.f10843j = file;
                if (file != null) {
                    this.f10839f = bVar;
                    this.f10840g = this.f10836b.j(file);
                    this.f10841h = 0;
                }
            }
        } catch (Throwable th) {
            GlideTrace.endSection();
            throw th;
        }
    }
}
