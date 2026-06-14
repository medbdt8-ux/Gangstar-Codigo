package io.bidmachine.util.taskmanager.coroutine;

import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class CoroutineTaskManager extends ca.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f65000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f65001b;

    public CoroutineTaskManager(@NotNull s coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f65000a = coroutineScope;
        this.f65001b = new ConcurrentHashMap();
    }

    @Override // ca.a
    protected void b(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Job job = (Job) this.f65001b.remove(task);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // ca.a
    protected void c(Runnable task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.f65000a, null, CoroutineStart.f78396b, new CoroutineTaskManager$scheduleTask$job$1(j10, task, this, null), 1, null);
        this.f65001b.put(task, jobLaunch$default);
        jobLaunch$default.start();
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ void execute(@NotNull Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ boolean executeSafely(@NotNull Runnable runnable) {
        return super.executeSafely(runnable);
    }

    @NotNull
    public final s getCoroutineScope() {
        return this.f65000a;
    }

    public final int getScheduledTaskCount() {
        return this.f65001b.size();
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ void schedule(@NotNull Runnable runnable, long j10, @NotNull TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j10, timeUnit);
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ boolean scheduleSafely(@NotNull Runnable runnable, long j10) {
        return super.scheduleSafely(runnable, j10);
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ boolean scheduleSafely(@NotNull Runnable runnable, long j10, @NotNull TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j10, timeUnit);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoroutineTaskManager(@NotNull CoroutineContext coroutineContext) {
        this(CoroutineScopeKt.CoroutineScope(coroutineContext));
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
    }
}
