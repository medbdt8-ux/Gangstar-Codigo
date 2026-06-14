package app.cash.zipline.internal.bridge;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1", f = "flows.kt", i = {}, l = {141}, m = "collect", n = {}, s = {})
final class StateFlowSerializer$toStateFlow$1$collect$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StateFlowSerializer$toStateFlow$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StateFlowSerializer$toStateFlow$1$collect$1(StateFlowSerializer$toStateFlow$1 stateFlowSerializer$toStateFlow$1, jc.c cVar) {
        super(cVar);
        this.this$0 = stateFlowSerializer$toStateFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
