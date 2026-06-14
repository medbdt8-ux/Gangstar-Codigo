package kotlinx.coroutines.scheduling;

import com.google.common.util.concurrent.a1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vc.c;
import vc.g;

/* JADX INFO: loaded from: classes10.dex */
public final class WorkQueue {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f79048b = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f79049c = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f79050d = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f79051e = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f79052a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final g a(g gVar) {
        if (d() == 127) {
            return gVar;
        }
        if (gVar.f82995b) {
            f79051e.incrementAndGet(this);
        }
        int i10 = f79049c.get(this) & 127;
        while (this.f79052a.get(i10) != null) {
            Thread.yield();
        }
        this.f79052a.lazySet(i10, gVar);
        f79049c.incrementAndGet(this);
        return null;
    }

    public static /* synthetic */ g add$default(WorkQueue workQueue, g gVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return workQueue.add(gVar, z10);
    }

    private final void b(g gVar) {
        if (gVar == null || !gVar.f82995b) {
            return;
        }
        f79051e.decrementAndGet(this);
    }

    private final int d() {
        return f79049c.get(this) - f79050d.get(this);
    }

    private final g h() {
        g gVar;
        while (true) {
            int i10 = f79050d.get(this);
            if (i10 - f79049c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f79050d.compareAndSet(this, i10, i10 + 1) && (gVar = (g) this.f79052a.getAndSet(i11, null)) != null) {
                b(gVar);
                return gVar;
            }
        }
    }

    private final boolean i(c cVar) {
        g gVarH = h();
        if (gVarH == null) {
            return false;
        }
        cVar.addLast(gVarH);
        return true;
    }

    private final g j(boolean z10) {
        g gVar;
        do {
            gVar = (g) f79048b.get(this);
            if (gVar == null || gVar.f82995b != z10) {
                int i10 = f79050d.get(this);
                int i11 = f79049c.get(this);
                while (i10 != i11) {
                    if (z10 && f79051e.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    g gVarL = l(i11, z10);
                    if (gVarL != null) {
                        return gVarL;
                    }
                }
                return null;
            }
        } while (!androidx.concurrent.futures.a.a(f79048b, this, gVar, null));
        return gVar;
    }

    private final g k(int i10) {
        int i11 = f79050d.get(this);
        int i12 = f79049c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f79051e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            g gVarL = l(i11, z10);
            if (gVarL != null) {
                return gVarL;
            }
            i11 = i13;
        }
        return null;
    }

    private final g l(int i10, boolean z10) {
        int i11 = i10 & 127;
        g gVar = (g) this.f79052a.get(i11);
        if (gVar == null || gVar.f82995b != z10 || !a1.a(this.f79052a, i11, gVar, null)) {
            return null;
        }
        if (z10) {
            f79051e.decrementAndGet(this);
        }
        return gVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, vc.g] */
    private final long m(int i10, Ref$ObjectRef ref$ObjectRef) {
        ?? r02;
        do {
            r02 = (g) f79048b.get(this);
            if (r02 == 0) {
                return -2L;
            }
            if (((r02.f82995b ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jNanoTime = TasksKt.f79047f.nanoTime() - r02.f82994a;
            long j10 = TasksKt.f79043b;
            if (jNanoTime < j10) {
                return j10 - jNanoTime;
            }
        } while (!androidx.concurrent.futures.a.a(f79048b, this, r02, null));
        ref$ObjectRef.element = r02;
        return -1L;
    }

    @Nullable
    public final g add(@NotNull g gVar, boolean z10) {
        if (z10) {
            return a(gVar);
        }
        g gVar2 = (g) f79048b.getAndSet(this, gVar);
        if (gVar2 == null) {
            return null;
        }
        return a(gVar2);
    }

    public final int getSize$kotlinx_coroutines_core() {
        return f79048b.get(this) != null ? d() + 1 : d();
    }

    public final void offloadAllWorkTo(@NotNull c cVar) {
        g gVar = (g) f79048b.getAndSet(this, null);
        if (gVar != null) {
            cVar.addLast(gVar);
        }
        while (i(cVar)) {
        }
    }

    @Nullable
    public final g poll() {
        g gVar = (g) f79048b.getAndSet(this, null);
        return gVar == null ? h() : gVar;
    }

    @Nullable
    public final g pollBlocking() {
        return j(true);
    }

    @Nullable
    public final g pollCpu() {
        return j(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long trySteal(int i10, @NotNull Ref$ObjectRef<g> ref$ObjectRef) {
        T tH = i10 == 3 ? h() : k(i10);
        if (tH == 0) {
            return m(i10, ref$ObjectRef);
        }
        ref$ObjectRef.element = tH;
        return -1L;
    }
}
