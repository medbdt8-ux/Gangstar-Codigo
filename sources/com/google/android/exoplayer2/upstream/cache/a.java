package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import f3.f;
import f3.l;
import f3.q;
import f3.r;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements com.google.android.exoplayer2.upstream.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f25087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f25088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f25089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f25090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f25091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f25092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f25093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f25094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Uri f25095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DataSpec f25096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DataSpec f25097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.exoplayer2.upstream.c f25098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f25099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f25100n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f25101o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f25102p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f25103q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f25104r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f25105s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f25106t;

    public interface b {
    }

    public static final class c implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Cache f25107a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.a f25109c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f25111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c.a f25112f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private PriorityTaskManager f25113g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f25114h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f25115i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f25108b = new FileDataSource.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e f25110d = e.f25118a;

        private a a(com.google.android.exoplayer2.upstream.c cVar, int i10, int i11) {
            f3.f fVarCreateDataSink;
            Cache cache = (Cache) Assertions.checkNotNull(this.f25107a);
            if (this.f25111e || cVar == null) {
                fVarCreateDataSink = null;
            } else {
                f.a aVar = this.f25109c;
                fVarCreateDataSink = aVar != null ? aVar.createDataSink() : new CacheDataSink.a().setCache(cache).createDataSink();
            }
            return new a(cache, cVar, this.f25108b.createDataSource(), fVarCreateDataSink, this.f25110d, i10, this.f25113g, i11, null);
        }

        public a createDataSourceForDownloading() {
            c.a aVar = this.f25112f;
            return a(aVar != null ? aVar.createDataSource() : null, this.f25115i | 1, -1000);
        }

        public a createDataSourceForRemovingDownload() {
            return a(null, this.f25115i | 1, -1000);
        }

        @Nullable
        public Cache getCache() {
            return this.f25107a;
        }

        public e getCacheKeyFactory() {
            return this.f25110d;
        }

        @Nullable
        public PriorityTaskManager getUpstreamPriorityTaskManager() {
            return this.f25113g;
        }

        public c setCache(Cache cache) {
            this.f25107a = cache;
            return this;
        }

        public c setCacheKeyFactory(e eVar) {
            this.f25110d = eVar;
            return this;
        }

        public c setCacheReadDataSourceFactory(c.a aVar) {
            this.f25108b = aVar;
            return this;
        }

        public c setCacheWriteDataSinkFactory(@Nullable f.a aVar) {
            this.f25109c = aVar;
            this.f25111e = aVar == null;
            return this;
        }

        public c setEventListener(@Nullable b bVar) {
            return this;
        }

        public c setFlags(int i10) {
            this.f25115i = i10;
            return this;
        }

        public c setUpstreamDataSourceFactory(@Nullable c.a aVar) {
            this.f25112f = aVar;
            return this;
        }

        public c setUpstreamPriority(int i10) {
            this.f25114h = i10;
            return this;
        }

        public c setUpstreamPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager) {
            this.f25113g = priorityTaskManager;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.c.a
        public a createDataSource() {
            c.a aVar = this.f25112f;
            return a(aVar != null ? aVar.createDataSource() : null, this.f25115i, this.f25114h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a() {
        com.google.android.exoplayer2.upstream.c cVar = this.f25098l;
        if (cVar == null) {
            return;
        }
        try {
            cVar.close();
        } finally {
            this.f25097k = null;
            this.f25098l = null;
            f fVar = this.f25102p;
            if (fVar != null) {
                this.f25087a.releaseHoleSpan(fVar);
                this.f25102p = null;
            }
        }
    }

    private static Uri b(Cache cache, String str, Uri uri) {
        Uri redirectedUri = ContentMetadata.getRedirectedUri(cache.getContentMetadata(str));
        return redirectedUri != null ? redirectedUri : uri;
    }

    private void c(Throwable th) {
        if (e() || (th instanceof Cache.CacheException)) {
            this.f25103q = true;
        }
    }

    private boolean d() {
        return this.f25098l == this.f25090d;
    }

    private boolean e() {
        return this.f25098l == this.f25088b;
    }

    private boolean f() {
        return !e();
    }

    private boolean g() {
        return this.f25098l == this.f25089c;
    }

    private void h() {
    }

    private void i(int i10) {
    }

    private void j(DataSpec dataSpec, boolean z10) throws IOException {
        f fVarStartReadWrite;
        long jMin;
        DataSpec dataSpecBuild;
        com.google.android.exoplayer2.upstream.c cVar;
        String str = (String) Util.castNonNull(dataSpec.f24939i);
        if (this.f25104r) {
            fVarStartReadWrite = null;
        } else if (this.f25092f) {
            try {
                fVarStartReadWrite = this.f25087a.startReadWrite(str, this.f25100n, this.f25101o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            fVarStartReadWrite = this.f25087a.startReadWriteNonBlocking(str, this.f25100n, this.f25101o);
        }
        if (fVarStartReadWrite == null) {
            cVar = this.f25090d;
            dataSpecBuild = dataSpec.buildUpon().setPosition(this.f25100n).setLength(this.f25101o).build();
        } else if (fVarStartReadWrite.f25122e) {
            Uri uriFromFile = Uri.fromFile((File) Util.castNonNull(fVarStartReadWrite.f25123f));
            long j10 = fVarStartReadWrite.f25120b;
            long j11 = this.f25100n - j10;
            long jMin2 = fVarStartReadWrite.f25121c - j11;
            long j12 = this.f25101o;
            if (j12 != -1) {
                jMin2 = Math.min(jMin2, j12);
            }
            dataSpecBuild = dataSpec.buildUpon().setUri(uriFromFile).setUriPositionOffset(j10).setPosition(j11).setLength(jMin2).build();
            cVar = this.f25088b;
        } else {
            if (fVarStartReadWrite.isOpenEnded()) {
                jMin = this.f25101o;
            } else {
                jMin = fVarStartReadWrite.f25121c;
                long j13 = this.f25101o;
                if (j13 != -1) {
                    jMin = Math.min(jMin, j13);
                }
            }
            dataSpecBuild = dataSpec.buildUpon().setPosition(this.f25100n).setLength(jMin).build();
            cVar = this.f25089c;
            if (cVar == null) {
                cVar = this.f25090d;
                this.f25087a.releaseHoleSpan(fVarStartReadWrite);
                fVarStartReadWrite = null;
            }
        }
        this.f25106t = (this.f25104r || cVar != this.f25090d) ? Long.MAX_VALUE : this.f25100n + 102400;
        if (z10) {
            Assertions.checkState(d());
            if (cVar == this.f25090d) {
                return;
            }
            try {
                a();
            } finally {
            }
        }
        if (fVarStartReadWrite != null && fVarStartReadWrite.isHoleSpan()) {
            this.f25102p = fVarStartReadWrite;
        }
        this.f25098l = cVar;
        this.f25097k = dataSpecBuild;
        this.f25099m = 0L;
        long jOpen = cVar.open(dataSpecBuild);
        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
        if (dataSpecBuild.f24938h == -1 && jOpen != -1) {
            this.f25101o = jOpen;
            ContentMetadataMutations.setContentLength(contentMetadataMutations, this.f25100n + jOpen);
        }
        if (f()) {
            Uri uri = cVar.getUri();
            this.f25095i = uri;
            ContentMetadataMutations.setRedirectedUri(contentMetadataMutations, dataSpec.f24931a.equals(uri) ? null : this.f25095i);
        }
        if (g()) {
            this.f25087a.applyContentMetadataMutations(str, contentMetadataMutations);
        }
    }

    private void k(String str) throws Cache.CacheException {
        this.f25101o = 0L;
        if (g()) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataMutations.setContentLength(contentMetadataMutations, this.f25100n);
            this.f25087a.applyContentMetadataMutations(str, contentMetadataMutations);
        }
    }

    private int l(DataSpec dataSpec) {
        if (this.f25093g && this.f25103q) {
            return 0;
        }
        return (this.f25094h && dataSpec.f24938h == -1) ? 1 : -1;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void addTransferListener(r rVar) {
        Assertions.checkNotNull(rVar);
        this.f25088b.addTransferListener(rVar);
        this.f25090d.addTransferListener(rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void close() throws IOException {
        this.f25096j = null;
        this.f25095i = null;
        this.f25100n = 0L;
        h();
        try {
            a();
        } catch (Throwable th) {
            c(th);
            throw th;
        }
    }

    public Cache getCache() {
        return this.f25087a;
    }

    public e getCacheKeyFactory() {
        return this.f25091e;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public Map<String, List<String>> getResponseHeaders() {
        return f() ? this.f25090d.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return this.f25095i;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws IOException {
        try {
            String strBuildCacheKey = this.f25091e.buildCacheKey(dataSpec);
            DataSpec dataSpecBuild = dataSpec.buildUpon().setKey(strBuildCacheKey).build();
            this.f25096j = dataSpecBuild;
            this.f25095i = b(this.f25087a, strBuildCacheKey, dataSpecBuild.f24931a);
            this.f25100n = dataSpec.f24937g;
            int iL = l(dataSpec);
            boolean z10 = iL != -1;
            this.f25104r = z10;
            if (z10) {
                i(iL);
            }
            if (this.f25104r) {
                this.f25101o = -1L;
            } else {
                long contentLength = ContentMetadata.getContentLength(this.f25087a.getContentMetadata(strBuildCacheKey));
                this.f25101o = contentLength;
                if (contentLength != -1) {
                    long j10 = contentLength - dataSpec.f24937g;
                    this.f25101o = j10;
                    if (j10 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = dataSpec.f24938h;
            if (jMin != -1) {
                long j11 = this.f25101o;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f25101o = jMin;
            }
            long j12 = this.f25101o;
            if (j12 > 0 || j12 == -1) {
                j(dataSpecBuild, false);
            }
            long j13 = dataSpec.f24938h;
            return j13 != -1 ? j13 : this.f25101o;
        } catch (Throwable th) {
            c(th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:9:0x0021, B:11:0x0029, B:14:0x0030, B:16:0x0044, B:18:0x004a, B:19:0x0050, B:21:0x0061, B:22:0x0065, B:24:0x006b, B:26:0x0071, B:28:0x0077, B:29:0x0083, B:35:0x0091), top: B:39:0x0021 }] */
    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(byte[] r16, int r17, int r18) throws java.io.IOException {
        /*
            r15 = this;
            r1 = r15
            r0 = r18
            r2 = 0
            if (r0 != 0) goto L7
            return r2
        L7:
            long r3 = r1.f25101o
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = -1
            if (r3 != 0) goto L11
            return r4
        L11:
            com.google.android.exoplayer2.upstream.DataSpec r3 = r1.f25096j
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            com.google.android.exoplayer2.upstream.DataSpec r3 = (com.google.android.exoplayer2.upstream.DataSpec) r3
            com.google.android.exoplayer2.upstream.DataSpec r7 = r1.f25097k
            java.lang.Object r7 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r7)
            com.google.android.exoplayer2.upstream.DataSpec r7 = (com.google.android.exoplayer2.upstream.DataSpec) r7
            long r8 = r1.f25100n     // Catch: java.lang.Throwable -> L2e
            long r10 = r1.f25106t     // Catch: java.lang.Throwable -> L2e
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 < 0) goto L30
            r8 = 1
            r15.j(r3, r8)     // Catch: java.lang.Throwable -> L2e
            goto L30
        L2e:
            r0 = move-exception
            goto L9c
        L30:
            com.google.android.exoplayer2.upstream.c r8 = r1.f25098l     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.upstream.c r8 = (com.google.android.exoplayer2.upstream.c) r8     // Catch: java.lang.Throwable -> L2e
            r9 = r16
            r10 = r17
            int r8 = r8.read(r9, r10, r0)     // Catch: java.lang.Throwable -> L2e
            r11 = -1
            if (r8 == r4) goto L65
            boolean r0 = r15.e()     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L50
            long r2 = r1.f25105s     // Catch: java.lang.Throwable -> L2e
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2e
            long r2 = r2 + r4
            r1.f25105s = r2     // Catch: java.lang.Throwable -> L2e
        L50:
            long r2 = r1.f25100n     // Catch: java.lang.Throwable -> L2e
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2e
            long r2 = r2 + r4
            r1.f25100n = r2     // Catch: java.lang.Throwable -> L2e
            long r2 = r1.f25099m     // Catch: java.lang.Throwable -> L2e
            long r2 = r2 + r4
            r1.f25099m = r2     // Catch: java.lang.Throwable -> L2e
            long r2 = r1.f25101o     // Catch: java.lang.Throwable -> L2e
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 == 0) goto L90
            long r2 = r2 - r4
            r1.f25101o = r2     // Catch: java.lang.Throwable -> L2e
            goto L90
        L65:
            boolean r4 = r15.f()     // Catch: java.lang.Throwable -> L2e
            if (r4 == 0) goto L83
            long r13 = r7.f24938h     // Catch: java.lang.Throwable -> L2e
            int r4 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r4 == 0) goto L77
            long r11 = r1.f25099m     // Catch: java.lang.Throwable -> L2e
            int r4 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r4 >= 0) goto L83
        L77:
            java.lang.String r0 = r3.f24939i     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L2e
            r15.k(r0)     // Catch: java.lang.Throwable -> L2e
            goto L90
        L83:
            long r11 = r1.f25101o     // Catch: java.lang.Throwable -> L2e
            int r4 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r4 > 0) goto L91
            r4 = -1
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 != 0) goto L90
            goto L91
        L90:
            return r8
        L91:
            r15.a()     // Catch: java.lang.Throwable -> L2e
            r15.j(r3, r2)     // Catch: java.lang.Throwable -> L2e
            int r0 = r15.read(r16, r17, r18)     // Catch: java.lang.Throwable -> L2e
            return r0
        L9c:
            r15.c(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.a.read(byte[], int, int):int");
    }

    public a(Cache cache, @Nullable com.google.android.exoplayer2.upstream.c cVar) {
        this(cache, cVar, 0);
    }

    public a(Cache cache, @Nullable com.google.android.exoplayer2.upstream.c cVar, int i10) {
        this(cache, cVar, new FileDataSource(), new CacheDataSink(cache, androidx.media3.datasource.cache.CacheDataSink.DEFAULT_FRAGMENT_SIZE), i10, null);
    }

    public a(Cache cache, @Nullable com.google.android.exoplayer2.upstream.c cVar, com.google.android.exoplayer2.upstream.c cVar2, @Nullable f3.f fVar, int i10, @Nullable b bVar) {
        this(cache, cVar, cVar2, fVar, i10, bVar, null);
    }

    public a(Cache cache, @Nullable com.google.android.exoplayer2.upstream.c cVar, com.google.android.exoplayer2.upstream.c cVar2, @Nullable f3.f fVar, int i10, @Nullable b bVar, @Nullable e eVar) {
        this(cache, cVar, cVar2, fVar, eVar, i10, null, 0, bVar);
    }

    private a(Cache cache, com.google.android.exoplayer2.upstream.c cVar, com.google.android.exoplayer2.upstream.c cVar2, f3.f fVar, e eVar, int i10, PriorityTaskManager priorityTaskManager, int i11, b bVar) {
        this.f25087a = cache;
        this.f25088b = cVar2;
        this.f25091e = eVar == null ? e.f25118a : eVar;
        this.f25092f = (i10 & 1) != 0;
        this.f25093g = (i10 & 2) != 0;
        this.f25094h = (i10 & 4) != 0;
        if (cVar != null) {
            cVar = priorityTaskManager != null ? new l(cVar, priorityTaskManager, i11) : cVar;
            this.f25090d = cVar;
            this.f25089c = fVar != null ? new q(cVar, fVar) : null;
        } else {
            this.f25090d = com.google.android.exoplayer2.upstream.j.f25195a;
            this.f25089c = null;
        }
    }
}
