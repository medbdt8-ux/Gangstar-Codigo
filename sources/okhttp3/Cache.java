package okhttp3;

import androidx.webkit.ProxyConfig;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.ByteString;
import okio.Okio;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Cache implements Closeable, Flushable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f80122h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DiskLruCache f80123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f80125c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80128g;

    private final class RealCacheRequest implements okhttp3.internal.cache.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DiskLruCache.Editor f80129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x f80130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x f80131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f80132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Cache f80133e;

        public static final class a extends okio.i {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Cache f80134b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ RealCacheRequest f80135c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Cache cache, RealCacheRequest realCacheRequest, x xVar) {
                super(xVar);
                this.f80134b = cache;
                this.f80135c = realCacheRequest;
            }

            @Override // okio.i, okio.x, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                Cache cache = this.f80134b;
                RealCacheRequest realCacheRequest = this.f80135c;
                synchronized (cache) {
                    if (realCacheRequest.getDone()) {
                        return;
                    }
                    realCacheRequest.setDone(true);
                    cache.setWriteSuccessCount$okhttp(cache.getWriteSuccessCount$okhttp() + 1);
                    super.close();
                    this.f80135c.f80129a.commit();
                }
            }
        }

        public RealCacheRequest(@NotNull Cache this$0, DiskLruCache.Editor editor) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.f80133e = this$0;
            this.f80129a = editor;
            x xVarNewSink = editor.newSink(1);
            this.f80130b = xVarNewSink;
            this.f80131c = new a(this$0, this, xVarNewSink);
        }

        @Override // okhttp3.internal.cache.a
        public void abort() {
            Cache cache = this.f80133e;
            synchronized (cache) {
                if (getDone()) {
                    return;
                }
                setDone(true);
                cache.setWriteAbortCount$okhttp(cache.getWriteAbortCount$okhttp() + 1);
                Util.closeQuietly(this.f80130b);
                try {
                    this.f80129a.abort();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.cache.a
        @NotNull
        public x body() {
            return this.f80131c;
        }

        public final boolean getDone() {
            return this.f80132d;
        }

        public final void setDone(boolean z10) {
            this.f80132d = z10;
        }
    }

    private static final class a extends ResponseBody {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final DiskLruCache.c f80136e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f80137f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f80138g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final okio.e f80139h;

        /* JADX INFO: renamed from: okhttp3.Cache$a$a, reason: collision with other inner class name */
        public static final class C1097a extends okio.j {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z f80140b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f80141c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1097a(z zVar, a aVar) {
                super(zVar);
                this.f80140b = zVar;
                this.f80141c = aVar;
            }

            @Override // okio.j, okio.z, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f80141c.getSnapshot().close();
                super.close();
            }
        }

        public a(@NotNull DiskLruCache.c snapshot, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.f80136e = snapshot;
            this.f80137f = str;
            this.f80138g = str2;
            this.f80139h = Okio.buffer(new C1097a(snapshot.getSource(1), this));
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            String str = this.f80138g;
            if (str == null) {
                return -1L;
            }
            return Util.toLongOrDefault(str, -1L);
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            String str = this.f80137f;
            if (str == null) {
                return null;
            }
            return MediaType.f80321e.parse(str);
        }

        @NotNull
        public final DiskLruCache.c getSnapshot() {
            return this.f80136e;
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public okio.e source() {
            return this.f80139h;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private final Set a(Headers headers) {
            int size = headers.size();
            TreeSet treeSet = null;
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                if (kotlin.text.j.equals("Vary", headers.name(i10), true)) {
                    String strValue = headers.value(i10);
                    if (treeSet == null) {
                        treeSet = new TreeSet(kotlin.text.j.getCASE_INSENSITIVE_ORDER(r.f77944a));
                    }
                    Iterator it = kotlin.text.j.split$default((CharSequence) strValue, new char[]{','}, false, 0, 6, (Object) null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(kotlin.text.j.trim((String) it.next()).toString());
                    }
                }
                i10 = i11;
            }
            return treeSet == null ? s0.emptySet() : treeSet;
        }

        private final Headers b(Headers headers, Headers headers2) {
            Set setA = a(headers2);
            if (setA.isEmpty()) {
                return Util.f80512b;
            }
            Headers.a aVar = new Headers.a();
            int size = headers.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                String strName = headers.name(i10);
                if (setA.contains(strName)) {
                    aVar.add(strName, headers.value(i10));
                }
                i10 = i11;
            }
            return aVar.build();
        }

        public final boolean hasVaryAll(@NotNull Response response) {
            Intrinsics.checkNotNullParameter(response, "<this>");
            return a(response.headers()).contains(ProxyConfig.MATCH_ALL_SCHEMES);
        }

        @NotNull
        public final String key(@NotNull HttpUrl url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return ByteString.f81071c.encodeUtf8(url.toString()).md5().hex();
        }

        public final int readInt$okhttp(@NotNull okio.e source) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            try {
                long decimalLong = source.readDecimalLong();
                String utf8LineStrict = source.readUtf8LineStrict();
                if (decimalLong >= 0 && decimalLong <= 2147483647L && utf8LineStrict.length() <= 0) {
                    return (int) decimalLong;
                }
                throw new IOException("expected an int but was \"" + decimalLong + utf8LineStrict + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        @NotNull
        public final Headers varyHeaders(@NotNull Response response) {
            Intrinsics.checkNotNullParameter(response, "<this>");
            Response responseNetworkResponse = response.networkResponse();
            Intrinsics.checkNotNull(responseNetworkResponse);
            return b(responseNetworkResponse.request().headers(), response.headers());
        }

        public final boolean varyMatches(@NotNull Response cachedResponse, @NotNull Headers cachedRequest, @NotNull Request newRequest) {
            Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
            Intrinsics.checkNotNullParameter(cachedRequest, "cachedRequest");
            Intrinsics.checkNotNullParameter(newRequest, "newRequest");
            Set<String> setA = a(cachedResponse.headers());
            if ((setA instanceof Collection) && setA.isEmpty()) {
                return true;
            }
            for (String str : setA) {
                if (!Intrinsics.areEqual(cachedRequest.values(str), newRequest.headers(str))) {
                    return false;
                }
            }
            return true;
        }

        private b() {
        }
    }

    public static final class d implements Iterator, pc.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f80155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f80156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f80157c;

        d() {
            this.f80155a = Cache.this.getCache$okhttp().snapshots();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f80156b != null) {
                return true;
            }
            this.f80157c = false;
            while (this.f80155a.hasNext()) {
                try {
                    Closeable closeable = (Closeable) this.f80155a.next();
                    try {
                        continue;
                        this.f80156b = Okio.buffer(((DiskLruCache.c) closeable).getSource(0)).readUtf8LineStrict();
                        CloseableKt.closeFinally(closeable, null);
                        return true;
                    } finally {
                        try {
                            continue;
                        } catch (Throwable th) {
                        }
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f80157c) {
                throw new IllegalStateException("remove() before next()");
            }
            this.f80155a.remove();
        }

        @Override // java.util.Iterator
        @NotNull
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f80156b;
            Intrinsics.checkNotNull(str);
            this.f80156b = null;
            this.f80157c = true;
            return str;
        }
    }

    public Cache(@NotNull File directory, long j10, @NotNull md.a fileSystem) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        this.f80123a = new DiskLruCache(fileSystem, directory, 201105, 2, j10, TaskRunner.f80626i);
    }

    private final void a(DiskLruCache.Editor editor) {
        if (editor == null) {
            return;
        }
        try {
            editor.abort();
        } catch (IOException unused) {
        }
    }

    @NotNull
    public static final String key(@NotNull HttpUrl httpUrl) {
        return f80122h.key(httpUrl);
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_directory, reason: not valid java name */
    public final File m8914deprecated_directory() {
        return this.f80123a.getDirectory();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f80123a.close();
    }

    public final void delete() throws IOException {
        this.f80123a.delete();
    }

    @NotNull
    public final File directory() {
        return this.f80123a.getDirectory();
    }

    public final void evictAll() throws IOException {
        this.f80123a.evictAll();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f80123a.flush();
    }

    @Nullable
    public final Response get$okhttp(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            DiskLruCache.c cVar = this.f80123a.get(f80122h.key(request.url()));
            if (cVar == null) {
                return null;
            }
            try {
                c cVar2 = new c(cVar.getSource(0));
                Response response = cVar2.response(cVar);
                if (cVar2.matches(request, response)) {
                    return response;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    Util.closeQuietly(responseBodyBody);
                }
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(cVar);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @NotNull
    public final DiskLruCache getCache$okhttp() {
        return this.f80123a;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.f80125c;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.f80124b;
    }

    public final synchronized int hitCount() {
        return this.f80127f;
    }

    public final void initialize() throws IOException {
        this.f80123a.initialize();
    }

    public final boolean isClosed() {
        return this.f80123a.isClosed();
    }

    public final long maxSize() {
        return this.f80123a.getMaxSize();
    }

    public final synchronized int networkCount() {
        return this.f80126e;
    }

    @Nullable
    public final okhttp3.internal.cache.a put$okhttp(@NotNull Response response) {
        DiskLruCache.Editor editorEdit$default;
        Intrinsics.checkNotNullParameter(response, "response");
        String strMethod = response.request().method();
        if (HttpMethod.f80737a.invalidatesCache(response.request().method())) {
            try {
                remove$okhttp(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!Intrinsics.areEqual(strMethod, "GET")) {
            return null;
        }
        b bVar = f80122h;
        if (bVar.hasVaryAll(response)) {
            return null;
        }
        c cVar = new c(response);
        try {
            editorEdit$default = DiskLruCache.edit$default(this.f80123a, bVar.key(response.request().url()), 0L, 2, null);
            if (editorEdit$default == null) {
                return null;
            }
            try {
                cVar.writeTo(editorEdit$default);
                return new RealCacheRequest(this, editorEdit$default);
            } catch (IOException unused2) {
                a(editorEdit$default);
                return null;
            }
        } catch (IOException unused3) {
            editorEdit$default = null;
        }
    }

    public final void remove$okhttp(@NotNull Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f80123a.remove(f80122h.key(request.url()));
    }

    public final synchronized int requestCount() {
        return this.f80128g;
    }

    public final void setWriteAbortCount$okhttp(int i10) {
        this.f80125c = i10;
    }

    public final void setWriteSuccessCount$okhttp(int i10) {
        this.f80124b = i10;
    }

    public final long size() throws IOException {
        return this.f80123a.size();
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.f80127f++;
    }

    public final synchronized void trackResponse$okhttp(@NotNull okhttp3.internal.cache.b cacheStrategy) {
        try {
            Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
            this.f80128g++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.f80126e++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.f80127f++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void update$okhttp(@NotNull Response cached, @NotNull Response network) {
        DiskLruCache.Editor editorEdit;
        Intrinsics.checkNotNullParameter(cached, "cached");
        Intrinsics.checkNotNullParameter(network, "network");
        c cVar = new c(network);
        ResponseBody responseBodyBody = cached.body();
        if (responseBodyBody == null) {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
        try {
            editorEdit = ((a) responseBodyBody).getSnapshot().edit();
            if (editorEdit == null) {
                return;
            }
            try {
                cVar.writeTo(editorEdit);
                editorEdit.commit();
            } catch (IOException unused) {
                a(editorEdit);
            }
        } catch (IOException unused2) {
            editorEdit = null;
        }
    }

    @NotNull
    public final Iterator<String> urls() throws IOException {
        return new d();
    }

    public final synchronized int writeAbortCount() {
        return this.f80125c;
    }

    public final synchronized int writeSuccessCount() {
        return this.f80124b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cache(@NotNull File directory, long j10) {
        this(directory, j10, md.a.f79950b);
        Intrinsics.checkNotNullParameter(directory, "directory");
    }

    private static final class c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f80142k = new a(null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f80143l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f80144m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpUrl f80145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f80146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f80147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Protocol f80148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f80149e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f80150f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Headers f80151g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Handshake f80152h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f80153i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f80154j;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        static {
            Platform.Companion companion = Platform.f80935a;
            f80143l = Intrinsics.stringPlus(companion.get().getPrefix(), "-Sent-Millis");
            f80144m = Intrinsics.stringPlus(companion.get().getPrefix(), "-Received-Millis");
        }

        public c(@NotNull z rawSource) throws IOException {
            Intrinsics.checkNotNullParameter(rawSource, "rawSource");
            try {
                okio.e eVarBuffer = Okio.buffer(rawSource);
                String utf8LineStrict = eVarBuffer.readUtf8LineStrict();
                HttpUrl httpUrl = HttpUrl.f80300k.parse(utf8LineStrict);
                if (httpUrl == null) {
                    IOException iOException = new IOException(Intrinsics.stringPlus("Cache corruption for ", utf8LineStrict));
                    Platform.f80935a.get().log("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.f80145a = httpUrl;
                this.f80147c = eVarBuffer.readUtf8LineStrict();
                Headers.a aVar = new Headers.a();
                int int$okhttp = Cache.f80122h.readInt$okhttp(eVarBuffer);
                int i10 = 0;
                int i11 = 0;
                while (i11 < int$okhttp) {
                    i11++;
                    aVar.addLenient$okhttp(eVarBuffer.readUtf8LineStrict());
                }
                this.f80146b = aVar.build();
                jd.g gVar = jd.g.f77354d.parse(eVarBuffer.readUtf8LineStrict());
                this.f80148d = gVar.f77355a;
                this.f80149e = gVar.f77356b;
                this.f80150f = gVar.f77357c;
                Headers.a aVar2 = new Headers.a();
                int int$okhttp2 = Cache.f80122h.readInt$okhttp(eVarBuffer);
                while (i10 < int$okhttp2) {
                    i10++;
                    aVar2.addLenient$okhttp(eVarBuffer.readUtf8LineStrict());
                }
                String str = f80143l;
                String str2 = aVar2.get(str);
                String str3 = f80144m;
                String str4 = aVar2.get(str3);
                aVar2.removeAll(str);
                aVar2.removeAll(str3);
                long j10 = 0;
                this.f80153i = str2 == null ? 0L : Long.parseLong(str2);
                if (str4 != null) {
                    j10 = Long.parseLong(str4);
                }
                this.f80154j = j10;
                this.f80151g = aVar2.build();
                if (a()) {
                    String utf8LineStrict2 = eVarBuffer.readUtf8LineStrict();
                    if (utf8LineStrict2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + utf8LineStrict2 + '\"');
                    }
                    this.f80152h = Handshake.f80292e.get(!eVarBuffer.exhausted() ? TlsVersion.f80476a.forJavaName(eVarBuffer.readUtf8LineStrict()) : TlsVersion.SSL_3_0, CipherSuite.f80193b.forJavaName(eVarBuffer.readUtf8LineStrict()), b(eVarBuffer), b(eVarBuffer));
                } else {
                    this.f80152h = null;
                }
                kotlin.m mVar = kotlin.m.f77947a;
                CloseableKt.closeFinally(rawSource, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(rawSource, th);
                    throw th2;
                }
            }
        }

        private final boolean a() {
            return Intrinsics.areEqual(this.f80145a.scheme(), "https");
        }

        private final List b(okio.e eVar) throws IOException {
            int int$okhttp = Cache.f80122h.readInt$okhttp(eVar);
            if (int$okhttp == -1) {
                return b0.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
                ArrayList arrayList = new ArrayList(int$okhttp);
                int i10 = 0;
                while (i10 < int$okhttp) {
                    i10++;
                    String utf8LineStrict = eVar.readUtf8LineStrict();
                    Buffer buffer = new Buffer();
                    ByteString byteStringDecodeBase64 = ByteString.f81071c.decodeBase64(utf8LineStrict);
                    Intrinsics.checkNotNull(byteStringDecodeBase64);
                    buffer.write(byteStringDecodeBase64);
                    arrayList.add(certificateFactory.generateCertificate(buffer.inputStream()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private final void c(okio.d dVar, List list) throws IOException {
            try {
                dVar.writeDecimalLong(list.size()).writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] bytes = ((Certificate) it.next()).getEncoded();
                    ByteString.Companion companion = ByteString.f81071c;
                    Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
                    dVar.writeUtf8(ByteString.Companion.of$default(companion, bytes, 0, 0, 3, null).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final boolean matches(@NotNull Request request, @NotNull Response response) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            return Intrinsics.areEqual(this.f80145a, request.url()) && Intrinsics.areEqual(this.f80147c, request.method()) && Cache.f80122h.varyMatches(response, this.f80146b, request);
        }

        @NotNull
        public final Response response(@NotNull DiskLruCache.c snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            String str = this.f80151g.get("Content-Type");
            String str2 = this.f80151g.get("Content-Length");
            return new Response.a().request(new Request.Builder().url(this.f80145a).method(this.f80147c, null).headers(this.f80146b).build()).protocol(this.f80148d).code(this.f80149e).message(this.f80150f).headers(this.f80151g).body(new a(snapshot, str, str2)).handshake(this.f80152h).sentRequestAtMillis(this.f80153i).receivedResponseAtMillis(this.f80154j).build();
        }

        public final void writeTo(@NotNull DiskLruCache.Editor editor) throws IOException {
            Intrinsics.checkNotNullParameter(editor, "editor");
            okio.d dVarBuffer = Okio.buffer(editor.newSink(0));
            try {
                dVarBuffer.writeUtf8(this.f80145a.toString()).writeByte(10);
                dVarBuffer.writeUtf8(this.f80147c).writeByte(10);
                dVarBuffer.writeDecimalLong(this.f80146b.size()).writeByte(10);
                int size = this.f80146b.size();
                int i10 = 0;
                while (i10 < size) {
                    int i11 = i10 + 1;
                    dVarBuffer.writeUtf8(this.f80146b.name(i10)).writeUtf8(": ").writeUtf8(this.f80146b.value(i10)).writeByte(10);
                    i10 = i11;
                }
                dVarBuffer.writeUtf8(new jd.g(this.f80148d, this.f80149e, this.f80150f).toString()).writeByte(10);
                dVarBuffer.writeDecimalLong(this.f80151g.size() + 2).writeByte(10);
                int size2 = this.f80151g.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    dVarBuffer.writeUtf8(this.f80151g.name(i12)).writeUtf8(": ").writeUtf8(this.f80151g.value(i12)).writeByte(10);
                }
                dVarBuffer.writeUtf8(f80143l).writeUtf8(": ").writeDecimalLong(this.f80153i).writeByte(10);
                dVarBuffer.writeUtf8(f80144m).writeUtf8(": ").writeDecimalLong(this.f80154j).writeByte(10);
                if (a()) {
                    dVarBuffer.writeByte(10);
                    Handshake handshake = this.f80152h;
                    Intrinsics.checkNotNull(handshake);
                    dVarBuffer.writeUtf8(handshake.cipherSuite().javaName()).writeByte(10);
                    c(dVarBuffer, this.f80152h.peerCertificates());
                    c(dVarBuffer, this.f80152h.localCertificates());
                    dVarBuffer.writeUtf8(this.f80152h.tlsVersion().javaName()).writeByte(10);
                }
                kotlin.m mVar = kotlin.m.f77947a;
                CloseableKt.closeFinally(dVarBuffer, null);
            } finally {
            }
        }

        public c(@NotNull Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.f80145a = response.request().url();
            this.f80146b = Cache.f80122h.varyHeaders(response);
            this.f80147c = response.request().method();
            this.f80148d = response.protocol();
            this.f80149e = response.code();
            this.f80150f = response.message();
            this.f80151g = response.headers();
            this.f80152h = response.handshake();
            this.f80153i = response.sentRequestAtMillis();
            this.f80154j = response.receivedResponseAtMillis();
        }
    }
}
