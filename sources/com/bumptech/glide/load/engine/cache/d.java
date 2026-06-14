package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.engine.cache.a;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d implements a.InterfaceC0156a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10691b;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10692a;

        a(String str) {
            this.f10692a = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File getCacheDirectory() {
            return new File(this.f10692a);
        }
    }

    class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10694b;

        b(String str, String str2) {
            this.f10693a = str;
            this.f10694b = str2;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File getCacheDirectory() {
            return new File(this.f10693a, this.f10694b);
        }
    }

    public interface c {
        File getCacheDirectory();
    }

    public d(String str, long j10) {
        this(new a(str), j10);
    }

    @Override // com.bumptech.glide.load.engine.cache.a.InterfaceC0156a
    public com.bumptech.glide.load.engine.cache.a build() {
        File cacheDirectory = this.f10691b.getCacheDirectory();
        if (cacheDirectory == null) {
            return null;
        }
        if (cacheDirectory.isDirectory() || cacheDirectory.mkdirs()) {
            return DiskLruCacheWrapper.create(cacheDirectory, this.f10690a);
        }
        return null;
    }

    public d(String str, String str2, long j10) {
        this(new b(str, str2), j10);
    }

    public d(c cVar, long j10) {
        this.f10690a = j10;
        this.f10691b = cVar;
    }
}
