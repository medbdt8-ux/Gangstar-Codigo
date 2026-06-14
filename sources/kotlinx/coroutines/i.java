package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78912c = AtomicIntegerFieldUpdater.newUpdater(i.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public i(@NotNull jc.c<?> cVar, @Nullable Throwable th, boolean z10) {
        if (th == null) {
            th = new CancellationException("Continuation " + cVar + " was cancelled normally");
        }
        super(th, z10);
    }

    public final boolean makeResumed() {
        return f78912c.compareAndSet(this, 0, 1);
    }
}
