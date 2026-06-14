package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TaskQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TaskRunner f80613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f80614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f80615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private id.a f80616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f80617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f80618f;

    private static final class a extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final CountDownLatch f80619e;

        public a() {
            super(Intrinsics.stringPlus(Util.f80519i, " awaitIdle"), false);
            this.f80619e = new CountDownLatch(1);
        }

        @NotNull
        public final CountDownLatch getLatch() {
            return this.f80619e;
        }

        @Override // id.a
        public long runOnce() {
            this.f80619e.countDown();
            return -1L;
        }
    }

    public static final class b extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80621f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ oc.a f80622g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z10, oc.a aVar) {
            super(str, z10);
            this.f80620e = str;
            this.f80621f = z10;
            this.f80622g = aVar;
        }

        @Override // id.a
        public long runOnce() {
            this.f80622g.invoke();
            return -1L;
        }
    }

    public static final class c extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ oc.a f80624f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, oc.a aVar) {
            super(str, false, 2, null);
            this.f80623e = str;
            this.f80624f = aVar;
        }

        @Override // id.a
        public long runOnce() {
            return ((Number) this.f80624f.invoke()).longValue();
        }
    }

    public TaskQueue(@NotNull TaskRunner taskRunner, @NotNull String name) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f80613a = taskRunner;
        this.f80614b = name;
        this.f80617e = new ArrayList();
    }

    public static /* synthetic */ void execute$default(TaskQueue taskQueue, String name, long j10, boolean z10, oc.a block, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        taskQueue.schedule(new b(name, z10, block), j10);
    }

    public static /* synthetic */ void schedule$default(TaskQueue taskQueue, id.a aVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        taskQueue.schedule(aVar, j10);
    }

    public final void cancelAll() {
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f80613a) {
            try {
                if (cancelAllAndDecide$okhttp()) {
                    getTaskRunner$okhttp().kickCoordinator$okhttp(this);
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean cancelAllAndDecide$okhttp() {
        id.a aVar = this.f80616d;
        if (aVar != null) {
            Intrinsics.checkNotNull(aVar);
            if (aVar.getCancelable()) {
                this.f80618f = true;
            }
        }
        int size = this.f80617e.size() - 1;
        boolean z10 = false;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                if (((id.a) this.f80617e.get(size)).getCancelable()) {
                    id.a aVar2 = (id.a) this.f80617e.get(size);
                    if (TaskRunner.f80625h.getLogger().isLoggable(Level.FINE)) {
                        TaskLoggerKt.a(aVar2, this, "canceled");
                    }
                    this.f80617e.remove(size);
                    z10 = true;
                }
                if (i10 < 0) {
                    break;
                }
                size = i10;
            }
        }
        return z10;
    }

    public final void execute(@NotNull String name, long j10, boolean z10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        schedule(new b(name, z10, block), j10);
    }

    @Nullable
    public final id.a getActiveTask$okhttp() {
        return this.f80616d;
    }

    public final boolean getCancelActiveTask$okhttp() {
        return this.f80618f;
    }

    @NotNull
    public final List<id.a> getFutureTasks$okhttp() {
        return this.f80617e;
    }

    @NotNull
    public final String getName$okhttp() {
        return this.f80614b;
    }

    @NotNull
    public final List<id.a> getScheduledTasks() {
        List<id.a> list;
        synchronized (this.f80613a) {
            list = b0.toList(getFutureTasks$okhttp());
        }
        return list;
    }

    public final boolean getShutdown$okhttp() {
        return this.f80615c;
    }

    @NotNull
    public final TaskRunner getTaskRunner$okhttp() {
        return this.f80613a;
    }

    @NotNull
    public final CountDownLatch idleLatch() {
        synchronized (this.f80613a) {
            if (getActiveTask$okhttp() == null && getFutureTasks$okhttp().isEmpty()) {
                return new CountDownLatch(0);
            }
            id.a activeTask$okhttp = getActiveTask$okhttp();
            if (activeTask$okhttp instanceof a) {
                return ((a) activeTask$okhttp).getLatch();
            }
            for (id.a aVar : getFutureTasks$okhttp()) {
                if (aVar instanceof a) {
                    return ((a) aVar).getLatch();
                }
            }
            a aVar2 = new a();
            if (scheduleAndDecide$okhttp(aVar2, 0L, false)) {
                getTaskRunner$okhttp().kickCoordinator$okhttp(this);
            }
            return aVar2.getLatch();
        }
    }

    public final void schedule(@NotNull id.a task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.f80613a) {
            if (!getShutdown$okhttp()) {
                if (scheduleAndDecide$okhttp(task, j10, false)) {
                    getTaskRunner$okhttp().kickCoordinator$okhttp(this);
                }
                m mVar = m.f77947a;
            } else if (task.getCancelable()) {
                if (TaskRunner.f80625h.getLogger().isLoggable(Level.FINE)) {
                    TaskLoggerKt.a(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (TaskRunner.f80625h.getLogger().isLoggable(Level.FINE)) {
                    TaskLoggerKt.a(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean scheduleAndDecide$okhttp(@NotNull id.a task, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.initQueue$okhttp(this);
        long jNanoTime = this.f80613a.getBackend().nanoTime();
        long j11 = jNanoTime + j10;
        int iIndexOf = this.f80617e.indexOf(task);
        if (iIndexOf != -1) {
            if (task.getNextExecuteNanoTime$okhttp() <= j11) {
                if (TaskRunner.f80625h.getLogger().isLoggable(Level.FINE)) {
                    TaskLoggerKt.a(task, this, "already scheduled");
                }
                return false;
            }
            this.f80617e.remove(iIndexOf);
        }
        task.setNextExecuteNanoTime$okhttp(j11);
        if (TaskRunner.f80625h.getLogger().isLoggable(Level.FINE)) {
            TaskLoggerKt.a(task, this, z10 ? Intrinsics.stringPlus("run again after ", TaskLoggerKt.formatDuration(j11 - jNanoTime)) : Intrinsics.stringPlus("scheduled after ", TaskLoggerKt.formatDuration(j11 - jNanoTime)));
        }
        Iterator it = this.f80617e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((id.a) it.next()).getNextExecuteNanoTime$okhttp() - jNanoTime > j10) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f80617e.size();
        }
        this.f80617e.add(size, task);
        return size == 0;
    }

    public final void setActiveTask$okhttp(@Nullable id.a aVar) {
        this.f80616d = aVar;
    }

    public final void setCancelActiveTask$okhttp(boolean z10) {
        this.f80618f = z10;
    }

    public final void setShutdown$okhttp(boolean z10) {
        this.f80615c = z10;
    }

    public final void shutdown() {
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f80613a) {
            try {
                setShutdown$okhttp(true);
                if (cancelAllAndDecide$okhttp()) {
                    getTaskRunner$okhttp().kickCoordinator$okhttp(this);
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public String toString() {
        return this.f80614b;
    }

    public static /* synthetic */ void schedule$default(TaskQueue taskQueue, String name, long j10, oc.a block, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        taskQueue.schedule(new c(name, block), j10);
    }

    public final void schedule(@NotNull String name, long j10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        schedule(new c(name, block), j10);
    }
}
