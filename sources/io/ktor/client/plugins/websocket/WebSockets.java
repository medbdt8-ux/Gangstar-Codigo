package io.ktor.client.plugins.websocket;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.HttpHeaders;
import io.ktor.serialization.WebsocketContentConverter;
import io.ktor.util.AttributeKey;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.DefaultWebSocketSessionKt;
import io.ktor.websocket.WebSocketExtensionHeaderKt;
import io.ktor.websocket.WebSocketExtensionsConfig;
import io.ktor.websocket.WebSocketSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSockets {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Plugin f69076d = new Plugin(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AttributeKey f69077e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f69079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WebSocketExtensionsConfig f69080c;

    public static final class Plugin implements HttpClientPlugin {
        public /* synthetic */ Plugin(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public AttributeKey<WebSockets> getKey() {
            return WebSockets.f69077e;
        }

        private Plugin() {
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(@NotNull WebSockets plugin, @NotNull HttpClient scope) {
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            Intrinsics.checkNotNullParameter(scope, "scope");
            boolean zContains = scope.getEngine().getSupportedCapabilities().contains(w.f69113a);
            scope.getRequestPipeline().intercept(HttpRequestPipeline.f69149h.getRender(), new WebSockets$Plugin$install$1(zContains, plugin, null));
            scope.getResponsePipeline().intercept(HttpResponsePipeline.f69214h.getTransform(), new WebSockets$Plugin$install$2(plugin, zContains, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public WebSockets prepare(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            a aVar = new a();
            block.invoke(aVar);
            long pingIntervalMillis = aVar.getPingIntervalMillis();
            long maxFrameSize = aVar.getMaxFrameSize();
            WebSocketExtensionsConfig extensionsConfig$ktor_client_core = aVar.getExtensionsConfig$ktor_client_core();
            aVar.getContentConverter();
            return new WebSockets(pingIntervalMillis, maxFrameSize, extensionsConfig$ktor_client_core, (WebsocketContentConverter) null);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f69082b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebSocketExtensionsConfig f69081a = new WebSocketExtensionsConfig();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f69083c = 2147483647L;

        public final void extensions(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.invoke(this.f69081a);
        }

        @Nullable
        public final WebsocketContentConverter getContentConverter() {
            return null;
        }

        @NotNull
        public final WebSocketExtensionsConfig getExtensionsConfig$ktor_client_core() {
            return this.f69081a;
        }

        public final long getMaxFrameSize() {
            return this.f69083c;
        }

        public final long getPingIntervalMillis() {
            return this.f69082b;
        }

        public final void setContentConverter(@Nullable WebsocketContentConverter websocketContentConverter) {
        }

        public final void setMaxFrameSize(long j10) {
            this.f69083c = j10;
        }

        public final void setPingIntervalMillis(long j10) {
            this.f69082b = j10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(WebSockets.class);
        try {
            kTypeTypeOf = Reflection.typeOf(WebSockets.class);
        } catch (Throwable unused) {
        }
        f69077e = new AttributeKey("Websocket", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    public WebSockets(long j10, long j11, @NotNull WebSocketExtensionsConfig extensionsConfig, @Nullable WebsocketContentConverter websocketContentConverter) {
        Intrinsics.checkNotNullParameter(extensionsConfig, "extensionsConfig");
        this.f69078a = j10;
        this.f69079b = j11;
        this.f69080c = extensionsConfig;
    }

    private final void a(io.ktor.client.request.a aVar, List list) {
        if (list.isEmpty()) {
            return;
        }
        UtilsKt.header(aVar, HttpHeaders.f69372a.getSecWebSocketExtensions(), b0.joinToString$default(list, ",", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List b(HttpClientCall httpClientCall) {
        List<io.ktor.websocket.n> listEmptyList;
        String str = httpClientCall.getResponse().getHeaders().get(HttpHeaders.f69372a.getSecWebSocketExtensions());
        if (str == null || (listEmptyList = WebSocketExtensionHeaderKt.parseWebSocketExtensions(str)) == null) {
            listEmptyList = b0.emptyList();
        }
        List list = (List) httpClientCall.getAttributes().get(WebSocketsKt.f69084a);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((io.ktor.websocket.k) obj).clientNegotiation(listEmptyList)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(io.ktor.client.request.a aVar) {
        List<io.ktor.websocket.k> listBuild = this.f69080c.build();
        aVar.getAttributes().put(WebSocketsKt.f69084a, listBuild);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listBuild.iterator();
        while (it.hasNext()) {
            b0.addAll(arrayList, ((io.ktor.websocket.k) it.next()).getProtocols());
        }
        a(aVar, arrayList);
    }

    @NotNull
    public final DefaultWebSocketSession convertSessionToDefault$ktor_client_core(@NotNull WebSocketSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session instanceof DefaultWebSocketSession) {
            return (DefaultWebSocketSession) session;
        }
        long j10 = this.f69078a;
        DefaultWebSocketSession DefaultWebSocketSession = DefaultWebSocketSessionKt.DefaultWebSocketSession(session, j10, ((long) 2) * j10);
        DefaultWebSocketSession.setMaxFrameSize(this.f69079b);
        return DefaultWebSocketSession;
    }

    @Nullable
    public final WebsocketContentConverter getContentConverter() {
        return null;
    }

    public final long getMaxFrameSize() {
        return this.f69079b;
    }

    public final long getPingIntervalMillis() {
        return this.f69078a;
    }

    public /* synthetic */ WebSockets(long j10, long j11, WebSocketExtensionsConfig webSocketExtensionsConfig, WebsocketContentConverter websocketContentConverter, int i10, kotlin.jvm.internal.l lVar) {
        this(j10, j11, webSocketExtensionsConfig, (i10 & 8) != 0 ? null : websocketContentConverter);
    }

    public /* synthetic */ WebSockets(long j10, long j11, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 2147483647L : j11);
    }

    public WebSockets(long j10, long j11) {
        this(j10, j11, new WebSocketExtensionsConfig(), null, 8, null);
    }

    public WebSockets() {
        this(0L, 2147483647L, new WebSocketExtensionsConfig(), null, 8, null);
    }
}
