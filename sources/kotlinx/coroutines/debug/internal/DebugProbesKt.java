package kotlinx.coroutines.debug.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DebugProbesKt {
    @NotNull
    public static final <T> jc.c<T> probeCoroutineCreated(@NotNull jc.c<? super T> cVar) {
        return DebugProbesImpl.f78586a.probeCoroutineCreated$kotlinx_coroutines_core(cVar);
    }

    public static final void probeCoroutineResumed(@NotNull jc.c<?> cVar) {
        DebugProbesImpl.f78586a.probeCoroutineResumed$kotlinx_coroutines_core(cVar);
    }

    public static final void probeCoroutineSuspended(@NotNull jc.c<?> cVar) {
        DebugProbesImpl.f78586a.probeCoroutineSuspended$kotlinx_coroutines_core(cVar);
    }
}
