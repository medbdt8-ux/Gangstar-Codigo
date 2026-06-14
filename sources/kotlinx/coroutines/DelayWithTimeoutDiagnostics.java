package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Delay;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface DelayWithTimeoutDiagnostics extends Delay {

    public static final class DefaultImpls {
        @Nullable
        public static Object delay(@NotNull DelayWithTimeoutDiagnostics delayWithTimeoutDiagnostics, long j10, @NotNull jc.c<? super kotlin.m> cVar) {
            Object objDelay = Delay.DefaultImpls.delay(delayWithTimeoutDiagnostics, j10, cVar);
            return objDelay == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objDelay : kotlin.m.f77947a;
        }

        @NotNull
        public static z invokeOnTimeout(@NotNull DelayWithTimeoutDiagnostics delayWithTimeoutDiagnostics, long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
            return Delay.DefaultImpls.invokeOnTimeout(delayWithTimeoutDiagnostics, j10, runnable, coroutineContext);
        }
    }
}
