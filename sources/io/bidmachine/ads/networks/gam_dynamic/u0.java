package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import io.bidmachine.core.Logger;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
class u0 implements t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f55736b = Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ScheduledExecutorService f55737a;

    public u0() {
        this(Executors.newScheduledThreadPool(f55736b));
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.t0
    public boolean execute(@NonNull Runnable runnable) {
        return execute(runnable, 0L);
    }

    public u0(@NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f55737a = scheduledExecutorService;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.t0
    public boolean execute(@NonNull Runnable runnable, long j10) {
        try {
            this.f55737a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
            return true;
        } catch (Throwable th) {
            Logger.w(th);
            return false;
        }
    }
}
