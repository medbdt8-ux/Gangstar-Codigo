package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.bridge.InboundService$callSuspending$deferred$1", f = "InboundService.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
final class InboundService$callSuspending$deferred$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ d0 $function;
    final /* synthetic */ k $internalCall;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InboundService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InboundService$callSuspending$deferred$1(k kVar, d0 d0Var, InboundService inboundService, jc.c cVar) {
        super(2, cVar);
        this.$internalCall = kVar;
        this.$function = d0Var;
        this.this$0 = inboundService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        InboundService$callSuspending$deferred$1 inboundService$callSuspending$deferred$1 = new InboundService$callSuspending$deferred$1(this.$internalCall, this.$function, this.this$0, cVar);
        inboundService$callSuspending$deferred$1.L$0 = obj;
        return inboundService$callSuspending$deferred$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8231constructorimpl;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List<?> args = this.$internalCall.getArgs();
                d0 d0Var = this.$function;
                InboundService inboundService = this.this$0;
                Result.a aVar = Result.f77513a;
                ZiplineService service$zipline_release = inboundService.getService$zipline_release();
                this.label = 1;
                obj = d0Var.callSuspending(service$zipline_release, args, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM8231constructorimpl = Result.m8231constructorimpl(obj);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8230boximpl(objM8231constructorimpl);
    }

    @Override // oc.p
    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super Result<? extends Object>> cVar) {
        return ((InboundService$callSuspending$deferred$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
