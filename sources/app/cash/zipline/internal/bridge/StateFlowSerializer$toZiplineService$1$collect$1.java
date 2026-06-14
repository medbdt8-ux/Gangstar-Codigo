package app.cash.zipline.internal.bridge;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1", f = "flows.kt", i = {0}, l = {Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE}, m = "collect", n = {"collector"}, s = {"L$0"})
final class StateFlowSerializer$toZiplineService$1$collect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StateFlowSerializer$toZiplineService$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StateFlowSerializer$toZiplineService$1$collect$1(StateFlowSerializer$toZiplineService$1 stateFlowSerializer$toZiplineService$1, jc.c cVar) {
        super(cVar);
        this.this$0 = stateFlowSerializer$toZiplineService$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
