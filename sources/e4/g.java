package e4;

import com.helpshift.log.HSLogger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f54466a;

    public g(ExecutorService executorService) {
        this.f54466a = executorService;
    }

    @Override // e4.b
    public AtomicBoolean submit(Runnable runnable) {
        try {
            t4.f fVar = new t4.f(runnable);
            this.f54466a.submit(fVar);
            return fVar.f82608b;
        } catch (Exception e10) {
            HSLogger.e("HSThreader", "Error while submitting request.", e10);
            return new AtomicBoolean(false);
        }
    }
}
