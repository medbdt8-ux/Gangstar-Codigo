package io.ktor.client.plugins.websocket;

import androidx.media3.extractor.ts.TsExtractor;
import io.ktor.http.URLProtocolKt;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$1", f = "WebSockets.kt", i = {}, l = {TsExtractor.TS_PACKET_SIZE}, m = "invokeSuspend", n = {}, s = {})
final class WebSockets$Plugin$install$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ boolean $extensionsSupported;
    final /* synthetic */ WebSockets $plugin;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSockets$Plugin$install$1(boolean z10, WebSockets webSockets, jc.c cVar) {
        super(3, cVar);
        this.$extensionsSupported = z10;
        this.$plugin = webSockets;
    }

    @Override // oc.q
    public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super kotlin.m> cVar) {
        WebSockets$Plugin$install$1 webSockets$Plugin$install$1 = new WebSockets$Plugin$install$1(this.$extensionsSupported, this.$plugin, cVar);
        webSockets$Plugin$install$1.L$0 = bVar;
        return webSockets$Plugin$install$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
            if (!URLProtocolKt.isWebsocket(((io.ktor.client.request.a) bVar.getContext()).getUrl().getProtocol())) {
                vd.c logger = WebSocketsKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Skipping WebSocket plugin for non-websocket request: " + ((io.ktor.client.request.a) bVar.getContext()).getUrl());
                }
                return kotlin.m.f77947a;
            }
            vd.c logger2 = WebSocketsKt.getLOGGER();
            if (LoggerJvmKt.isTraceEnabled(logger2)) {
                logger2.trace("Sending WebSocket request " + ((io.ktor.client.request.a) bVar.getContext()).getUrl());
            }
            ((io.ktor.client.request.a) bVar.getContext()).setCapability(u.f69110a, kotlin.m.f77947a);
            if (this.$extensionsSupported) {
                this.$plugin.c((io.ktor.client.request.a) bVar.getContext());
            }
            v vVar = new v();
            this.label = 1;
            if (bVar.proceedWith(vVar, this) == coroutine_suspended) {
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
