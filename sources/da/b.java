package da;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class b extends ca.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f54324a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Looper looper) {
        this(new Handler(looper));
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    private final boolean d() {
        return Intrinsics.areEqual(Looper.myLooper(), this.f54324a.getLooper());
    }

    @Override // ca.a
    protected void b(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.f54324a.removeCallbacks(task);
    }

    @Override // ca.a
    protected void c(Runnable task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (j10 > 0) {
            this.f54324a.postDelayed(task, j10);
        } else if (d()) {
            task.run();
        } else {
            this.f54324a.post(task);
        }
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
    public final Handler getHandler() {
        return this.f54324a;
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ void schedule(@NotNull Runnable runnable, long j10, @NotNull TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j10, timeUnit);
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ boolean scheduleSafely(@NotNull Runnable runnable, long j10) {
        return super.scheduleSafely(runnable, j10);
    }

    public b(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f54324a = handler;
    }

    @Override // ca.a, ca.d
    public /* bridge */ /* synthetic */ boolean scheduleSafely(@NotNull Runnable runnable, long j10, @NotNull TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j10, timeUnit);
    }
}
