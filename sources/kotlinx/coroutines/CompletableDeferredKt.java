package kotlinx.coroutines;

import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CompletableDeferredKt {
    @NotNull
    public static final <T> CompletableDeferred CompletableDeferred(@Nullable Job job) {
        return new l(job);
    }

    public static /* synthetic */ CompletableDeferred CompletableDeferred$default(Job job, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            job = null;
        }
        return CompletableDeferred(job);
    }

    public static final <T> boolean completeWith(@NotNull CompletableDeferred completableDeferred, @NotNull Object obj) {
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
        return thM8234exceptionOrNullimpl == null ? completableDeferred.complete(obj) : completableDeferred.completeExceptionally(thM8234exceptionOrNullimpl);
    }

    @NotNull
    public static final <T> CompletableDeferred CompletableDeferred(T t10) {
        l lVar = new l(null);
        lVar.complete(t10);
        return lVar;
    }
}
