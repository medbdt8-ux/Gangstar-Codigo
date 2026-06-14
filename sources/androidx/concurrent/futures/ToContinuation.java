package androidx.concurrent.futures;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
final class ToContinuation<T> implements Runnable {

    @NotNull
    private final CancellableContinuation continuation;

    @NotNull
    private final k0 futureToObserve;

    public ToContinuation(@NotNull k0 futureToObserve, @NotNull CancellableContinuation continuation) {
        Intrinsics.checkParameterIsNotNull(futureToObserve, "futureToObserve");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        this.futureToObserve = futureToObserve;
        this.continuation = continuation;
    }

    @NotNull
    public final CancellableContinuation getContinuation() {
        return this.continuation;
    }

    @NotNull
    public final k0 getFutureToObserve() {
        return this.futureToObserve;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.futureToObserve.isCancelled()) {
            CancellableContinuation.DefaultImpls.cancel$default(this.continuation, null, 1, null);
            return;
        }
        try {
            CancellableContinuation cancellableContinuation = this.continuation;
            Result.a aVar = Result.f77513a;
            cancellableContinuation.resumeWith(Result.m8231constructorimpl(AbstractResolvableFuture.getUninterruptibly(this.futureToObserve)));
        } catch (ExecutionException e10) {
            CancellableContinuation cancellableContinuation2 = this.continuation;
            Throwable thNonNullCause = ListenableFutureKt.nonNullCause(e10);
            Result.a aVar2 = Result.f77513a;
            cancellableContinuation2.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(thNonNullCause)));
        }
    }
}
