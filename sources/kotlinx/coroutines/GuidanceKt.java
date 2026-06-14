package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class GuidanceKt {
    @NotNull
    public static final <T> Deferred async(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull oc.p pVar) {
        throw new UnsupportedOperationException("Should never be called, was introduced to help with incomplete code");
    }

    public static /* synthetic */ Deferred async$default(CoroutineContext coroutineContext, CoroutineStart coroutineStart, oc.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.f78395a;
        }
        return async(coroutineContext, coroutineStart, pVar);
    }

    @NotNull
    public static final Job launch(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull oc.p pVar) {
        throw new UnsupportedOperationException("Should never be called, was introduced to help with incomplete code");
    }

    public static /* synthetic */ Job launch$default(CoroutineContext coroutineContext, CoroutineStart coroutineStart, oc.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.f78395a;
        }
        return launch(coroutineContext, coroutineStart, pVar);
    }
}
