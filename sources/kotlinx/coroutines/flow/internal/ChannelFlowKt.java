package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.internal.ThreadContextKt;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelFlowKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.coroutines.flow.f a(kotlinx.coroutines.flow.f fVar, CoroutineContext coroutineContext) {
        return ((fVar instanceof k) || (fVar instanceof g)) ? fVar : new UndispatchedContextCollector(fVar, coroutineContext);
    }

    @NotNull
    public static final <T> ChannelFlow asChannelFlow(@NotNull kotlinx.coroutines.flow.e eVar) {
        ChannelFlow channelFlow = eVar instanceof ChannelFlow ? (ChannelFlow) eVar : null;
        if (channelFlow == null) {
            return new c(eVar, null, 0, null, 14, null);
        }
        return channelFlow;
    }

    @Nullable
    public static final <T, V> Object withContextUndispatched(@NotNull CoroutineContext coroutineContext, V v10, @NotNull Object obj, @NotNull p pVar, @NotNull jc.c<? super T> cVar) {
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(coroutineContext, obj);
        try {
            l lVar = new l(cVar, coroutineContext);
            Object objWrapWithContinuationImpl = !(pVar instanceof BaseContinuationImpl) ? kotlin.coroutines.intrinsics.a.wrapWithContinuationImpl(pVar, v10, lVar) : ((p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(v10, lVar);
            ThreadContextKt.restoreThreadContext(coroutineContext, objUpdateThreadContext);
            if (objWrapWithContinuationImpl == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return objWrapWithContinuationImpl;
        } catch (Throwable th) {
            ThreadContextKt.restoreThreadContext(coroutineContext, objUpdateThreadContext);
            throw th;
        }
    }

    public static /* synthetic */ Object withContextUndispatched$default(CoroutineContext coroutineContext, Object obj, Object obj2, p pVar, jc.c cVar, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = ThreadContextKt.threadContextElements(coroutineContext);
        }
        return withContextUndispatched(coroutineContext, obj, obj2, pVar, cVar);
    }
}
