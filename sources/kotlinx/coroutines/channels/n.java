package kotlinx.coroutines.channels;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.intrinsics.CancellableKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class n extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jc.c f78550f;

    public n(@NotNull CoroutineContext coroutineContext, @NotNull BroadcastChannel broadcastChannel, @NotNull oc.p pVar) {
        super(coroutineContext, broadcastChannel, false);
        this.f78550f = kotlin.coroutines.intrinsics.a.createCoroutineUnintercepted(pVar, this, this);
    }

    @Override // kotlinx.coroutines.JobSupport
    protected void E() throws Throwable {
        CancellableKt.startCoroutineCancellable((jc.c<? super kotlin.m>) this.f78550f, this);
    }

    @Override // kotlinx.coroutines.channels.b, kotlinx.coroutines.channels.BroadcastChannel
    @NotNull
    public ReceiveChannel openSubscription() {
        ReceiveChannel receiveChannelOpenSubscription = S().openSubscription();
        start();
        return receiveChannelOpenSubscription;
    }
}
