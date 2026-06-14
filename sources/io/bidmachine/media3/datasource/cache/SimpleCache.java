package io.bidmachine.media3.datasource.cache;

import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.database.DatabaseIOException;
import io.bidmachine.media3.datasource.cache.Cache;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes9.dex */
public final class SimpleCache implements Cache {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HashSet f58375k = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f58376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CachedContentIndex f58377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CacheFileMetadataIndex f58378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap f58379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Random f58380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f58381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f58382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f58383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Cache.CacheException f58385j;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f58386a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f58386a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (SimpleCache.this) {
                this.f58386a.open();
                SimpleCache.this.g();
                SimpleCache.b(SimpleCache.this);
                throw null;
            }
        }
    }

    @Deprecated
    public SimpleCache(File file, b bVar) {
        this(file, bVar, null, null, false, true);
    }

    static /* synthetic */ b b(SimpleCache simpleCache) {
        simpleCache.getClass();
        return null;
    }

    private void c(SimpleCacheSpan simpleCacheSpan) {
        this.f58377b.getOrAdd(simpleCacheSpan.f58423a).addSpan(simpleCacheSpan);
        this.f58383h += simpleCacheSpan.f58425c;
        k(simpleCacheSpan);
    }

    private static void d(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        Log.e("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    @WorkerThread
    public static void delete(File file, @Nullable o7.a aVar) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.delete();
                return;
            }
            if (aVar != null) {
                long jI = i(fileArrListFiles);
                if (jI != -1) {
                    try {
                        CacheFileMetadataIndex.delete(aVar, jI);
                    } catch (DatabaseIOException unused) {
                        Log.w("SimpleCache", "Failed to delete file metadata: " + jI);
                    }
                    try {
                        CachedContentIndex.delete(aVar, jI);
                    } catch (DatabaseIOException unused2) {
                        Log.w("SimpleCache", "Failed to delete file metadata: " + jI);
                    }
                }
            }
            Util.recursiveDelete(file);
        }
    }

    private static long e(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    private SimpleCacheSpan f(String str, long j10, long j11) {
        SimpleCacheSpan span;
        h hVar = this.f58377b.get(str);
        if (hVar == null) {
            return SimpleCacheSpan.createHole(str, j10, j11);
        }
        while (true) {
            span = hVar.getSpan(j10, j11);
            if (!span.f58426e || ((File) Assertions.checkNotNull(span.f58427f)).length() == span.f58425c) {
                break;
            }
            p();
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (!this.f58376a.exists()) {
            try {
                d(this.f58376a);
            } catch (Cache.CacheException e10) {
                this.f58385j = e10;
                return;
            }
        }
        File[] fileArrListFiles = this.f58376a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f58376a;
            Log.e("SimpleCache", str);
            this.f58385j = new Cache.CacheException(str);
            return;
        }
        long jI = i(fileArrListFiles);
        this.f58382g = jI;
        if (jI == -1) {
            try {
                this.f58382g = e(this.f58376a);
            } catch (IOException e11) {
                String str2 = "Failed to create cache UID: " + this.f58376a;
                Log.e("SimpleCache", str2, e11);
                this.f58385j = new Cache.CacheException(str2, e11);
                return;
            }
        }
        try {
            this.f58377b.initialize(this.f58382g);
            CacheFileMetadataIndex cacheFileMetadataIndex = this.f58378c;
            if (cacheFileMetadataIndex != null) {
                cacheFileMetadataIndex.initialize(this.f58382g);
                Map<String, c> all = this.f58378c.getAll();
                h(this.f58376a, true, fileArrListFiles, all);
                this.f58378c.removeAll(all.keySet());
            } else {
                h(this.f58376a, true, fileArrListFiles, null);
            }
            this.f58377b.removeEmpty();
            try {
                this.f58377b.store();
            } catch (IOException e12) {
                Log.e("SimpleCache", "Storing index file failed", e12);
            }
        } catch (IOException e13) {
            String str3 = "Failed to initialize cache indices: " + this.f58376a;
            Log.e("SimpleCache", str3, e13);
            this.f58385j = new Cache.CacheException(str3, e13);
        }
    }

    private void h(File file, boolean z10, File[] fileArr, Map map) {
        long j10;
        long j11;
        if (fileArr == null || fileArr.length == 0) {
            if (z10) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z10 && name.indexOf(46) == -1) {
                h(file2, false, file2.listFiles(), map);
            } else if (!z10 || (!CachedContentIndex.isIndexFile(name) && !name.endsWith(".uid"))) {
                c cVar = map != null ? (c) map.remove(name) : null;
                if (cVar != null) {
                    j11 = cVar.f58420a;
                    j10 = cVar.f58421b;
                } else {
                    j10 = -9223372036854775807L;
                    j11 = -1;
                }
                SimpleCacheSpan simpleCacheSpanCreateCacheEntry = SimpleCacheSpan.createCacheEntry(file2, j11, j10, this.f58377b);
                if (simpleCacheSpanCreateCacheEntry != null) {
                    c(simpleCacheSpanCreateCacheEntry);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long i(File[] fileArr) {
        int length = fileArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            File file = fileArr[i10];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return n(name);
                } catch (NumberFormatException unused) {
                    Log.e("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    public static synchronized boolean isCacheFolderLocked(File file) {
        return f58375k.contains(file.getAbsoluteFile());
    }

    private static synchronized boolean j(File file) {
        return f58375k.add(file.getAbsoluteFile());
    }

    private void k(SimpleCacheSpan simpleCacheSpan) {
        int size;
        ArrayList arrayList = (ArrayList) this.f58379d.get(simpleCacheSpan.f58423a);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            throw null;
        }
        coil.intercept.a.a(arrayList.get(size));
        throw null;
    }

    private void l(f fVar) {
        int size;
        ArrayList arrayList = (ArrayList) this.f58379d.get(fVar.f58423a);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            throw null;
        }
        coil.intercept.a.a(arrayList.get(size));
        throw null;
    }

    private void m(SimpleCacheSpan simpleCacheSpan, f fVar) {
        int size;
        ArrayList arrayList = (ArrayList) this.f58379d.get(simpleCacheSpan.f58423a);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            throw null;
        }
        coil.intercept.a.a(arrayList.get(size));
        throw null;
    }

    private static long n(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void o(f fVar) {
        h hVar = this.f58377b.get(fVar.f58423a);
        if (hVar == null || !hVar.removeSpan(fVar)) {
            return;
        }
        this.f58383h -= fVar.f58425c;
        if (this.f58378c != null) {
            String name = ((File) Assertions.checkNotNull(fVar.f58427f)).getName();
            try {
                this.f58378c.remove(name);
            } catch (IOException unused) {
                Log.w("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f58377b.maybeRemove(hVar.f58440b);
        l(fVar);
    }

    private void p() {
        ArrayList arrayList = new ArrayList();
        Iterator<h> it = this.f58377b.getAll().iterator();
        while (it.hasNext()) {
            for (SimpleCacheSpan simpleCacheSpan : it.next().getSpans()) {
                if (((File) Assertions.checkNotNull(simpleCacheSpan.f58427f)).length() != simpleCacheSpan.f58425c) {
                    arrayList.add(simpleCacheSpan);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            o((f) arrayList.get(i10));
        }
    }

    private SimpleCacheSpan q(String str, SimpleCacheSpan simpleCacheSpan) {
        boolean z10;
        if (!this.f58381f) {
            return simpleCacheSpan;
        }
        String name = ((File) Assertions.checkNotNull(simpleCacheSpan.f58427f)).getName();
        long j10 = simpleCacheSpan.f58425c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CacheFileMetadataIndex cacheFileMetadataIndex = this.f58378c;
        if (cacheFileMetadataIndex != null) {
            try {
                cacheFileMetadataIndex.set(name, j10, jCurrentTimeMillis);
            } catch (IOException unused) {
                Log.w("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        SimpleCacheSpan lastTouchTimestamp = ((h) Assertions.checkNotNull(this.f58377b.get(str))).setLastTouchTimestamp(simpleCacheSpan, jCurrentTimeMillis, z10);
        m(simpleCacheSpan, lastTouchTimestamp);
        return lastTouchTimestamp;
    }

    private static synchronized void r(File file) {
        f58375k.remove(file.getAbsoluteFile());
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized NavigableSet<f> addListener(String str, Cache.a aVar) {
        try {
            Assertions.checkState(!this.f58384i);
            Assertions.checkNotNull(str);
            Assertions.checkNotNull(aVar);
            ArrayList arrayList = (ArrayList) this.f58379d.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f58379d.put(str, arrayList);
            }
            arrayList.add(aVar);
        } catch (Throwable th) {
            throw th;
        }
        return getCachedSpans(str);
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized void applyContentMetadataMutations(String str, ContentMetadataMutations contentMetadataMutations) throws Cache.CacheException {
        Assertions.checkState(!this.f58384i);
        checkInitialization();
        this.f58377b.applyContentMetadataMutations(str, contentMetadataMutations);
        try {
            this.f58377b.store();
        } catch (IOException e10) {
            throw new Cache.CacheException(e10);
        }
    }

    public synchronized void checkInitialization() throws Cache.CacheException {
        Cache.CacheException cacheException = this.f58385j;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized void commitFile(File file, long j10) throws Cache.CacheException {
        Assertions.checkState(!this.f58384i);
        if (file.exists()) {
            if (j10 == 0) {
                file.delete();
                return;
            }
            SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) Assertions.checkNotNull(SimpleCacheSpan.createCacheEntry(file, j10, this.f58377b));
            h hVar = (h) Assertions.checkNotNull(this.f58377b.get(simpleCacheSpan.f58423a));
            Assertions.checkState(hVar.isFullyLocked(simpleCacheSpan.f58424b, simpleCacheSpan.f58425c));
            long contentLength = ContentMetadata.getContentLength(hVar.getMetadata());
            if (contentLength != -1) {
                Assertions.checkState(simpleCacheSpan.f58424b + simpleCacheSpan.f58425c <= contentLength);
            }
            if (this.f58378c == null) {
                c(simpleCacheSpan);
                this.f58377b.store();
                notifyAll();
                return;
            }
            try {
                this.f58378c.set(file.getName(), simpleCacheSpan.f58425c, simpleCacheSpan.f58428g);
                c(simpleCacheSpan);
                try {
                    this.f58377b.store();
                    notifyAll();
                    return;
                } catch (IOException e10) {
                    throw new Cache.CacheException(e10);
                }
            } catch (IOException e11) {
                throw new Cache.CacheException(e11);
            }
        }
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized long getCacheSpace() {
        Assertions.checkState(!this.f58384i);
        return this.f58383h;
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized long getCachedBytes(String str, long j10, long j11) {
        long j12;
        long j13 = j11 == -1 ? Long.MAX_VALUE : j10 + j11;
        long j14 = j13 < 0 ? Long.MAX_VALUE : j13;
        long j15 = j10;
        j12 = 0;
        while (j15 < j14) {
            long cachedLength = getCachedLength(str, j15, j14 - j15);
            if (cachedLength > 0) {
                j12 += cachedLength;
            } else {
                cachedLength = -cachedLength;
            }
            j15 += cachedLength;
        }
        return j12;
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized long getCachedLength(String str, long j10, long j11) {
        h hVar;
        Assertions.checkState(!this.f58384i);
        if (j11 == -1) {
            j11 = Long.MAX_VALUE;
        }
        hVar = this.f58377b.get(str);
        return hVar != null ? hVar.getCachedBytesLength(j10, j11) : -j11;
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized NavigableSet<f> getCachedSpans(String str) {
        h hVar;
        try {
            Assertions.checkState(!this.f58384i);
            hVar = this.f58377b.get(str);
        } catch (Throwable th) {
            throw th;
        }
        return (hVar == null || hVar.isEmpty()) ? new TreeSet() : new TreeSet((Collection) hVar.getSpans());
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized ContentMetadata getContentMetadata(String str) {
        Assertions.checkState(!this.f58384i);
        return this.f58377b.getContentMetadata(str);
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized Set<String> getKeys() {
        Assertions.checkState(!this.f58384i);
        return new HashSet(this.f58377b.getKeys());
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized long getUid() {
        return this.f58382g;
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized boolean isCached(String str, long j10, long j11) {
        boolean z10;
        z10 = false;
        Assertions.checkState(!this.f58384i);
        h hVar = this.f58377b.get(str);
        if (hVar != null) {
            if (hVar.getCachedBytesLength(j10, j11) >= j11) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized void release() {
        if (this.f58384i) {
            return;
        }
        this.f58379d.clear();
        p();
        try {
            try {
                this.f58377b.store();
                r(this.f58376a);
            } catch (IOException e10) {
                Log.e("SimpleCache", "Storing index file failed", e10);
                r(this.f58376a);
            }
            this.f58384i = true;
        } catch (Throwable th) {
            r(this.f58376a);
            this.f58384i = true;
            throw th;
        }
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized void releaseHoleSpan(f fVar) {
        Assertions.checkState(!this.f58384i);
        h hVar = (h) Assertions.checkNotNull(this.f58377b.get(fVar.f58423a));
        hVar.unlockRange(fVar.f58424b);
        this.f58377b.maybeRemove(hVar.f58440b);
        notifyAll();
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized void removeListener(String str, Cache.a aVar) {
        if (this.f58384i) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f58379d.get(str);
        if (arrayList != null) {
            arrayList.remove(aVar);
            if (arrayList.isEmpty()) {
                this.f58379d.remove(str);
            }
        }
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized void removeResource(String str) {
        Assertions.checkState(!this.f58384i);
        Iterator<f> it = getCachedSpans(str).iterator();
        while (it.hasNext()) {
            o(it.next());
        }
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized void removeSpan(f fVar) {
        Assertions.checkState(!this.f58384i);
        o(fVar);
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized File startFile(String str, long j10, long j11) throws Cache.CacheException {
        try {
            Assertions.checkState(!this.f58384i);
            checkInitialization();
            h hVar = this.f58377b.get(str);
            Assertions.checkNotNull(hVar);
            Assertions.checkState(hVar.isFullyLocked(j10, j11));
            if (!this.f58376a.exists()) {
                d(this.f58376a);
                p();
            }
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    public synchronized f startReadWrite(String str, long j10, long j11) throws InterruptedException, Cache.CacheException {
        f fVarStartReadWriteNonBlocking;
        Assertions.checkState(!this.f58384i);
        checkInitialization();
        while (true) {
            fVarStartReadWriteNonBlocking = startReadWriteNonBlocking(str, j10, j11);
            if (fVarStartReadWriteNonBlocking == null) {
                wait();
            }
        }
        return fVarStartReadWriteNonBlocking;
    }

    @Override // io.bidmachine.media3.datasource.cache.Cache
    @Nullable
    public synchronized f startReadWriteNonBlocking(String str, long j10, long j11) throws Cache.CacheException {
        Assertions.checkState(!this.f58384i);
        checkInitialization();
        SimpleCacheSpan simpleCacheSpanF = f(str, j10, j11);
        if (simpleCacheSpanF.f58426e) {
            return q(str, simpleCacheSpanF);
        }
        if (this.f58377b.getOrAdd(str).lockRange(j10, simpleCacheSpanF.f58425c)) {
            return simpleCacheSpanF;
        }
        return null;
    }

    public SimpleCache(File file, b bVar, o7.a aVar) {
        this(file, bVar, aVar, null, false, false);
    }

    public SimpleCache(File file, b bVar, @Nullable o7.a aVar, @Nullable byte[] bArr, boolean z10, boolean z11) {
        this(file, bVar, new CachedContentIndex(aVar, file, bArr, z10, z11), (aVar == null || z11) ? null : new CacheFileMetadataIndex(aVar));
    }

    SimpleCache(File file, b bVar, CachedContentIndex cachedContentIndex, CacheFileMetadataIndex cacheFileMetadataIndex) {
        if (j(file)) {
            this.f58376a = file;
            this.f58377b = cachedContentIndex;
            this.f58378c = cacheFileMetadataIndex;
            this.f58379d = new HashMap();
            this.f58380e = new Random();
            this.f58381f = bVar.requiresCacheSpanTouches();
            this.f58382g = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
