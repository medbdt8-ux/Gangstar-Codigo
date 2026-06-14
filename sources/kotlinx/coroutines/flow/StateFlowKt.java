package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StateFlowKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78821a = new kotlinx.coroutines.internal.u("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78822b = new kotlinx.coroutines.internal.u("PENDING");

    @NotNull
    public static final <T> m MutableStateFlow(T t10) {
        if (t10 == null) {
            t10 = (T) kotlinx.coroutines.flow.internal.h.f78882a;
        }
        return new StateFlowImpl(t10);
    }

    @NotNull
    public static final <T> e fuseStateFlow(@NotNull u uVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || bufferOverflow != BufferOverflow.f78472b) ? SharedFlowKt.fuseSharedFlow(uVar, coroutineContext, i10, bufferOverflow) : uVar;
    }

    public static final <T> T getAndUpdate(@NotNull m mVar, @NotNull oc.l lVar) {
        T t10;
        do {
            t10 = (T) mVar.getValue();
        } while (!mVar.compareAndSet(t10, lVar.invoke(t10)));
        return t10;
    }

    public static final <T> void update(@NotNull m mVar, @NotNull oc.l lVar) {
        Object value;
        do {
            value = mVar.getValue();
        } while (!mVar.compareAndSet(value, lVar.invoke(value)));
    }

    public static final <T> T updateAndGet(@NotNull m mVar, @NotNull oc.l lVar) {
        Object value;
        T t10;
        do {
            value = mVar.getValue();
            t10 = (T) lVar.invoke(value);
        } while (!mVar.compareAndSet(value, t10));
        return t10;
    }
}
