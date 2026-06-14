package ca;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements d {
    private final void a(Runnable runnable, boolean z10) {
        io.bidmachine.util.b bVar = runnable instanceof io.bidmachine.util.b ? (io.bidmachine.util.b) runnable : null;
        if (bVar != null) {
            try {
                bVar.setCancel(z10);
                m mVar = m.f77947a;
            } catch (Throwable unused) {
            }
        }
        try {
            b(runnable);
            m mVar2 = m.f77947a;
        } catch (Throwable unused2) {
        }
    }

    protected abstract void b(Runnable runnable);

    protected abstract void c(Runnable runnable, long j10);

    @Override // ca.d
    public void cancel(@NotNull Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        a(task, true);
    }

    @Override // ca.d
    public /* bridge */ /* synthetic */ void execute(@NotNull Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    @Override // ca.d
    public /* bridge */ /* synthetic */ boolean executeSafely(@NotNull Runnable runnable) {
        return super.executeSafely(runnable);
    }

    @Override // ca.d
    public /* bridge */ /* synthetic */ void schedule(@NotNull Runnable runnable, long j10, @NotNull TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j10, timeUnit);
    }

    @Override // ca.d
    public /* bridge */ /* synthetic */ boolean scheduleSafely(@NotNull Runnable runnable, long j10) {
        return super.scheduleSafely(runnable, j10);
    }

    @Override // ca.d
    public void schedule(@NotNull Runnable task, long j10) throws Throwable {
        Intrinsics.checkNotNullParameter(task, "task");
        a(task, false);
        c(task, j10);
    }

    @Override // ca.d
    public /* bridge */ /* synthetic */ boolean scheduleSafely(@NotNull Runnable runnable, long j10, @NotNull TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j10, timeUnit);
    }
}
