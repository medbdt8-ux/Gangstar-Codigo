package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Classes with same name are omitted, all sources:
  Gangstar 4_V9.7.0f.apk:DebugProbesKt.bin
  classes10.dex
 */
/* JADX INFO: loaded from: classes10.dex */
public final class DebugProbesKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> jc.c<T> probeCoroutineCreated(@NotNull jc.c<? super T> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return completion;
    }

    public static final void probeCoroutineResumed(@NotNull jc.c<?> frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    public static final void probeCoroutineSuspended(@NotNull jc.c<?> frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }
}
