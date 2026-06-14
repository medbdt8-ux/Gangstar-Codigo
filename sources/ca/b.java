package ca;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b implements Runnable, io.bidmachine.util.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f5117a = new AtomicBoolean(false);

    @Override // io.bidmachine.util.b
    public boolean isCanceled() {
        return this.f5117a.get();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isCanceled()) {
            return;
        }
        runTask();
    }

    public abstract void runTask();

    @Override // io.bidmachine.util.b
    public void setCancel(boolean z10) {
        this.f5117a.set(z10);
    }
}
