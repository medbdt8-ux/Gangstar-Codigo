package coil.fetch;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.ProxyConfig;
import androidx.webkit.internal.AssetHelper;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSource;
import coil.decode.ImageSources;
import coil.disk.DiskCache;
import coil.fetch.h;
import coil.network.CacheResponse;
import coil.request.Options;
import coil.util.Utils;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.ironsource.Ee;
import java.io.IOException;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import okhttp3.CacheControl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.FileSystem;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class HttpUriFetcher implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f5545f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final CacheControl f5546g = new CacheControl.a().noCache().noStore().build();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final CacheControl f5547h = new CacheControl.a().noCache().onlyIfCached().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.f f5550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f5551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5552e;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final kotlin.f f5553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.f f5554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f5555c;

        public b(@NotNull kotlin.f fVar, @NotNull kotlin.f fVar2, boolean z10) {
            this.f5553a = fVar;
            this.f5554b = fVar2;
            this.f5555c = z10;
        }

        private final boolean a(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(uri.getScheme(), "https");
        }

        @Override // coil.fetch.h.a
        @Nullable
        public h create(@NotNull Uri uri, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            if (a(uri)) {
                return new HttpUriFetcher(uri.toString(), options, this.f5553a, this.f5554b, this.f5555c);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: coil.fetch.HttpUriFetcher$fetch$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "coil.fetch.HttpUriFetcher", f = "HttpUriFetcher.kt", i = {0, 0, 0, 1, 1, 1}, l = {TokenParametersOuterClass$TokenParameters.ADSERVICESVERSION_FIELD_NUMBER, 105}, m = "fetch", n = {"this", "snapshot", "cacheStrategy", "this", "snapshot", Ee.f34789n}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return HttpUriFetcher.this.fetch(this);
        }
    }

    public HttpUriFetcher(@NotNull String str, @NotNull Options options, @NotNull kotlin.f fVar, @NotNull kotlin.f fVar2, boolean z10) {
        this.f5548a = str;
        this.f5549b = options;
        this.f5550c = fVar;
        this.f5551d = fVar2;
        this.f5552e = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(okhttp3.Request r5, jc.c r6) throws java.io.IOException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof coil.fetch.HttpUriFetcher$executeNetworkRequest$1
            if (r0 == 0) goto L13
            r0 = r6
            coil.fetch.HttpUriFetcher$executeNetworkRequest$1 r0 = (coil.fetch.HttpUriFetcher$executeNetworkRequest$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.fetch.HttpUriFetcher$executeNetworkRequest$1 r0 = new coil.fetch.HttpUriFetcher$executeNetworkRequest$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L72
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = coil.util.Utils.isMainThread()
            if (r6 == 0) goto L5d
            coil.request.Options r6 = r4.f5549b
            coil.request.CachePolicy r6 = r6.getNetworkCachePolicy()
            boolean r6 = r6.getReadEnabled()
            if (r6 != 0) goto L57
            kotlin.f r6 = r4.f5550c
            java.lang.Object r6 = r6.getValue()
            okhttp3.c$a r6 = (okhttp3.c.a) r6
            okhttp3.c r5 = r6.newCall(r5)
            okhttp3.Response r5 = r5.execute()
            goto L75
        L57:
            android.os.NetworkOnMainThreadException r5 = new android.os.NetworkOnMainThreadException
            r5.<init>()
            throw r5
        L5d:
            kotlin.f r6 = r4.f5550c
            java.lang.Object r6 = r6.getValue()
            okhttp3.c$a r6 = (okhttp3.c.a) r6
            okhttp3.c r5 = r6.newCall(r5)
            r0.label = r3
            java.lang.Object r6 = coil.util.Calls.await(r5, r0)
            if (r6 != r1) goto L72
            return r1
        L72:
            r5 = r6
            okhttp3.Response r5 = (okhttp3.Response) r5
        L75:
            boolean r6 = r5.isSuccessful()
            if (r6 != 0) goto L92
            int r6 = r5.code()
            r0 = 304(0x130, float:4.26E-43)
            if (r6 == r0) goto L92
            okhttp3.ResponseBody r6 = r5.body()
            if (r6 == 0) goto L8c
            coil.util.Utils.closeQuietly(r6)
        L8c:
            coil.network.HttpException r6 = new coil.network.HttpException
            r6.<init>(r5)
            throw r6
        L92:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HttpUriFetcher.a(okhttp3.Request, jc.c):java.lang.Object");
    }

    private final String b() {
        String diskCacheKey = this.f5549b.getDiskCacheKey();
        return diskCacheKey == null ? this.f5548a : diskCacheKey;
    }

    private final FileSystem c() {
        Object value = this.f5551d.getValue();
        Intrinsics.checkNotNull(value);
        return ((DiskCache) value).getFileSystem();
    }

    private final boolean d(Request request, Response response) {
        return this.f5549b.getDiskCachePolicy().getWriteEnabled() && (!this.f5552e || coil.network.a.f5624c.isCacheable(request, response));
    }

    private final Request e() {
        Request.Builder builderHeaders = new Request.Builder().url(this.f5548a).headers(this.f5549b.getHeaders());
        for (Map.Entry<Class<?>, Object> entry : this.f5549b.getTags().asMap().entrySet()) {
            Class<?> key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            builderHeaders.tag(key, entry.getValue());
        }
        boolean readEnabled = this.f5549b.getDiskCachePolicy().getReadEnabled();
        boolean readEnabled2 = this.f5549b.getNetworkCachePolicy().getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            builderHeaders.cacheControl(CacheControl.f80161p);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                builderHeaders.cacheControl(f5547h);
            }
        } else if (this.f5549b.getDiskCachePolicy().getWriteEnabled()) {
            builderHeaders.cacheControl(CacheControl.f80160o);
        } else {
            builderHeaders.cacheControl(f5546g);
        }
        return builderHeaders.build();
    }

    private final DiskCache.c f() {
        DiskCache diskCache;
        if (!this.f5549b.getDiskCachePolicy().getReadEnabled() || (diskCache = (DiskCache) this.f5551d.getValue()) == null) {
            return null;
        }
        return diskCache.get(b());
    }

    private final ResponseBody g(Response response) {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            return responseBodyBody;
        }
        throw new IllegalStateException("response body == null");
    }

    private final CacheResponse h(DiskCache.c cVar) throws Throwable {
        CacheResponse cacheResponse;
        try {
            okio.e eVarBuffer = Okio.buffer(c().source(cVar.getMetadata()));
            try {
                cacheResponse = new CacheResponse(eVarBuffer);
                th = null;
            } catch (Throwable th) {
                th = th;
                cacheResponse = null;
            }
            if (eVarBuffer != null) {
                try {
                    eVarBuffer.close();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    } else {
                        kotlin.c.addSuppressed(th, th2);
                    }
                }
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.checkNotNull(cacheResponse);
            return cacheResponse;
        } catch (IOException unused) {
            return null;
        }
    }

    private final DataSource i(Response response) {
        return response.networkResponse() != null ? DataSource.NETWORK : DataSource.DISK;
    }

    private final ImageSource j(DiskCache.c cVar) {
        return ImageSources.create(cVar.getData(), c(), b(), cVar);
    }

    private final ImageSource k(ResponseBody responseBody) {
        return ImageSources.create(responseBody.source(), this.f5549b.getContext());
    }

    private final DiskCache.c l(DiskCache.c cVar, Request request, Response response, CacheResponse cacheResponse) {
        DiskCache.b bVarEdit;
        m mVar;
        Long lValueOf;
        m mVar2;
        Throwable th = null;
        if (!d(request, response)) {
            if (cVar != null) {
                Utils.closeQuietly(cVar);
            }
            return null;
        }
        if (cVar != null) {
            bVarEdit = cVar.closeAndEdit();
        } else {
            DiskCache diskCache = (DiskCache) this.f5551d.getValue();
            bVarEdit = diskCache != null ? diskCache.edit(b()) : null;
        }
        try {
            if (bVarEdit == null) {
                return null;
            }
            try {
                if (response.code() != 304 || cacheResponse == null) {
                    okio.d dVarBuffer = Okio.buffer(c().sink(bVarEdit.getMetadata(), false));
                    try {
                        new CacheResponse(response).writeTo(dVarBuffer);
                        mVar = m.f77947a;
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                        mVar = null;
                    }
                    if (dVarBuffer != null) {
                        try {
                            dVarBuffer.close();
                        } catch (Throwable th3) {
                            if (th == null) {
                                th = th3;
                            } else {
                                kotlin.c.addSuppressed(th, th3);
                            }
                        }
                    }
                    if (th != null) {
                        throw th;
                    }
                    Intrinsics.checkNotNull(mVar);
                    okio.d dVarBuffer2 = Okio.buffer(c().sink(bVarEdit.getData(), false));
                    try {
                        ResponseBody responseBodyBody = response.body();
                        Intrinsics.checkNotNull(responseBodyBody);
                        lValueOf = Long.valueOf(responseBodyBody.source().readAll(dVarBuffer2));
                    } catch (Throwable th4) {
                        th = th4;
                        lValueOf = null;
                    }
                    if (dVarBuffer2 != null) {
                        try {
                            dVarBuffer2.close();
                        } catch (Throwable th5) {
                            if (th == null) {
                                th = th5;
                            } else {
                                kotlin.c.addSuppressed(th, th5);
                            }
                        }
                    }
                    if (th != null) {
                        throw th;
                    }
                    Intrinsics.checkNotNull(lValueOf);
                } else {
                    Response responseBuild = response.newBuilder().headers(coil.network.a.f5624c.combineHeaders(cacheResponse.getResponseHeaders(), response.headers())).build();
                    okio.d dVarBuffer3 = Okio.buffer(c().sink(bVarEdit.getMetadata(), false));
                    try {
                        new CacheResponse(responseBuild).writeTo(dVarBuffer3);
                        mVar2 = m.f77947a;
                    } catch (Throwable th6) {
                        th = th6;
                        mVar2 = null;
                    }
                    if (dVarBuffer3 != null) {
                        try {
                            dVarBuffer3.close();
                        } catch (Throwable th7) {
                            if (th == null) {
                                th = th7;
                            } else {
                                kotlin.c.addSuppressed(th, th7);
                            }
                        }
                    }
                    if (th != null) {
                        throw th;
                    }
                    Intrinsics.checkNotNull(mVar2);
                }
                DiskCache.c cVarCommitAndGet = bVarEdit.commitAndGet();
                Utils.closeQuietly(response);
                return cVarCommitAndGet;
            } catch (Exception e10) {
                Utils.abortQuietly(bVarEdit);
                throw e10;
            }
        } catch (Throwable th8) {
            Utils.closeQuietly(response);
            throw th8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012c A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:72:0x0188, B:54:0x011e, B:56:0x012c, B:58:0x013a, B:61:0x0143, B:63:0x014d, B:65:0x0155, B:67:0x016d), top: B:81:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014d A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:72:0x0188, B:54:0x011e, B:56:0x012c, B:58:0x013a, B:61:0x0143, B:63:0x014d, B:65:0x0155, B:67:0x016d), top: B:81:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil.fetch.h
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetch(@org.jetbrains.annotations.NotNull jc.c<? super coil.fetch.g> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HttpUriFetcher.fetch(jc.c):java.lang.Object");
    }

    @VisibleForTesting
    @Nullable
    public final String getMimeType$coil_base_release(@NotNull String str, @Nullable MediaType mediaType) {
        String mimeTypeFromUrl;
        String string = mediaType != null ? mediaType.toString() : null;
        if ((string == null || kotlin.text.j.startsWith$default(string, AssetHelper.DEFAULT_MIME_TYPE, false, 2, (Object) null)) && (mimeTypeFromUrl = Utils.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), str)) != null) {
            return mimeTypeFromUrl;
        }
        if (string != null) {
            return kotlin.text.j.substringBefore$default(string, ';', (String) null, 2, (Object) null);
        }
        return null;
    }
}
