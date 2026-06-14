package ca;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.CoroutineContext;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c implements Runnable, io.bidmachine.util.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f5118a = new AtomicBoolean(false);

    @Override // io.bidmachine.util.b
    public boolean isCanceled() {
        return this.f5118a.get();
    }

    @Nullable
    public final Object runSuspend(@NotNull CoroutineContext coroutineContext, @NotNull jc.c<? super m> cVar) {
        if (isCanceled()) {
            return m.f77947a;
        }
        Object objRunTask = runTask(coroutineContext, cVar);
        return objRunTask == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objRunTask : m.f77947a;
    }

    @Nullable
    public abstract Object runTask(@NotNull CoroutineContext coroutineContext, @NotNull jc.c<? super m> cVar);

    @Override // io.bidmachine.util.b
    public void setCancel(boolean z10) {
        this.f5118a.set(z10);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
