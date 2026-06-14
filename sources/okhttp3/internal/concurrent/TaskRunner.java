package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TaskRunner {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f80625h = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TaskRunner f80626i = new TaskRunner(new c(Util.threadFactory(Intrinsics.stringPlus(Util.f80519i, " TaskRunner"), true)));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f80627j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f80628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f80630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f80631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f80632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f80633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f80634g;

    public interface a {
        void beforeTask(@NotNull TaskRunner taskRunner);

        void coordinatorNotify(@NotNull TaskRunner taskRunner);

        void coordinatorWait(@NotNull TaskRunner taskRunner, long j10);

        void execute(@NotNull Runnable runnable);

        long nanoTime();
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final Logger getLogger() {
            return TaskRunner.f80627j;
        }

        private b() {
        }
    }

    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f80635a;

        public c(@NotNull ThreadFactory threadFactory) {
            Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
            this.f80635a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public void beforeTask(@NotNull TaskRunner taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public void coordinatorNotify(@NotNull TaskRunner taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public void coordinatorWait(@NotNull TaskRunner taskRunner, long j10) throws InterruptedException {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                taskRunner.wait(j11, (int) j12);
            }
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public void execute(@NotNull Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f80635a.execute(runnable);
        }

        @Override // okhttp3.internal.concurrent.TaskRunner.a
        public long nanoTime() {
            return System.nanoTime();
        }

        public final void shutdown() {
            this.f80635a.shutdown();
        }
    }

    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            id.a aVarAwaitTaskToRun;
            long jNanoTime;
            while (true) {
                TaskRunner taskRunner = TaskRunner.this;
                synchronized (taskRunner) {
                    aVarAwaitTaskToRun = taskRunner.awaitTaskToRun();
                }
                if (aVarAwaitTaskToRun == null) {
                    return;
                }
                TaskQueue queue$okhttp = aVarAwaitTaskToRun.getQueue$okhttp();
                Intrinsics.checkNotNull(queue$okhttp);
                TaskRunner taskRunner2 = TaskRunner.this;
                boolean zIsLoggable = TaskRunner.f80625h.getLogger().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime();
                    TaskLoggerKt.a(aVarAwaitTaskToRun, queue$okhttp, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    try {
                        taskRunner2.c(aVarAwaitTaskToRun);
                        m mVar = m.f77947a;
                        if (zIsLoggable) {
                            TaskLoggerKt.a(aVarAwaitTaskToRun, queue$okhttp, Intrinsics.stringPlus("finished run in ", TaskLoggerKt.formatDuration(queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        TaskLoggerKt.a(aVarAwaitTaskToRun, queue$okhttp, Intrinsics.stringPlus("failed a run in ", TaskLoggerKt.formatDuration(queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(TaskRunner.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(TaskRunner::class.java.name)");
        f80627j = logger;
    }

    public TaskRunner(@NotNull a backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.f80628a = backend;
        this.f80629b = 10000;
        this.f80632e = new ArrayList();
        this.f80633f = new ArrayList();
        this.f80634g = new d();
    }

    private final void a(id.a aVar, long j10) {
        if (Util.f80518h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        TaskQueue queue$okhttp = aVar.getQueue$okhttp();
        Intrinsics.checkNotNull(queue$okhttp);
        if (queue$okhttp.getActiveTask$okhttp() != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean cancelActiveTask$okhttp = queue$okhttp.getCancelActiveTask$okhttp();
        queue$okhttp.setCancelActiveTask$okhttp(false);
        queue$okhttp.setActiveTask$okhttp(null);
        this.f80632e.remove(queue$okhttp);
        if (j10 != -1 && !cancelActiveTask$okhttp && !queue$okhttp.getShutdown$okhttp()) {
            queue$okhttp.scheduleAndDecide$okhttp(aVar, j10, true);
        }
        if (queue$okhttp.getFutureTasks$okhttp().isEmpty()) {
            return;
        }
        this.f80633f.add(queue$okhttp);
    }

    private final void b(id.a aVar) {
        if (Util.f80518h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        aVar.setNextExecuteNanoTime$okhttp(-1L);
        TaskQueue queue$okhttp = aVar.getQueue$okhttp();
        Intrinsics.checkNotNull(queue$okhttp);
        queue$okhttp.getFutureTasks$okhttp().remove(aVar);
        this.f80633f.remove(queue$okhttp);
        queue$okhttp.setActiveTask$okhttp(aVar);
        this.f80632e.add(queue$okhttp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(id.a aVar) {
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.getName());
        try {
            long jRunOnce = aVar.runOnce();
            synchronized (this) {
                a(aVar, jRunOnce);
                m mVar = m.f77947a;
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                a(aVar, -1L);
                m mVar2 = m.f77947a;
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    @NotNull
    public final List<TaskQueue> activeQueues() {
        List<TaskQueue> listPlus;
        synchronized (this) {
            listPlus = b0.plus((Collection) this.f80632e, (Iterable) this.f80633f);
        }
        return listPlus;
    }

    @Nullable
    public final id.a awaitTaskToRun() {
        boolean z10;
        if (Util.f80518h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        while (!this.f80633f.isEmpty()) {
            long jNanoTime = this.f80628a.nanoTime();
            Iterator it = this.f80633f.iterator();
            long jMin = Long.MAX_VALUE;
            id.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                id.a aVar2 = ((TaskQueue) it.next()).getFutureTasks$okhttp().get(0);
                long jMax = Math.max(0L, aVar2.getNextExecuteNanoTime$okhttp() - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z10 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                b(aVar);
                if (z10 || (!this.f80630c && !this.f80633f.isEmpty())) {
                    this.f80628a.execute(this.f80634g);
                }
                return aVar;
            }
            if (this.f80630c) {
                if (jMin < this.f80631d - jNanoTime) {
                    this.f80628a.coordinatorNotify(this);
                }
                return null;
            }
            this.f80630c = true;
            this.f80631d = jNanoTime + jMin;
            try {
                try {
                    this.f80628a.coordinatorWait(this, jMin);
                } catch (InterruptedException unused) {
                    cancelAll();
                }
            } finally {
                this.f80630c = false;
            }
        }
        return null;
    }

    public final void cancelAll() {
        int size = this.f80632e.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                ((TaskQueue) this.f80632e.get(size)).cancelAllAndDecide$okhttp();
                if (i10 < 0) {
                    break;
                } else {
                    size = i10;
                }
            }
        }
        int size2 = this.f80633f.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            TaskQueue taskQueue = (TaskQueue) this.f80633f.get(size2);
            taskQueue.cancelAllAndDecide$okhttp();
            if (taskQueue.getFutureTasks$okhttp().isEmpty()) {
                this.f80633f.remove(size2);
            }
            if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }

    @NotNull
    public final a getBackend() {
        return this.f80628a;
    }

    public final void kickCoordinator$okhttp(@NotNull TaskQueue taskQueue) {
        Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        if (Util.f80518h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        if (taskQueue.getActiveTask$okhttp() == null) {
            if (taskQueue.getFutureTasks$okhttp().isEmpty()) {
                this.f80633f.remove(taskQueue);
            } else {
                Util.addIfAbsent(this.f80633f, taskQueue);
            }
        }
        if (this.f80630c) {
            this.f80628a.coordinatorNotify(this);
        } else {
            this.f80628a.execute(this.f80634g);
        }
    }

    @NotNull
    public final TaskQueue newQueue() {
        int i10;
        synchronized (this) {
            i10 = this.f80629b;
            this.f80629b = i10 + 1;
        }
        return new TaskQueue(this, Intrinsics.stringPlus("Q", Integer.valueOf(i10)));
    }
}
