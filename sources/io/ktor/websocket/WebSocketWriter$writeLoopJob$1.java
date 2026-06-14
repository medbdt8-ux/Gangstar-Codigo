package io.ktor.websocket;

import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.WebSocketWriter$writeLoopJob$1", f = "WebSocketWriter.kt", i = {0, 0}, l = {44}, m = "invokeSuspend", n = {"$this$useInstance$iv", "instance$iv"}, s = {"L$0", "L$1"})
final class WebSocketWriter$writeLoopJob$1 extends SuspendLambda implements oc.p {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WebSocketWriter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketWriter$writeLoopJob$1(WebSocketWriter webSocketWriter, jc.c cVar) {
        super(2, cVar);
        this.this$0 = webSocketWriter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new WebSocketWriter$writeLoopJob$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ObjectPool pool;
        Object obj2;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            pool = this.this$0.getPool();
            WebSocketWriter webSocketWriter = this.this$0;
            Object objBorrow = pool.borrow();
            try {
                this.L$0 = pool;
                this.L$1 = objBorrow;
                this.label = 1;
                if (webSocketWriter.c((ByteBuffer) objBorrow, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = objBorrow;
            } catch (Throwable th) {
                th = th;
                obj2 = objBorrow;
                pool.recycle(obj2);
                throw th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.L$1;
            pool = (ObjectPool) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                pool.recycle(obj2);
                throw th;
            }
        }
        kotlin.m mVar = kotlin.m.f77947a;
        pool.recycle(obj2);
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
        return ((WebSocketWriter$writeLoopJob$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
