package io.ktor.websocket;

import io.bidmachine.protobuf.predictor.Predictor;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.RawWebSocketCommon$readerJob$1", f = "RawWebSocketCommon.kt", i = {2, 3}, l = {Predictor.GetBidMachineWinRateRequest.BID_PRICE_FIELD_NUMBER, 102, 105, 109}, m = "invokeSuspend", n = {"cause", "cause"}, s = {"L$0", "L$0"})
final class RawWebSocketCommon$readerJob$1 extends SuspendLambda implements oc.p {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RawWebSocketCommon$readerJob$1(RawWebSocketCommon rawWebSocketCommon, jc.c cVar) {
        super(2, cVar);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new RawWebSocketCommon$readerJob$1(this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e A[Catch: all -> 0x0036, CancellationException -> 0x0038, ProtocolViolationException -> 0x003a, FrameTooBigException -> 0x003d, EOFException | ClosedReceiveChannelException -> 0x009c, EOFException | ClosedReceiveChannelException -> 0x009c, TryCatch #4 {EOFException | ClosedReceiveChannelException -> 0x009c, blocks: (B:18:0x0032, B:30:0x0047, B:30:0x0047, B:33:0x0062, B:33:0x0062, B:35:0x006e, B:35:0x006e, B:39:0x0080, B:39:0x0080, B:38:0x0078, B:38:0x0078, B:40:0x0083, B:40:0x0083, B:27:0x0040), top: B:63:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x008f -> B:30:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon$readerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
        return ((RawWebSocketCommon$readerJob$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
