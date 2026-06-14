package kotlinx.coroutines.internal;

import kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ProbesSupportKt {
    @NotNull
    public static final <T> jc.c<T> probeCoroutineCreated(@NotNull jc.c<? super T> cVar) {
        return DebugProbesKt.probeCoroutineCreated(cVar);
    }

    public static final <T> void probeCoroutineResumed(@NotNull jc.c<? super T> cVar) {
        DebugProbesKt.probeCoroutineResumed(cVar);
    }
}
