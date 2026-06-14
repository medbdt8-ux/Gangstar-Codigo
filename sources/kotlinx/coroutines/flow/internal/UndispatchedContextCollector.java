package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class UndispatchedContextCollector implements kotlinx.coroutines.flow.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f78873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f78874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f78875c;

    public UndispatchedContextCollector(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull CoroutineContext coroutineContext) {
        this.f78873a = coroutineContext;
        this.f78874b = ThreadContextKt.threadContextElements(coroutineContext);
        this.f78875c = new UndispatchedContextCollector$emitRef$1(fVar, null);
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object emit(Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objWithContextUndispatched = ChannelFlowKt.withContextUndispatched(this.f78873a, obj, this.f78874b, this.f78875c, cVar);
        return objWithContextUndispatched == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContextUndispatched : kotlin.m.f77947a;
    }
}
