package kotlinx.coroutines.scheduling;

import androidx.work.WorkRequest;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.r;
import kotlinx.coroutines.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vc.c;
import vc.g;

/* JADX INFO: loaded from: classes10.dex */
public final class CoroutineScheduler implements Executor, Closeable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f79014i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f79015j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f79016k = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f79017l = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u f79018m = new u("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f79020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f79021c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f79022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f79023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f79024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f79025h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WorkerState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final WorkerState f79035a = new WorkerState("CPU_ACQUIRED", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final WorkerState f79036b = new WorkerState("BLOCKING", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final WorkerState f79037c = new WorkerState("PARKING", 2);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final WorkerState f79038e = new WorkerState("DORMANT", 3);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final WorkerState f79039f = new WorkerState("TERMINATED", 4);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ WorkerState[] f79040g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ kc.a f79041h;

        static {
            WorkerState[] workerStateArrD = d();
            f79040g = workerStateArrD;
            f79041h = EnumEntriesKt.enumEntries(workerStateArrD);
        }

        private WorkerState(String str, int i10) {
        }

        private static final /* synthetic */ WorkerState[] d() {
            return new WorkerState[]{f79035a, f79036b, f79037c, f79038e, f79039f};
        }

        @NotNull
        public static kc.a getEntries() {
            return f79041h;
        }

        public static WorkerState valueOf(String str) {
            return (WorkerState) Enum.valueOf(WorkerState.class, str);
        }

        public static WorkerState[] values() {
            return (WorkerState[]) f79040g.clone();
        }
    }

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.f79037c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.f79036b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.f79035a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.f79038e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.f79039f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CoroutineScheduler(int i10, int i11, long j10, @NotNull String str) {
        this.f79019a = i10;
        this.f79020b = i11;
        this.f79021c = j10;
        this.f79022e = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 > 0) {
            this.f79023f = new c();
            this.f79024g = new c();
            this.f79025h = new r((i10 + 1) * 2);
            this.controlState$volatile = ((long) i10) << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
    }

    private final boolean a(g gVar) {
        return gVar.f82995b ? this.f79024g.addLast(gVar) : this.f79023f.addLast(gVar);
    }

    private final int d() {
        synchronized (this.f79025h) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = f79016k.get(this);
                int i10 = (int) (j10 & 2097151);
                int iCoerceAtLeast = m.coerceAtLeast(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iCoerceAtLeast >= this.f79019a) {
                    return 0;
                }
                if (i10 >= this.f79020b) {
                    return 0;
                }
                int i11 = ((int) (k().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f79025h.get(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Worker worker = new Worker(this, i11);
                this.f79025h.setSynchronized(i11, worker);
                if (i11 != ((int) (2097151 & f79016k.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iCoerceAtLeast + 1;
                worker.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void dispatch$default(CoroutineScheduler coroutineScheduler, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        coroutineScheduler.dispatch(runnable, z10, z11);
    }

    private final Worker h() {
        Thread threadCurrentThread = Thread.currentThread();
        Worker worker = threadCurrentThread instanceof Worker ? (Worker) threadCurrentThread : null;
        if (worker == null || !Intrinsics.areEqual(CoroutineScheduler.this, this)) {
            return null;
        }
        return worker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater k() {
        return f79016k;
    }

    private final int n(Worker worker) {
        Object nextParkedWorker = worker.getNextParkedWorker();
        while (nextParkedWorker != f79018m) {
            if (nextParkedWorker == null) {
                return 0;
            }
            Worker worker2 = (Worker) nextParkedWorker;
            int indexInArray = worker2.getIndexInArray();
            if (indexInArray != 0) {
                return indexInArray;
            }
            nextParkedWorker = worker2.getNextParkedWorker();
        }
        return -1;
    }

    private final Worker o() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f79015j;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            Worker worker = (Worker) this.f79025h.get((int) (2097151 & j10));
            if (worker == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iN = n(worker);
            if (iN >= 0 && f79015j.compareAndSet(this, j10, ((long) iN) | j11)) {
                worker.setNextParkedWorker(f79018m);
                return worker;
            }
        }
    }

    private final void p(long j10) {
        if (t() || r(j10)) {
            return;
        }
        t();
    }

    private final g q(Worker worker, g gVar, boolean z10) {
        WorkerState workerState;
        if (worker == null || (workerState = worker.f79029c) == WorkerState.f79039f) {
            return gVar;
        }
        if (!gVar.f82995b && workerState == WorkerState.f79036b) {
            return gVar;
        }
        worker.f79033h = true;
        return worker.f79027a.add(gVar, z10);
    }

    private final boolean r(long j10) {
        if (m.coerceAtLeast(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f79019a) {
            int iD = d();
            if (iD == 1 && this.f79019a > 1) {
                d();
            }
            if (iD > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean s(CoroutineScheduler coroutineScheduler, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f79016k.get(coroutineScheduler);
        }
        return coroutineScheduler.r(j10);
    }

    private final boolean t() {
        Worker workerO;
        do {
            workerO = o();
            if (workerO == null) {
                return false;
            }
        } while (!Worker.f79026j.compareAndSet(workerO, -1, 0));
        LockSupport.unpark(workerO);
        return true;
    }

    public final int availableCpuPermits(long j10) {
        return (int) ((j10 & 9223367638808264704L) >> 42);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        shutdown(WorkRequest.MIN_BACKOFF_MILLIS);
    }

    @NotNull
    public final g createTask(@NotNull Runnable runnable, boolean z10) {
        long jNanoTime = TasksKt.f79047f.nanoTime();
        if (!(runnable instanceof g)) {
            return TasksKt.asTask(runnable, jNanoTime, z10);
        }
        g gVar = (g) runnable;
        gVar.f82994a = jNanoTime;
        gVar.f82995b = z10;
        return gVar;
    }

    public final void dispatch(@NotNull Runnable runnable, boolean z10, boolean z11) {
        kotlinx.coroutines.a aVar = AbstractTimeSourceKt.f78370a;
        if (aVar != null) {
            aVar.trackTask();
        }
        g gVarCreateTask = createTask(runnable, z10);
        boolean z12 = gVarCreateTask.f82995b;
        long jAddAndGet = z12 ? f79016k.addAndGet(this, 2097152L) : 0L;
        g gVarQ = q(h(), gVarCreateTask, z11);
        if (gVarQ != null && !a(gVarQ)) {
            throw new RejectedExecutionException(this.f79022e + " was terminated");
        }
        if (z12) {
            p(jAddAndGet);
        } else {
            signalCpuWork();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable runnable) {
        dispatch$default(this, runnable, false, false, 6, null);
    }

    public final boolean isTerminated() {
        return f79017l.get(this) == 1;
    }

    public final boolean parkedWorkersStackPush(@NotNull Worker worker) {
        long j10;
        int indexInArray;
        if (worker.getNextParkedWorker() != f79018m) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f79015j;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            indexInArray = worker.getIndexInArray();
            worker.setNextParkedWorker(this.f79025h.get((int) (2097151 & j10)));
        } while (!f79015j.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) indexInArray)));
        return true;
    }

    public final void parkedWorkersStackTopUpdate(@NotNull Worker worker, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f79015j;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iN = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iN == i10) {
                iN = i11 == 0 ? n(worker) : i11;
            }
            if (iN >= 0 && f79015j.compareAndSet(this, j10, j11 | ((long) iN))) {
                return;
            }
        }
    }

    public final void runSafely(@NotNull g gVar) {
        try {
            gVar.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                kotlinx.coroutines.a aVar = AbstractTimeSourceKt.f78370a;
                if (aVar == null) {
                }
            } finally {
                kotlinx.coroutines.a aVar2 = AbstractTimeSourceKt.f78370a;
                if (aVar2 != null) {
                    aVar2.unTrackTask();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void shutdown(long r8) throws java.lang.InterruptedException {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = m()
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Ld
            return
        Ld:
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r0 = r7.h()
            kotlinx.coroutines.internal.r r1 = r7.f79025h
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = access$getControlState$volatile$FU()     // Catch: java.lang.Throwable -> L8f
            long r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L8f
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r3 = (int) r3
            monitor-exit(r1)
            if (r2 > r3) goto L4d
            r1 = r2
        L25:
            kotlinx.coroutines.internal.r r4 = r7.f79025h
            java.lang.Object r4 = r4.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            kotlinx.coroutines.scheduling.CoroutineScheduler$Worker r4 = (kotlinx.coroutines.scheduling.CoroutineScheduler.Worker) r4
            if (r4 == r0) goto L48
        L32:
            java.lang.Thread$State r5 = r4.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L41
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r8)
            goto L32
        L41:
            kotlinx.coroutines.scheduling.WorkQueue r4 = r4.f79027a
            vc.c r5 = r7.f79024g
            r4.offloadAllWorkTo(r5)
        L48:
            if (r1 == r3) goto L4d
            int r1 = r1 + 1
            goto L25
        L4d:
            vc.c r8 = r7.f79024g
            r8.close()
            vc.c r8 = r7.f79023f
            r8.close()
        L57:
            if (r0 == 0) goto L5f
            vc.g r8 = r0.findTask(r2)
            if (r8 != 0) goto L8b
        L5f:
            vc.c r8 = r7.f79023f
            java.lang.Object r8 = r8.removeFirstOrNull()
            vc.g r8 = (vc.g) r8
            if (r8 != 0) goto L8b
            vc.c r8 = r7.f79024g
            java.lang.Object r8 = r8.removeFirstOrNull()
            vc.g r8 = (vc.g) r8
            if (r8 != 0) goto L8b
            if (r0 == 0) goto L7a
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r8 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.f79039f
            r0.tryReleaseCpu(r8)
        L7a:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = l()
            r0 = 0
            r8.set(r7, r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = k()
            r8.set(r7, r0)
            return
        L8b:
            r7.runSafely(r8)
            goto L57
        L8f:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.shutdown(long):void");
    }

    public final void signalCpuWork() {
        if (t() || s(this, 0L, 1, null)) {
            return;
        }
        t();
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iCurrentLength = this.f79025h.currentLength();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iCurrentLength; i15++) {
            Worker worker = (Worker) this.f79025h.get(i15);
            if (worker != null) {
                int size$kotlinx_coroutines_core = worker.f79027a.getSize$kotlinx_coroutines_core();
                int i16 = b.$EnumSwitchMapping$0[worker.f79029c.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(size$kotlinx_coroutines_core);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(size$kotlinx_coroutines_core);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (size$kotlinx_coroutines_core > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(size$kotlinx_coroutines_core);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i16 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14++;
                }
            }
        }
        long j10 = f79016k.get(this);
        return this.f79022e + '@' + DebugStringsKt.getHexAddress(this) + "[Pool Size {core = " + this.f79019a + ", max = " + this.f79020b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f79023f.getSize() + ", global blocking queue size = " + this.f79024g.getSize() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f79019a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final class Worker extends Thread {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f79026j = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WorkQueue f79027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Ref$ObjectRef f79028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WorkerState f79029c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f79030e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f79031f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f79032g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f79033h;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private Worker() {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.this.getClass().getClassLoader());
            this.f79027a = new WorkQueue();
            this.f79028b = new Ref$ObjectRef();
            this.f79029c = WorkerState.f79038e;
            this.nextParkedWorker = CoroutineScheduler.f79018m;
            int iNanoTime = (int) System.nanoTime();
            this.f79032g = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final void a(g gVar) {
            this.f79030e = 0L;
            if (this.f79029c == WorkerState.f79037c) {
                this.f79029c = WorkerState.f79036b;
            }
            if (!gVar.f82995b) {
                CoroutineScheduler.this.runSafely(gVar);
                return;
            }
            if (tryReleaseCpu(WorkerState.f79036b)) {
                CoroutineScheduler.this.signalCpuWork();
            }
            CoroutineScheduler.this.runSafely(gVar);
            CoroutineScheduler.k().addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.f79029c != WorkerState.f79039f) {
                this.f79029c = WorkerState.f79038e;
            }
        }

        private final g b(boolean z10) {
            g gVarG;
            g gVarG2;
            if (z10) {
                boolean z11 = nextInt(CoroutineScheduler.this.f79019a * 2) == 0;
                if (z11 && (gVarG2 = g()) != null) {
                    return gVarG2;
                }
                g gVarPoll = this.f79027a.poll();
                if (gVarPoll != null) {
                    return gVarPoll;
                }
                if (!z11 && (gVarG = g()) != null) {
                    return gVarG;
                }
            } else {
                g gVarG3 = g();
                if (gVarG3 != null) {
                    return gVarG3;
                }
            }
            return k(3);
        }

        private final g c() {
            g gVarPollBlocking = this.f79027a.pollBlocking();
            if (gVarPollBlocking != null) {
                return gVarPollBlocking;
            }
            g gVar = (g) CoroutineScheduler.this.f79024g.removeFirstOrNull();
            return gVar == null ? k(1) : gVar;
        }

        private final g d() {
            g gVarPollCpu = this.f79027a.pollCpu();
            if (gVarPollCpu != null) {
                return gVarPollCpu;
            }
            g gVar = (g) CoroutineScheduler.this.f79024g.removeFirstOrNull();
            return gVar == null ? k(2) : gVar;
        }

        private final boolean e() {
            return this.nextParkedWorker != CoroutineScheduler.f79018m;
        }

        private final void f() {
            if (this.f79030e == 0) {
                this.f79030e = System.nanoTime() + CoroutineScheduler.this.f79021c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.f79021c);
            if (System.nanoTime() - this.f79030e >= 0) {
                this.f79030e = 0L;
                l();
            }
        }

        private final g g() {
            if (nextInt(2) == 0) {
                g gVar = (g) CoroutineScheduler.this.f79023f.removeFirstOrNull();
                return gVar != null ? gVar : (g) CoroutineScheduler.this.f79024g.removeFirstOrNull();
            }
            g gVar2 = (g) CoroutineScheduler.this.f79024g.removeFirstOrNull();
            return gVar2 != null ? gVar2 : (g) CoroutineScheduler.this.f79023f.removeFirstOrNull();
        }

        private final void h() {
            loop0: while (true) {
                boolean z10 = false;
                while (!CoroutineScheduler.this.isTerminated() && this.f79029c != WorkerState.f79039f) {
                    g gVarFindTask = findTask(this.f79033h);
                    if (gVarFindTask != null) {
                        this.f79031f = 0L;
                        a(gVarFindTask);
                    } else {
                        this.f79033h = false;
                        if (this.f79031f == 0) {
                            j();
                        } else if (z10) {
                            tryReleaseCpu(WorkerState.f79037c);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f79031f);
                            this.f79031f = 0L;
                        } else {
                            z10 = true;
                        }
                    }
                }
                break loop0;
            }
            tryReleaseCpu(WorkerState.f79039f);
        }

        private final boolean i() {
            long j10;
            if (this.f79029c == WorkerState.f79035a) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterK = CoroutineScheduler.k();
            do {
                j10 = atomicLongFieldUpdaterK.get(coroutineScheduler);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.k().compareAndSet(coroutineScheduler, j10, j10 - 4398046511104L));
            this.f79029c = WorkerState.f79035a;
            return true;
        }

        private final void j() {
            if (!e()) {
                CoroutineScheduler.this.parkedWorkersStackPush(this);
                return;
            }
            f79026j.set(this, -1);
            while (e() && f79026j.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.f79029c != WorkerState.f79039f) {
                tryReleaseCpu(WorkerState.f79037c);
                Thread.interrupted();
                f();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final g k(int i10) {
            int i11 = (int) (CoroutineScheduler.k().get(CoroutineScheduler.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iNextInt = nextInt(i11);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iNextInt++;
                if (iNextInt > i11) {
                    iNextInt = 1;
                }
                Worker worker = (Worker) coroutineScheduler.f79025h.get(iNextInt);
                if (worker != null && worker != this) {
                    long jTrySteal = worker.f79027a.trySteal(i10, this.f79028b);
                    if (jTrySteal == -1) {
                        Ref$ObjectRef ref$ObjectRef = this.f79028b;
                        g gVar = (g) ref$ObjectRef.element;
                        ref$ObjectRef.element = null;
                        return gVar;
                    }
                    if (jTrySteal > 0) {
                        jMin = Math.min(jMin, jTrySteal);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f79031f = jMin;
            return null;
        }

        private final void l() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.f79025h) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (CoroutineScheduler.k().get(coroutineScheduler) & 2097151)) <= coroutineScheduler.f79019a) {
                        return;
                    }
                    if (f79026j.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        setIndexInArray(0);
                        coroutineScheduler.parkedWorkersStackTopUpdate(this, i10, 0);
                        int andDecrement = (int) (CoroutineScheduler.k().getAndDecrement(coroutineScheduler) & 2097151);
                        if (andDecrement != i10) {
                            Object obj = coroutineScheduler.f79025h.get(andDecrement);
                            Intrinsics.checkNotNull(obj);
                            Worker worker = (Worker) obj;
                            coroutineScheduler.f79025h.setSynchronized(i10, worker);
                            worker.setIndexInArray(i10);
                            coroutineScheduler.parkedWorkersStackTopUpdate(worker, andDecrement, i10);
                        }
                        coroutineScheduler.f79025h.setSynchronized(andDecrement, null);
                        kotlin.m mVar = kotlin.m.f77947a;
                        this.f79029c = WorkerState.f79039f;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Nullable
        public final g findTask(boolean z10) {
            return i() ? b(z10) : c();
        }

        public final int getIndexInArray() {
            return this.indexInArray;
        }

        @Nullable
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        @NotNull
        public final CoroutineScheduler getScheduler() {
            return CoroutineScheduler.this;
        }

        public final /* synthetic */ int getWorkerCtl$volatile() {
            return this.workerCtl$volatile;
        }

        public final boolean isIo() {
            return this.f79029c == WorkerState.f79036b;
        }

        public final int nextInt(int i10) {
            int i11 = this.f79032g;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f79032g = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h();
        }

        public final long runSingleTask() {
            boolean z10 = this.f79029c == WorkerState.f79035a;
            g gVarD = z10 ? d() : c();
            if (gVarD == null) {
                long j10 = this.f79031f;
                if (j10 == 0) {
                    return -1L;
                }
                return j10;
            }
            CoroutineScheduler.this.runSafely(gVarD);
            if (!z10) {
                CoroutineScheduler.k().addAndGet(CoroutineScheduler.this, -2097152L);
            }
            return 0L;
        }

        public final void setIndexInArray(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(CoroutineScheduler.this.f79022e);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void setNextParkedWorker(@Nullable Object obj) {
            this.nextParkedWorker = obj;
        }

        public final /* synthetic */ void setWorkerCtl$volatile(int i10) {
            this.workerCtl$volatile = i10;
        }

        public final boolean tryReleaseCpu(@NotNull WorkerState workerState) {
            WorkerState workerState2 = this.f79029c;
            boolean z10 = workerState2 == WorkerState.f79035a;
            if (z10) {
                CoroutineScheduler.k().addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f79029c = workerState;
            }
            return z10;
        }

        public Worker(CoroutineScheduler coroutineScheduler, int i10) {
            this();
            setIndexInArray(i10);
        }
    }

    public /* synthetic */ CoroutineScheduler(int i10, int i11, long j10, String str, int i12, l lVar) {
        this(i10, i11, (i12 & 4) != 0 ? TasksKt.f79046e : j10, (i12 & 8) != 0 ? TasksKt.f79042a : str);
    }
}
