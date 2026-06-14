package io.bidmachine.media3.datasource.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.PriorityTaskManager;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.FileDataSource;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.datasource.cache.Cache;
import io.bidmachine.media3.datasource.cache.CacheDataSink;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p7.c;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f58391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f58392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f58393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f58394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f58395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f58396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f58397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f58398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Uri f58399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DataSpec f58400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DataSpec f58401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f58403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f58404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f58405o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f58406p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f58407q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f58408r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f58409s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f58410t;

    public interface b {
    }

    public static final class c implements a.InterfaceC0832a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Cache f58411a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c.a f58413c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f58415e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private a.InterfaceC0832a f58416f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private PriorityTaskManager f58417g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f58418h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f58419i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a.InterfaceC0832a f58412b = new FileDataSource.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e f58414d = e.f58422a;

        private a a(io.bidmachine.media3.datasource.a aVar, int i10, int i11) {
            p7.c cVarCreateDataSink;
            Cache cache = (Cache) Assertions.checkNotNull(this.f58411a);
            if (this.f58415e || aVar == null) {
                cVarCreateDataSink = null;
            } else {
                c.a aVar2 = this.f58413c;
                cVarCreateDataSink = aVar2 != null ? aVar2.createDataSink() : new CacheDataSink.a().setCache(cache).createDataSink();
            }
            return new a(cache, aVar, this.f58412b.createDataSource(), cVarCreateDataSink, this.f58414d, i10, this.f58417g, i11, null);
        }

        public a createDataSourceForDownloading() {
            a.InterfaceC0832a interfaceC0832a = this.f58416f;
            return a(interfaceC0832a != null ? interfaceC0832a.createDataSource() : null, this.f58419i | 1, -4000);
        }

        public a createDataSourceForRemovingDownload() {
            return a(null, this.f58419i | 1, -4000);
        }

        @Nullable
        public Cache getCache() {
            return this.f58411a;
        }

        public e getCacheKeyFactory() {
            return this.f58414d;
        }

        @Nullable
        public PriorityTaskManager getUpstreamPriorityTaskManager() {
            return this.f58417g;
        }

        public c setCache(Cache cache) {
            this.f58411a = cache;
            return this;
        }

        public c setCacheKeyFactory(e eVar) {
            this.f58414d = eVar;
            return this;
        }

        public c setCacheReadDataSourceFactory(a.InterfaceC0832a interfaceC0832a) {
            this.f58412b = interfaceC0832a;
            return this;
        }

        public c setCacheWriteDataSinkFactory(@Nullable c.a aVar) {
            this.f58413c = aVar;
            this.f58415e = aVar == null;
            return this;
        }

        public c setEventListener(@Nullable b bVar) {
            return this;
        }

        public c setFlags(int i10) {
            this.f58419i = i10;
            return this;
        }

        public c setUpstreamDataSourceFactory(@Nullable a.InterfaceC0832a interfaceC0832a) {
            this.f58416f = interfaceC0832a;
            return this;
        }

        public c setUpstreamPriority(int i10) {
            this.f58418h = i10;
            return this;
        }

        public c setUpstreamPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager) {
            this.f58417g = priorityTaskManager;
            return this;
        }

        @Override // io.bidmachine.media3.datasource.a.InterfaceC0832a
        public a createDataSource() {
            a.InterfaceC0832a interfaceC0832a = this.f58416f;
            return a(interfaceC0832a != null ? interfaceC0832a.createDataSource() : null, this.f58419i, this.f58418h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a() {
        io.bidmachine.media3.datasource.a aVar = this.f58402l;
        if (aVar == null) {
            return;
        }
        try {
            aVar.close();
        } finally {
            this.f58401k = null;
            this.f58402l = null;
            f fVar = this.f58406p;
            if (fVar != null) {
                this.f58391a.releaseHoleSpan(fVar);
                this.f58406p = null;
            }
        }
    }

    private static Uri b(Cache cache, String str, Uri uri) {
        Uri redirectedUri = ContentMetadata.getRedirectedUri(cache.getContentMetadata(str));
        return redirectedUri != null ? redirectedUri : uri;
    }

    private void c(Throwable th) {
        if (e() || (th instanceof Cache.CacheException)) {
            this.f58407q = true;
        }
    }

    private boolean d() {
        return this.f58402l == this.f58394d;
    }

    private boolean e() {
        return this.f58402l == this.f58392b;
    }

    private boolean f() {
        return !e();
    }

    private boolean g() {
        return this.f58402l == this.f58393c;
    }

    private void h() {
    }

    private void i(int i10) {
    }

    private void j(DataSpec dataSpec, boolean z10) throws IOException {
        f fVarStartReadWrite;
        long jMin;
        DataSpec dataSpecBuild;
        io.bidmachine.media3.datasource.a aVar;
        String str = (String) Util.castNonNull(dataSpec.f58264i);
        if (this.f58408r) {
            fVarStartReadWrite = null;
        } else if (this.f58396f) {
            try {
                fVarStartReadWrite = this.f58391a.startReadWrite(str, this.f58404n, this.f58405o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            fVarStartReadWrite = this.f58391a.startReadWriteNonBlocking(str, this.f58404n, this.f58405o);
        }
        if (fVarStartReadWrite == null) {
            aVar = this.f58394d;
            dataSpecBuild = dataSpec.buildUpon().setPosition(this.f58404n).setLength(this.f58405o).build();
        } else if (fVarStartReadWrite.f58426e) {
            Uri uriFromFile = Uri.fromFile((File) Util.castNonNull(fVarStartReadWrite.f58427f));
            long j10 = fVarStartReadWrite.f58424b;
            long j11 = this.f58404n - j10;
            long jMin2 = fVarStartReadWrite.f58425c - j11;
            long j12 = this.f58405o;
            if (j12 != -1) {
                jMin2 = Math.min(jMin2, j12);
            }
            dataSpecBuild = dataSpec.buildUpon().setUri(uriFromFile).setUriPositionOffset(j10).setPosition(j11).setLength(jMin2).build();
            aVar = this.f58392b;
        } else {
            if (fVarStartReadWrite.isOpenEnded()) {
                jMin = this.f58405o;
            } else {
                jMin = fVarStartReadWrite.f58425c;
                long j13 = this.f58405o;
                if (j13 != -1) {
                    jMin = Math.min(jMin, j13);
                }
            }
            dataSpecBuild = dataSpec.buildUpon().setPosition(this.f58404n).setLength(jMin).build();
            aVar = this.f58393c;
            if (aVar == null) {
                aVar = this.f58394d;
                this.f58391a.releaseHoleSpan(fVarStartReadWrite);
                fVarStartReadWrite = null;
            }
        }
        this.f58410t = (this.f58408r || aVar != this.f58394d) ? Long.MAX_VALUE : this.f58404n + 102400;
        if (z10) {
            Assertions.checkState(d());
            if (aVar == this.f58394d) {
                return;
            }
            try {
                a();
            } finally {
            }
        }
        if (fVarStartReadWrite != null && fVarStartReadWrite.isHoleSpan()) {
            this.f58406p = fVarStartReadWrite;
        }
        this.f58402l = aVar;
        this.f58401k = dataSpecBuild;
        this.f58403m = 0L;
        long jOpen = aVar.open(dataSpecBuild);
        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
        if (dataSpecBuild.f58263h == -1 && jOpen != -1) {
            this.f58405o = jOpen;
            ContentMetadataMutations.setContentLength(contentMetadataMutations, this.f58404n + jOpen);
        }
        if (f()) {
            Uri uri = aVar.getUri();
            this.f58399i = uri;
            ContentMetadataMutations.setRedirectedUri(contentMetadataMutations, dataSpec.f58256a.equals(uri) ? null : this.f58399i);
        }
        if (g()) {
            this.f58391a.applyContentMetadataMutations(str, contentMetadataMutations);
        }
    }

    private void k(String str) throws Cache.CacheException {
        this.f58405o = 0L;
        if (g()) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataMutations.setContentLength(contentMetadataMutations, this.f58404n);
            this.f58391a.applyContentMetadataMutations(str, contentMetadataMutations);
        }
    }

    private int l(DataSpec dataSpec) {
        if (this.f58397g && this.f58407q) {
            return 0;
        }
        return (this.f58398h && dataSpec.f58263h == -1) ? 1 : -1;
    }

    @Override // io.bidmachine.media3.datasource.a
    public void addTransferListener(p7.i iVar) {
        Assertions.checkNotNull(iVar);
        this.f58392b.addTransferListener(iVar);
        this.f58394d.addTransferListener(iVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() throws IOException {
        this.f58400j = null;
        this.f58399i = null;
        this.f58404n = 0L;
        h();
        try {
            a();
        } catch (Throwable th) {
            c(th);
            throw th;
        }
    }

    public Cache getCache() {
        return this.f58391a;
    }

    public e getCacheKeyFactory() {
        return this.f58395e;
    }

    @Override // io.bidmachine.media3.datasource.a
    public Map<String, List<String>> getResponseHeaders() {
        return f() ? this.f58394d.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return this.f58399i;
    }

    @Override // io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws IOException {
        try {
            String strBuildCacheKey = this.f58395e.buildCacheKey(dataSpec);
            DataSpec dataSpecBuild = dataSpec.buildUpon().setKey(strBuildCacheKey).build();
            this.f58400j = dataSpecBuild;
            this.f58399i = b(this.f58391a, strBuildCacheKey, dataSpecBuild.f58256a);
            this.f58404n = dataSpec.f58262g;
            int iL = l(dataSpec);
            boolean z10 = iL != -1;
            this.f58408r = z10;
            if (z10) {
                i(iL);
            }
            if (this.f58408r) {
                this.f58405o = -1L;
            } else {
                long contentLength = ContentMetadata.getContentLength(this.f58391a.getContentMetadata(strBuildCacheKey));
                this.f58405o = contentLength;
                if (contentLength != -1) {
                    long j10 = contentLength - dataSpec.f58262g;
                    this.f58405o = j10;
                    if (j10 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = dataSpec.f58263h;
            if (jMin != -1) {
                long j11 = this.f58405o;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f58405o = jMin;
            }
            long j12 = this.f58405o;
            if (j12 > 0 || j12 == -1) {
                j(dataSpecBuild, false);
            }
            long j13 = dataSpec.f58263h;
            return j13 != -1 ? j13 : this.f58405o;
        } catch (Throwable th) {
            c(th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:9:0x0021, B:11:0x0029, B:14:0x0030, B:16:0x0044, B:18:0x004a, B:19:0x0050, B:21:0x0061, B:22:0x0065, B:24:0x006b, B:26:0x0071, B:28:0x0077, B:29:0x0083, B:35:0x0091), top: B:39:0x0021 }] */
    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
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
            long r3 = r1.f58405o
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = -1
            if (r3 != 0) goto L11
            return r4
        L11:
            io.bidmachine.media3.datasource.DataSpec r3 = r1.f58400j
            java.lang.Object r3 = io.bidmachine.media3.common.util.Assertions.checkNotNull(r3)
            io.bidmachine.media3.datasource.DataSpec r3 = (io.bidmachine.media3.datasource.DataSpec) r3
            io.bidmachine.media3.datasource.DataSpec r7 = r1.f58401k
            java.lang.Object r7 = io.bidmachine.media3.common.util.Assertions.checkNotNull(r7)
            io.bidmachine.media3.datasource.DataSpec r7 = (io.bidmachine.media3.datasource.DataSpec) r7
            long r8 = r1.f58404n     // Catch: java.lang.Throwable -> L2e
            long r10 = r1.f58410t     // Catch: java.lang.Throwable -> L2e
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 < 0) goto L30
            r8 = 1
            r15.j(r3, r8)     // Catch: java.lang.Throwable -> L2e
            goto L30
        L2e:
            r0 = move-exception
            goto L9c
        L30:
            io.bidmachine.media3.datasource.a r8 = r1.f58402l     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = io.bidmachine.media3.common.util.Assertions.checkNotNull(r8)     // Catch: java.lang.Throwable -> L2e
            io.bidmachine.media3.datasource.a r8 = (io.bidmachine.media3.datasource.a) r8     // Catch: java.lang.Throwable -> L2e
            r9 = r16
            r10 = r17
            int r8 = r8.read(r9, r10, r0)     // Catch: java.lang.Throwable -> L2e
            r11 = -1
            if (r8 == r4) goto L65
            boolean r0 = r15.e()     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L50
            long r2 = r1.f58409s     // Catch: java.lang.Throwable -> L2e
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2e
            long r2 = r2 + r4
            r1.f58409s = r2     // Catch: java.lang.Throwable -> L2e
        L50:
            long r2 = r1.f58404n     // Catch: java.lang.Throwable -> L2e
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2e
            long r2 = r2 + r4
            r1.f58404n = r2     // Catch: java.lang.Throwable -> L2e
            long r2 = r1.f58403m     // Catch: java.lang.Throwable -> L2e
            long r2 = r2 + r4
            r1.f58403m = r2     // Catch: java.lang.Throwable -> L2e
            long r2 = r1.f58405o     // Catch: java.lang.Throwable -> L2e
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 == 0) goto L90
            long r2 = r2 - r4
            r1.f58405o = r2     // Catch: java.lang.Throwable -> L2e
            goto L90
        L65:
            boolean r4 = r15.f()     // Catch: java.lang.Throwable -> L2e
            if (r4 == 0) goto L83
            long r13 = r7.f58263h     // Catch: java.lang.Throwable -> L2e
            int r4 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r4 == 0) goto L77
            long r11 = r1.f58403m     // Catch: java.lang.Throwable -> L2e
            int r4 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r4 >= 0) goto L83
        L77:
            java.lang.String r0 = r3.f58264i     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r0 = io.bidmachine.media3.common.util.Util.castNonNull(r0)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L2e
            r15.k(r0)     // Catch: java.lang.Throwable -> L2e
            goto L90
        L83:
            long r11 = r1.f58405o     // Catch: java.lang.Throwable -> L2e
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
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.datasource.cache.a.read(byte[], int, int):int");
    }

    public a(Cache cache, @Nullable io.bidmachine.media3.datasource.a aVar) {
        this(cache, aVar, 0);
    }

    public a(Cache cache, @Nullable io.bidmachine.media3.datasource.a aVar, int i10) {
        this(cache, aVar, new FileDataSource(), new CacheDataSink(cache, androidx.media3.datasource.cache.CacheDataSink.DEFAULT_FRAGMENT_SIZE), i10, null);
    }

    public a(Cache cache, @Nullable io.bidmachine.media3.datasource.a aVar, io.bidmachine.media3.datasource.a aVar2, @Nullable p7.c cVar, int i10, @Nullable b bVar) {
        this(cache, aVar, aVar2, cVar, i10, bVar, null);
    }

    public a(Cache cache, @Nullable io.bidmachine.media3.datasource.a aVar, io.bidmachine.media3.datasource.a aVar2, @Nullable p7.c cVar, int i10, @Nullable b bVar, @Nullable e eVar) {
        this(cache, aVar, aVar2, cVar, eVar, i10, null, -1000, bVar);
    }

    private a(Cache cache, io.bidmachine.media3.datasource.a aVar, io.bidmachine.media3.datasource.a aVar2, p7.c cVar, e eVar, int i10, PriorityTaskManager priorityTaskManager, int i11, b bVar) {
        this.f58391a = cache;
        this.f58392b = aVar2;
        this.f58395e = eVar == null ? e.f58422a : eVar;
        this.f58396f = (i10 & 1) != 0;
        this.f58397g = (i10 & 2) != 0;
        this.f58398h = (i10 & 4) != 0;
        if (aVar != null) {
            aVar = priorityTaskManager != null ? new p7.f(aVar, priorityTaskManager, i11) : aVar;
            this.f58394d = aVar;
            this.f58393c = cVar != null ? new p7.h(aVar, cVar) : null;
        } else {
            this.f58394d = io.bidmachine.media3.datasource.f.f58450a;
            this.f58393c = null;
        }
    }
}
