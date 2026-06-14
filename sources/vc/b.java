package vc;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.LimitedDispatcherKt;
import kotlinx.coroutines.scheduling.TasksKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f82987k = new b();

    private b() {
        super(TasksKt.f79044c, TasksKt.f79045d, TasksKt.f79046e, TasksKt.f79042a);
    }

    @Override // vc.e, kotlinx.coroutines.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i10, @Nullable String str) {
        LimitedDispatcherKt.checkParallelism(i10);
        return i10 >= TasksKt.f79044c ? LimitedDispatcherKt.namedOrThis(this, str) : super.limitedParallelism(i10, str);
    }

    public final void shutdown$kotlinx_coroutines_core() {
        super.close();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return "Dispatchers.Default";
    }
}
