package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__ContextKt {
    private static final void a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(Job.Q8) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }

    @NotNull
    public static final <T> e buffer(@NotNull e eVar, int i10, @NotNull BufferOverflow bufferOverflow) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && bufferOverflow != BufferOverflow.f78471a) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            bufferOverflow = BufferOverflow.f78472b;
            i10 = 0;
        }
        int i11 = i10;
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if (eVar instanceof FusibleFlow) {
            return FusibleFlow.DefaultImpls.fuse$default((FusibleFlow) eVar, null, i11, bufferOverflow2, 1, null);
        }
        return new kotlinx.coroutines.flow.internal.c(eVar, null, i11, bufferOverflow2, 2, null);
    }

    public static /* synthetic */ e buffer$default(e eVar, int i10, BufferOverflow bufferOverflow, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            bufferOverflow = BufferOverflow.f78471a;
        }
        return FlowKt.buffer(eVar, i10, bufferOverflow);
    }

    @NotNull
    public static final <T> e cancellable(@NotNull e eVar) {
        return eVar instanceof a ? eVar : new CancellableFlowImpl(eVar);
    }

    @NotNull
    public static final <T> e conflate(@NotNull e eVar) {
        return buffer$default(eVar, -1, null, 2, null);
    }

    @NotNull
    public static final <T> e flowOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        a(coroutineContext);
        if (Intrinsics.areEqual(coroutineContext, EmptyCoroutineContext.f77715a)) {
            return eVar;
        }
        if (eVar instanceof FusibleFlow) {
            return FusibleFlow.DefaultImpls.fuse$default((FusibleFlow) eVar, coroutineContext, 0, null, 6, null);
        }
        return new kotlinx.coroutines.flow.internal.c(eVar, coroutineContext, 0, null, 12, null);
    }

    public static /* synthetic */ e buffer$default(e eVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        return buffer(eVar, i10);
    }

    public static final /* synthetic */ e buffer(e eVar, int i10) {
        return buffer$default(eVar, i10, null, 2, null);
    }
}
