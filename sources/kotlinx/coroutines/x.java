package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class x implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineDispatcher f79150a;

    public x(@NotNull CoroutineDispatcher coroutineDispatcher) {
        this.f79150a = coroutineDispatcher;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable runnable) throws DispatchException {
        CoroutineDispatcher coroutineDispatcher = this.f79150a;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f77715a;
        if (DispatchedContinuationKt.safeIsDispatchNeeded(coroutineDispatcher, emptyCoroutineContext)) {
            DispatchedContinuationKt.safeDispatch(this.f79150a, emptyCoroutineContext, runnable);
        } else {
            runnable.run();
        }
    }

    @NotNull
    public String toString() {
        return this.f79150a.toString();
    }
}
