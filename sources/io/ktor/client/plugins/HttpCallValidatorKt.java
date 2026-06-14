package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.plugins.api.SetupRequest;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpCallValidatorKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68769a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpCallValidator");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68770b = CreatePluginUtilsKt.createClientPlugin("HttpResponseValidator", HttpCallValidatorKt$HttpCallValidator$1.f68772e, new oc.l() { // from class: io.ktor.client.plugins.n
        @Override // oc.l
        public final Object invoke(Object obj) {
            return HttpCallValidatorKt.b((io.ktor.client.plugins.api.d) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AttributeKey f68771c;

    public static final class a implements HttpRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpMethod f68773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Url f68774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Attributes f68775c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Headers f68776e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ io.ktor.client.request.a f68777f;

        a(io.ktor.client.request.a aVar) {
            this.f68777f = aVar;
            this.f68773a = aVar.getMethod();
            this.f68774b = aVar.getUrl().build();
            this.f68775c = aVar.getAttributes();
            this.f68776e = aVar.getHeaders().build();
        }

        @Override // io.ktor.client.request.HttpRequest
        public Attributes getAttributes() {
            return this.f68775c;
        }

        @Override // io.ktor.client.request.HttpRequest
        public HttpClientCall getCall() {
            throw new IllegalStateException("Call is not initialized");
        }

        @Override // io.ktor.client.request.HttpRequest
        public OutgoingContent getContent() {
            Object body = this.f68777f.getBody();
            OutgoingContent outgoingContent = body instanceof OutgoingContent ? (OutgoingContent) body : null;
            if (outgoingContent != null) {
                return outgoingContent;
            }
            throw new IllegalStateException(("Content was not transformed to OutgoingContent yet. Current body is " + this.f68777f.getBody()).toString());
        }

        @Override // io.ktor.client.request.HttpRequest, kotlinx.coroutines.s
        public CoroutineContext getCoroutineContext() {
            return HttpRequest.DefaultImpls.getCoroutineContext(this);
        }

        @Override // io.ktor.client.request.HttpRequest, na.c0
        public Headers getHeaders() {
            return this.f68776e;
        }

        @Override // io.ktor.client.request.HttpRequest
        public HttpMethod getMethod() {
            return this.f68773a;
        }

        @Override // io.ktor.client.request.HttpRequest
        public Url getUrl() {
            return this.f68774b;
        }
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        try {
            kTypeTypeOf = Reflection.typeOf(Boolean.TYPE);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f68771c = new AttributeKey("ExpectSuccessAttributeKey", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    public static final void HttpResponseValidator(@NotNull HttpClientConfig<?> httpClientConfig, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        httpClientConfig.install(f68770b, block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        List listReversed = kotlin.collections.b0.reversed(((m) createClientPlugin.getPluginConfig()).getResponseValidators$ktor_client_core());
        List listReversed2 = kotlin.collections.b0.reversed(((m) createClientPlugin.getPluginConfig()).getResponseExceptionHandlers$ktor_client_core());
        createClientPlugin.on(SetupRequest.f68844a, new HttpCallValidatorKt$HttpCallValidator$2$1(((m) createClientPlugin.getPluginConfig()).getExpectSuccess$ktor_client_core(), null));
        createClientPlugin.on(Send.f68841a, new HttpCallValidatorKt$HttpCallValidator$2$2(listReversed, null));
        createClientPlugin.on(RequestError.f68829a, new HttpCallValidatorKt$HttpCallValidator$2$3(listReversed2, null));
        createClientPlugin.on(ReceiveError.f68827a, new HttpCallValidatorKt$HttpCallValidator$2$4(listReversed2, null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
    
        r6 = r9;
        r9 = r8;
        r8 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(java.util.List r7, java.lang.Throwable r8, io.ktor.client.request.HttpRequest r9, jc.c r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$processException$1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$processException$1 r0 = (io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$processException$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$processException$1 r0 = new io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$processException$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L31
            if (r2 != r3) goto L29
            goto L31
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            java.lang.Object r7 = r0.L$2
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$1
            io.ktor.client.request.HttpRequest r8 = (io.ktor.client.request.HttpRequest) r8
            java.lang.Object r9 = r0.L$0
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L94
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            vd.c r10 = io.ktor.client.plugins.HttpCallValidatorKt.f68769a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Processing exception "
            r2.append(r5)
            r2.append(r8)
            java.lang.String r5 = " for request "
            r2.append(r5)
            io.ktor.http.Url r5 = r9.getUrl()
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r10.trace(r2)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L6c:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto Lb7
            java.lang.Object r10 = r7.next()
            io.ktor.client.plugins.l r10 = (io.ktor.client.plugins.l) r10
            boolean r2 = r10 instanceof io.ktor.client.plugins.k
            if (r2 == 0) goto L98
            io.ktor.client.plugins.k r10 = (io.ktor.client.plugins.k) r10
            oc.p r10 = r10.getHandler()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r10 = r10.invoke(r8, r0)
            if (r10 != r1) goto L91
            return r1
        L91:
            r6 = r9
            r9 = r8
            r8 = r6
        L94:
            r6 = r9
            r9 = r8
            r8 = r6
            goto L6c
        L98:
            boolean r2 = r10 instanceof io.ktor.client.plugins.n0
            if (r2 == 0) goto Lb1
            io.ktor.client.plugins.n0 r10 = (io.ktor.client.plugins.n0) r10
            oc.q r10 = r10.getHandler()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r10 = r10.invoke(r8, r9, r0)
            if (r10 != r1) goto L91
            return r1
        Lb1:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        Lb7:
            kotlin.m r7 = kotlin.m.f77947a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpCallValidatorKt.c(java.util.List, java.lang.Throwable, io.ktor.client.request.HttpRequest, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(java.util.List r5, io.ktor.client.statement.HttpResponse r6, jc.c r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1 r0 = (io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1 r0 = new io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$0
            io.ktor.client.statement.HttpResponse r6 = (io.ktor.client.statement.HttpResponse) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            vd.c r7 = io.ktor.client.plugins.HttpCallValidatorKt.f68769a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Validating response for request "
            r2.append(r4)
            io.ktor.client.call.HttpClientCall r4 = r6.getCall()
            io.ktor.client.request.HttpRequest r4 = r4.getRequest()
            io.ktor.http.Url r4 = r4.getUrl()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r7.trace(r2)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L64:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L7d
            java.lang.Object r7 = r5.next()
            oc.p r7 = (oc.p) r7
            r0.L$0 = r6
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L64
            return r1
        L7d:
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpCallValidatorKt.d(java.util.List, io.ktor.client.statement.HttpResponse, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpRequest e(io.ktor.client.request.a aVar) {
        return new a(aVar);
    }

    public static final boolean getExpectSuccess(@NotNull io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Boolean bool = (Boolean) aVar.getAttributes().getOrNull(f68771c);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @NotNull
    public static final AttributeKey<Boolean> getExpectSuccessAttributeKey() {
        return f68771c;
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getHttpCallValidator() {
        return f68770b;
    }

    public static final void setExpectSuccess(@NotNull io.ktor.client.request.a aVar, boolean z10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.getAttributes().put(f68771c, Boolean.valueOf(z10));
    }
}
