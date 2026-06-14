package w9;

import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f83161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f83162b;

    public b(int i10, @NonNull Runnable runnable) {
        this.f83161a = runnable;
        this.f83162b = new AtomicInteger(i10);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f83162b.decrementAndGet() > 0) {
            return;
        }
        this.f83161a.run();
    }
}
