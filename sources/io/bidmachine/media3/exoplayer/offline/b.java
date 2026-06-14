package io.bidmachine.media3.exoplayer.offline;

import android.util.SparseArray;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.cache.a;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public class b implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SparseArray f60239c = b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.c f60240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f60241b;

    @Deprecated
    public b(a.c cVar) {
        this(cVar, new androidx.media3.exoplayer.offline.a());
    }

    private s a(DownloadRequest downloadRequest, int i10) {
        Constructor constructor = (Constructor) f60239c.get(i10);
        if (constructor == null) {
            throw new IllegalStateException("Module missing for content type " + i10);
        }
        try {
            return (s) constructor.newInstance(new MediaItem.b().setUri(downloadRequest.f60193b).setStreamKeys(downloadRequest.f60195e).setCustomCacheKey(downloadRequest.f60197g).build(), this.f60240a, this.f60241b);
        } catch (Exception e10) {
            throw new IllegalStateException("Failed to instantiate downloader for content type " + i10, e10);
        }
    }

    private static SparseArray b() {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, c(t7.a.class));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, c(u7.a.class));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, c(Class.forName("io.bidmachine.media3.exoplayer.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    private static Constructor c(Class cls) {
        try {
            return cls.asSubclass(s.class).getConstructor(MediaItem.class, a.c.class, Executor.class);
        } catch (NoSuchMethodException e10) {
            throw new IllegalStateException("Downloader constructor missing", e10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.offline.t
    public s createDownloader(DownloadRequest downloadRequest) {
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(downloadRequest.f60193b, downloadRequest.f60194c);
        if (iInferContentTypeForUriAndMimeType == 0 || iInferContentTypeForUriAndMimeType == 1 || iInferContentTypeForUriAndMimeType == 2) {
            return a(downloadRequest, iInferContentTypeForUriAndMimeType);
        }
        if (iInferContentTypeForUriAndMimeType == 4) {
            return new x(new MediaItem.b().setUri(downloadRequest.f60193b).setCustomCacheKey(downloadRequest.f60197g).build(), this.f60240a, this.f60241b);
        }
        throw new IllegalArgumentException("Unsupported type: " + iInferContentTypeForUriAndMimeType);
    }

    public b(a.c cVar, Executor executor) {
        this.f60240a = (a.c) Assertions.checkNotNull(cVar);
        this.f60241b = (Executor) Assertions.checkNotNull(executor);
    }
}
