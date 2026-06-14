package app.cash.zipline.internal;

import app.cash.zipline.internal.CoroutineEventLoop;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.CoroutineEventLoop$DelayedJob$run$1", f = "CoroutineEventLoop.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
final class CoroutineEventLoop$DelayedJob$run$1 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ CoroutineEventLoop.DelayedJob this$0;
    final /* synthetic */ CoroutineEventLoop this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutineEventLoop$DelayedJob$run$1(CoroutineEventLoop.DelayedJob delayedJob, CoroutineEventLoop coroutineEventLoop, jc.c cVar) {
        super(2, cVar);
        this.this$0 = delayedJob;
        this.this$1 = coroutineEventLoop;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<m> create(Object obj, jc.c<?> cVar) {
        return new CoroutineEventLoop$DelayedJob$run$1(this.this$0, this.this$1, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long delayMillis = this.this$0.getDelayMillis();
            this.label = 1;
            if (DelayKt.delay(delayMillis, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CoroutineScopeKt.ensureActive(this.this$1.f4687b);
        this.this$1.f4688c.runJob(this.this$0.getTimeoutId());
        this.this$1.f4689d.remove(Boxing.boxInt(this.this$0.getTimeoutId()));
        return m.f77947a;
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super m> cVar) {
        return ((CoroutineEventLoop$DelayedJob$run$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
