package v2;

import android.util.SparseArray;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.upstream.cache.a;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class a implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SparseArray f82825c = b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.c f82826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f82827b;

    @Deprecated
    public a(a.c cVar) {
        this(cVar, new androidx.media3.exoplayer.offline.a());
    }

    private com.google.android.exoplayer2.offline.h a(DownloadRequest downloadRequest, int i10) {
        Constructor constructor = (Constructor) f82825c.get(i10);
        if (constructor == null) {
            throw new IllegalStateException("Module missing for content type " + i10);
        }
        try {
            return (com.google.android.exoplayer2.offline.h) constructor.newInstance(new MediaItem.c().setUri(downloadRequest.f23391b).setStreamKeys(downloadRequest.f23393e).setCustomCacheKey(downloadRequest.f23395g).build(), this.f82826a, this.f82827b);
        } catch (Exception unused) {
            throw new IllegalStateException("Failed to instantiate downloader for content type " + i10);
        }
    }

    private static SparseArray b() {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, c(Class.forName("com.google.android.exoplayer2.source.dash.offline.DashDownloader")));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, c(Class.forName("com.google.android.exoplayer2.source.hls.offline.HlsDownloader")));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, c(Class.forName("com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    private static Constructor c(Class cls) {
        try {
            return cls.asSubclass(com.google.android.exoplayer2.offline.h.class).getConstructor(MediaItem.class, a.c.class, Executor.class);
        } catch (NoSuchMethodException e10) {
            throw new IllegalStateException("Downloader constructor missing", e10);
        }
    }

    @Override // v2.n
    public com.google.android.exoplayer2.offline.h createDownloader(DownloadRequest downloadRequest) {
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(downloadRequest.f23391b, downloadRequest.f23392c);
        if (iInferContentTypeForUriAndMimeType == 0 || iInferContentTypeForUriAndMimeType == 1 || iInferContentTypeForUriAndMimeType == 2) {
            return a(downloadRequest, iInferContentTypeForUriAndMimeType);
        }
        if (iInferContentTypeForUriAndMimeType == 4) {
            return new com.google.android.exoplayer2.offline.i(new MediaItem.c().setUri(downloadRequest.f23391b).setCustomCacheKey(downloadRequest.f23395g).build(), this.f82826a, this.f82827b);
        }
        throw new IllegalArgumentException("Unsupported type: " + iInferContentTypeForUriAndMimeType);
    }

    public a(a.c cVar, Executor executor) {
        this.f82826a = (a.c) Assertions.checkNotNull(cVar);
        this.f82827b = (Executor) Assertions.checkNotNull(executor);
    }
}
