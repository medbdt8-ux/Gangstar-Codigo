package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class c extends AbstractCoroutine {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Thread f78458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EventLoop f78459f;

    public c(@NotNull CoroutineContext coroutineContext, @NotNull Thread thread, @Nullable EventLoop eventLoop) {
        super(coroutineContext, true, true);
        this.f78458e = thread;
        this.f78459f = eventLoop;
    }

    @Override // kotlinx.coroutines.JobSupport
    protected void b(Object obj) {
        if (Intrinsics.areEqual(Thread.currentThread(), this.f78458e)) {
            return;
        }
        Thread thread = this.f78458e;
        a aVar = AbstractTimeSourceKt.f78370a;
        if (aVar != null) {
            aVar.unpark(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }

    public final Object joinBlocking() throws Throwable {
        a aVar = AbstractTimeSourceKt.f78370a;
        if (aVar != null) {
            aVar.registerTimeLoopThread();
        }
        try {
            EventLoop eventLoop = this.f78459f;
            if (eventLoop != null) {
                EventLoop.incrementUseCount$default(eventLoop, false, 1, null);
            }
            while (true) {
                try {
                    EventLoop eventLoop2 = this.f78459f;
                    long jProcessNextEvent = eventLoop2 != null ? eventLoop2.processNextEvent() : Long.MAX_VALUE;
                    if (isCompleted()) {
                        break;
                    }
                    a aVar2 = AbstractTimeSourceKt.f78370a;
                    if (aVar2 != null) {
                        aVar2.parkNanos(this, jProcessNextEvent);
                    } else {
                        LockSupport.parkNanos(this, jProcessNextEvent);
                    }
                    if (Thread.interrupted()) {
                        cancelCoroutine(new InterruptedException());
                    }
                } catch (Throwable th) {
                    EventLoop eventLoop3 = this.f78459f;
                    if (eventLoop3 != null) {
                        EventLoop.decrementUseCount$default(eventLoop3, false, 1, null);
                    }
                    throw th;
                }
            }
            EventLoop eventLoop4 = this.f78459f;
            if (eventLoop4 != null) {
                EventLoop.decrementUseCount$default(eventLoop4, false, 1, null);
            }
            Object objUnboxState = JobSupportKt.unboxState(getState$kotlinx_coroutines_core());
            m mVar = objUnboxState instanceof m ? (m) objUnboxState : null;
            if (mVar == null) {
                return objUnboxState;
            }
            throw mVar.f79006a;
        } finally {
            a aVar3 = AbstractTimeSourceKt.f78370a;
            if (aVar3 != null) {
                aVar3.unregisterTimeLoopThread();
            }
        }
    }

    @Override // kotlinx.coroutines.JobSupport
    protected boolean t() {
        return true;
    }
}
