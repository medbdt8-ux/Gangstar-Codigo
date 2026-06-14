package io.ktor.client.plugins.sse;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$3", f = "DefaultClientSSESession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DefaultClientSSESession$_incoming$3 extends SuspendLambda implements oc.q {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultClientSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultClientSSESession$_incoming$3(DefaultClientSSESession defaultClientSSESession, jc.c cVar) {
        super(3, cVar);
        this.this$0 = defaultClientSSESession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (((Throwable) this.L$0) instanceof CancellationException) {
            this.this$0.d();
        }
        return kotlin.m.f77947a;
    }

    @Override // oc.q
    public final Object invoke(kotlinx.coroutines.flow.f fVar, Throwable th, jc.c<? super kotlin.m> cVar) {
        DefaultClientSSESession$_incoming$3 defaultClientSSESession$_incoming$3 = new DefaultClientSSESession$_incoming$3(this.this$0, cVar);
        defaultClientSSESession$_incoming$3.L$0 = th;
        return defaultClientSSESession$_incoming$3.invokeSuspend(kotlin.m.f77947a);
    }
}
