package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.h;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.a;
import com.google.android.exoplayer2.upstream.cache.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.s;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataSpec f23493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.cache.a f23494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.cache.g f23495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityTaskManager f23496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h.a f23497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile s f23498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f23499h;

    class a extends s {
        a() {
        }

        @Override // com.google.android.exoplayer2.util.s
        protected void a() {
            i.this.f23495d.cancel();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.exoplayer2.util.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void b() throws IOException {
            i.this.f23495d.cache();
            return null;
        }
    }

    public i(MediaItem mediaItem, a.c cVar) {
        this(mediaItem, cVar, new androidx.media3.exoplayer.offline.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j10, long j11, long j12) {
        h.a aVar = this.f23497f;
        if (aVar == null) {
            return;
        }
        aVar.onProgress(j10, j11, (j10 == -1 || j10 == 0) ? -1.0f : (j11 * 100.0f) / j10);
    }

    @Override // com.google.android.exoplayer2.offline.h
    public void cancel() {
        this.f23499h = true;
        s sVar = this.f23498g;
        if (sVar != null) {
            sVar.cancel(true);
        }
    }

    @Override // com.google.android.exoplayer2.offline.h
    public void download(@Nullable h.a aVar) throws InterruptedException, IOException {
        this.f23497f = aVar;
        PriorityTaskManager priorityTaskManager = this.f23496e;
        if (priorityTaskManager != null) {
            priorityTaskManager.add(-1000);
        }
        boolean z10 = false;
        while (!z10) {
            try {
                if (this.f23499h) {
                    break;
                }
                this.f23498g = new a();
                PriorityTaskManager priorityTaskManager2 = this.f23496e;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.proceed(-1000);
                }
                this.f23492a.execute(this.f23498g);
                try {
                    this.f23498g.get();
                    z10 = true;
                } catch (ExecutionException e10) {
                    Throwable th = (Throwable) Assertions.checkNotNull(e10.getCause());
                    if (!(th instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (th instanceof IOException) {
                            throw ((IOException) th);
                        }
                        Util.sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                ((s) Assertions.checkNotNull(this.f23498g)).blockUntilFinished();
                PriorityTaskManager priorityTaskManager3 = this.f23496e;
                if (priorityTaskManager3 != null) {
                    priorityTaskManager3.remove(-1000);
                }
                throw th2;
            }
        }
        ((s) Assertions.checkNotNull(this.f23498g)).blockUntilFinished();
        PriorityTaskManager priorityTaskManager4 = this.f23496e;
        if (priorityTaskManager4 != null) {
            priorityTaskManager4.remove(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.h
    public void remove() {
        this.f23494c.getCache().removeResource(this.f23494c.getCacheKeyFactory().buildCacheKey(this.f23493b));
    }

    public i(MediaItem mediaItem, a.c cVar, Executor executor) {
        this.f23492a = (Executor) Assertions.checkNotNull(executor);
        Assertions.checkNotNull(mediaItem.f21141b);
        DataSpec dataSpecBuild = new DataSpec.b().setUri(mediaItem.f21141b.f21209a).setKey(mediaItem.f21141b.f21214f).setFlags(4).build();
        this.f23493b = dataSpecBuild;
        com.google.android.exoplayer2.upstream.cache.a aVarCreateDataSourceForDownloading = cVar.createDataSourceForDownloading();
        this.f23494c = aVarCreateDataSourceForDownloading;
        this.f23495d = new com.google.android.exoplayer2.upstream.cache.g(aVarCreateDataSourceForDownloading, dataSpecBuild, null, new g.a() { // from class: v2.o
            @Override // com.google.android.exoplayer2.upstream.cache.g.a
            public final void onProgress(long j10, long j11, long j12) {
                this.f82837a.c(j10, j11, j12);
            }
        });
        this.f23496e = cVar.getUpstreamPriorityTaskManager();
    }
}
