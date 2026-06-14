package kotlinx.coroutines.channels;

import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class m extends BufferedChannel {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f78548n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final BufferOverflow f78549o;

    public /* synthetic */ m(int i10, BufferOverflow bufferOverflow, oc.l lVar, int i11, kotlin.jvm.internal.l lVar2) {
        this(i10, bufferOverflow, (i11 & 4) != 0 ? null : lVar);
    }

    static /* synthetic */ Object M0(m mVar, Object obj, jc.c cVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        Object objP0 = mVar.P0(obj, true);
        if (!(objP0 instanceof ChannelResult.a)) {
            return kotlin.m.f77947a;
        }
        ChannelResult.m8828exceptionOrNullimpl(objP0);
        oc.l lVar = mVar.f78486b;
        if (lVar == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(lVar, obj, null, 2, null)) == null) {
            throw mVar.C();
        }
        kotlin.c.addSuppressed(undeliveredElementExceptionCallUndeliveredElementCatchingException$default, mVar.C());
        throw undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
    }

    static /* synthetic */ Object N0(m mVar, Object obj, jc.c cVar) {
        Object objP0 = mVar.P0(obj, true);
        if (objP0 instanceof ChannelResult.c) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }

    private final Object O0(Object obj, boolean z10) {
        oc.l lVar;
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        Object objMo8115trySendJP2dKIU = super.mo8115trySendJP2dKIU(obj);
        if (ChannelResult.m8834isSuccessimpl(objMo8115trySendJP2dKIU) || ChannelResult.m8832isClosedimpl(objMo8115trySendJP2dKIU)) {
            return objMo8115trySendJP2dKIU;
        }
        if (!z10 || (lVar = this.f78486b) == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(lVar, obj, null, 2, null)) == null) {
            return ChannelResult.f78523b.m8839successJP2dKIU(kotlin.m.f77947a);
        }
        throw undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
    }

    private final Object P0(Object obj, boolean z10) {
        return this.f78549o == BufferOverflow.f78473c ? O0(obj, z10) : D0(obj);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected boolean N() {
        return this.f78549o == BufferOverflow.f78472b;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected void s0(kotlinx.coroutines.selects.i iVar, Object obj) {
        Object objMo8115trySendJP2dKIU = mo8115trySendJP2dKIU(obj);
        if (!(objMo8115trySendJP2dKIU instanceof ChannelResult.c)) {
            iVar.selectInRegistrationPhase(kotlin.m.f77947a);
        } else {
            if (!(objMo8115trySendJP2dKIU instanceof ChannelResult.a)) {
                throw new IllegalStateException("unreachable");
            }
            ChannelResult.m8828exceptionOrNullimpl(objMo8115trySendJP2dKIU);
            iVar.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @Nullable
    public Object send(Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
        return M0(this, obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    @Nullable
    public Object sendBroadcast$kotlinx_coroutines_core(Object obj, @NotNull jc.c<? super Boolean> cVar) {
        return N0(this, obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo8115trySendJP2dKIU(Object obj) {
        return P0(obj, false);
    }

    public m(int i10, @NotNull BufferOverflow bufferOverflow, @Nullable oc.l lVar) {
        super(i10, lVar);
        this.f78548n = i10;
        this.f78549o = bufferOverflow;
        if (bufferOverflow == BufferOverflow.f78471a) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }
}
