package io.ktor.http.content;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.content.BlockingBridgeKt$withBlockingAndRedispatch$2", f = "BlockingBridge.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
final class BlockingBridgeKt$withBlockingAndRedispatch$2 extends SuspendLambda implements oc.p {
    final /* synthetic */ oc.l $block;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockingBridgeKt$withBlockingAndRedispatch$2(oc.l lVar, jc.c cVar) {
        super(2, cVar);
        this.$block = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new BlockingBridgeKt$withBlockingAndRedispatch$2(this.$block, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            oc.l lVar = this.$block;
            this.label = 1;
            if (lVar.invoke(this) == coroutine_suspended) {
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

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
        return ((BlockingBridgeKt$withBlockingAndRedispatch$2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
