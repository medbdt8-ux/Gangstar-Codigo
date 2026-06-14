package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CompletionStateKt {
    @NotNull
    public static final <T> Object recoverResult(@Nullable Object obj, @NotNull jc.c<? super T> cVar) {
        if (!(obj instanceof m)) {
            return Result.m8231constructorimpl(obj);
        }
        Result.a aVar = Result.f77513a;
        return Result.m8231constructorimpl(ResultKt.createFailure(((m) obj).f79006a));
    }

    @Nullable
    public static final <T> Object toState(@NotNull Object obj) {
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
        return thM8234exceptionOrNullimpl == null ? obj : new m(thM8234exceptionOrNullimpl, false, 2, null);
    }

    @Nullable
    public static final <T> Object toState(@NotNull Object obj, @NotNull CancellableContinuation cancellableContinuation) {
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
        return thM8234exceptionOrNullimpl == null ? obj : new m(thM8234exceptionOrNullimpl, false, 2, null);
    }
}
