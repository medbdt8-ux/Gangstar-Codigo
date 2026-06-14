package vc;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.scheduling.CoroutineScheduler;
import kotlinx.coroutines.scheduling.TasksKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class e extends f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f82989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f82990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f82991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f82992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CoroutineScheduler f82993j;

    public e() {
        this(0, 0, 0L, null, 15, null);
    }

    private final CoroutineScheduler d() {
        return new CoroutineScheduler(this.f82989f, this.f82990g, this.f82991h, this.f82992i);
    }

    @Override // kotlinx.coroutines.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.f82993j.close();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: dispatch */
    public void mo8874dispatch(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        CoroutineScheduler.dispatch$default(this.f82993j, runnable, false, false, 6, null);
    }

    public final void dispatchWithContext$kotlinx_coroutines_core(@NotNull Runnable runnable, boolean z10, boolean z11) {
        this.f82993j.dispatch(runnable, z10, z11);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        CoroutineScheduler.dispatch$default(this.f82993j, runnable, false, true, 2, null);
    }

    @Override // kotlinx.coroutines.f0
    @NotNull
    public Executor getExecutor() {
        return this.f82993j;
    }

    public final void restore$kotlinx_coroutines_core() {
        usePrivateScheduler$kotlinx_coroutines_core();
    }

    public final synchronized void shutdown$kotlinx_coroutines_core(long j10) {
        this.f82993j.shutdown(j10);
    }

    public final synchronized void usePrivateScheduler$kotlinx_coroutines_core() {
        this.f82993j.shutdown(1000L);
        this.f82993j = d();
    }

    public /* synthetic */ e(int i10, int i11, long j10, String str, int i12, l lVar) {
        this((i12 & 1) != 0 ? TasksKt.f79044c : i10, (i12 & 2) != 0 ? TasksKt.f79045d : i11, (i12 & 4) != 0 ? TasksKt.f79046e : j10, (i12 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    public e(int i10, int i11, long j10, @NotNull String str) {
        this.f82989f = i10;
        this.f82990g = i11;
        this.f82991h = j10;
        this.f82992i = str;
        this.f82993j = d();
    }
}
