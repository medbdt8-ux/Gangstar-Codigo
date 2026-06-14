package kotlinx.coroutines;

import kotlinx.coroutines.internal.LimitedDispatcherKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class EventLoop extends CoroutineDispatcher {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f78410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f78411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private kotlin.collections.m f78412g;

    private final long a(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void decrementUseCount$default(EventLoop eventLoop, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        eventLoop.decrementUseCount(z10);
    }

    public static /* synthetic */ void incrementUseCount$default(EventLoop eventLoop, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        eventLoop.incrementUseCount(z10);
    }

    protected long d() {
        kotlin.collections.m mVar = this.f78412g;
        return (mVar == null || mVar.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void decrementUseCount(boolean z10) {
        long jA = this.f78410e - a(z10);
        this.f78410e = jA;
        if (jA <= 0 && this.f78411f) {
            shutdown();
        }
    }

    public final void dispatchUnconfined(@NotNull w wVar) {
        kotlin.collections.m mVar = this.f78412g;
        if (mVar == null) {
            mVar = new kotlin.collections.m();
            this.f78412g = mVar;
        }
        mVar.addLast(wVar);
    }

    public final void incrementUseCount(boolean z10) {
        this.f78410e += a(z10);
        if (z10) {
            return;
        }
        this.f78411f = true;
    }

    public final boolean isActive() {
        return this.f78410e > 0;
    }

    public final boolean isUnconfinedLoopActive() {
        return this.f78410e >= a(true);
    }

    public final boolean isUnconfinedQueueEmpty() {
        kotlin.collections.m mVar = this.f78412g;
        if (mVar != null) {
            return mVar.isEmpty();
        }
        return true;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public final CoroutineDispatcher limitedParallelism(int i10, @Nullable String str) {
        LimitedDispatcherKt.checkParallelism(i10);
        return LimitedDispatcherKt.namedOrThis(this, str);
    }

    public long processNextEvent() {
        return !processUnconfinedEvent() ? Long.MAX_VALUE : 0L;
    }

    public final boolean processUnconfinedEvent() {
        w wVar;
        kotlin.collections.m mVar = this.f78412g;
        if (mVar == null || (wVar = (w) mVar.removeFirstOrNull()) == null) {
            return false;
        }
        wVar.run();
        return true;
    }

    public boolean shouldBeProcessedFromContext() {
        return false;
    }

    public void shutdown() {
    }
}
