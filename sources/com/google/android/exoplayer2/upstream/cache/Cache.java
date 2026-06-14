package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface Cache {

    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface a {
    }

    NavigableSet<f> addListener(String str, a aVar);

    @WorkerThread
    void applyContentMetadataMutations(String str, ContentMetadataMutations contentMetadataMutations) throws CacheException;

    @WorkerThread
    void commitFile(File file, long j10) throws CacheException;

    long getCacheSpace();

    long getCachedBytes(String str, long j10, long j11);

    long getCachedLength(String str, long j10, long j11);

    NavigableSet<f> getCachedSpans(String str);

    ContentMetadata getContentMetadata(String str);

    Set<String> getKeys();

    long getUid();

    boolean isCached(String str, long j10, long j11);

    @WorkerThread
    void release();

    void releaseHoleSpan(f fVar);

    void removeListener(String str, a aVar);

    @WorkerThread
    void removeResource(String str);

    @WorkerThread
    void removeSpan(f fVar);

    @WorkerThread
    File startFile(String str, long j10, long j11) throws CacheException;

    @WorkerThread
    f startReadWrite(String str, long j10, long j11) throws InterruptedException, CacheException;

    @Nullable
    @WorkerThread
    f startReadWriteNonBlocking(String str, long j10, long j11) throws CacheException;
}
