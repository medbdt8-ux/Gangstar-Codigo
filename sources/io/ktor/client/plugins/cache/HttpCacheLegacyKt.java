package io.ktor.client.plugins.cache;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.date.GMTDate;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import la.u;
import na.d0;
import na.x;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpCacheLegacyKt {

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(((b) obj2).getResponse().getResponseTime(), ((b) obj).getResponse().getResponseTime());
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.cache.HttpCacheLegacyKt", f = "HttpCacheLegacy.kt", i = {0}, l = {61, 62, 82}, m = "interceptReceiveLegacy", n = {"$this$interceptReceiveLegacy"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheLegacyKt.interceptReceiveLegacy(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(io.ktor.client.plugins.cache.HttpCache r8, io.ktor.client.statement.HttpResponse r9, jc.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1 r0 = (io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1 r0 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7f
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            io.ktor.client.call.HttpClientCall r10 = r9.getCall()
            io.ktor.client.request.HttpRequest r10 = r10.getRequest()
            java.util.List r2 = io.ktor.http.HttpMessagePropertiesKt.cacheControl(r9)
            java.util.List r4 = io.ktor.http.HttpMessagePropertiesKt.cacheControl(r10)
            io.ktor.client.plugins.cache.a r5 = io.ktor.client.plugins.cache.a.f68890a
            io.ktor.http.HeaderValue r6 = r5.getPRIVATE$ktor_client_core()
            boolean r6 = r2.contains(r6)
            if (r6 == 0) goto L55
            io.ktor.client.plugins.cache.storage.HttpCacheStorage r6 = r8.getPrivateStorage$ktor_client_core()
            goto L59
        L55:
            io.ktor.client.plugins.cache.storage.HttpCacheStorage r6 = r8.getPublicStorage$ktor_client_core()
        L59:
            io.ktor.http.HeaderValue r7 = r5.getNO_STORE$ktor_client_core()
            boolean r2 = r2.contains(r7)
            if (r2 != 0) goto L86
            io.ktor.http.HeaderValue r2 = r5.getNO_STORE$ktor_client_core()
            boolean r2 = r4.contains(r2)
            if (r2 == 0) goto L6e
            goto L86
        L6e:
            io.ktor.http.Url r10 = r10.getUrl()
            boolean r8 = r8.isSharedClient$ktor_client_core()
            r0.label = r3
            java.lang.Object r10 = io.ktor.client.plugins.cache.storage.HttpCacheStorageKt.store(r6, r10, r9, r8, r0)
            if (r10 != r1) goto L7f
            return r1
        L7f:
            io.ktor.client.plugins.cache.b r10 = (io.ktor.client.plugins.cache.b) r10
            io.ktor.client.statement.HttpResponse r8 = r10.produceResponse$ktor_client_core()
            return r8
        L86:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCacheLegacyKt.a(io.ktor.client.plugins.cache.HttpCache, io.ktor.client.statement.HttpResponse, jc.c):java.lang.Object");
    }

    private static final HttpResponse b(HttpCache httpCache, HttpRequest httpRequest, HttpResponse httpResponse) {
        Url url = httpResponse.getCall().getRequest().getUrl();
        HttpCacheStorage privateStorage$ktor_client_core = HttpMessagePropertiesKt.cacheControl(httpResponse).contains(io.ktor.client.plugins.cache.a.f68890a.getPRIVATE$ktor_client_core()) ? httpCache.getPrivateStorage$ktor_client_core() : httpCache.getPublicStorage$ktor_client_core();
        b bVarC = c(httpCache, privateStorage$ktor_client_core, HttpCacheEntryKt.varyKeys(httpResponse), url, httpRequest);
        if (bVarC == null) {
            return null;
        }
        privateStorage$ktor_client_core.store(url, new b(HttpCacheEntryKt.cacheExpires$default(httpResponse, httpCache.isSharedClient$ktor_client_core(), null, 2, null), bVarC.getVaryKeys(), bVarC.getResponse(), bVarC.getBody()));
        return bVarC.produceResponse$ktor_client_core();
    }

    private static final b c(HttpCache httpCache, HttpCacheStorage httpCacheStorage, Map map, Url url, HttpRequest httpRequest) {
        Object next;
        if (!map.isEmpty()) {
            return httpCacheStorage.find(url, map);
        }
        l lVarMergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(httpRequest.getContent(), new HttpCacheLegacyKt$findResponse$requestHeaders$1(httpRequest.getHeaders()), new HttpCacheLegacyKt$findResponse$requestHeaders$2(httpRequest.getHeaders()));
        Iterator it = b0.sortedWith(httpCacheStorage.findByUrl(url), new a()).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map<String, String> varyKeys = ((b) next).getVaryKeys();
            if (!varyKeys.isEmpty()) {
                for (Map.Entry<String, String> entry : varyKeys.entrySet()) {
                    String key = entry.getKey();
                    if (!Intrinsics.areEqual(lVarMergedHeadersLookup.invoke(key), entry.getValue())) {
                        break;
                    }
                }
                break loop0;
            }
            break;
        }
        return (b) next;
    }

    private static final b d(HttpCache httpCache, io.ktor.client.request.a aVar, OutgoingContent outgoingContent) {
        Url Url = URLUtilsKt.Url(aVar.getUrl());
        l lVarMergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(outgoingContent, new HttpCacheLegacyKt$findResponse$lookup$1(aVar.getHeaders()), new HttpCacheLegacyKt$findResponse$lookup$2(aVar.getHeaders()));
        for (b bVar : s0.plus((Set) httpCache.getPrivateStorage$ktor_client_core().findByUrl(Url), (Iterable) httpCache.getPublicStorage$ktor_client_core().findByUrl(Url))) {
            Map<String, String> varyKeys = bVar.getVaryKeys();
            if (!varyKeys.isEmpty() && !varyKeys.isEmpty()) {
                for (Map.Entry<String, String> entry : varyKeys.entrySet()) {
                    String key = entry.getKey();
                    if (!Intrinsics.areEqual(lVarMergedHeadersLookup.invoke(key), entry.getValue())) {
                        break;
                    }
                }
            }
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(io.ktor.util.pipeline.b bVar, HttpClientCall httpClientCall, HttpClient httpClient, jc.c cVar) {
        u uVarBuild = ((io.ktor.client.request.a) bVar.getContext()).build();
        HttpStatusCode status = httpClientCall.getResponse().getStatus();
        GMTDate requestTime = httpClientCall.getResponse().getRequestTime();
        Headers.a aVar = Headers.f69367a;
        x xVar = new x(0, 1, null);
        xVar.appendAll(httpClientCall.getResponse().getHeaders());
        xVar.append(HttpHeaders.f69372a.getWarning(), "110");
        m mVar = m.f77947a;
        HttpClientCall httpClientCall2 = new HttpClientCall(httpClient, uVarBuild, new la.x(status, requestTime, xVar.build(), httpClientCall.getResponse().getVersion(), httpClientCall.getResponse().getRawContent(), httpClientCall.getResponse().getCoroutineContext()));
        bVar.finish();
        httpClient.getMonitor().raise(HttpCache.f68869g.getHttpResponseFromCache(), httpClientCall2.getResponse());
        Object objProceedWith = bVar.proceedWith(httpClientCall2, cVar);
        return objProceedWith == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objProceedWith : m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object interceptReceiveLegacy(@org.jetbrains.annotations.NotNull io.ktor.util.pipeline.b r6, @org.jetbrains.annotations.NotNull io.ktor.client.statement.HttpResponse r7, @org.jetbrains.annotations.NotNull io.ktor.client.plugins.cache.HttpCache r8, @org.jetbrains.annotations.NotNull io.ktor.client.HttpClient r9, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCacheLegacyKt.interceptReceiveLegacy(io.ktor.util.pipeline.b, io.ktor.client.statement.HttpResponse, io.ktor.client.plugins.cache.HttpCache, io.ktor.client.HttpClient, jc.c):java.lang.Object");
    }

    @Nullable
    public static final Object interceptSendLegacy(@NotNull io.ktor.util.pipeline.b bVar, @NotNull HttpCache httpCache, @NotNull OutgoingContent outgoingContent, @NotNull HttpClient httpClient, @NotNull jc.c<? super m> cVar) {
        Object objProceedWithMissingCache$ktor_client_core;
        b bVarD = d(httpCache, (io.ktor.client.request.a) bVar.getContext(), outgoingContent);
        if (bVarD == null) {
            return (HttpHeaderValueParserKt.parseHeaderValue(((io.ktor.client.request.a) bVar.getContext()).getHeaders().get(HttpHeaders.f69372a.getCacheControl())).contains(io.ktor.client.plugins.cache.a.f68890a.getONLY_IF_CACHED$ktor_client_core()) && (objProceedWithMissingCache$ktor_client_core = HttpCache.f68869g.proceedWithMissingCache$ktor_client_core(bVar, httpClient, cVar)) == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) ? objProceedWithMissingCache$ktor_client_core : m.f77947a;
        }
        HttpClientCall call = bVarD.produceResponse$ktor_client_core().getCall();
        ValidateStatus validateStatusShouldValidate = HttpCacheEntryKt.shouldValidate(bVarD.getExpires(), bVarD.getResponse().getHeaders(), (io.ktor.client.request.a) bVar.getContext());
        if (validateStatusShouldValidate == ValidateStatus.f68886b) {
            Object objProceedWithCache$ktor_client_core = HttpCache.f68869g.proceedWithCache$ktor_client_core(bVar, httpClient, call, cVar);
            return objProceedWithCache$ktor_client_core == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objProceedWithCache$ktor_client_core : m.f77947a;
        }
        if (validateStatusShouldValidate == ValidateStatus.f68887c) {
            Object objE = e(bVar, call, httpClient, cVar);
            return objE == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objE : m.f77947a;
        }
        Headers responseHeaders$ktor_client_core = bVarD.getResponseHeaders$ktor_client_core();
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        String str = responseHeaders$ktor_client_core.get(httpHeaders.getETag());
        if (str != null) {
            UtilsKt.header((d0) bVar.getContext(), httpHeaders.getIfNoneMatch(), str);
        }
        String str2 = bVarD.getResponseHeaders$ktor_client_core().get(httpHeaders.getLastModified());
        if (str2 != null) {
            UtilsKt.header((d0) bVar.getContext(), httpHeaders.getIfModifiedSince(), str2);
        }
        return m.f77947a;
    }
}
