package e4;

import com.helpshift.log.HSLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f54467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f54468b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f54469c = new AtomicBoolean(false);

    public h(Runnable runnable) {
        this.f54467a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f54468b) {
            try {
                try {
                    this.f54467a.run();
                } finally {
                    this.f54469c.set(true);
                    this.f54468b.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void waitForCompletion() {
        synchronized (this.f54468b) {
            while (!this.f54469c.get()) {
                try {
                    this.f54468b.wait();
                } catch (InterruptedException e10) {
                    HSLogger.d("NotifyingRunnable", "Exception in NotifyingRunnable", e10);
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
