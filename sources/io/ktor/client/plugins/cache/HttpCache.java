package io.ktor.client.plugins.cache;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.plugins.cache.storage.b;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.utils.io.ByteChannelCtorKt;
import java.util.Comparator;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import la.u;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpCache {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f68869g = new Companion(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AttributeKey f68870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ma.a f68871i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpCacheStorage f68872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpCacheStorage f68873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.ktor.client.plugins.cache.storage.b f68874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.ktor.client.plugins.cache.storage.b f68875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f68876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f68877f;

    public static final class Companion implements HttpClientPlugin {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object a(io.ktor.util.pipeline.b bVar, io.ktor.client.plugins.cache.storage.c cVar, HttpClient httpClient, CoroutineContext coroutineContext, jc.c cVar2) {
            u uVarBuild = ((io.ktor.client.request.a) bVar.getContext()).build();
            HttpStatusCode statusCode = cVar.getStatusCode();
            GMTDate requestTime = cVar.getRequestTime();
            Headers.a aVar = Headers.f69367a;
            x xVar = new x(0, 1, null);
            xVar.appendAll(cVar.getHeaders());
            xVar.append(HttpHeaders.f69372a.getWarning(), "110");
            m mVar = m.f77947a;
            HttpClientCall httpClientCall = new HttpClientCall(httpClient, uVarBuild, new la.x(statusCode, requestTime, xVar.build(), cVar.getVersion(), ByteChannelCtorKt.ByteReadChannel$default(cVar.getBody(), 0, 0, 6, null), coroutineContext));
            bVar.finish();
            httpClient.getMonitor().raise(getHttpResponseFromCache(), httpClientCall.getResponse());
            Object objProceedWith = bVar.proceedWith(httpClientCall, cVar2);
            return objProceedWith == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objProceedWith : m.f77947a;
        }

        @NotNull
        public final ma.a getHttpResponseFromCache() {
            return HttpCache.f68871i;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public AttributeKey<HttpCache> getKey() {
            return HttpCache.f68870h;
        }

        @Nullable
        public final Object proceedWithCache$ktor_client_core(@NotNull io.ktor.util.pipeline.b bVar, @NotNull HttpClient httpClient, @NotNull HttpClientCall httpClientCall, @NotNull jc.c<? super m> cVar) {
            bVar.finish();
            httpClient.getMonitor().raise(getHttpResponseFromCache(), httpClientCall.getResponse());
            Object objProceedWith = bVar.proceedWith(httpClientCall, cVar);
            return objProceedWith == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objProceedWith : m.f77947a;
        }

        @Nullable
        public final Object proceedWithMissingCache$ktor_client_core(@NotNull io.ktor.util.pipeline.b bVar, @NotNull HttpClient httpClient, @NotNull jc.c<? super m> cVar) {
            bVar.finish();
            u uVarBuild = ((io.ktor.client.request.a) bVar.getContext()).build();
            Object objProceedWith = bVar.proceedWith(new HttpClientCall(httpClient, uVarBuild, new la.x(HttpStatusCode.f69446c.getGatewayTimeout(), DateJvmKt.GMTDate$default(null, 1, null), Headers.f69367a.getEmpty(), HttpProtocolVersion.f69435d.getHTTP_1_1(), ByteChannelCtorKt.ByteReadChannel$default(new byte[0], 0, 0, 6, null), uVarBuild.getExecutionContext())), cVar);
            return objProceedWith == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objProceedWith : m.f77947a;
        }

        private Companion() {
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(@NotNull HttpCache plugin, @NotNull HttpClient scope) throws InvalidPhaseException {
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            Intrinsics.checkNotNullParameter(scope, "scope");
            io.ktor.util.pipeline.c cVar = new io.ktor.util.pipeline.c("Cache");
            scope.getSendPipeline().insertPhaseAfter(HttpSendPipeline.f69156h.getState(), cVar);
            scope.getSendPipeline().intercept(cVar, new HttpCache$Companion$install$1(plugin, scope, null));
            io.ktor.util.pipeline.c cVar2 = new io.ktor.util.pipeline.c("Cache");
            scope.getReceivePipeline().insertPhaseAfter(HttpReceivePipeline.f69207h.getState(), cVar2);
            scope.getReceivePipeline().intercept(cVar2, new HttpCache$Companion$install$2(plugin, scope, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public HttpCache prepare(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Config config = new Config();
            block.invoke(config);
            return new HttpCache(config.getPublicStorage(), config.getPrivateStorage(), config.getPublicStorageNew$ktor_client_core(), config.getPrivateStorageNew$ktor_client_core(), config.getUseOldStorage$ktor_client_core(), config.isShared(), null);
        }
    }

    public static final class Config {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private io.ktor.client.plugins.cache.storage.b f68878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private io.ktor.client.plugins.cache.storage.b f68879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f68880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f68881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private HttpCacheStorage f68882e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private HttpCacheStorage f68883f;

        public Config() {
            b.a aVar = io.ktor.client.plugins.cache.storage.b.f68923a;
            this.f68878a = (io.ktor.client.plugins.cache.storage.b) aVar.getUnlimited().invoke();
            this.f68879b = (io.ktor.client.plugins.cache.storage.b) aVar.getUnlimited().invoke();
            HttpCacheStorage.a aVar2 = HttpCacheStorage.f68914a;
            this.f68882e = (HttpCacheStorage) aVar2.getUnlimited().invoke();
            this.f68883f = (HttpCacheStorage) aVar2.getUnlimited().invoke();
        }

        public static /* synthetic */ void getPrivateStorage$annotations() {
        }

        public static /* synthetic */ void getPublicStorage$annotations() {
        }

        @NotNull
        public final HttpCacheStorage getPrivateStorage() {
            return this.f68883f;
        }

        @NotNull
        public final io.ktor.client.plugins.cache.storage.b getPrivateStorageNew$ktor_client_core() {
            return this.f68879b;
        }

        @NotNull
        public final HttpCacheStorage getPublicStorage() {
            return this.f68882e;
        }

        @NotNull
        public final io.ktor.client.plugins.cache.storage.b getPublicStorageNew$ktor_client_core() {
            return this.f68878a;
        }

        public final boolean getUseOldStorage$ktor_client_core() {
            return this.f68880c;
        }

        public final boolean isShared() {
            return this.f68881d;
        }

        public final void privateStorage(@NotNull io.ktor.client.plugins.cache.storage.b storage) {
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f68879b = storage;
        }

        public final void publicStorage(@NotNull io.ktor.client.plugins.cache.storage.b storage) {
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f68878a = storage;
        }

        public final void setPrivateStorage(@NotNull HttpCacheStorage value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f68880c = true;
            this.f68883f = value;
        }

        public final void setPrivateStorageNew$ktor_client_core(@NotNull io.ktor.client.plugins.cache.storage.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            this.f68879b = bVar;
        }

        public final void setPublicStorage(@NotNull HttpCacheStorage value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f68880c = true;
            this.f68882e = value;
        }

        public final void setPublicStorageNew$ktor_client_core(@NotNull io.ktor.client.plugins.cache.storage.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            this.f68878a = bVar;
        }

        public final void setShared(boolean z10) {
            this.f68881d = z10;
        }

        public final void setUseOldStorage$ktor_client_core(boolean z10) {
            this.f68880c = z10;
        }
    }

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(((io.ktor.client.plugins.cache.storage.c) obj2).getResponseTime(), ((io.ktor.client.plugins.cache.storage.c) obj).getResponseTime());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HttpCache.class);
        try {
            kTypeTypeOf = Reflection.typeOf(HttpCache.class);
        } catch (Throwable unused) {
        }
        f68870h = new AttributeKey("HttpCache", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        f68871i = new ma.a();
    }

    public /* synthetic */ HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, io.ktor.client.plugins.cache.storage.b bVar, io.ktor.client.plugins.cache.storage.b bVar2, boolean z10, boolean z11, l lVar) {
        this(httpCacheStorage, httpCacheStorage2, bVar, bVar2, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(HttpResponse httpResponse, jc.c cVar) {
        HttpRequest request = httpResponse.getCall().getRequest();
        List<HeaderValue> listCacheControl = HttpMessagePropertiesKt.cacheControl(httpResponse);
        List<HeaderValue> listCacheControl2 = HttpMessagePropertiesKt.cacheControl(request);
        io.ktor.client.plugins.cache.a aVar = io.ktor.client.plugins.cache.a.f68890a;
        boolean zContains = listCacheControl.contains(aVar.getPRIVATE$ktor_client_core());
        if (zContains && this.f68877f) {
            return null;
        }
        io.ktor.client.plugins.cache.storage.b bVar = zContains ? this.f68875d : this.f68874c;
        if (listCacheControl.contains(aVar.getNO_STORE$ktor_client_core()) || listCacheControl2.contains(aVar.getNO_STORE$ktor_client_core())) {
            return null;
        }
        return HttpCacheStorageKt.store(bVar, httpResponse, HttpCacheEntryKt.varyKeys(httpResponse), this.f68877f, (jc.c<? super io.ktor.client.plugins.cache.storage.c>) cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(io.ktor.client.request.HttpRequest r12, io.ktor.client.statement.HttpResponse r13, jc.c r14) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCache.b(io.ktor.client.request.HttpRequest, io.ktor.client.statement.HttpResponse, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(io.ktor.client.plugins.cache.storage.b r6, java.util.Map r7, io.ktor.http.Url r8, io.ktor.client.request.HttpRequest r9, jc.c r10) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCache.c(io.ktor.client.plugins.cache.storage.b, java.util.Map, io.ktor.http.Url, io.ktor.client.request.HttpRequest, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(io.ktor.client.request.a r8, io.ktor.http.content.OutgoingContent r9, jc.c r10) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCache.d(io.ktor.client.request.a, io.ktor.http.content.OutgoingContent, jc.c):java.lang.Object");
    }

    public static /* synthetic */ void getPrivateStorage$ktor_client_core$annotations() {
    }

    public static /* synthetic */ void getPublicStorage$ktor_client_core$annotations() {
    }

    @NotNull
    public final HttpCacheStorage getPrivateStorage$ktor_client_core() {
        return this.f68873b;
    }

    @NotNull
    public final HttpCacheStorage getPublicStorage$ktor_client_core() {
        return this.f68872a;
    }

    public final boolean isSharedClient$ktor_client_core() {
        return this.f68877f;
    }

    private HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, io.ktor.client.plugins.cache.storage.b bVar, io.ktor.client.plugins.cache.storage.b bVar2, boolean z10, boolean z11) {
        this.f68872a = httpCacheStorage;
        this.f68873b = httpCacheStorage2;
        this.f68874c = bVar;
        this.f68875d = bVar2;
        this.f68876e = z10;
        this.f68877f = z11;
    }
}
