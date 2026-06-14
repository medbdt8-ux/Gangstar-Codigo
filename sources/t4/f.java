package t4;

import com.helpshift.log.HSLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f82607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f82608b = new AtomicBoolean(false);

    public f(Runnable runnable) {
        this.f82607a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                this.f82608b.compareAndSet(false, true);
                this.f82607a.run();
            } catch (Exception e10) {
                HSLogger.e("SfeWrpRnnble", "Error running operation", e10);
            }
        } finally {
            this.f82608b.compareAndSet(true, false);
        }
    }
}
