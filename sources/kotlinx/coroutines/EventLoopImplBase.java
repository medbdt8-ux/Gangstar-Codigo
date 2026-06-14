package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Delay;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class EventLoopImplBase extends d0 implements Delay {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78413h = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78414i = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78415j = AtomicIntegerFieldUpdater.newUpdater(EventLoopImplBase.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    private final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CancellableContinuation f78416c;

        public a(long j10, @NotNull CancellableContinuation cancellableContinuation) {
            super(j10);
            this.f78416c = cancellableContinuation;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f78416c.resumeUndispatched(EventLoopImplBase.this, kotlin.m.f77947a);
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.c
        @NotNull
        public String toString() {
            return super.toString() + this.f78416c;
        }
    }

    private static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f78418c;

        public b(long j10, @NotNull Runnable runnable) {
            super(j10);
            this.f78418c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f78418c.run();
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.c
        @NotNull
        public String toString() {
            return super.toString() + this.f78418c;
        }
    }

    public static abstract class c implements Runnable, Comparable, z, kotlinx.coroutines.internal.a0 {

        @Nullable
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f78419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78420b = -1;

        public c(long j10) {
            this.f78419a = j10;
        }

        @Override // kotlinx.coroutines.z
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == EventLoop_commonKt.f78422a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.remove(this);
                    }
                    this._heap = EventLoop_commonKt.f78422a;
                    kotlin.m mVar = kotlin.m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // kotlinx.coroutines.internal.a0
        @Nullable
        public kotlinx.coroutines.internal.z getHeap() {
            Object obj = this._heap;
            if (obj instanceof kotlinx.coroutines.internal.z) {
                return (kotlinx.coroutines.internal.z) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.a0
        public int getIndex() {
            return this.f78420b;
        }

        public final int scheduleTask(long j10, @NotNull d dVar, @NotNull EventLoopImplBase eventLoopImplBase) {
            synchronized (this) {
                if (this._heap == EventLoop_commonKt.f78422a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.firstImpl();
                        if (eventLoopImplBase.isCompleted()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f78421c = j10;
                        } else {
                            long j11 = cVar.f78419a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f78421c > 0) {
                                dVar.f78421c = j10;
                            }
                        }
                        long j12 = this.f78419a;
                        long j13 = dVar.f78421c;
                        if (j12 - j13 < 0) {
                            this.f78419a = j13;
                        }
                        dVar.addImpl(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // kotlinx.coroutines.internal.a0
        public void setHeap(@Nullable kotlinx.coroutines.internal.z zVar) {
            if (this._heap == EventLoop_commonKt.f78422a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = zVar;
        }

        @Override // kotlinx.coroutines.internal.a0
        public void setIndex(int i10) {
            this.f78420b = i10;
        }

        public final boolean timeToExecute(long j10) {
            return j10 - this.f78419a >= 0;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.f78419a + ']';
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull c cVar) {
            long j10 = this.f78419a - cVar.f78419a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }
    }

    public static final class d extends kotlinx.coroutines.internal.z {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f78421c;

        public d(long j10) {
            this.f78421c = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCompleted() {
        return f78415j.get(this) == 1;
    }

    private final void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78413h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f78413h, this, null, EventLoop_commonKt.f78423b)) {
                    return;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.m) {
                ((kotlinx.coroutines.internal.m) obj).close();
                return;
            } else {
                if (obj == EventLoop_commonKt.f78423b) {
                    return;
                }
                kotlinx.coroutines.internal.m mVar = new kotlinx.coroutines.internal.m(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                mVar.addLast((Runnable) obj);
                if (androidx.concurrent.futures.a.a(f78413h, this, obj, mVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78413h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.m) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                kotlinx.coroutines.internal.m mVar = (kotlinx.coroutines.internal.m) obj;
                Object objRemoveFirstOrNull = mVar.removeFirstOrNull();
                if (objRemoveFirstOrNull != kotlinx.coroutines.internal.m.f78975h) {
                    return (Runnable) objRemoveFirstOrNull;
                }
                androidx.concurrent.futures.a.a(f78413h, this, obj, mVar.next());
            } else {
                if (obj == EventLoop_commonKt.f78423b) {
                    return null;
                }
                if (androidx.concurrent.futures.a.a(f78413h, this, obj, null)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void n() {
        kotlinx.coroutines.internal.a0 a0VarRemoveAtImpl;
        d dVar = (d) f78414i.get(this);
        if (dVar == null || dVar.isEmpty()) {
            return;
        }
        kotlinx.coroutines.a aVar = AbstractTimeSourceKt.f78370a;
        long jNanoTime = aVar != null ? aVar.nanoTime() : System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    kotlinx.coroutines.internal.a0 a0VarFirstImpl = dVar.firstImpl();
                    if (a0VarFirstImpl != null) {
                        c cVar = (c) a0VarFirstImpl;
                        a0VarRemoveAtImpl = cVar.timeToExecute(jNanoTime) ? o(cVar) : false ? dVar.removeAtImpl(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) a0VarRemoveAtImpl) != null);
    }

    private final boolean o(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78413h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (isCompleted()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f78413h, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.m) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                kotlinx.coroutines.internal.m mVar = (kotlinx.coroutines.internal.m) obj;
                int iAddLast = mVar.addLast(runnable);
                if (iAddLast == 0) {
                    return true;
                }
                if (iAddLast == 1) {
                    androidx.concurrent.futures.a.a(f78413h, this, obj, mVar.next());
                } else if (iAddLast == 2) {
                    return false;
                }
            } else {
                if (obj == EventLoop_commonKt.f78423b) {
                    return false;
                }
                kotlinx.coroutines.internal.m mVar2 = new kotlinx.coroutines.internal.m(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                mVar2.addLast((Runnable) obj);
                mVar2.addLast(runnable);
                if (androidx.concurrent.futures.a.a(f78413h, this, obj, mVar2)) {
                    return true;
                }
            }
        }
    }

    private final void t() {
        c cVar;
        kotlinx.coroutines.a aVar = AbstractTimeSourceKt.f78370a;
        long jNanoTime = aVar != null ? aVar.nanoTime() : System.nanoTime();
        while (true) {
            d dVar = (d) f78414i.get(this);
            if (dVar == null || (cVar = (c) dVar.removeFirstOrNull()) == null) {
                return;
            } else {
                i(jNanoTime, cVar);
            }
        }
    }

    private final int v(long j10, c cVar) {
        if (isCompleted()) {
            return 1;
        }
        d dVar = (d) f78414i.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.a.a(f78414i, this, null, new d(j10));
            Object obj = f78414i.get(this);
            Intrinsics.checkNotNull(obj);
            dVar = (d) obj;
        }
        return cVar.scheduleTask(j10, dVar, this);
    }

    private final void x(boolean z10) {
        f78415j.set(this, z10 ? 1 : 0);
    }

    private final boolean y(c cVar) {
        d dVar = (d) f78414i.get(this);
        return (dVar != null ? (c) dVar.peek() : null) == cVar;
    }

    @Override // kotlinx.coroutines.EventLoop
    protected long d() {
        c cVar;
        if (super.d() == 0) {
            return 0L;
        }
        Object obj = f78413h.get(this);
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.m)) {
                return obj == EventLoop_commonKt.f78423b ? Long.MAX_VALUE : 0L;
            }
            if (!((kotlinx.coroutines.internal.m) obj).isEmpty()) {
                return 0L;
            }
        }
        d dVar = (d) f78414i.get(this);
        if (dVar == null || (cVar = (c) dVar.peek()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVar.f78419a;
        kotlinx.coroutines.a aVar = AbstractTimeSourceKt.f78370a;
        return kotlin.ranges.m.coerceAtLeast(j10 - (aVar != null ? aVar.nanoTime() : System.nanoTime()), 0L);
    }

    @Override // kotlinx.coroutines.Delay
    @Nullable
    public Object delay(long j10, @NotNull jc.c<? super kotlin.m> cVar) {
        return Delay.DefaultImpls.delay(this, j10, cVar);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: dispatch */
    public final void mo8874dispatch(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        enqueue(runnable);
    }

    public void enqueue(@NotNull Runnable runnable) {
        n();
        if (o(runnable)) {
            k();
        } else {
            t.f79139k.enqueue(runnable);
        }
    }

    @Override // kotlinx.coroutines.Delay
    @NotNull
    public z invokeOnTimeout(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return Delay.DefaultImpls.invokeOnTimeout(this, j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.EventLoop
    public long processNextEvent() {
        if (processUnconfinedEvent()) {
            return 0L;
        }
        n();
        Runnable runnableM = m();
        if (runnableM == null) {
            return d();
        }
        runnableM.run();
        return 0L;
    }

    protected boolean s() {
        if (!isUnconfinedQueueEmpty()) {
            return false;
        }
        d dVar = (d) f78414i.get(this);
        if (dVar != null && !dVar.isEmpty()) {
            return false;
        }
        Object obj = f78413h.get(this);
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.m) {
                return ((kotlinx.coroutines.internal.m) obj).isEmpty();
            }
            if (obj != EventLoop_commonKt.f78423b) {
                return false;
            }
        }
        return true;
    }

    public final void schedule(long j10, @NotNull c cVar) {
        int iV = v(j10, cVar);
        if (iV == 0) {
            if (y(cVar)) {
                k();
            }
        } else if (iV == 1) {
            i(j10, cVar);
        } else if (iV != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo8875scheduleResumeAfterDelay(long j10, @NotNull CancellableContinuation cancellableContinuation) {
        long jDelayToNanos = EventLoop_commonKt.delayToNanos(j10);
        if (jDelayToNanos < 4611686018427387903L) {
            kotlinx.coroutines.a aVar = AbstractTimeSourceKt.f78370a;
            long jNanoTime = aVar != null ? aVar.nanoTime() : System.nanoTime();
            a aVar2 = new a(jDelayToNanos + jNanoTime, cancellableContinuation);
            schedule(jNanoTime, aVar2);
            CancellableContinuationKt.disposeOnCancellation(cancellableContinuation, aVar2);
        }
    }

    @Override // kotlinx.coroutines.EventLoop
    public void shutdown() {
        c1.f78461a.resetEventLoop$kotlinx_coroutines_core();
        x(true);
        l();
        while (processNextEvent() <= 0) {
        }
        t();
    }

    protected final void u() {
        f78413h.set(this, null);
        f78414i.set(this, null);
    }

    protected final z w(long j10, Runnable runnable) {
        long jDelayToNanos = EventLoop_commonKt.delayToNanos(j10);
        if (jDelayToNanos >= 4611686018427387903L) {
            return t0.f79141a;
        }
        kotlinx.coroutines.a aVar = AbstractTimeSourceKt.f78370a;
        long jNanoTime = aVar != null ? aVar.nanoTime() : System.nanoTime();
        b bVar = new b(jDelayToNanos + jNanoTime, runnable);
        schedule(jNanoTime, bVar);
        return bVar;
    }
}
