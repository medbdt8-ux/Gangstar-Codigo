package io.ktor.client.plugins.sse;

import io.ktor.client.request.HttpRequestKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$1", f = "SSE.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SSEKt$SSE$2$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ int $maxReconnectionAttempts;
    final /* synthetic */ long $reconnectionTime;
    final /* synthetic */ boolean $showCommentEvents;
    final /* synthetic */ boolean $showRetryEvents;
    final /* synthetic */ io.ktor.client.plugins.api.d $this_createClientPlugin;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SSEKt$SSE$2$1(io.ktor.client.plugins.api.d dVar, long j10, boolean z10, boolean z11, int i10, jc.c cVar) {
        super(3, cVar);
        this.$this_createClientPlugin = dVar;
        this.$reconnectionTime = j10;
        this.$showCommentEvents = z10;
        this.$showRetryEvents = z11;
        this.$maxReconnectionAttempts = i10;
    }

    @Override // oc.q
    public final Object invoke(io.ktor.client.request.a aVar, OutgoingContent outgoingContent, jc.c<? super OutgoingContent> cVar) {
        SSEKt$SSE$2$1 sSEKt$SSE$2$1 = new SSEKt$SSE$2$1(this.$this_createClientPlugin, this.$reconnectionTime, this.$showCommentEvents, this.$showRetryEvents, this.$maxReconnectionAttempts, cVar);
        sSEKt$SSE$2$1.L$0 = aVar;
        sSEKt$SSE$2$1.L$1 = outgoingContent;
        return sSEKt$SSE$2$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        io.ktor.client.request.a aVar = (io.ktor.client.request.a) this.L$0;
        OutgoingContent outgoingContent = (OutgoingContent) this.L$1;
        if (!Intrinsics.areEqual(SSEKt.c(aVar, BuildersKt.getSseRequestAttr()), Boxing.boxBoolean(true))) {
            return outgoingContent;
        }
        vd.c logger = SSEKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            logger.trace("Sending SSE request to " + aVar.getUrl());
        }
        aVar.setCapability(c0.f69041a, kotlin.m.f77947a);
        Duration duration = (Duration) SSEKt.c(aVar, BuildersKt.getReconnectionTimeAttr());
        Boolean bool = (Boolean) SSEKt.c(aVar, BuildersKt.getShowCommentEventsAttr());
        Boolean bool2 = (Boolean) SSEKt.c(aVar, BuildersKt.getShowRetryEventsAttr());
        aVar.getAttributes().put(HttpRequestKt.getResponseAdapterAttributeKey(), new la.z());
        aVar.getAttributes().put(SSEKt.getSSEClientForReconnectionAttr(), this.$this_createClientPlugin.getClient());
        ContentType contentType = outgoingContent.getContentType();
        if (contentType != null) {
            HttpMessagePropertiesKt.contentType(aVar, contentType);
        }
        return new d0(duration != null ? duration.m8739unboximpl() : this.$reconnectionTime, bool != null ? bool.booleanValue() : this.$showCommentEvents, bool2 != null ? bool2.booleanValue() : this.$showRetryEvents, this.$maxReconnectionAttempts, getContext(), aVar, outgoingContent, null);
    }
}
