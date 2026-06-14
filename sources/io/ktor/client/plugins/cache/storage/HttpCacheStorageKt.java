package io.ktor.client.plugins.cache.storage;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.ironsource.C3411b4;
import com.ironsource.Ee;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpCacheStorageKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", f = "HttpCacheStorage.kt", i = {0, 0}, l = {TokenParametersOuterClass$TokenParameters.CHILDMODE_FIELD_NUMBER}, m = C3411b4.i.U, n = {"$this$store", "url"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return HttpCacheStorageKt.store((HttpCacheStorage) null, (Url) null, (HttpResponse) null, false, (jc.c<? super io.ktor.client.plugins.cache.b>) this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", f = "HttpCacheStorage.kt", i = {0, 0, 0, 0, 0, 1}, l = {159, 171}, m = C3411b4.i.U, n = {"$this$store", Ee.f34789n, "varyKeys", "url", "isShared", "data"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0"})
    static final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheStorageKt.store((b) null, (HttpResponse) null, (Map<String, String>) null, false, (jc.c<? super c>) this);
        }
    }

    @NotNull
    public static final HttpResponse createResponse(@NotNull final c cVar, @NotNull HttpClient client, @NotNull HttpRequest request, @NotNull final CoroutineContext responseContext) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(responseContext, "responseContext");
        return new io.ktor.client.call.d(client, request, new HttpResponse(cVar, responseContext) { // from class: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$createResponse$response$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final HttpStatusCode f68917a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final HttpProtocolVersion f68918b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final GMTDate f68919c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final GMTDate f68920e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final Headers f68921f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final CoroutineContext f68922g;

            {
                this.f68917a = cVar.getStatusCode();
                this.f68918b = cVar.getVersion();
                this.f68919c = cVar.getRequestTime();
                this.f68920e = cVar.getResponseTime();
                this.f68921f = cVar.getHeaders();
                this.f68922g = responseContext;
            }

            public static /* synthetic */ void getRawContent$annotations() {
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpClientCall getCall() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse, kotlinx.coroutines.s
            public CoroutineContext getCoroutineContext() {
                return this.f68922g;
            }

            @Override // io.ktor.client.statement.HttpResponse, na.c0
            public Headers getHeaders() {
                return this.f68921f;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public ByteReadChannel getRawContent() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse
            public GMTDate getRequestTime() {
                return this.f68919c;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public GMTDate getResponseTime() {
                return this.f68920e;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpStatusCode getStatus() {
                return this.f68917a;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpProtocolVersion getVersion() {
                return this.f68918b;
            }
        }, cVar.getBody()).getResponse();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object store(@org.jetbrains.annotations.NotNull io.ktor.client.plugins.cache.storage.HttpCacheStorage r4, @org.jetbrains.annotations.NotNull io.ktor.http.Url r5, @org.jetbrains.annotations.NotNull io.ktor.client.statement.HttpResponse r6, boolean r7, @org.jetbrains.annotations.NotNull jc.c<? super io.ktor.client.plugins.cache.b> r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof io.ktor.client.plugins.cache.storage.HttpCacheStorageKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$1 r0 = (io.ktor.client.plugins.cache.storage.HttpCacheStorageKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$1 r0 = new io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.L$1
            r5 = r4
            io.ktor.http.Url r5 = (io.ktor.http.Url) r5
            java.lang.Object r4 = r0.L$0
            io.ktor.client.plugins.cache.storage.HttpCacheStorage r4 = (io.ktor.client.plugins.cache.storage.HttpCacheStorage) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = io.ktor.client.plugins.cache.HttpCacheEntryKt.HttpCacheEntry(r7, r6, r0)
            if (r8 != r1) goto L4a
            return r1
        L4a:
            io.ktor.client.plugins.cache.b r8 = (io.ktor.client.plugins.cache.b) r8
            r4.store(r5, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt.store(io.ktor.client.plugins.cache.storage.HttpCacheStorage, io.ktor.http.Url, io.ktor.client.statement.HttpResponse, boolean, jc.c):java.lang.Object");
    }

    public static /* synthetic */ Object store$default(b bVar, HttpResponse httpResponse, Map map, boolean z10, jc.c cVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return store(bVar, httpResponse, (Map<String, String>) map, z10, (jc.c<? super c>) cVar);
    }

    @Nullable
    public static final Object store(@NotNull b bVar, @NotNull HttpResponse httpResponse, @NotNull jc.c<? super c> cVar) {
        return store$default(bVar, httpResponse, HttpCacheEntryKt.varyKeys(httpResponse), false, cVar, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object store(@org.jetbrains.annotations.NotNull io.ktor.client.plugins.cache.storage.b r18, @org.jetbrains.annotations.NotNull io.ktor.client.statement.HttpResponse r19, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r20, boolean r21, @org.jetbrains.annotations.NotNull jc.c<? super io.ktor.client.plugins.cache.storage.c> r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt.store(io.ktor.client.plugins.cache.storage.b, io.ktor.client.statement.HttpResponse, java.util.Map, boolean, jc.c):java.lang.Object");
    }
}
