package io.ktor.http.cio;

import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.CountedByteReadChannel;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1", f = "Multipart.kt", i = {0}, l = {206, 207}, m = "invokeSuspend", n = {"$this$writer"}, s = {"L$0"})
final class MultipartKt$parseMultipart$1$preambleData$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ CountedByteReadChannel $countedInput;
    final /* synthetic */ ByteString $firstBoundary;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultipartKt$parseMultipart$1$preambleData$1(ByteString byteString, CountedByteReadChannel countedByteReadChannel, jc.c cVar) {
        super(2, cVar);
        this.$firstBoundary = byteString;
        this.$countedInput = countedByteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        MultipartKt$parseMultipart$1$preambleData$1 multipartKt$parseMultipart$1$preambleData$1 = new MultipartKt$parseMultipart$1$preambleData$1(this.$firstBoundary, this.$countedInput, cVar);
        multipartKt$parseMultipart$1$preambleData$1.L$0 = obj;
        return multipartKt$parseMultipart$1$preambleData$1;
    }

    @Override // oc.p
    public final Object invoke(io.ktor.utils.io.k kVar, jc.c<? super kotlin.m> cVar) {
        return ((MultipartKt$parseMultipart$1$preambleData$1) create(kVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.utils.io.k kVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            kVar = (io.ktor.utils.io.k) this.L$0;
            ByteString byteString = this.$firstBoundary;
            CountedByteReadChannel countedByteReadChannel = this.$countedInput;
            ByteWriteChannel channel = kVar.getChannel();
            this.L$0 = kVar;
            this.label = 1;
            if (MultipartKt.f(byteString, countedByteReadChannel, channel, 8193L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return kotlin.m.f77947a;
            }
            kVar = (io.ktor.utils.io.k) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ByteWriteChannel channel2 = kVar.getChannel();
        this.L$0 = null;
        this.label = 2;
        if (channel2.flushAndClose(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.m.f77947a;
    }
}
