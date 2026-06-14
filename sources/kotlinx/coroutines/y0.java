package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineDispatcher f79153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CancellableContinuation f79154b;

    public y0(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull CancellableContinuation cancellableContinuation) {
        this.f79153a = coroutineDispatcher;
        this.f79154b = cancellableContinuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f79154b.resumeUndispatched(this.f79153a, kotlin.m.f77947a);
    }
}
