package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes10.dex */
@c(c = "io.ktor.utils.io.jvm.javaio.BlockingKt$toOutputStream$1$write$1", f = "Blocking.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
final class BlockingKt$toOutputStream$1$write$1 extends SuspendLambda implements p {
    final /* synthetic */ int $b;
    final /* synthetic */ ByteWriteChannel $this_toOutputStream;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockingKt$toOutputStream$1$write$1(ByteWriteChannel byteWriteChannel, int i10, jc.c cVar) {
        super(2, cVar);
        this.$this_toOutputStream = byteWriteChannel;
        this.$b = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<m> create(Object obj, jc.c<?> cVar) {
        return new BlockingKt$toOutputStream$1$write$1(this.$this_toOutputStream, this.$b, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ByteWriteChannel byteWriteChannel = this.$this_toOutputStream;
            byte b10 = (byte) this.$b;
            this.label = 1;
            if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, b10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return m.f77947a;
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super m> cVar) {
        return ((BlockingKt$toOutputStream$1$write$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
