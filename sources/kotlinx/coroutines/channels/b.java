package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class b extends AbstractCoroutine implements ProducerScope, BroadcastChannel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastChannel f78534e;

    public b(@NotNull CoroutineContext coroutineContext, @NotNull BroadcastChannel broadcastChannel, boolean z10) {
        super(coroutineContext, false, z10);
        this.f78534e = broadcastChannel;
        s((Job) coroutineContext.get(Job.Q8));
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    protected void R(Throwable th, boolean z10) {
        if (this.f78534e.close(th) || z10) {
            return;
        }
        CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), th);
    }

    protected final BroadcastChannel S() {
        return this.f78534e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.AbstractCoroutine
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void onCompleted(kotlin.m mVar) {
        SendChannel.DefaultImpls.close$default(this.f78534e, null, 1, null);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final /* synthetic */ boolean cancel(Throwable th) {
        if (th == null) {
            th = new JobCancellationException(g(), null, this);
        }
        cancelInternal(th);
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void cancelInternal(@NotNull Throwable th) {
        CancellationException cancellationException$default = JobSupport.toCancellationException$default(this, th, null, 1, null);
        this.f78534e.cancel(cancellationException$default);
        cancelCoroutine(cancellationException$default);
    }

    @Override // kotlinx.coroutines.channels.ProducerScope, kotlinx.coroutines.channels.SendChannel
    public boolean close(@Nullable Throwable th) {
        boolean zClose = this.f78534e.close(th);
        start();
        return zClose;
    }

    @Override // kotlinx.coroutines.channels.ProducerScope
    @NotNull
    public SendChannel getChannel() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.ProducerScope, kotlinx.coroutines.channels.SendChannel
    @NotNull
    public kotlinx.coroutines.selects.f getOnSend() {
        return this.f78534e.getOnSend();
    }

    @Override // kotlinx.coroutines.channels.ProducerScope, kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(@NotNull oc.l lVar) {
        this.f78534e.invokeOnClose(lVar);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine, kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job, kotlinx.coroutines.ChildJob, kotlinx.coroutines.ParentJob
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.channels.ProducerScope, kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
        return this.f78534e.isClosedForSend();
    }

    @Override // kotlinx.coroutines.channels.ProducerScope, kotlinx.coroutines.channels.SendChannel
    public boolean offer(Object obj) {
        return this.f78534e.offer(obj);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    @NotNull
    public ReceiveChannel openSubscription() {
        return this.f78534e.openSubscription();
    }

    @Override // kotlinx.coroutines.channels.ProducerScope, kotlinx.coroutines.channels.SendChannel
    @Nullable
    public Object send(Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
        return this.f78534e.send(obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.ProducerScope, kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo8115trySendJP2dKIU(Object obj) {
        return this.f78534e.mo8115trySendJP2dKIU(obj);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public final void cancel(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(g(), null, this);
        }
        cancelInternal(cancellationException);
    }
}
