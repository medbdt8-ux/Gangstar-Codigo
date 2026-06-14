package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final kotlinx.coroutines.flow.e f78849e;

    public ChannelFlowOperator(@NotNull kotlinx.coroutines.flow.e eVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        super(coroutineContext, i10, bufferOverflow);
        this.f78849e = eVar;
    }

    static /* synthetic */ Object e(ChannelFlowOperator channelFlowOperator, kotlinx.coroutines.flow.f fVar, jc.c cVar) {
        if (channelFlowOperator.f78841b == -3) {
            CoroutineContext context = cVar.getContext();
            CoroutineContext coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(context, channelFlowOperator.f78840a);
            if (Intrinsics.areEqual(coroutineContextNewCoroutineContext, context)) {
                Object objH = channelFlowOperator.h(fVar, cVar);
                return objH == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objH : kotlin.m.f77947a;
            }
            ContinuationInterceptor.a aVar = ContinuationInterceptor.O8;
            if (Intrinsics.areEqual(coroutineContextNewCoroutineContext.get(aVar), context.get(aVar))) {
                Object objG = channelFlowOperator.g(fVar, coroutineContextNewCoroutineContext, cVar);
                return objG == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objG : kotlin.m.f77947a;
            }
        }
        Object objCollect = super.collect(fVar, cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }

    static /* synthetic */ Object f(ChannelFlowOperator channelFlowOperator, ProducerScope producerScope, jc.c cVar) {
        Object objH = channelFlowOperator.h(new k(producerScope), cVar);
        return objH == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objH : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g(kotlinx.coroutines.flow.f fVar, CoroutineContext coroutineContext, jc.c cVar) {
        return ChannelFlowKt.withContextUndispatched$default(coroutineContext, ChannelFlowKt.a(fVar, cVar.getContext()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), cVar, 4, null);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object c(ProducerScope producerScope, jc.c cVar) {
        return f(this, producerScope, cVar);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.internal.FusibleFlow, kotlinx.coroutines.flow.e
    @Nullable
    public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return e(this, fVar, cVar);
    }

    protected abstract Object h(kotlinx.coroutines.flow.f fVar, jc.c cVar);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public String toString() {
        return this.f78849e + " -> " + super.toString();
    }
}
