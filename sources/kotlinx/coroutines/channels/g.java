package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class g extends AbstractCoroutine implements Channel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Channel f78542e;

    public g(@NotNull CoroutineContext coroutineContext, @NotNull Channel channel, boolean z10, boolean z11) {
        super(coroutineContext, z10, z11);
        this.f78542e = channel;
    }

    protected final Channel S() {
        return this.f78542e;
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final void cancel(@Nullable CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(g(), null, this);
        }
        cancelInternal(cancellationException);
    }

    @Override // kotlinx.coroutines.JobSupport
    public void cancelInternal(@NotNull Throwable th) {
        CancellationException cancellationException$default = JobSupport.toCancellationException$default(this, th, null, 1, null);
        this.f78542e.cancel(cancellationException$default);
        cancelCoroutine(cancellationException$default);
    }

    public boolean close(@Nullable Throwable th) {
        return this.f78542e.close(th);
    }

    @NotNull
    public final Channel getChannel() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.d getOnReceive() {
        return this.f78542e.getOnReceive();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.d getOnReceiveCatching() {
        return this.f78542e.getOnReceiveCatching();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.d getOnReceiveOrNull() {
        return this.f78542e.getOnReceiveOrNull();
    }

    @NotNull
    public kotlinx.coroutines.selects.f getOnSend() {
        return this.f78542e.getOnSend();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(@NotNull oc.l lVar) {
        this.f78542e.invokeOnClose(lVar);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public boolean isClosedForReceive() {
        return this.f78542e.isClosedForReceive();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
        return this.f78542e.isClosedForSend();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public boolean isEmpty() {
        return this.f78542e.isEmpty();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public ChannelIterator iterator() {
        return this.f78542e.iterator();
    }

    public boolean offer(Object obj) {
        return this.f78542e.offer(obj);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object poll() {
        return this.f78542e.poll();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object receive(@NotNull jc.c<Object> cVar) {
        return this.f78542e.receive(cVar);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU */
    public Object mo8815receiveCatchingJP2dKIU(@NotNull jc.c<? super ChannelResult<Object>> cVar) {
        Object objMo8815receiveCatchingJP2dKIU = this.f78542e.mo8815receiveCatchingJP2dKIU(cVar);
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        return objMo8815receiveCatchingJP2dKIU;
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object receiveOrNull(@NotNull jc.c<Object> cVar) {
        return this.f78542e.receiveOrNull(cVar);
    }

    @Nullable
    public Object send(Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
        return this.f78542e.send(obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* JADX INFO: renamed from: tryReceive-PtdJZtk */
    public Object mo8816tryReceivePtdJZtk() {
        return this.f78542e.mo8816tryReceivePtdJZtk();
    }

    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo8115trySendJP2dKIU(Object obj) {
        return this.f78542e.mo8115trySendJP2dKIU(obj);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public /* synthetic */ void cancel() {
        cancelInternal(new JobCancellationException(g(), null, this));
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final /* synthetic */ boolean cancel(Throwable th) {
        cancelInternal(new JobCancellationException(g(), null, this));
        return true;
    }
}
