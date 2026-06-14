package io.ktor.network.sockets;

import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import java.net.SocketTimeoutException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1$timeout$1", f = "CIOReader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CIOReaderKt$attachForReadingDirectImpl$1$timeout$1 extends SuspendLambda implements oc.l {
    final /* synthetic */ ByteChannel $channel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOReaderKt$attachForReadingDirectImpl$1$timeout$1(ByteChannel byteChannel, jc.c cVar) {
        super(1, cVar);
        this.$channel = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(jc.c<?> cVar) {
        return new CIOReaderKt$attachForReadingDirectImpl$1$timeout$1(this.$channel, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ByteWriteChannelOperationsKt.close(this.$channel, new SocketTimeoutException());
        return kotlin.m.f77947a;
    }

    @Override // oc.l
    public final Object invoke(jc.c<? super kotlin.m> cVar) {
        return ((CIOReaderKt$attachForReadingDirectImpl$1$timeout$1) create(cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
