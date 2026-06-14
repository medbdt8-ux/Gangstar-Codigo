package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements BroadcastChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastChannelImpl f78547a;

    private l(BroadcastChannelImpl broadcastChannelImpl) {
        this.f78547a = broadcastChannelImpl;
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    public void cancel(@Nullable CancellationException cancellationException) {
        this.f78547a.cancel(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel, kotlinx.coroutines.channels.SendChannel
    public boolean close(@Nullable Throwable th) {
        return this.f78547a.close(th);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel, kotlinx.coroutines.channels.SendChannel
    @NotNull
    public kotlinx.coroutines.selects.f getOnSend() {
        return this.f78547a.getOnSend();
    }

    public final Object getValue() {
        return this.f78547a.getValue();
    }

    @Nullable
    public final Object getValueOrNull() {
        return this.f78547a.getValueOrNull();
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel, kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(@NotNull oc.l lVar) {
        this.f78547a.invokeOnClose(lVar);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel, kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
        return this.f78547a.isClosedForSend();
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel, kotlinx.coroutines.channels.SendChannel
    public boolean offer(Object obj) {
        return this.f78547a.offer(obj);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    @NotNull
    public ReceiveChannel openSubscription() {
        return this.f78547a.openSubscription();
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel, kotlinx.coroutines.channels.SendChannel
    @Nullable
    public Object send(Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
        return this.f78547a.send(obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel, kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo8115trySendJP2dKIU(Object obj) {
        return this.f78547a.mo8115trySendJP2dKIU(obj);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    public /* synthetic */ boolean cancel(Throwable th) {
        return this.f78547a.cancel(th);
    }

    public l() {
        this(new BroadcastChannelImpl(-1));
    }

    public l(Object obj) {
        this();
        mo8115trySendJP2dKIU(obj);
    }
}
