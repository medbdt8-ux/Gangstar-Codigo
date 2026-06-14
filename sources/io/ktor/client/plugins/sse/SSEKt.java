package io.ktor.client.plugins.sse;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SSEKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f69016a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.sse.SSE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f69017b = CreatePluginUtilsKt.createClientPlugin("SSE", SSEKt$SSE$1.f69020e, new oc.l() { // from class: io.ktor.client.plugins.sse.f0
        @Override // oc.l
        public final Object invoke(Object obj) {
            return SSEKt.b((io.ktor.client.plugins.api.d) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AttributeKey f69018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AttributeKey f69019d;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HttpClient.class);
        KType kTypeTypeOf2 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(HttpClient.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f69018c = new AttributeKey("SSEClientForReconnection", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Boolean.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(Boolean.TYPE);
        } catch (Throwable unused2) {
        }
        f69019d = new AttributeKey("SSEReconnectionRequestAttr", new ua.a(orCreateKotlinClass2, kTypeTypeOf2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.on(AfterRender.f68999a, new SSEKt$SSE$2$1(createClientPlugin, ((e0) createClientPlugin.getPluginConfig()).m8109getReconnectionTimeUwyO8pc(), ((e0) createClientPlugin.getPluginConfig()).getShowCommentEvents$ktor_client_core(), ((e0) createClientPlugin.getPluginConfig()).getShowRetryEvents$ktor_client_core(), ((e0) createClientPlugin.getPluginConfig()).getMaxReconnectionAttempts(), null));
        createClientPlugin.getClient().getResponsePipeline().intercept(HttpResponsePipeline.f69214h.getTransform(), new SSEKt$SSE$2$2(null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(io.ktor.client.request.a aVar, AttributeKey attributeKey) {
        return aVar.getAttributes().getOrNull(attributeKey);
    }

    public static final void checkResponse(@NotNull HttpResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        HttpStatusCode status = response.getStatus();
        ContentType contentType = HttpMessagePropertiesKt.contentType(response);
        HttpStatusCode.a aVar = HttpStatusCode.f69446c;
        if (Intrinsics.areEqual(status, aVar.getNoContent())) {
            vd.c cVar = f69016a;
            if (LoggerJvmKt.isTraceEnabled(cVar)) {
                cVar.trace("Receive status code NoContent for SSE request to " + HttpResponseKt.getRequest(response).getUrl());
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(status, aVar.getOK())) {
            throw new SSEClientException(response, null, "Expected status code " + aVar.getOK().getValue() + " but was " + status.getValue(), 2, null);
        }
        ContentType contentTypeWithoutParameters = contentType != null ? contentType.withoutParameters() : null;
        ContentType.e eVar = ContentType.e.f69317a;
        if (Intrinsics.areEqual(contentTypeWithoutParameters, eVar.getEventStream())) {
            return;
        }
        throw new SSEClientException(response, null, "Expected Content-Type " + eVar.getEventStream() + " but was " + contentType, 2, null);
    }

    @NotNull
    public static final vd.c getLOGGER() {
        return f69016a;
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getSSE() {
        return f69017b;
    }

    public static /* synthetic */ void getSSE$annotations() {
    }

    @NotNull
    public static final AttributeKey<HttpClient> getSSEClientForReconnectionAttr() {
        return f69018c;
    }

    @NotNull
    public static final AttributeKey<Boolean> getSSEReconnectionRequestAttr() {
        return f69019d;
    }
}
