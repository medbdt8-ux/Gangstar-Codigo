package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class c extends ChannelFlow {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final oc.p f78831e;

    public /* synthetic */ c(oc.p pVar, CoroutineContext coroutineContext, int i10, BufferOverflow bufferOverflow, int i11, kotlin.jvm.internal.l lVar) {
        this(pVar, (i11 & 2) != 0 ? EmptyCoroutineContext.f77715a : coroutineContext, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? BufferOverflow.f78471a : bufferOverflow);
    }

    static /* synthetic */ Object e(c cVar, ProducerScope producerScope, jc.c cVar2) {
        Object objInvoke = cVar.f78831e.invoke(producerScope, cVar2);
        return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : kotlin.m.f77947a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object c(ProducerScope producerScope, jc.c cVar) {
        return e(this, producerScope, cVar);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow d(CoroutineContext coroutineContext, int i10, BufferOverflow bufferOverflow) {
        return new c(this.f78831e, coroutineContext, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public String toString() {
        return "block[" + this.f78831e + "] -> " + super.toString();
    }

    public c(@NotNull oc.p pVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        super(coroutineContext, i10, bufferOverflow);
        this.f78831e = pVar;
    }
}
