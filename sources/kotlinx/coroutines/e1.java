package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class e1 extends o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78615h = AtomicIntegerFieldUpdater.newUpdater(e1.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Thread f78616f = Thread.currentThread();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z f78617g;

    private final Void i(int i10) {
        throw new IllegalStateException(("Illegal state " + i10).toString());
    }

    public final void clearInterrupt() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f78615h;
        while (true) {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        i(i10);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (f78615h.compareAndSet(this, i10, 1)) {
                z zVar = this.f78617g;
                if (zVar != null) {
                    zVar.dispose();
                    return;
                }
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return true;
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f78615h;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return;
                }
                i(i10);
                throw new KotlinNothingValueException();
            }
        } while (!f78615h.compareAndSet(this, i10, 2));
        this.f78616f.interrupt();
        f78615h.set(this, 3);
    }

    public final void setup(@NotNull Job job) {
        int i10;
        this.f78617g = JobKt__JobKt.invokeOnCompletion$default(job, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f78615h;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2 || i10 == 3) {
                    return;
                }
                i(i10);
                throw new KotlinNothingValueException();
            }
        } while (!f78615h.compareAndSet(this, i10, 0));
    }
}
