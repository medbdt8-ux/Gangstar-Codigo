package id;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.internal.concurrent.TaskQueue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f55349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TaskQueue f55350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f55351d;

    public a(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f55348a = name;
        this.f55349b = z10;
        this.f55351d = -1L;
    }

    public final boolean getCancelable() {
        return this.f55349b;
    }

    @NotNull
    public final String getName() {
        return this.f55348a;
    }

    public final long getNextExecuteNanoTime$okhttp() {
        return this.f55351d;
    }

    @Nullable
    public final TaskQueue getQueue$okhttp() {
        return this.f55350c;
    }

    public final void initQueue$okhttp(@NotNull TaskQueue queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        TaskQueue taskQueue = this.f55350c;
        if (taskQueue == queue) {
            return;
        }
        if (taskQueue != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f55350c = queue;
    }

    public abstract long runOnce();

    public final void setNextExecuteNanoTime$okhttp(long j10) {
        this.f55351d = j10;
    }

    public final void setQueue$okhttp(@Nullable TaskQueue taskQueue) {
        this.f55350c = taskQueue;
    }

    @NotNull
    public String toString() {
        return this.f55348a;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
