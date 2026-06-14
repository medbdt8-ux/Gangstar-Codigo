package androidx.work.impl;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class ToContinuation<T> implements Runnable {

    @NotNull
    private final CancellableContinuation continuation;

    @NotNull
    private final k0 futureToObserve;

    public ToContinuation(@NotNull k0 futureToObserve, @NotNull CancellableContinuation continuation) {
        Intrinsics.checkNotNullParameter(futureToObserve, "futureToObserve");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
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
            cancellableContinuation.resumeWith(Result.m8231constructorimpl(WorkerWrapperKt.getUninterruptibly(this.futureToObserve)));
        } catch (ExecutionException e10) {
            CancellableContinuation cancellableContinuation2 = this.continuation;
            Result.a aVar2 = Result.f77513a;
            cancellableContinuation2.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(WorkerWrapperKt.nonNullCause(e10))));
        }
    }
}
