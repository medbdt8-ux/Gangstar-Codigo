package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ExecutorsKt {
    public static /* synthetic */ void CloseableCoroutineDispatcher$annotations() {
    }

    @NotNull
    public static final Executor asExecutor(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Executor executor;
        f0 f0Var = coroutineDispatcher instanceof f0 ? (f0) coroutineDispatcher : null;
        return (f0Var == null || (executor = f0Var.getExecutor()) == null) ? new x(coroutineDispatcher) : executor;
    }

    @NotNull
    public static final f0 from(@NotNull ExecutorService executorService) {
        return new g0(executorService);
    }

    @NotNull
    public static final CoroutineDispatcher from(@NotNull Executor executor) {
        CoroutineDispatcher coroutineDispatcher;
        x xVar = executor instanceof x ? (x) executor : null;
        return (xVar == null || (coroutineDispatcher = xVar.f79150a) == null) ? new g0(executor) : coroutineDispatcher;
    }
}
