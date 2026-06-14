package ia;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f55347a = new AtomicBoolean(false);

    public boolean isCanceled() {
        return this.f55347a.get();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isCanceled()) {
            return;
        }
        runTask();
    }

    public abstract void runTask();

    public void setCancel(boolean z10) {
        this.f55347a.set(z10);
    }
}
