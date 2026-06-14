package okhttp3.internal.cache;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import okhttp3.Cache;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.cache.b;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.k;
import okhttp3.m;
import okio.Buffer;
import okio.Okio;
import okio.a0;
import okio.d;
import okio.e;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CacheInterceptor implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f80520b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f80521a;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Headers a(Headers headers, Headers headers2) {
            Headers.a aVar = new Headers.a();
            int size = headers.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                int i12 = i11 + 1;
                String strName = headers.name(i11);
                String strValue = headers.value(i11);
                if ((!j.equals("Warning", strName, true) || !j.startsWith$default(strValue, "1", false, 2, (Object) null)) && (b(strName) || !c(strName) || headers2.get(strName) == null)) {
                    aVar.addLenient$okhttp(strName, strValue);
                }
                i11 = i12;
            }
            int size2 = headers2.size();
            while (i10 < size2) {
                int i13 = i10 + 1;
                String strName2 = headers2.name(i10);
                if (!b(strName2) && c(strName2)) {
                    aVar.addLenient$okhttp(strName2, headers2.value(i10));
                }
                i10 = i13;
            }
            return aVar.build();
        }

        private final boolean b(String str) {
            return j.equals("Content-Length", str, true) || j.equals("Content-Encoding", str, true) || j.equals("Content-Type", str, true);
        }

        private final boolean c(String str) {
            return (j.equals("Connection", str, true) || j.equals("Keep-Alive", str, true) || j.equals("Proxy-Authenticate", str, true) || j.equals("Proxy-Authorization", str, true) || j.equals("TE", str, true) || j.equals("Trailers", str, true) || j.equals("Transfer-Encoding", str, true) || j.equals("Upgrade", str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Response d(Response response) {
            return (response == null ? null : response.body()) != null ? response.newBuilder().body(null).build() : response;
        }

        private Companion() {
        }
    }

    public static final class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f80522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f80523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ okhttp3.internal.cache.a f80524c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f80525e;

        a(e eVar, okhttp3.internal.cache.a aVar, d dVar) {
            this.f80523b = eVar;
            this.f80524c = aVar;
            this.f80525e = dVar;
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f80522a && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.f80522a = true;
                this.f80524c.abort();
            }
            this.f80523b.close();
        }

        @Override // okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                long j11 = this.f80523b.read(sink, j10);
                if (j11 != -1) {
                    sink.copyTo(this.f80525e.getBuffer(), sink.size() - j11, j11);
                    this.f80525e.emitCompleteSegments();
                    return j11;
                }
                if (!this.f80522a) {
                    this.f80522a = true;
                    this.f80525e.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (!this.f80522a) {
                    this.f80522a = true;
                    this.f80524c.abort();
                }
                throw e10;
            }
        }

        @Override // okio.z
        @NotNull
        public a0 timeout() {
            return this.f80523b.timeout();
        }
    }

    public CacheInterceptor(@Nullable Cache cache) {
        this.f80521a = cache;
    }

    private final Response a(okhttp3.internal.cache.a aVar, Response response) throws IOException {
        if (aVar == null) {
            return response;
        }
        x xVarBody = aVar.body();
        ResponseBody responseBodyBody = response.body();
        Intrinsics.checkNotNull(responseBodyBody);
        a aVar2 = new a(responseBodyBody.source(), aVar, Okio.buffer(xVarBody));
        return response.newBuilder().body(new jd.d(Response.header$default(response, "Content-Type", null, 2, null), response.body().contentLength(), Okio.buffer(aVar2))).build();
    }

    @Nullable
    public final Cache getCache$okhttp() {
        return this.f80521a;
    }

    @Override // okhttp3.m
    @NotNull
    public Response intercept(@NotNull m.a chain) throws IOException {
        ResponseBody responseBodyBody;
        ResponseBody responseBodyBody2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        okhttp3.c cVarCall = chain.call();
        Cache cache = this.f80521a;
        Response response = cache == null ? null : cache.get$okhttp(chain.request());
        b bVarCompute = new b.C1101b(System.currentTimeMillis(), chain.request(), response).compute();
        Request networkRequest = bVarCompute.getNetworkRequest();
        Response cacheResponse = bVarCompute.getCacheResponse();
        Cache cache2 = this.f80521a;
        if (cache2 != null) {
            cache2.trackResponse$okhttp(bVarCompute);
        }
        RealCall realCall = cVarCall instanceof RealCall ? (RealCall) cVarCall : null;
        k eventListener$okhttp = realCall != null ? realCall.getEventListener$okhttp() : null;
        if (eventListener$okhttp == null) {
            eventListener$okhttp = k.f81025b;
        }
        if (response != null && cacheResponse == null && (responseBodyBody2 = response.body()) != null) {
            Util.closeQuietly(responseBodyBody2);
        }
        if (networkRequest == null && cacheResponse == null) {
            Response responseBuild = new Response.a().request(chain.request()).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").body(Util.f80513c).sentRequestAtMillis(-1L).receivedResponseAtMillis(System.currentTimeMillis()).build();
            eventListener$okhttp.satisfactionFailure(cVarCall, responseBuild);
            return responseBuild;
        }
        if (networkRequest == null) {
            Intrinsics.checkNotNull(cacheResponse);
            Response responseBuild2 = cacheResponse.newBuilder().cacheResponse(f80520b.d(cacheResponse)).build();
            eventListener$okhttp.cacheHit(cVarCall, responseBuild2);
            return responseBuild2;
        }
        if (cacheResponse != null) {
            eventListener$okhttp.cacheConditionalHit(cVarCall, cacheResponse);
        } else if (this.f80521a != null) {
            eventListener$okhttp.cacheMiss(cVarCall);
        }
        try {
            Response responseProceed = chain.proceed(networkRequest);
            if (responseProceed == null && response != null && responseBodyBody != null) {
            }
            if (cacheResponse != null) {
                if (responseProceed != null && responseProceed.code() == 304) {
                    Response.a aVarNewBuilder = cacheResponse.newBuilder();
                    Companion companion = f80520b;
                    Response responseBuild3 = aVarNewBuilder.headers(companion.a(cacheResponse.headers(), responseProceed.headers())).sentRequestAtMillis(responseProceed.sentRequestAtMillis()).receivedResponseAtMillis(responseProceed.receivedResponseAtMillis()).cacheResponse(companion.d(cacheResponse)).networkResponse(companion.d(responseProceed)).build();
                    ResponseBody responseBodyBody3 = responseProceed.body();
                    Intrinsics.checkNotNull(responseBodyBody3);
                    responseBodyBody3.close();
                    Cache cache3 = this.f80521a;
                    Intrinsics.checkNotNull(cache3);
                    cache3.trackConditionalCacheHit$okhttp();
                    this.f80521a.update$okhttp(cacheResponse, responseBuild3);
                    eventListener$okhttp.cacheHit(cVarCall, responseBuild3);
                    return responseBuild3;
                }
                ResponseBody responseBodyBody4 = cacheResponse.body();
                if (responseBodyBody4 != null) {
                    Util.closeQuietly(responseBodyBody4);
                }
            }
            Intrinsics.checkNotNull(responseProceed);
            Response.a aVarNewBuilder2 = responseProceed.newBuilder();
            Companion companion2 = f80520b;
            Response responseBuild4 = aVarNewBuilder2.cacheResponse(companion2.d(cacheResponse)).networkResponse(companion2.d(responseProceed)).build();
            if (this.f80521a != null) {
                if (HttpHeaders.promisesBody(responseBuild4) && b.f80579c.isCacheable(responseBuild4, networkRequest)) {
                    Response responseA = a(this.f80521a.put$okhttp(responseBuild4), responseBuild4);
                    if (cacheResponse != null) {
                        eventListener$okhttp.cacheMiss(cVarCall);
                    }
                    return responseA;
                }
                if (HttpMethod.f80737a.invalidatesCache(networkRequest.method())) {
                    try {
                        this.f80521a.remove$okhttp(networkRequest);
                    } catch (IOException unused) {
                    }
                }
            }
            return responseBuild4;
        } finally {
            if (response != null && (responseBodyBody = response.body()) != null) {
                Util.closeQuietly(responseBodyBody);
            }
        }
    }
}
