package x9;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b implements Runnable, w9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f83269a = new AtomicBoolean(false);

    @Override // w9.a
    public boolean isCanceled() {
        return this.f83269a.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isCanceled()) {
            return;
        }
        runTask();
    }

    public abstract void runTask();

    @Override // w9.a
    public void setCancel(boolean z10) {
        this.f83269a.set(z10);
    }
}
