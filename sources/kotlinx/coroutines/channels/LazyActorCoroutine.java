package kotlinx.coroutines.channels;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.intrinsics.CancellableKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class LazyActorCoroutine<E> extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private jc.c f78527f;

    public LazyActorCoroutine(@NotNull CoroutineContext coroutineContext, @NotNull Channel channel, @NotNull oc.p pVar) {
        super(coroutineContext, channel, false);
        this.f78527f = kotlin.coroutines.intrinsics.a.createCoroutineUnintercepted(pVar, this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(kotlinx.coroutines.selects.i iVar, Object obj) throws Throwable {
        E();
        super.getOnSend().getRegFunc().invoke(this, iVar, obj);
    }

    public static /* synthetic */ void getOnSend$annotations() {
    }

    @Override // kotlinx.coroutines.JobSupport
    protected void E() throws Throwable {
        CancellableKt.startCoroutineCancellable((jc.c<? super kotlin.m>) this.f78527f, this);
    }

    @Override // kotlinx.coroutines.channels.g, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public boolean close(@Nullable Throwable th) {
        boolean zClose = super.close(th);
        start();
        return zClose;
    }

    @Override // kotlinx.coroutines.channels.g, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @NotNull
    public kotlinx.coroutines.selects.f getOnSend() {
        LazyActorCoroutine$onSend$1 lazyActorCoroutine$onSend$1 = LazyActorCoroutine$onSend$1.f78528e;
        Intrinsics.checkNotNull(lazyActorCoroutine$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new kotlinx.coroutines.selects.g(this, (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(lazyActorCoroutine$onSend$1, 3), super.getOnSend().getProcessResFunc(), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.g, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public boolean offer(E e10) {
        start();
        return super.offer(e10);
    }

    @Override // kotlinx.coroutines.channels.g, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @Nullable
    public Object send(E e10, @NotNull jc.c<? super kotlin.m> cVar) {
        start();
        Object objSend = super.send(e10, cVar);
        return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
    }

    @Override // kotlinx.coroutines.channels.g, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo8115trySendJP2dKIU(E e10) {
        start();
        return super.mo8115trySendJP2dKIU(e10);
    }
}
