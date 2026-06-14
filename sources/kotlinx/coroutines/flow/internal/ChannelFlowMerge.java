package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelFlowMerge extends ChannelFlow {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlinx.coroutines.flow.e f78843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f78844f;

    public /* synthetic */ ChannelFlowMerge(kotlinx.coroutines.flow.e eVar, int i10, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, int i12, kotlin.jvm.internal.l lVar) {
        this(eVar, i10, (i12 & 4) != 0 ? EmptyCoroutineContext.f77715a : coroutineContext, (i12 & 8) != 0 ? -2 : i11, (i12 & 16) != 0 ? BufferOverflow.f78471a : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected String a() {
        return "concurrency=" + this.f78844f;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object c(ProducerScope producerScope, jc.c cVar) {
        Object objCollect = this.f78843e.collect(new ChannelFlowMerge$collectTo$2((Job) cVar.getContext().get(Job.Q8), SemaphoreKt.Semaphore$default(this.f78844f, 0, 2, null), producerScope, new k(producerScope)), cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow d(CoroutineContext coroutineContext, int i10, BufferOverflow bufferOverflow) {
        return new ChannelFlowMerge(this.f78843e, this.f78844f, coroutineContext, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public ReceiveChannel produceImpl(@NotNull s sVar) {
        return ProduceKt.produce(sVar, this.f78840a, this.f78841b, getCollectToFun$kotlinx_coroutines_core());
    }

    public ChannelFlowMerge(@NotNull kotlinx.coroutines.flow.e eVar, int i10, @NotNull CoroutineContext coroutineContext, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(coroutineContext, i11, bufferOverflow);
        this.f78843e = eVar;
        this.f78844f = i10;
    }
}
