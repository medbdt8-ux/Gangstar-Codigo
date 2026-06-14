package io.ktor.client.plugins.websocket;

import com.vungle.ads.internal.protos.Sdk;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.websocket.WebSockets;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLProtocol;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class BuildersKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.websocket.BuildersKt$webSocket$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.websocket.BuildersKt", f = "builders.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {271, 274, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 116, 116, 286, 286}, m = "webSocket", n = {"block", "this_$iv", "block", "this_$iv", "response$iv", "this_$iv", "response$iv", "it", "this_$iv", "response$iv", "it", "this_$iv", "response$iv", "it"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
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
            return BuildersKt.webSocket(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2", f = "builders.kt", i = {0, 1, 1, 2, 2}, l = {269, 272, 56, 284, 284}, m = "invokeSuspend", n = {"this_$iv", "this_$iv", "response$iv", "this_$iv", "response$iv"}, s = {"L$0", "L$0", "L$2", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements oc.p {
        final /* synthetic */ CompletableDeferred $sessionDeferred;
        final /* synthetic */ HttpStatement $statement;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$a */
        static final class a implements oc.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableDeferred f69075a;

            a(CompletableDeferred completableDeferred) {
                this.f69075a = completableDeferred;
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(Throwable th) {
                if (th != null) {
                    this.f69075a.completeExceptionally(th);
                } else {
                    this.f69075a.complete(kotlin.m.f77947a);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HttpStatement httpStatement, CompletableDeferred completableDeferred, jc.c cVar) {
            super(2, cVar);
            this.$statement = httpStatement;
            this.$sessionDeferred = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new AnonymousClass2(this.$statement, this.$sessionDeferred, cVar);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:74)|(1:(1:(1:(1:(1:(2:9|10)(3:11|12|64))(4:18|19|68|69))(8:21|72|22|54|55|(1:57)|68|69))(4:26|75|27|(2:50|(1:52)(6:53|54|55|(0)|68|69))(2:58|59)))(3:31|32|33))(4:34|35|36|(1:38)(1:39))|40|76|41|70|42|45|(1:47)(2:48|(0)(0))|(1:(0))) */
        /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|74|(1:(1:(1:(1:(1:(2:9|10)(3:11|12|64))(4:18|19|68|69))(8:21|72|22|54|55|(1:57)|68|69))(4:26|75|27|(2:50|(1:52)(6:53|54|55|(0)|68|69))(2:58|59)))(3:31|32|33))(4:34|35|36|(1:38)(1:39))|40|76|41|70|42|45|(1:47)(2:48|(0)(0))|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
        
            r0 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00ee, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00b2 A[Catch: all -> 0x005d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x005d, blocks: (B:27:0x0059, B:50:0x00b2, B:58:0x00e6, B:59:0x00ed), top: B:75:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00e5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00e6 A[Catch: all -> 0x005d, TRY_ENTER, TryCatch #4 {all -> 0x005d, blocks: (B:27:0x0059, B:50:0x00b2, B:58:0x00e6, B:59:0x00ed), top: B:75:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00fd A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.websocket.BuildersKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m A(HttpMethod httpMethod, String str, Integer num, String str2, oc.l lVar, io.ktor.client.request.a webSocketSession) {
        Intrinsics.checkNotNullParameter(webSocketSession, "$this$webSocketSession");
        webSocketSession.setMethod(httpMethod);
        HttpRequestKt.url$default(webSocketSession, "ws", str, num, str2, null, 16, null);
        lVar.invoke(webSocketSession);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m B(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m C(String str, oc.l lVar, io.ktor.client.request.a webSocketSession) {
        Intrinsics.checkNotNullParameter(webSocketSession, "$this$webSocketSession");
        URLParserKt.takeFrom(webSocketSession.getUrl(), str);
        lVar.invoke(webSocketSession);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m D(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m E(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m F(oc.l lVar, io.ktor.client.request.a webSocket) {
        Intrinsics.checkNotNullParameter(webSocket, "$this$webSocket");
        webSocket.getUrl().setProtocol(URLProtocol.f69490a.getWSS());
        webSocket.getUrl().setPort(webSocket.getUrl().getProtocol().getDefaultPort());
        lVar.invoke(webSocket);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m G(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m H(String str, oc.l lVar, io.ktor.client.request.a wss) {
        Intrinsics.checkNotNullParameter(wss, "$this$wss");
        URLParserKt.takeFrom(wss.getUrl(), str);
        lVar.invoke(wss);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m I(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m J(Integer num, oc.l lVar, io.ktor.client.request.a webSocket) {
        Intrinsics.checkNotNullParameter(webSocket, "$this$webSocket");
        webSocket.getUrl().setProtocol(URLProtocol.f69490a.getWSS());
        if (num != null) {
            webSocket.getUrl().setPort(num.intValue());
        }
        lVar.invoke(webSocket);
        return kotlin.m.f77947a;
    }

    public static final void WebSockets(@NotNull HttpClientConfig<?> httpClientConfig, @NotNull final oc.l config) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        httpClientConfig.install(WebSockets.f69076d, new oc.l() { // from class: io.ktor.client.plugins.websocket.h
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.s(config, (WebSockets.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m s(oc.l lVar, WebSockets.a install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        lVar.invoke(install);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m t(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m u(HttpMethod httpMethod, String str, Integer num, String str2, oc.l lVar, io.ktor.client.request.a webSocket) {
        Intrinsics.checkNotNullParameter(webSocket, "$this$webSocket");
        webSocket.setMethod(httpMethod);
        HttpRequestKt.url$default(webSocket, "ws", str, num, str2, null, 16, null);
        lVar.invoke(webSocket);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m v(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m w(String str, oc.l lVar, io.ktor.client.request.a webSocket) {
        Intrinsics.checkNotNullParameter(webSocket, "$this$webSocket");
        webSocket.getUrl().setProtocol(URLProtocol.f69490a.getWS());
        webSocket.getUrl().setPort(UtilsKt.getPort(webSocket));
        URLParserKt.takeFrom(webSocket.getUrl(), str);
        lVar.invoke(webSocket);
        return kotlin.m.f77947a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe A[Catch: all -> 0x0059, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0059, blocks: (B:21:0x0054, B:73:0x0151, B:74:0x0158, B:26:0x006a, B:62:0x0121, B:59:0x0111, B:70:0x013f, B:34:0x0097, B:54:0x00fe, B:75:0x0159, B:76:0x0160), top: B:91:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0139 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0150 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0159 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:21:0x0054, B:73:0x0151, B:74:0x0158, B:26:0x006a, B:62:0x0121, B:59:0x0111, B:70:0x013f, B:34:0x0097, B:54:0x00fe, B:75:0x0159, B:76:0x0160), top: B:91:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class, java.lang.Class<io.ktor.client.plugins.websocket.s>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r7v12, types: [oc.p] */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [oc.l] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, oc.p] */
    /* JADX WARN: Type inference failed for: r9v1, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v4 */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object webSocket(@org.jetbrains.annotations.NotNull io.ktor.client.HttpClient r7, @org.jetbrains.annotations.NotNull oc.l r8, @org.jetbrains.annotations.NotNull oc.p r9, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.websocket.BuildersKt.webSocket(io.ktor.client.HttpClient, oc.l, oc.p, jc.c):java.lang.Object");
    }

    @Nullable
    public static final Object webSocketSession(@NotNull HttpClient httpClient, @NotNull oc.l lVar, @NotNull jc.c<? super s> cVar) {
        HttpClientPluginKt.plugin(httpClient, WebSockets.f69076d);
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.url(new oc.p() { // from class: io.ktor.client.plugins.websocket.i
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return BuildersKt.y((io.ktor.http.d) obj, (io.ktor.http.d) obj2);
            }
        });
        lVar.invoke(aVar);
        BuildersKt__Builders_commonKt.launch$default(httpClient, null, null, new AnonymousClass2(new HttpStatement(aVar, httpClient), completableDeferredCompletableDeferred$default, null), 3, null);
        return completableDeferredCompletableDeferred$default.await(cVar);
    }

    public static /* synthetic */ Object webSocketSession$default(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            httpMethod = HttpMethod.f69424b.getGet();
        }
        HttpMethod httpMethod2 = httpMethod;
        String str3 = (i10 & 2) != 0 ? null : str;
        Integer num2 = (i10 & 4) != 0 ? null : num;
        String str4 = (i10 & 8) != 0 ? null : str2;
        if ((i10 & 16) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.plugins.websocket.q
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersKt.z((io.ktor.client.request.a) obj2);
                }
            };
        }
        return webSocketSession(httpClient, httpMethod2, str3, num2, str4, lVar, cVar);
    }

    @Nullable
    public static final Object ws(@NotNull HttpClient httpClient, @NotNull HttpMethod httpMethod, @Nullable String str, @Nullable Integer num, @Nullable String str2, @NotNull oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWebSocket = webSocket(httpClient, httpMethod, str, num, str2, lVar, pVar, cVar);
        return objWebSocket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWebSocket : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object wss(@NotNull HttpClient httpClient, @NotNull final oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWebSocket = webSocket(httpClient, new oc.l() { // from class: io.ktor.client.plugins.websocket.l
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.F(lVar, (io.ktor.client.request.a) obj);
            }
        }, pVar, cVar);
        return objWebSocket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWebSocket : kotlin.m.f77947a;
    }

    public static /* synthetic */ Object wss$default(HttpClient httpClient, String str, oc.l lVar, oc.p pVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.plugins.websocket.c
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersKt.G((io.ktor.client.request.a) obj2);
                }
            };
        }
        return wss(httpClient, str, lVar, pVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m x(io.ktor.http.d url, io.ktor.http.d it) {
        Intrinsics.checkNotNullParameter(url, "$this$url");
        Intrinsics.checkNotNullParameter(it, "it");
        url.setProtocol(URLProtocol.f69490a.getWS());
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m y(io.ktor.http.d url, io.ktor.http.d it) {
        Intrinsics.checkNotNullParameter(url, "$this$url");
        Intrinsics.checkNotNullParameter(it, "it");
        url.setProtocol(URLProtocol.f69490a.getWS());
        url.setPort(url.getProtocol().getDefaultPort());
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m z(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    @Nullable
    public static final Object ws(@NotNull HttpClient httpClient, @NotNull oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWebSocket = webSocket(httpClient, lVar, pVar, cVar);
        return objWebSocket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWebSocket : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object wss(@NotNull HttpClient httpClient, @NotNull final String str, @NotNull final oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWss = wss(httpClient, new oc.l() { // from class: io.ktor.client.plugins.websocket.k
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.H(str, lVar, (io.ktor.client.request.a) obj);
            }
        }, pVar, cVar);
        return objWss == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWss : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object ws(@NotNull HttpClient httpClient, @NotNull String str, @NotNull oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWebSocket = webSocket(httpClient, str, lVar, pVar, cVar);
        return objWebSocket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWebSocket : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object wss(@NotNull HttpClient httpClient, @NotNull HttpMethod httpMethod, @Nullable String str, @Nullable final Integer num, @Nullable String str2, @NotNull final oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWebSocket = webSocket(httpClient, httpMethod, str, num, str2, new oc.l() { // from class: io.ktor.client.plugins.websocket.j
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.J(num, lVar, (io.ktor.client.request.a) obj);
            }
        }, pVar, cVar);
        return objWebSocket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWebSocket : kotlin.m.f77947a;
    }

    public static /* synthetic */ Object webSocket$default(HttpClient httpClient, String str, oc.l lVar, oc.p pVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.plugins.websocket.n
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersKt.v((io.ktor.client.request.a) obj2);
                }
            };
        }
        return webSocket(httpClient, str, lVar, pVar, cVar);
    }

    public static /* synthetic */ Object webSocketSession$default(HttpClient httpClient, String str, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.plugins.websocket.m
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersKt.B((io.ktor.client.request.a) obj2);
                }
            };
        }
        return webSocketSession(httpClient, str, lVar, cVar);
    }

    public static /* synthetic */ Object ws$default(HttpClient httpClient, String str, oc.l lVar, oc.p pVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.plugins.websocket.o
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersKt.E((io.ktor.client.request.a) obj2);
                }
            };
        }
        return ws(httpClient, str, lVar, pVar, cVar);
    }

    @Nullable
    public static final Object webSocketSession(@NotNull HttpClient httpClient, @NotNull final HttpMethod httpMethod, @Nullable final String str, @Nullable final Integer num, @Nullable final String str2, @NotNull final oc.l lVar, @NotNull jc.c<? super s> cVar) {
        return webSocketSession(httpClient, new oc.l() { // from class: io.ktor.client.plugins.websocket.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.A(httpMethod, str, num, str2, lVar, (io.ktor.client.request.a) obj);
            }
        }, cVar);
    }

    @Nullable
    public static final Object webSocketSession(@NotNull HttpClient httpClient, @NotNull final String str, @NotNull final oc.l lVar, @NotNull jc.c<? super s> cVar) {
        return webSocketSession(httpClient, new oc.l() { // from class: io.ktor.client.plugins.websocket.r
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.C(str, lVar, (io.ktor.client.request.a) obj);
            }
        }, cVar);
    }

    @Nullable
    public static final Object webSocket(@NotNull HttpClient httpClient, @NotNull final HttpMethod httpMethod, @Nullable final String str, @Nullable final Integer num, @Nullable final String str2, @NotNull final oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWebSocket = webSocket(httpClient, new oc.l() { // from class: io.ktor.client.plugins.websocket.p
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.u(httpMethod, str, num, str2, lVar, (io.ktor.client.request.a) obj);
            }
        }, pVar, cVar);
        return objWebSocket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWebSocket : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object webSocket(@NotNull HttpClient httpClient, @NotNull final String str, @NotNull final oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object objWebSocket = webSocket(httpClient, HttpMethod.f69424b.getGet(), null, null, null, new oc.l() { // from class: io.ktor.client.plugins.websocket.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.w(str, lVar, (io.ktor.client.request.a) obj);
            }
        }, pVar, cVar);
        return objWebSocket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWebSocket : kotlin.m.f77947a;
    }
}
