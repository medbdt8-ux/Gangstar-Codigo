package io.bidmachine.media3.exoplayer.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.PriorityTaskManager;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.cache.Cache;
import io.bidmachine.media3.datasource.cache.ContentMetadata;
import io.bidmachine.media3.datasource.cache.a;
import io.bidmachine.media3.datasource.cache.g;
import io.bidmachine.media3.exoplayer.offline.s;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public abstract class y implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSpec f60318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ParsingLoadable.a f60319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f60320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a.c f60321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Cache f60322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.cache.e f60323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PriorityTaskManager f60324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f60325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f60326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayList f60327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f60328k;

    class a extends io.bidmachine.media3.common.util.w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.media3.datasource.a f60329i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ DataSpec f60330j;

        a(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec) {
            this.f60329i = aVar;
            this.f60330j = dataSpec;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.media3.common.util.w
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public u b() {
            return (u) ParsingLoadable.load(this.f60329i, y.this.f60319b, this.f60330j, 4);
        }
    }

    private static final class b implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s.a f60332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f60333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60334c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f60335d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f60336e;

        public b(s.a aVar, long j10, int i10, long j11, int i11) {
            this.f60332a = aVar;
            this.f60333b = j10;
            this.f60334c = i10;
            this.f60335d = j11;
            this.f60336e = i11;
        }

        private float a() {
            long j10 = this.f60333b;
            if (j10 != -1 && j10 != 0) {
                return (this.f60335d * 100.0f) / j10;
            }
            int i10 = this.f60334c;
            if (i10 != 0) {
                return (this.f60336e * 100.0f) / i10;
            }
            return -1.0f;
        }

        @Override // io.bidmachine.media3.datasource.cache.g.a
        public void onProgress(long j10, long j11, long j12) {
            long j13 = this.f60335d + j12;
            this.f60335d = j13;
            this.f60332a.onProgress(this.f60333b, j13, a());
        }

        public void onSegmentDownloaded() {
            this.f60336e++;
            this.f60332a.onProgress(this.f60333b, this.f60335d, a());
        }
    }

    protected static class c implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f60337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DataSpec f60338b;

        public c(long j10, DataSpec dataSpec) {
            this.f60337a = j10;
            this.f60338b = dataSpec;
        }

        @Override // java.lang.Comparable
        public int compareTo(c cVar) {
            return Util.compareLong(this.f60337a, cVar.f60337a);
        }
    }

    private static final class d extends io.bidmachine.media3.common.util.w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final c f60339i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final io.bidmachine.media3.datasource.cache.a f60340j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final b f60341k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final byte[] f60342l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final io.bidmachine.media3.datasource.cache.g f60343m;

        public d(c cVar, io.bidmachine.media3.datasource.cache.a aVar, @Nullable b bVar, byte[] bArr) {
            this.f60339i = cVar;
            this.f60340j = aVar;
            this.f60341k = bVar;
            this.f60342l = bArr;
            this.f60343m = new io.bidmachine.media3.datasource.cache.g(aVar, cVar.f60338b, bArr, bVar);
        }

        @Override // io.bidmachine.media3.common.util.w
        protected void a() {
            this.f60343m.cancel();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.media3.common.util.w
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void b() throws IOException {
            this.f60343m.cache();
            b bVar = this.f60341k;
            if (bVar == null) {
                return null;
            }
            bVar.onSegmentDownloaded();
            return null;
        }
    }

    @Deprecated
    public y(MediaItem mediaItem, ParsingLoadable.a aVar, a.c cVar, Executor executor) {
        this(mediaItem, aVar, cVar, executor, 20000L);
    }

    private void b(io.bidmachine.media3.common.util.w wVar) {
        synchronized (this.f60327j) {
            try {
                if (this.f60328k) {
                    throw new InterruptedException();
                }
                this.f60327j.add(wVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean c(DataSpec dataSpec, DataSpec dataSpec2) {
        if (dataSpec.f58256a.equals(dataSpec2.f58256a)) {
            long j10 = dataSpec.f58263h;
            if (j10 != -1 && dataSpec.f58262g + j10 == dataSpec2.f58262g && Objects.equals(dataSpec.f58264i, dataSpec2.f58264i) && dataSpec.f58265j == dataSpec2.f58265j && dataSpec.f58258c == dataSpec2.f58258c && dataSpec.f58260e.equals(dataSpec2.f58260e)) {
                return true;
            }
        }
        return false;
    }

    protected static DataSpec e(Uri uri) {
        return new DataSpec.b().setUri(uri).setFlags(1).build();
    }

    private static void h(List list, io.bidmachine.media3.datasource.cache.e eVar, long j10) {
        HashMap map = new HashMap();
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVar = (c) list.get(i11);
            String strBuildCacheKey = eVar.buildCacheKey(cVar.f60338b);
            Integer num = (Integer) map.get(strBuildCacheKey);
            c cVar2 = num == null ? null : (c) list.get(num.intValue());
            if (cVar2 == null || cVar.f60337a > cVar2.f60337a + j10 || !c(cVar2.f60338b, cVar.f60338b)) {
                map.put(strBuildCacheKey, Integer.valueOf(i10));
                list.set(i10, cVar);
                i10++;
            } else {
                long j11 = cVar.f60338b.f58263h;
                list.set(((Integer) Assertions.checkNotNull(num)).intValue(), new c(cVar2.f60337a, cVar2.f60338b.subrange(0L, j11 != -1 ? cVar2.f60338b.f58263h + j11 : -1L)));
            }
        }
        Util.removeRange(list, i10, list.size());
    }

    private void i(int i10) {
        synchronized (this.f60327j) {
            this.f60327j.remove(i10);
        }
    }

    private void j(io.bidmachine.media3.common.util.w wVar) {
        synchronized (this.f60327j) {
            this.f60327j.remove(wVar);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.offline.s
    public void cancel() {
        synchronized (this.f60327j) {
            try {
                this.f60328k = true;
                for (int i10 = 0; i10 < this.f60327j.size(); i10++) {
                    ((io.bidmachine.media3.common.util.w) this.f60327j.get(i10)).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:23|37|24|(2:27|(2:29|45)(3:44|31|32))(2:26|46)|30) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        r0 = (java.lang.Throwable) io.bidmachine.media3.common.util.Assertions.checkNotNull(r4.getCause());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if ((r0 instanceof io.bidmachine.media3.common.PriorityTaskManager.PriorityTooLowException) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r0 instanceof java.io.IOException) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        io.bidmachine.media3.common.util.Util.sneakyThrow(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
    
        throw ((java.io.IOException) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        r3.blockUntilFinished();
        j(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final java.lang.Object d(io.bidmachine.media3.common.util.w r3, boolean r4) throws java.lang.Throwable {
        /*
            r2 = this;
            if (r4 == 0) goto L20
            r3.run()
            java.lang.Object r3 = r3.get()     // Catch: java.util.concurrent.ExecutionException -> La
            return r3
        La:
            r4 = move-exception
            java.lang.Throwable r0 = r4.getCause()
            java.lang.Object r0 = io.bidmachine.media3.common.util.Assertions.checkNotNull(r0)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            boolean r1 = r0 instanceof java.io.IOException
            if (r1 != 0) goto L1d
            io.bidmachine.media3.common.util.Util.sneakyThrow(r4)
            goto L20
        L1d:
            java.io.IOException r0 = (java.io.IOException) r0
            throw r0
        L20:
            boolean r4 = r2.f60328k
            if (r4 != 0) goto L6a
            io.bidmachine.media3.common.PriorityTaskManager r4 = r2.f60324g
            if (r4 == 0) goto L2d
            r0 = -4000(0xfffffffffffff060, float:NaN)
            r4.proceed(r0)
        L2d:
            r2.b(r3)
            java.util.concurrent.Executor r4 = r2.f60325h
            r4.execute(r3)
            java.lang.Object r4 = r3.get()     // Catch: java.lang.Throwable -> L40 java.util.concurrent.ExecutionException -> L42
            r3.blockUntilFinished()
            r2.j(r3)
            return r4
        L40:
            r4 = move-exception
            goto L63
        L42:
            r4 = move-exception
            java.lang.Throwable r0 = r4.getCause()     // Catch: java.lang.Throwable -> L40
            java.lang.Object r0 = io.bidmachine.media3.common.util.Assertions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L40
            boolean r1 = r0 instanceof io.bidmachine.media3.common.PriorityTaskManager.PriorityTooLowException     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L52
            goto L59
        L52:
            boolean r1 = r0 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L40
            if (r1 != 0) goto L60
            io.bidmachine.media3.common.util.Util.sneakyThrow(r4)     // Catch: java.lang.Throwable -> L40
        L59:
            r3.blockUntilFinished()
            r2.j(r3)
            goto L20
        L60:
            java.io.IOException r0 = (java.io.IOException) r0     // Catch: java.lang.Throwable -> L40
            throw r0     // Catch: java.lang.Throwable -> L40
        L63:
            r3.blockUntilFinished()
            r2.j(r3)
            throw r4
        L6a:
            java.lang.InterruptedException r3 = new java.lang.InterruptedException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.offline.y.d(io.bidmachine.media3.common.util.w, boolean):java.lang.Object");
    }

    @Override // io.bidmachine.media3.exoplayer.offline.s
    public final void download(@Nullable s.a aVar) throws InterruptedException, IOException {
        io.bidmachine.media3.datasource.cache.a aVarCreateDataSourceForDownloading;
        byte[] bArr;
        int i10;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        PriorityTaskManager priorityTaskManager = this.f60324g;
        if (priorityTaskManager != null) {
            priorityTaskManager.add(-4000);
        }
        try {
            io.bidmachine.media3.datasource.cache.a aVarCreateDataSourceForDownloading2 = this.f60321d.createDataSourceForDownloading();
            u uVarF = f(aVarCreateDataSourceForDownloading2, this.f60318a, false);
            if (!this.f60320c.isEmpty()) {
                uVarF = (u) uVarF.copy(this.f60320c);
            }
            List listG = g(aVarCreateDataSourceForDownloading2, uVarF, false);
            Collections.sort(listG);
            h(listG, this.f60323f, this.f60326i);
            int size = listG.size();
            int i11 = 0;
            long j10 = 0;
            long j11 = 0;
            for (int size2 = listG.size() - 1; size2 >= 0; size2 = i10 - 1) {
                DataSpec dataSpec = ((c) listG.get(size2)).f60338b;
                String strBuildCacheKey = this.f60323f.buildCacheKey(dataSpec);
                long j12 = dataSpec.f58263h;
                if (j12 == -1) {
                    long contentLength = ContentMetadata.getContentLength(this.f60322e.getContentMetadata(strBuildCacheKey));
                    if (contentLength != -1) {
                        j12 = contentLength - dataSpec.f58262g;
                    }
                }
                int i12 = size2;
                long cachedBytes = this.f60322e.getCachedBytes(strBuildCacheKey, dataSpec.f58262g, j12);
                j11 += cachedBytes;
                if (j12 != -1) {
                    if (j12 == cachedBytes) {
                        i11++;
                        i10 = i12;
                        listG.remove(i10);
                    } else {
                        i10 = i12;
                    }
                    if (j10 != -1) {
                        j10 += j12;
                    }
                } else {
                    i10 = i12;
                    j10 = -1;
                }
            }
            b bVar = aVar != null ? new b(aVar, j10, size, j11, i11) : null;
            arrayDeque.addAll(listG);
            while (!this.f60328k && !arrayDeque.isEmpty()) {
                PriorityTaskManager priorityTaskManager2 = this.f60324g;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.proceed(-4000);
                }
                if (arrayDeque2.isEmpty()) {
                    aVarCreateDataSourceForDownloading = this.f60321d.createDataSourceForDownloading();
                    bArr = new byte[131072];
                } else {
                    d dVar = (d) arrayDeque2.removeFirst();
                    aVarCreateDataSourceForDownloading = dVar.f60340j;
                    bArr = dVar.f60342l;
                }
                d dVar2 = new d((c) arrayDeque.removeFirst(), aVarCreateDataSourceForDownloading, bVar, bArr);
                b(dVar2);
                this.f60325h.execute(dVar2);
                for (int size3 = this.f60327j.size() - 1; size3 >= 0; size3--) {
                    d dVar3 = (d) this.f60327j.get(size3);
                    if (arrayDeque.isEmpty() || dVar3.isDone()) {
                        try {
                            dVar3.get();
                            i(size3);
                            arrayDeque2.addLast(dVar3);
                        } catch (ExecutionException e10) {
                            Throwable th = (Throwable) Assertions.checkNotNull(e10.getCause());
                            if (th instanceof PriorityTaskManager.PriorityTooLowException) {
                                arrayDeque.addFirst(dVar3.f60339i);
                                i(size3);
                                arrayDeque2.addLast(dVar3);
                            } else {
                                if (th instanceof IOException) {
                                    throw ((IOException) th);
                                }
                                Util.sneakyThrow(th);
                            }
                        }
                    }
                }
                dVar2.blockUntilStarted();
            }
            for (int i13 = 0; i13 < this.f60327j.size(); i13++) {
                ((io.bidmachine.media3.common.util.w) this.f60327j.get(i13)).cancel(true);
            }
            for (int size4 = this.f60327j.size() - 1; size4 >= 0; size4--) {
                ((io.bidmachine.media3.common.util.w) this.f60327j.get(size4)).blockUntilFinished();
                i(size4);
            }
            PriorityTaskManager priorityTaskManager3 = this.f60324g;
            if (priorityTaskManager3 != null) {
                priorityTaskManager3.remove(-4000);
            }
        } catch (Throwable th2) {
            for (int i14 = 0; i14 < this.f60327j.size(); i14++) {
                ((io.bidmachine.media3.common.util.w) this.f60327j.get(i14)).cancel(true);
            }
            for (int size5 = this.f60327j.size() - 1; size5 >= 0; size5--) {
                ((io.bidmachine.media3.common.util.w) this.f60327j.get(size5)).blockUntilFinished();
                i(size5);
            }
            PriorityTaskManager priorityTaskManager4 = this.f60324g;
            if (priorityTaskManager4 != null) {
                priorityTaskManager4.remove(-4000);
            }
            throw th2;
        }
    }

    protected final u f(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, boolean z10) {
        return (u) d(new a(aVar, dataSpec), z10);
    }

    protected abstract List g(io.bidmachine.media3.datasource.a aVar, u uVar, boolean z10);

    @Override // io.bidmachine.media3.exoplayer.offline.s
    public final void remove() {
        io.bidmachine.media3.datasource.cache.a aVarCreateDataSourceForRemovingDownload = this.f60321d.createDataSourceForRemovingDownload();
        try {
            try {
                List listG = g(aVarCreateDataSourceForRemovingDownload, f(aVarCreateDataSourceForRemovingDownload, this.f60318a, true), true);
                for (int i10 = 0; i10 < listG.size(); i10++) {
                    this.f60322e.removeResource(this.f60323f.buildCacheKey(((c) listG.get(i10)).f60338b));
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            this.f60322e.removeResource(this.f60323f.buildCacheKey(this.f60318a));
        }
    }

    public y(MediaItem mediaItem, ParsingLoadable.a aVar, a.c cVar, Executor executor, long j10) {
        Assertions.checkNotNull(mediaItem.f57363b);
        this.f60318a = e(mediaItem.f57363b.f57446a);
        this.f60319b = aVar;
        this.f60320c = new ArrayList(mediaItem.f57363b.f57450e);
        this.f60321d = cVar;
        this.f60325h = executor;
        this.f60322e = (Cache) Assertions.checkNotNull(cVar.getCache());
        this.f60323f = cVar.getCacheKeyFactory();
        this.f60324g = cVar.getUpstreamPriorityTaskManager();
        this.f60327j = new ArrayList();
        this.f60326i = Util.msToUs(j10);
    }
}
