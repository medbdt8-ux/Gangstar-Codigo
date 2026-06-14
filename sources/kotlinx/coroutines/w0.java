package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class w0 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CancellableContinuationImpl f79149f;

    public w0(@NotNull CancellableContinuationImpl<Object> cancellableContinuationImpl) {
        this.f79149f = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return false;
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        Object state$kotlinx_coroutines_core = getJob().getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof m) {
            CancellableContinuationImpl cancellableContinuationImpl = this.f79149f;
            Result.a aVar = Result.f77513a;
            cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(((m) state$kotlinx_coroutines_core).f79006a)));
        } else {
            CancellableContinuationImpl cancellableContinuationImpl2 = this.f79149f;
            Result.a aVar2 = Result.f77513a;
            cancellableContinuationImpl2.resumeWith(Result.m8231constructorimpl(JobSupportKt.unboxState(state$kotlinx_coroutines_core)));
        }
    }
}
