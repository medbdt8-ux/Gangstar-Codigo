package x9;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c extends a {
    protected abstract Handler b();

    protected boolean c() {
        return Looper.myLooper() == b().getLooper();
    }

    @Override // x9.a, x9.d
    public void cancel(@NonNull Runnable runnable) {
        super.cancel(runnable);
        b().removeCallbacks(runnable);
    }

    @Override // x9.a, x9.d
    public void execute(@NonNull Runnable runnable) {
        super.execute(runnable);
        if (c()) {
            runnable.run();
        } else {
            b().post(runnable);
        }
    }

    @Override // x9.a, x9.d
    public /* bridge */ /* synthetic */ void schedule(@NonNull Runnable runnable, long j10) {
        super.schedule(runnable, j10);
    }

    @Override // x9.a, x9.d
    public void schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
        super.schedule(runnable, j10, timeUnit);
        b().postDelayed(runnable, timeUnit.toMillis(j10));
    }
}
