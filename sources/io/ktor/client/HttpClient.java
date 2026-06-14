package io.ktor.client;

import androidx.core.app.NotificationCompat;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.plugins.DefaultResponseValidationKt;
import io.ktor.client.plugins.DefaultTransformKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpPlainTextKt;
import io.ktor.client.plugins.HttpRedirectKt;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpSend;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.s;
import oc.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClient implements s, Closeable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f68634o = AtomicIntegerFieldUpdater.newUpdater(HttpClient.class, "closed");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpClientEngine f68635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpClientConfig f68636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68637c;

    @NotNull
    private volatile /* synthetic */ int closed;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CompletableJob f68638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CoroutineContext f68639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HttpRequestPipeline f68640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HttpResponsePipeline f68641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HttpSendPipeline f68642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HttpReceivePipeline f68643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Attributes f68644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HttpClientEngineConfig f68645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ma.c f68646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HttpClientConfig f68647n;

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.HttpClient$2", f = "HttpClient.kt", i = {0, 0}, l = {1370, 1372}, m = "invokeSuspend", n = {"$this$intercept", NotificationCompat.CATEGORY_CALL}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements q {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass2(jc.c cVar) {
            super(3, cVar);
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super m> cVar) {
            AnonymousClass2 anonymousClass2 = HttpClient.this.new AnonymousClass2(cVar);
            anonymousClass2.L$0 = bVar;
            anonymousClass2.L$1 = obj;
            return anonymousClass2.invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            io.ktor.util.pipeline.b bVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar2 = (io.ktor.util.pipeline.b) this.L$0;
                obj2 = this.L$1;
                if (!(obj2 instanceof HttpClientCall)) {
                    throw new IllegalStateException(("Error: HttpClientCall expected, but found " + obj2 + '(' + Reflection.getOrCreateKotlinClass(obj2.getClass()) + ").").toString());
                }
                HttpReceivePipeline receivePipeline = HttpClient.this.getReceivePipeline();
                m mVar = m.f77947a;
                HttpResponse response = ((HttpClientCall) obj2).getResponse();
                this.L$0 = bVar2;
                this.L$1 = obj2;
                this.label = 1;
                Object objExecute = receivePipeline.execute(mVar, response, this);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
                obj = objExecute;
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return m.f77947a;
                }
                obj2 = this.L$1;
                bVar = (io.ktor.util.pipeline.b) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ((HttpClientCall) obj2).setResponse$ktor_client_core((HttpResponse) obj);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (bVar.proceedWith(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return m.f77947a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.HttpClient$4", f = "HttpClient.kt", i = {0}, l = {1404}, m = "invokeSuspend", n = {"$this$intercept"}, s = {"L$0"})
    static final class AnonymousClass4 extends SuspendLambda implements q {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(jc.c cVar) {
            super(3, cVar);
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponseContainer httpResponseContainer, jc.c<? super m> cVar) {
            AnonymousClass4 anonymousClass4 = HttpClient.this.new AnonymousClass4(cVar);
            anonymousClass4.L$0 = bVar;
            return anonymousClass4.invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            io.ktor.util.pipeline.b bVar;
            Throwable th;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar2 = (io.ktor.util.pipeline.b) this.L$0;
                try {
                    this.L$0 = bVar2;
                    this.label = 1;
                    Object objProceed = bVar2.proceed(this);
                    if (objProceed == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = objProceed;
                } catch (Throwable th2) {
                    bVar = bVar2;
                    th = th2;
                    HttpClient.this.getMonitor().raise(ClientEventsKt.getHttpResponseReceiveFailed(), new io.ktor.client.utils.d(((HttpClientCall) bVar.getContext()).getResponse(), th));
                    throw th;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (io.ktor.util.pipeline.b) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    HttpClient.this.getMonitor().raise(ClientEventsKt.getHttpResponseReceiveFailed(), new io.ktor.client.utils.d(((HttpClientCall) bVar.getContext()).getResponse(), th));
                    throw th;
                }
            }
            return m.f77947a;
        }
    }

    public HttpClient(@NotNull HttpClientEngine engine, @NotNull HttpClientConfig<? extends HttpClientEngineConfig> userConfig) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(userConfig, "userConfig");
        this.f68635a = engine;
        this.f68636b = userConfig;
        this.closed = 0;
        CompletableJob completableJobJob = JobKt.Job((Job) engine.getCoroutineContext().get(Job.Q8));
        this.f68638e = completableJobJob;
        this.f68639f = engine.getCoroutineContext().plus(completableJobJob);
        this.f68640g = new HttpRequestPipeline(false, 1, null);
        HttpResponsePipeline httpResponsePipeline = new HttpResponsePipeline(false, 1, null);
        this.f68641h = httpResponsePipeline;
        HttpSendPipeline httpSendPipeline = new HttpSendPipeline(false, 1, null);
        this.f68642i = httpSendPipeline;
        this.f68643j = new HttpReceivePipeline(false, 1, null);
        this.f68644k = AttributesJvmKt.Attributes(true);
        this.f68645l = engine.getConfig();
        this.f68646m = new ma.c();
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        this.f68647n = httpClientConfig;
        if (this.f68637c) {
            completableJobJob.invokeOnCompletion(new oc.l() { // from class: io.ktor.client.a
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return HttpClient.c(this.f68657a, (Throwable) obj);
                }
            });
        }
        engine.install(this);
        httpSendPipeline.intercept(HttpSendPipeline.f69156h.getReceive(), new AnonymousClass2(null));
        HttpClientConfig.install$default(httpClientConfig, HttpRequestLifecycleKt.getHttpRequestLifecycle(), null, 2, null);
        HttpClientConfig.install$default(httpClientConfig, BodyProgressKt.getBodyProgress(), null, 2, null);
        HttpClientConfig.install$default(httpClientConfig, DoubleReceivePluginKt.getSaveBody(), null, 2, null);
        if (userConfig.getUseDefaultTransformers()) {
            httpClientConfig.install("DefaultTransformers", new oc.l() { // from class: io.ktor.client.b
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return HttpClient.d((HttpClient) obj);
                }
            });
        }
        HttpClientConfig.install$default(httpClientConfig, HttpSend.f68808c, null, 2, null);
        HttpClientConfig.install$default(httpClientConfig, HttpCallValidatorKt.getHttpCallValidator(), null, 2, null);
        if (userConfig.getFollowRedirects()) {
            HttpClientConfig.install$default(httpClientConfig, HttpRedirectKt.getHttpRedirect(), null, 2, null);
        }
        httpClientConfig.plusAssign(userConfig);
        if (userConfig.getUseDefaultTransformers()) {
            HttpClientConfig.install$default(httpClientConfig, HttpPlainTextKt.getHttpPlainText(), null, 2, null);
        }
        DefaultResponseValidationKt.addDefaultResponseValidation(httpClientConfig);
        httpClientConfig.install(this);
        httpResponsePipeline.intercept(HttpResponsePipeline.f69214h.getReceive(), new AnonymousClass4(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(HttpClient httpClient, Throwable th) {
        if (th != null) {
            CoroutineScopeKt.cancel$default(httpClient.f68635a, null, 1, null);
        }
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(HttpClient install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        DefaultTransformKt.defaultTransformers(install);
        return m.f77947a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        if (f68634o.compareAndSet(this, 0, 1)) {
            Attributes attributes = (Attributes) this.f68644k.get(HttpClientPluginKt.getPLUGIN_INSTALLED_LIST());
            Iterator<T> it = attributes.getAllKeys().iterator();
            while (it.hasNext()) {
                AttributeKey attributeKey = (AttributeKey) it.next();
                Intrinsics.checkNotNull(attributeKey, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
                Object obj = attributes.get(attributeKey);
                if (obj instanceof AutoCloseable) {
                    ((AutoCloseable) obj).close();
                }
            }
            this.f68638e.complete();
            if (this.f68637c) {
                this.f68635a.close();
            }
        }
    }

    @NotNull
    public final HttpClient config(@NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        HttpClientEngine httpClientEngine = this.f68635a;
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        httpClientConfig.plusAssign(this.f68636b);
        block.invoke(httpClientConfig);
        return new HttpClient(httpClientEngine, httpClientConfig, this.f68637c);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object execute$ktor_client_core(@org.jetbrains.annotations.NotNull io.ktor.client.request.a r5, @org.jetbrains.annotations.NotNull jc.c<? super io.ktor.client.call.HttpClientCall> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.client.HttpClient$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.client.HttpClient$execute$1 r0 = (io.ktor.client.HttpClient$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.HttpClient$execute$1 r0 = new io.ktor.client.HttpClient$execute$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            ma.c r6 = r4.f68646m
            ma.a r2 = io.ktor.client.utils.ClientEventsKt.getHttpRequestCreated()
            r6.raise(r2, r5)
            io.ktor.client.request.HttpRequestPipeline r6 = r4.f68640g
            java.lang.Object r2 = r5.getBody()
            r0.label = r3
            java.lang.Object r6 = r6.execute(r5, r2, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            java.lang.String r5 = "null cannot be cast to non-null type io.ktor.client.call.HttpClientCall"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r5)
            io.ktor.client.call.HttpClientCall r6 = (io.ktor.client.call.HttpClientCall) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.HttpClient.execute$ktor_client_core(io.ktor.client.request.a, jc.c):java.lang.Object");
    }

    @NotNull
    public final Attributes getAttributes() {
        return this.f68644k;
    }

    @NotNull
    public final HttpClientConfig<HttpClientEngineConfig> getConfig$ktor_client_core() {
        return this.f68647n;
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f68639f;
    }

    @NotNull
    public final HttpClientEngine getEngine() {
        return this.f68635a;
    }

    @NotNull
    public final HttpClientEngineConfig getEngineConfig() {
        return this.f68645l;
    }

    @NotNull
    public final ma.c getMonitor() {
        return this.f68646m;
    }

    @NotNull
    public final HttpReceivePipeline getReceivePipeline() {
        return this.f68643j;
    }

    @NotNull
    public final HttpRequestPipeline getRequestPipeline() {
        return this.f68640g;
    }

    @NotNull
    public final HttpResponsePipeline getResponsePipeline() {
        return this.f68641h;
    }

    @NotNull
    public final HttpSendPipeline getSendPipeline() {
        return this.f68642i;
    }

    public final boolean isSupported(@NotNull io.ktor.client.engine.e capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        return this.f68635a.getSupportedCapabilities().contains(capability);
    }

    @NotNull
    public String toString() {
        return "HttpClient[" + this.f68635a + ']';
    }

    public /* synthetic */ HttpClient(HttpClientEngine httpClientEngine, HttpClientConfig httpClientConfig, int i10, kotlin.jvm.internal.l lVar) {
        this(httpClientEngine, (i10 & 2) != 0 ? new HttpClientConfig() : httpClientConfig);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpClient(@NotNull HttpClientEngine engine, @NotNull HttpClientConfig<? extends HttpClientEngineConfig> userConfig, boolean z10) {
        this(engine, userConfig);
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(userConfig, "userConfig");
        this.f68637c = z10;
    }
}
