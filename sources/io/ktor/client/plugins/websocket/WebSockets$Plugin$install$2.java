package io.ktor.client.plugins.websocket;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.websocket.WebSocketSession;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$2", f = "WebSockets.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
final class WebSockets$Plugin$install$2 extends SuspendLambda implements oc.q {
    final /* synthetic */ boolean $extensionsSupported;
    final /* synthetic */ WebSockets $plugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSockets$Plugin$install$2(WebSockets webSockets, boolean z10, jc.c cVar) {
        super(3, cVar);
        this.$plugin = webSockets;
        this.$extensionsSupported = z10;
    }

    @Override // oc.q
    public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponseContainer httpResponseContainer, jc.c<? super kotlin.m> cVar) {
        WebSockets$Plugin$install$2 webSockets$Plugin$install$2 = new WebSockets$Plugin$install$2(this.$plugin, this.$extensionsSupported, cVar);
        webSockets$Plugin$install$2.L$0 = bVar;
        webSockets$Plugin$install$2.L$1 = httpResponseContainer;
        return webSockets$Plugin$install$2.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object tVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
            ua.a aVarComponent1 = httpResponseContainer.component1();
            Object objComponent2 = httpResponseContainer.component2();
            HttpResponse response = ((HttpClientCall) bVar.getContext()).getResponse();
            HttpStatusCode status = response.getStatus();
            OutgoingContent content = HttpResponseKt.getRequest(response).getContent();
            if (!(content instanceof v)) {
                vd.c logger = WebSocketsKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Skipping non-websocket response from " + ((HttpClientCall) bVar.getContext()).getRequest().getUrl() + ": " + content);
                }
                return kotlin.m.f77947a;
            }
            HttpStatusCode.a aVar = HttpStatusCode.f69446c;
            if (!Intrinsics.areEqual(status, aVar.getSwitchingProtocols())) {
                throw new WebSocketException("Handshake exception, expected status code " + aVar.getSwitchingProtocols().getValue() + " but was " + status.getValue());
            }
            if (!(objComponent2 instanceof WebSocketSession)) {
                throw new WebSocketException("Handshake exception, expected `WebSocketSession` content but was " + Reflection.getOrCreateKotlinClass(objComponent2.getClass()));
            }
            vd.c logger2 = WebSocketsKt.getLOGGER();
            if (LoggerJvmKt.isTraceEnabled(logger2)) {
                logger2.trace("Receive websocket session from " + ((HttpClientCall) bVar.getContext()).getRequest().getUrl() + ": " + objComponent2);
            }
            if (this.$plugin.getMaxFrameSize() != 2147483647L) {
                ((WebSocketSession) objComponent2).setMaxFrameSize(this.$plugin.getMaxFrameSize());
            }
            if (Intrinsics.areEqual(aVarComponent1.getType(), Reflection.getOrCreateKotlinClass(s.class))) {
                s sVar = new s((HttpClientCall) bVar.getContext(), this.$plugin.convertSessionToDefault$ktor_client_core((WebSocketSession) objComponent2));
                sVar.start(this.$extensionsSupported ? this.$plugin.b((HttpClientCall) bVar.getContext()) : b0.emptyList());
                tVar = sVar;
            } else {
                tVar = new t((HttpClientCall) bVar.getContext(), (WebSocketSession) objComponent2);
            }
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(aVarComponent1, tVar);
            this.L$0 = null;
            this.label = 1;
            if (bVar.proceedWith(httpResponseContainer2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return kotlin.m.f77947a;
    }
}
