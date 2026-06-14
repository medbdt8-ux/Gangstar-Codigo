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
@c(c = "io.ktor.utils.io.jvm.javaio.BlockingKt$toOutputStream$1$write$2", f = "Blocking.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
final class BlockingKt$toOutputStream$1$write$2 extends SuspendLambda implements p {
    final /* synthetic */ byte[] $b;
    final /* synthetic */ int $len;
    final /* synthetic */ int $off;
    final /* synthetic */ ByteWriteChannel $this_toOutputStream;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockingKt$toOutputStream$1$write$2(ByteWriteChannel byteWriteChannel, byte[] bArr, int i10, int i11, jc.c cVar) {
        super(2, cVar);
        this.$this_toOutputStream = byteWriteChannel;
        this.$b = bArr;
        this.$off = i10;
        this.$len = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<m> create(Object obj, jc.c<?> cVar) {
        return new BlockingKt$toOutputStream$1$write$2(this.$this_toOutputStream, this.$b, this.$off, this.$len, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ByteWriteChannel byteWriteChannel = this.$this_toOutputStream;
            byte[] bArr = this.$b;
            int i11 = this.$off;
            int i12 = this.$len + i11;
            this.label = 1;
            if (ByteWriteChannelOperationsKt.writeFully(byteWriteChannel, bArr, i11, i12, this) == coroutine_suspended) {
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
        return ((BlockingKt$toOutputStream$1$write$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
