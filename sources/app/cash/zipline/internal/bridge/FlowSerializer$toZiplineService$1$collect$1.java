package app.cash.zipline.internal.bridge;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1", f = "flows.kt", i = {0}, l = {64}, m = "collect", n = {"collector"}, s = {"L$0"})
final class FlowSerializer$toZiplineService$1$collect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowSerializer$toZiplineService$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowSerializer$toZiplineService$1$collect$1(FlowSerializer$toZiplineService$1 flowSerializer$toZiplineService$1, jc.c cVar) {
        super(cVar);
        this.this$0 = flowSerializer$toZiplineService$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
