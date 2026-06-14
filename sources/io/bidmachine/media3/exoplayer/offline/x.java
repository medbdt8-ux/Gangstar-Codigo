package io.bidmachine.media3.exoplayer.offline;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.PriorityTaskManager;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.cache.a;
import io.bidmachine.media3.datasource.cache.g;
import io.bidmachine.media3.exoplayer.offline.s;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class x implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f60309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataSpec f60310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.cache.a f60311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.cache.g f60312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityTaskManager f60313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s.a f60314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile io.bidmachine.media3.common.util.w f60315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f60316h;

    class a extends io.bidmachine.media3.common.util.w {
        a() {
        }

        @Override // io.bidmachine.media3.common.util.w
        protected void a() {
            x.this.f60312d.cancel();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.media3.common.util.w
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void b() throws IOException {
            x.this.f60312d.cache();
            return null;
        }
    }

    public x(MediaItem mediaItem, a.c cVar) {
        this(mediaItem, cVar, new androidx.media3.exoplayer.offline.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j10, long j11, long j12) {
        s.a aVar = this.f60314f;
        if (aVar == null) {
            return;
        }
        aVar.onProgress(j10, j11, (j10 == -1 || j10 == 0) ? -1.0f : (j11 * 100.0f) / j10);
    }

    @Override // io.bidmachine.media3.exoplayer.offline.s
    public void cancel() {
        this.f60316h = true;
        io.bidmachine.media3.common.util.w wVar = this.f60315g;
        if (wVar != null) {
            wVar.cancel(true);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.offline.s
    public void download(@Nullable s.a aVar) throws InterruptedException, IOException {
        this.f60314f = aVar;
        PriorityTaskManager priorityTaskManager = this.f60313e;
        if (priorityTaskManager != null) {
            priorityTaskManager.add(-4000);
        }
        boolean z10 = false;
        while (!z10) {
            try {
                if (this.f60316h) {
                    break;
                }
                this.f60315g = new a();
                PriorityTaskManager priorityTaskManager2 = this.f60313e;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.proceed(-4000);
                }
                this.f60309a.execute(this.f60315g);
                try {
                    this.f60315g.get();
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
                ((io.bidmachine.media3.common.util.w) Assertions.checkNotNull(this.f60315g)).blockUntilFinished();
                PriorityTaskManager priorityTaskManager3 = this.f60313e;
                if (priorityTaskManager3 != null) {
                    priorityTaskManager3.remove(-4000);
                }
                throw th2;
            }
        }
        ((io.bidmachine.media3.common.util.w) Assertions.checkNotNull(this.f60315g)).blockUntilFinished();
        PriorityTaskManager priorityTaskManager4 = this.f60313e;
        if (priorityTaskManager4 != null) {
            priorityTaskManager4.remove(-4000);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.offline.s
    public void remove() {
        this.f60311c.getCache().removeResource(this.f60311c.getCacheKeyFactory().buildCacheKey(this.f60310b));
    }

    public x(MediaItem mediaItem, a.c cVar, Executor executor) {
        this.f60309a = (Executor) Assertions.checkNotNull(executor);
        Assertions.checkNotNull(mediaItem.f57363b);
        DataSpec dataSpecBuild = new DataSpec.b().setUri(mediaItem.f57363b.f57446a).setKey(mediaItem.f57363b.f57451f).setFlags(4).build();
        this.f60310b = dataSpecBuild;
        io.bidmachine.media3.datasource.cache.a aVarCreateDataSourceForDownloading = cVar.createDataSourceForDownloading();
        this.f60311c = aVarCreateDataSourceForDownloading;
        this.f60312d = new io.bidmachine.media3.datasource.cache.g(aVarCreateDataSourceForDownloading, dataSpecBuild, null, new g.a() { // from class: io.bidmachine.media3.exoplayer.offline.w
            @Override // io.bidmachine.media3.datasource.cache.g.a
            public final void onProgress(long j10, long j11, long j12) {
                this.f60308a.c(j10, j11, j12);
            }
        });
        this.f60313e = cVar.getUpstreamPriorityTaskManager();
    }
}
