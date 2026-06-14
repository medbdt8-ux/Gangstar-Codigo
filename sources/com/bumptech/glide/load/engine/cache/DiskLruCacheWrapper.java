package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.engine.cache.a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class DiskLruCacheWrapper implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static DiskLruCacheWrapper f10679f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f10681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10682c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DiskLruCache f10684e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f10683d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u.d f10680a = new u.d();

    protected DiskLruCacheWrapper(File file, long j10) {
        this.f10681b = file;
        this.f10682c = j10;
    }

    private synchronized DiskLruCache a() {
        try {
            if (this.f10684e == null) {
                this.f10684e = DiskLruCache.open(this.f10681b, 1, 1, this.f10682c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10684e;
    }

    private synchronized void b() {
        this.f10684e = null;
    }

    public static a create(File file, long j10) {
        return new DiskLruCacheWrapper(file, j10);
    }

    @Deprecated
    public static synchronized a get(File file, long j10) {
        try {
            if (f10679f == null) {
                f10679f = new DiskLruCacheWrapper(file, j10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10679f;
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public synchronized void clear() {
        try {
            try {
                a().delete();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            }
        } finally {
            b();
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public void delete(s.b bVar) {
        try {
            a().remove(this.f10680a.getSafeKey(bVar));
        } catch (IOException e10) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", e10);
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public void put(s.b bVar, a.b bVar2) {
        DiskLruCache diskLruCacheA;
        String safeKey = this.f10680a.getSafeKey(bVar);
        this.f10683d.a(safeKey);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + safeKey + " for for Key: " + bVar);
            }
            try {
                diskLruCacheA = a();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
            if (diskLruCacheA.get(safeKey) != null) {
                return;
            }
            DiskLruCache.c cVarEdit = diskLruCacheA.edit(safeKey);
            if (cVarEdit == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + safeKey);
            }
            try {
                if (bVar2.write(cVarEdit.getFile(0))) {
                    cVarEdit.commit();
                }
                cVarEdit.abortUnlessCommitted();
            } catch (Throwable th) {
                cVarEdit.abortUnlessCommitted();
                throw th;
            }
        } finally {
            this.f10683d.b(safeKey);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public File get(s.b bVar) {
        String safeKey = this.f10680a.getSafeKey(bVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + safeKey + " for for Key: " + bVar);
        }
        try {
            DiskLruCache.e eVar = a().get(safeKey);
            if (eVar != null) {
                return eVar.getFile(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }
}
