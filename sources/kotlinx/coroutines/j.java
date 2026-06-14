package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class j extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CancellableContinuationImpl f78998f;

    public j(@NotNull CancellableContinuationImpl<?> cancellableContinuationImpl) {
        this.f78998f = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return true;
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        CancellableContinuationImpl cancellableContinuationImpl = this.f78998f;
        cancellableContinuationImpl.parentCancelled$kotlinx_coroutines_core(cancellableContinuationImpl.getContinuationCancellationCause(getJob()));
    }
}
