package io.ktor.http.content;

import com.vungle.ads.internal.protos.Sdk;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.ranges.LongRange;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.content.OutgoingContent$ReadChannelContent$readFrom$1", f = "OutgoingContent.kt", i = {0, 0}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_ERROR_VALUE}, m = "invokeSuspend", n = {"$this$writer", "source"}, s = {"L$0", "L$1"})
final class OutgoingContent$ReadChannelContent$readFrom$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ LongRange $range;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OutgoingContent.ReadChannelContent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OutgoingContent$ReadChannelContent$readFrom$1(OutgoingContent.ReadChannelContent readChannelContent, LongRange longRange, jc.c cVar) {
        super(2, cVar);
        this.this$0 = readChannelContent;
        this.$range = longRange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        OutgoingContent$ReadChannelContent$readFrom$1 outgoingContent$ReadChannelContent$readFrom$1 = new OutgoingContent$ReadChannelContent$readFrom$1(this.this$0, this.$range, cVar);
        outgoingContent$ReadChannelContent$readFrom$1.L$0 = obj;
        return outgoingContent$ReadChannelContent$readFrom$1;
    }

    @Override // oc.p
    public final Object invoke(io.ktor.utils.io.k kVar, jc.c<? super kotlin.m> cVar) {
        return ((OutgoingContent$ReadChannelContent$readFrom$1) create(kVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ByteReadChannel from;
        io.ktor.utils.io.k kVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            io.ktor.utils.io.k kVar2 = (io.ktor.utils.io.k) this.L$0;
            from = this.this$0.readFrom();
            long first = this.$range.getFirst();
            this.L$0 = kVar2;
            this.L$1 = from;
            this.label = 1;
            if (ByteReadChannelOperationsKt.discard(from, first, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            kVar = kVar2;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return kotlin.m.f77947a;
            }
            from = (ByteReadChannel) this.L$1;
            kVar = (io.ktor.utils.io.k) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        long last = (this.$range.getLast() - this.$range.getFirst()) + 1;
        ByteWriteChannel channel = kVar.getChannel();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (ByteReadChannelOperationsKt.copyTo(from, channel, last, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.m.f77947a;
    }
}
