package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v extends kotlinx.coroutines.internal.s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f79146f = AtomicIntegerFieldUpdater.newUpdater(v.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public v(@NotNull CoroutineContext coroutineContext, @NotNull jc.c<Object> cVar) {
        super(coroutineContext, cVar);
    }

    private final boolean T() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f79146f;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f79146f.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean U() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f79146f;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f79146f.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // kotlinx.coroutines.internal.s, kotlinx.coroutines.AbstractCoroutine
    protected void Q(Object obj) throws DispatchException {
        if (T()) {
            return;
        }
        DispatchedContinuationKt.resumeCancellableWith(kotlin.coroutines.intrinsics.a.intercepted(this.f78989e), CompletionStateKt.recoverResult(obj, this.f78989e));
    }

    @Override // kotlinx.coroutines.internal.s, kotlinx.coroutines.JobSupport
    protected void b(Object obj) throws DispatchException {
        Q(obj);
    }

    @Nullable
    public final Object getResult$kotlinx_coroutines_core() {
        if (U()) {
            return kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        }
        Object objUnboxState = JobSupportKt.unboxState(getState$kotlinx_coroutines_core());
        if (objUnboxState instanceof m) {
            throw ((m) objUnboxState).f79006a;
        }
        return objUnboxState;
    }
}
