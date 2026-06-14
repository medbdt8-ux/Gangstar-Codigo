package io.odeeo.sdk.advertisement;

import android.content.Context;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.x1.h;
import io.odeeo.internal.x1.n;
import io.odeeo.sdk.advertisement.data.AdInfo;
import io.odeeo.sdk.advertisement.data.BidRequestData;
import java.io.IOException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;
import okhttp3.Headers;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AdLoader {

    @NotNull
    public static final d Companion = new d(null);
    public static final int ERROR_IO_EXCEPTION = 8005;
    public static final int ERROR_NETWORK_NOT_AVAILABLE = 8054;
    public static final int ERROR_NO_INVENTORY = 8004;
    public static final int ERROR_UNKNOWN = 8003;
    public static final int ERROR_UNKNOWN_HOST = 8001;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f76656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.f2.d f76657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.y1.a f76658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Context f76659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final s f76660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c1.g f76661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public b f76662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f76663h;
    public io.odeeo.internal.n2.a<n> retryManagerProvider;

    public static final class a extends Exception {

        @SerializedName("error_code")
        @Expose
        private final int code;

        @SerializedName("error")
        @Expose
        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, @NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = i10;
            this.message = message;
        }

        public static /* synthetic */ a copy$default(a aVar, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = aVar.code;
            }
            if ((i11 & 2) != 0) {
                str = aVar.getMessage();
            }
            return aVar.copy(i10, str);
        }

        public final int component1() {
            return this.code;
        }

        @NotNull
        public final String component2() {
            return getMessage();
        }

        @NotNull
        public final a copy(int i10, @NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new a(i10, message);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.code == aVar.code && Intrinsics.areEqual(getMessage(), aVar.getMessage());
        }

        public final int getCode() {
            return this.code;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (Integer.hashCode(this.code) * 31) + getMessage().hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "AdLoadError(code=" + this.code + ", message=" + getMessage() + ')';
        }
    }

    public interface b {
        void onAdLoaded(@NotNull AdLoader adLoader, @NotNull AdInfo adInfo);

        void onAdLoadingError(@Nullable AdLoader adLoader, int i10);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Headers f76664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.z1.d f76665b;

        public c(@NotNull Headers headers, @NotNull io.odeeo.internal.z1.d vast) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(vast, "vast");
            this.f76664a = headers;
            this.f76665b = vast;
        }

        public static /* synthetic */ c copy$default(c cVar, Headers headers, io.odeeo.internal.z1.d dVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                headers = cVar.f76664a;
            }
            if ((i10 & 2) != 0) {
                dVar = cVar.f76665b;
            }
            return cVar.copy(headers, dVar);
        }

        @NotNull
        public final Headers component1() {
            return this.f76664a;
        }

        @NotNull
        public final io.odeeo.internal.z1.d component2() {
            return this.f76665b;
        }

        @NotNull
        public final c copy(@NotNull Headers headers, @NotNull io.odeeo.internal.z1.d vast) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(vast, "vast");
            return new c(headers, vast);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f76664a, cVar.f76664a) && Intrinsics.areEqual(this.f76665b, cVar.f76665b);
        }

        @NotNull
        public final Headers getHeaders() {
            return this.f76664a;
        }

        @NotNull
        public final io.odeeo.internal.z1.d getVast() {
            return this.f76665b;
        }

        public int hashCode() {
            return (this.f76664a.hashCode() * 31) + this.f76665b.hashCode();
        }

        @NotNull
        public String toString() {
            return "BidResponse(headers=" + this.f76664a + ", vast=" + this.f76665b + ')';
        }
    }

    public static final class d {
        public d() {
        }

        public /* synthetic */ d(l lVar) {
            this();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.advertisement.AdLoader", f = "AdLoader.kt", i = {0, 1}, l = {169, 177}, m = "handle200Code-nn1eQK8", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f76667b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f76669d;

        public e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76667b = obj;
            this.f76669d |= Integer.MIN_VALUE;
            return AdLoader.this.a(null, null, null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.advertisement.AdLoader", f = "AdLoader.kt", i = {}, l = {Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 152}, m = "handleError", n = {}, s = {})
    public static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f76670a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f76672c;

        public f(jc.c<? super f> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76670a = obj;
            this.f76672c |= Integer.MIN_VALUE;
            return AdLoader.this.a(null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.advertisement.AdLoader$load$1", f = "AdLoader.kt", i = {0, 1, 2}, l = {TokenParametersOuterClass$TokenParameters.CHILDMODE_FIELD_NUMBER, 83, 95}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0"})
    public static final class g extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f76674b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ BidRequestData f76676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f76677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.v1.b f76678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ n f76679g;

        public static final class a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AdLoader f76680a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BidRequestData f76681b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ io.odeeo.internal.v1.b f76682c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f76683d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ n f76684e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AdLoader adLoader, BidRequestData bidRequestData, io.odeeo.internal.v1.b bVar, String str, n nVar) {
                super(0);
                this.f76680a = adLoader;
                this.f76681b = bidRequestData;
                this.f76682c = bVar;
                this.f76683d = str;
                this.f76684e = nVar;
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m8219invoke();
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8219invoke() {
                this.f76680a.m8218loadgfFLLNU(this.f76681b, this.f76682c, this.f76683d, this.f76684e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(BidRequestData bidRequestData, String str, io.odeeo.internal.v1.b bVar, n nVar, jc.c<? super g> cVar) {
            super(2, cVar);
            this.f76676d = bidRequestData;
            this.f76677e = str;
            this.f76678f = bVar;
            this.f76679g = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            g gVar = AdLoader.this.new g(this.f76676d, this.f76677e, this.f76678f, this.f76679g, cVar);
            gVar.f76674b = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0105, code lost:
        
            if (kotlinx.coroutines.CoroutineScopeKt.isActive(r15) != false) goto L13;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00e1 A[PHI: r1
          0x00e1: PHI (r1v10 kotlinx.coroutines.s) = (r1v1 kotlinx.coroutines.s), (r1v2 kotlinx.coroutines.s), (r1v12 kotlinx.coroutines.s) binds: [B:27:0x00de, B:31:0x00e5, B:36:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00e3  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00de -> B:29:0x00e1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00e5 -> B:29:0x00e1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00f5 -> B:35:0x00f8). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.advertisement.AdLoader.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public AdLoader(@NotNull h networkManager, @NotNull io.odeeo.internal.f2.d makeBidRequestUseCase, @NotNull io.odeeo.internal.y1.a availabilityCallback, @NotNull Context context, @NotNull s adLoaderScope, @NotNull io.odeeo.internal.c1.g placementConfigParser) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(makeBidRequestUseCase, "makeBidRequestUseCase");
        Intrinsics.checkNotNullParameter(availabilityCallback, "availabilityCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adLoaderScope, "adLoaderScope");
        Intrinsics.checkNotNullParameter(placementConfigParser, "placementConfigParser");
        this.f76656a = networkManager;
        this.f76657b = makeBidRequestUseCase;
        this.f76658c = availabilityCallback;
        this.f76659d = context;
        this.f76660e = adLoaderScope;
        this.f76661f = placementConfigParser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleErrorBody$odeeoSdk_release$default(AdLoader adLoader, ResponseBody responseBody, io.odeeo.internal.q2.f fVar, boolean z10, boolean z11, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            fVar = h.converter$default(adLoader.f76656a, a.class, null, 2, null);
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        adLoader.handleErrorBody$odeeoSdk_release(responseBody, fVar, z10, z11);
    }

    /* JADX INFO: renamed from: load-gfFLLNU$default, reason: not valid java name */
    public static /* synthetic */ Job m8217loadgfFLLNU$default(AdLoader adLoader, BidRequestData bidRequestData, io.odeeo.internal.v1.b bVar, String str, n nVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            n nVar2 = adLoader.getRetryManagerProvider().get();
            Intrinsics.checkNotNullExpressionValue(nVar2, "fun load(\n        adRequ…isActive)\n        }\n    }");
            nVar = nVar2;
        }
        return adLoader.m8218loadgfFLLNU(bidRequestData, bVar, str, nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.odeeo.internal.c.a<? extends io.odeeo.internal.v1.a> r14, io.odeeo.internal.x1.n r15, jc.c<? super java.lang.Boolean> r16) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.advertisement.AdLoader.a(io.odeeo.internal.c.a, io.odeeo.internal.x1.n, jc.c):java.lang.Object");
    }

    public final void forceCancelledStatus() {
        this.f76663h = true;
    }

    @Nullable
    public final b getListener() {
        return this.f76662g;
    }

    @NotNull
    public final io.odeeo.internal.n2.a<n> getRetryManagerProvider() {
        io.odeeo.internal.n2.a<n> aVar = this.retryManagerProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retryManagerProvider");
        return null;
    }

    public final void handleErrorBody$odeeoSdk_release(@Nullable ResponseBody responseBody, @NotNull io.odeeo.internal.q2.f<ResponseBody, a> converter, boolean z10, boolean z11) throws IOException {
        b bVar;
        Intrinsics.checkNotNullParameter(converter, "converter");
        a aVarConvert = null;
        if (responseBody != null) {
            try {
                aVarConvert = converter.convert(responseBody);
            } catch (IOException e10) {
                io.odeeo.internal.w1.b.f76269a.w(e10, e10.getMessage());
            }
        }
        if (aVarConvert != null) {
            io.odeeo.internal.w1.b.f76269a.w(aVarConvert.getMessage());
        } else if (z10) {
            io.odeeo.internal.w1.b.f76269a.w("General error");
        }
        if (!z11 || (bVar = this.f76662g) == null) {
            return;
        }
        bVar.onAdLoadingError(this, aVarConvert == null ? 8003 : aVarConvert.getCode());
    }

    public final boolean isCancelled$odeeoSdk_release() {
        return this.f76663h;
    }

    @NotNull
    /* JADX INFO: renamed from: load-gfFLLNU, reason: not valid java name */
    public final Job m8218loadgfFLLNU(@NotNull BidRequestData adRequest, @NotNull io.odeeo.internal.v1.b adPlacementType, @NotNull String placementId, @NotNull n retryManager) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(adPlacementType, "adPlacementType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(retryManager, "retryManager");
        return BuildersKt__Builders_commonKt.launch$default(this.f76660e, null, null, new g(adRequest, placementId, adPlacementType, retryManager, null), 3, null);
    }

    @NotNull
    public final io.odeeo.internal.c.c<io.odeeo.internal.i1.c, Exception> parsePlacementConfig(@NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        return this.f76661f.parse(headers);
    }

    public final void setCancelled$odeeoSdk_release(boolean z10) {
        this.f76663h = z10;
    }

    public final void setListener(@Nullable b bVar) {
        this.f76662g = bVar;
    }

    public final void setRetryManagerProvider(@NotNull io.odeeo.internal.n2.a<n> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.retryManagerProvider = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(okhttp3.Headers r7, io.odeeo.internal.z1.d r8, io.odeeo.internal.x1.n r9, java.lang.String r10, jc.c<? super java.lang.Boolean> r11) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.advertisement.AdLoader.a(okhttp3.Headers, io.odeeo.internal.z1.d, io.odeeo.internal.x1.n, java.lang.String, jc.c):java.lang.Object");
    }

    public final void a(int i10) {
        b bVar = this.f76662g;
        if (bVar != null && !this.f76663h) {
            Intrinsics.checkNotNull(bVar);
            bVar.onAdLoadingError(null, i10);
        }
        this.f76663h = false;
    }
}
