package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class b extends ChannelFlow {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78828g = AtomicIntegerFieldUpdater.newUpdater(b.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReceiveChannel f78829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f78830f;

    public /* synthetic */ b(ReceiveChannel receiveChannel, boolean z10, CoroutineContext coroutineContext, int i10, BufferOverflow bufferOverflow, int i11, kotlin.jvm.internal.l lVar) {
        this(receiveChannel, z10, (i11 & 4) != 0 ? EmptyCoroutineContext.f77715a : coroutineContext, (i11 & 8) != 0 ? -3 : i10, (i11 & 16) != 0 ? BufferOverflow.f78471a : bufferOverflow);
    }

    private final void f() {
        if (this.f78830f && f78828g.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected String a() {
        return "channel=" + this.f78829e;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object c(ProducerScope producerScope, jc.c cVar) {
        Object objA = FlowKt__ChannelsKt.a(new kotlinx.coroutines.flow.internal.k(producerScope), this.f78829e, this.f78830f, cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : kotlin.m.f77947a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.internal.FusibleFlow, kotlinx.coroutines.flow.e
    @Nullable
    public Object collect(@NotNull f fVar, @NotNull jc.c<? super kotlin.m> cVar) {
        if (this.f78841b != -3) {
            Object objCollect = super.collect(fVar, cVar);
            return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
        }
        f();
        Object objA = FlowKt__ChannelsKt.a(fVar, this.f78829e, this.f78830f, cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : kotlin.m.f77947a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow d(CoroutineContext coroutineContext, int i10, BufferOverflow bufferOverflow) {
        return new b(this.f78829e, this.f78830f, coroutineContext, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public e dropChannelOperators() {
        return new b(this.f78829e, this.f78830f, null, 0, null, 28, null);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public ReceiveChannel produceImpl(@NotNull kotlinx.coroutines.s sVar) {
        f();
        return this.f78841b == -3 ? this.f78829e : super.produceImpl(sVar);
    }

    public b(@NotNull ReceiveChannel receiveChannel, boolean z10, @NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        super(coroutineContext, i10, bufferOverflow);
        this.f78829e = receiveChannel;
        this.f78830f = z10;
    }
}
