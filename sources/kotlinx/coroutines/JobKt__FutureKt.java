package kotlinx.coroutines;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class JobKt__FutureKt {
    public static final void cancelFutureOnCancellation(@NotNull CancellableContinuation cancellableContinuation, @NotNull Future<?> future) {
        CancellableContinuationKt.invokeOnCancellation(cancellableContinuation, new v0(future));
    }
}
