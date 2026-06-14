package io.ktor.client.plugins;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.utils.io.ByteReadChannel;
import java.net.SocketTimeoutException;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRequestRetryKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68799a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpRequestRetry");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ma.a f68800b = new ma.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68801c = CreatePluginUtilsKt.createClientPlugin("RetryFeature", HttpRequestRetryKt$HttpRequestRetry$1.f68807e, new oc.l() { // from class: io.ktor.client.plugins.e0
        @Override // oc.l
        public final Object invoke(Object obj) {
            return HttpRequestRetryKt.c((io.ktor.client.plugins.api.d) obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AttributeKey f68802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AttributeKey f68803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AttributeKey f68804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AttributeKey f68805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AttributeKey f68806h;

    static {
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        KType kTypeTypeOf3;
        KType kTypeTypeOf4;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
        KType kTypeTypeOf5 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(Integer.TYPE);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f68802d = new AttributeKey("MaxRetriesPerRequestAttributeKey", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(oc.q.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.Companion;
            kTypeTypeOf2 = Reflection.typeOf(oc.q.class, companion.invariant(Reflection.typeOf(j0.class)), companion.invariant(Reflection.typeOf(HttpRequest.class)), companion.invariant(Reflection.typeOf(HttpResponse.class)), companion.invariant(Reflection.typeOf(Boolean.TYPE)));
        } catch (Throwable unused2) {
            kTypeTypeOf2 = null;
        }
        f68803e = new AttributeKey("ShouldRetryPerRequestAttributeKey", new ua.a(orCreateKotlinClass2, kTypeTypeOf2));
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(oc.q.class);
        try {
            KTypeProjection.Companion companion2 = KTypeProjection.Companion;
            kTypeTypeOf3 = Reflection.typeOf(oc.q.class, companion2.invariant(Reflection.typeOf(j0.class)), companion2.invariant(Reflection.typeOf(io.ktor.client.request.a.class)), companion2.invariant(Reflection.typeOf(Throwable.class)), companion2.invariant(Reflection.typeOf(Boolean.TYPE)));
        } catch (Throwable unused3) {
            kTypeTypeOf3 = null;
        }
        f68804f = new AttributeKey("ShouldRetryOnExceptionPerRequestAttributeKey", new ua.a(orCreateKotlinClass3, kTypeTypeOf3));
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(oc.p.class);
        try {
            KTypeProjection.Companion companion3 = KTypeProjection.Companion;
            kTypeTypeOf4 = Reflection.typeOf(oc.p.class, companion3.invariant(Reflection.typeOf(i0.class)), companion3.invariant(Reflection.typeOf(io.ktor.client.request.a.class)), companion3.invariant(Reflection.typeOf(kotlin.m.class)));
        } catch (Throwable unused4) {
            kTypeTypeOf4 = null;
        }
        f68805g = new AttributeKey("ModifyRequestPerRequestAttributeKey", new ua.a(orCreateKotlinClass4, kTypeTypeOf4));
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(oc.p.class);
        try {
            KTypeProjection.Companion companion4 = KTypeProjection.Companion;
            kTypeTypeOf5 = Reflection.typeOf(oc.p.class, companion4.invariant(Reflection.typeOf(g0.class)), companion4.invariant(Reflection.typeOf(Integer.TYPE)), companion4.invariant(Reflection.typeOf(Long.TYPE)));
        } catch (Throwable unused5) {
        }
        f68806h = new AttributeKey("RetryDelayPerRequestAttributeKey", new ua.a(orCreateKotlinClass5, kTypeTypeOf5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        oc.q shouldRetry$ktor_client_core = ((HttpRequestRetryConfig) createClientPlugin.getPluginConfig()).getShouldRetry$ktor_client_core();
        oc.q shouldRetryOnException$ktor_client_core = ((HttpRequestRetryConfig) createClientPlugin.getPluginConfig()).getShouldRetryOnException$ktor_client_core();
        oc.p delayMillis$ktor_client_core = ((HttpRequestRetryConfig) createClientPlugin.getPluginConfig()).getDelayMillis$ktor_client_core();
        oc.p delay$ktor_client_core = ((HttpRequestRetryConfig) createClientPlugin.getPluginConfig()).getDelay$ktor_client_core();
        createClientPlugin.on(Send.f68841a, new HttpRequestRetryKt$HttpRequestRetry$2$1(shouldRetry$ktor_client_core, shouldRetryOnException$ktor_client_core, ((HttpRequestRetryConfig) createClientPlugin.getPluginConfig()).getMaxRetries(), delayMillis$ktor_client_core, ((HttpRequestRetryConfig) createClientPlugin.getPluginConfig()).getModifyRequest(), createClientPlugin, delay$ktor_client_core, null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final io.ktor.client.request.a d(io.ktor.client.request.a aVar) {
        final io.ktor.client.request.a aVarTakeFrom = new io.ktor.client.request.a().takeFrom(aVar);
        aVar.getExecutionContext().invokeOnCompletion(new oc.l() { // from class: io.ktor.client.plugins.f0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpRequestRetryKt.e(aVarTakeFrom, (Throwable) obj);
            }
        });
        return aVarTakeFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m e(io.ktor.client.request.a aVar, Throwable th) {
        Job executionContext = aVar.getExecutionContext();
        Intrinsics.checkNotNull(executionContext, "null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        CompletableJob completableJob = (CompletableJob) executionContext;
        if (th == null) {
            completableJob.complete();
        } else {
            completableJob.completeExceptionally(th);
        }
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(int i10, int i11, oc.q qVar, HttpClientCall httpClientCall) {
        return i10 < i11 && ((Boolean) qVar.invoke(new j0(i10 + 1), httpClientCall.getRequest(), httpClientCall.getResponse())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(int i10, int i11, oc.q qVar, io.ktor.client.request.a aVar, Throwable th) {
        return i10 < i11 && ((Boolean) qVar.invoke(new j0(i10 + 1), aVar, th)).booleanValue();
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getHttpRequestRetry() {
        return f68801c;
    }

    public static /* synthetic */ void getHttpRequestRetry$annotations() {
    }

    @NotNull
    public static final ma.a getHttpRequestRetryEvent() {
        return f68800b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(Throwable th) {
        Throwable thUnwrapCancellationException = ExceptionUtilsJvmKt.unwrapCancellationException(th);
        return (thUnwrapCancellationException instanceof HttpRequestTimeoutException) || (thUnwrapCancellationException instanceof ConnectTimeoutException) || (thUnwrapCancellationException instanceof SocketTimeoutException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(HttpResponse httpResponse, jc.c cVar) {
        return DoubleReceivePluginKt.isSaved(httpResponse) ? ByteReadChannel.DefaultImpls.awaitContent$default(httpResponse.getRawContent(), 0, cVar, 1, null) : Boxing.boxBoolean(false);
    }

    public static final void retry(@NotNull io.ktor.client.request.a aVar, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        HttpRequestRetryConfig httpRequestRetryConfig = new HttpRequestRetryConfig();
        block.invoke(httpRequestRetryConfig);
        aVar.getAttributes().put(f68803e, httpRequestRetryConfig.getShouldRetry$ktor_client_core());
        aVar.getAttributes().put(f68804f, httpRequestRetryConfig.getShouldRetryOnException$ktor_client_core());
        aVar.getAttributes().put(f68806h, httpRequestRetryConfig.getDelayMillis$ktor_client_core());
        aVar.getAttributes().put(f68802d, Integer.valueOf(httpRequestRetryConfig.getMaxRetries()));
        aVar.getAttributes().put(f68805g, httpRequestRetryConfig.getModifyRequest());
    }
}
