package tc;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e extends r0 implements Delay {
    public /* synthetic */ e(l lVar) {
        this();
    }

    @Override // kotlinx.coroutines.Delay
    @Nullable
    public Object delay(long j10, @NotNull jc.c<? super m> cVar) {
        return Delay.DefaultImpls.delay(this, j10, cVar);
    }

    @Override // kotlinx.coroutines.r0
    @NotNull
    public abstract e getImmediate();

    @NotNull
    public z invokeOnTimeout(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return Delay.DefaultImpls.invokeOnTimeout(this, j10, runnable, coroutineContext);
    }

    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public abstract /* synthetic */ void mo8875scheduleResumeAfterDelay(long j10, @NotNull CancellableContinuation cancellableContinuation);

    private e() {
    }
}
