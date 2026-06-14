package x9;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements d {
    private void a(Runnable runnable, boolean z10) {
        try {
            if (runnable instanceof w9.a) {
                ((w9.a) runnable).setCancel(z10);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // x9.d
    @CallSuper
    public void cancel(@NonNull Runnable runnable) {
        a(runnable, true);
    }

    @Override // x9.d
    @CallSuper
    public void execute(@NonNull Runnable runnable) {
        a(runnable, false);
    }

    @Override // x9.d
    public /* bridge */ /* synthetic */ void schedule(@NonNull Runnable runnable, long j10) {
        super.schedule(runnable, j10);
    }

    @Override // x9.d
    @CallSuper
    public void schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
        a(runnable, false);
    }
}
