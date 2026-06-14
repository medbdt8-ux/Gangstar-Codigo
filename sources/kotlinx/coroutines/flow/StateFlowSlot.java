package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.Concurrent_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class StateFlowSlot extends kotlinx.coroutines.flow.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f78823a = new AtomicReference(null);

    @Nullable
    public final Object awaitPending(@NotNull jc.c<? super kotlin.m> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        if (!androidx.compose.animation.core.a.a(this.f78823a, StateFlowKt.f78821a, cancellableContinuationImpl)) {
            Result.a aVar = Result.f77513a;
            cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : kotlin.m.f77947a;
    }

    public final void makePending() {
        AtomicReference atomicReference = this.f78823a;
        while (true) {
            Object value = Concurrent_commonKt.getValue(atomicReference);
            if (value == null || value == StateFlowKt.f78822b) {
                return;
            }
            if (value == StateFlowKt.f78821a) {
                if (androidx.compose.animation.core.a.a(this.f78823a, value, StateFlowKt.f78822b)) {
                    return;
                }
            } else if (androidx.compose.animation.core.a.a(this.f78823a, value, StateFlowKt.f78821a)) {
                Result.a aVar = Result.f77513a;
                ((CancellableContinuationImpl) value).resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
                return;
            }
        }
    }

    public final boolean takePending() {
        Object andSet = this.f78823a.getAndSet(StateFlowKt.f78821a);
        Intrinsics.checkNotNull(andSet);
        return andSet == StateFlowKt.f78822b;
    }

    @Override // kotlinx.coroutines.flow.internal.b
    public boolean allocateLocked(@NotNull StateFlowImpl stateFlowImpl) {
        if (Concurrent_commonKt.getValue(this.f78823a) != null) {
            return false;
        }
        Concurrent_commonKt.setValue(this.f78823a, StateFlowKt.f78821a);
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.b
    @NotNull
    public jc.c<kotlin.m>[] freeLocked(@NotNull StateFlowImpl stateFlowImpl) {
        Concurrent_commonKt.setValue(this.f78823a, null);
        return kotlinx.coroutines.flow.internal.a.f78876a;
    }
}
