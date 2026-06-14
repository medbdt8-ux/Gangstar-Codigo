package io.ktor.websocket;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", f = "DefaultWebSocketSession.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7}, l = {406, 207, 260, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 231, 246, 260, 260, 260, 260}, m = "invokeSuspend", n = {"$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", TypedValues.AttributesType.S_FRAME, "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6", "L$8", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6"})
final class DefaultWebSocketSessionImpl$runIncomingProcessor$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ SendChannel $ponger;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ DefaultWebSocketSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultWebSocketSessionImpl$runIncomingProcessor$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, SendChannel sendChannel, jc.c cVar) {
        super(2, cVar);
        this.this$0 = defaultWebSocketSessionImpl;
        this.$ponger = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        DefaultWebSocketSessionImpl$runIncomingProcessor$1 defaultWebSocketSessionImpl$runIncomingProcessor$1 = new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this.this$0, this.$ponger, cVar);
        defaultWebSocketSessionImpl$runIncomingProcessor$1.L$0 = obj;
        return defaultWebSocketSessionImpl$runIncomingProcessor$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x03b7, code lost:
    
        r4 = r11.element;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
        io.ktor.utils.io.core.BytePacketBuilderKt.writeFully$default((kotlinx.io.Sink) r4, r0.getData(), 0, 0, 6, null);
        r0 = r13;
        r29 = r12;
        r12 = r6;
        r6 = r29;
        r30 = r11;
        r11 = r8;
        r8 = r9;
        r9 = r10;
        r10 = r30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03ba A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #3 {all -> 0x004a, blocks: (B:9:0x0045, B:107:0x03b3, B:41:0x017e, B:43:0x0186, B:45:0x0196, B:46:0x01b2, B:48:0x01b6, B:50:0x01c0, B:52:0x01ce, B:53:0x01d2, B:56:0x01ef, B:69:0x0239, B:71:0x023d, B:73:0x0243, B:76:0x025d, B:77:0x0261, B:79:0x0265, B:82:0x027f, B:83:0x0283, B:109:0x03ba, B:14:0x006e, B:22:0x00c3, B:25:0x00e8, B:29:0x0105, B:32:0x012a), top: B:157:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0186 A[Catch: all -> 0x004a, TryCatch #3 {all -> 0x004a, blocks: (B:9:0x0045, B:107:0x03b3, B:41:0x017e, B:43:0x0186, B:45:0x0196, B:46:0x01b2, B:48:0x01b6, B:50:0x01c0, B:52:0x01ce, B:53:0x01d2, B:56:0x01ef, B:69:0x0239, B:71:0x023d, B:73:0x0243, B:76:0x025d, B:77:0x0261, B:79:0x0265, B:82:0x027f, B:83:0x0283, B:109:0x03ba, B:14:0x006e, B:22:0x00c3, B:25:0x00e8, B:29:0x0105, B:32:0x012a), top: B:157:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b5 A[Catch: all -> 0x009c, TryCatch #5 {all -> 0x009c, blocks: (B:87:0x02af, B:89:0x02b5, B:91:0x02b9, B:92:0x02bb, B:94:0x02bf, B:95:0x02c5, B:96:0x02ec, B:98:0x02f0, B:103:0x0329, B:17:0x0097), top: B:160:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ec A[Catch: all -> 0x009c, TryCatch #5 {all -> 0x009c, blocks: (B:87:0x02af, B:89:0x02b5, B:91:0x02b9, B:92:0x02bb, B:94:0x02bf, B:95:0x02c5, B:96:0x02ec, B:98:0x02f0, B:103:0x0329, B:17:0x0097), top: B:160:0x0097 }] */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, io.ktor.websocket.Frame] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r4v29, types: [T, kotlinx.io.Sink] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0314 -> B:102:0x031c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x03ab -> B:107:0x03b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0241 -> B:102:0x031c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
        return ((DefaultWebSocketSessionImpl$runIncomingProcessor$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
