package app.cash.zipline.internal.bridge;

import app.cash.zipline.internal.bridge.FlowZiplineCollector;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$2", f = "flows.kt", i = {}, l = {Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
final class StateFlowSerializer$toStateFlow$1$collect$2 extends SuspendLambda implements oc.p {
    final /* synthetic */ StateFlowZiplineService $this_toStateFlow;
    private /* synthetic */ Object L$0;
    int label;

    public static final class a implements FlowZiplineCollector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProducerScope f4771a;

        a(ProducerScope producerScope) {
            this.f4771a = producerScope;
        }

        @Override // app.cash.zipline.internal.bridge.FlowZiplineCollector, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            FlowZiplineCollector.DefaultImpls.close(this);
        }

        @Override // app.cash.zipline.internal.bridge.FlowZiplineCollector
        public Object emit(Object obj, jc.c<? super kotlin.m> cVar) {
            Object objSend = this.f4771a.send(obj, cVar);
            return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StateFlowSerializer$toStateFlow$1$collect$2(StateFlowZiplineService stateFlowZiplineService, jc.c cVar) {
        super(2, cVar);
        this.$this_toStateFlow = stateFlowZiplineService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        StateFlowSerializer$toStateFlow$1$collect$2 stateFlowSerializer$toStateFlow$1$collect$2 = new StateFlowSerializer$toStateFlow$1$collect$2(this.$this_toStateFlow, cVar);
        stateFlowSerializer$toStateFlow$1$collect$2.L$0 = obj;
        return stateFlowSerializer$toStateFlow$1$collect$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            StateFlowZiplineService stateFlowZiplineService = this.$this_toStateFlow;
            a aVar = new a(producerScope);
            this.label = 1;
            if (stateFlowZiplineService.collect(aVar, this) == coroutine_suspended) {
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
    public final Object invoke(ProducerScope producerScope, jc.c<? super kotlin.m> cVar) {
        return ((StateFlowSerializer$toStateFlow$1$collect$2) create(producerScope, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
