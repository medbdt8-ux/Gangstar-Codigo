package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface CancellableContinuation extends jc.c {

    public static final class DefaultImpls {
        public static /* synthetic */ boolean cancel$default(CancellableContinuation cancellableContinuation, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return cancellableContinuation.cancel(th);
        }

        public static /* synthetic */ Object tryResume$default(CancellableContinuation cancellableContinuation, Object obj, Object obj2, int i10, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i10 & 2) != 0) {
                obj2 = null;
            }
            return cancellableContinuation.tryResume(obj, obj2);
        }
    }

    boolean cancel(@Nullable Throwable th);

    void completeResume(@NotNull Object obj);

    @Override // jc.c
    @NotNull
    /* synthetic */ CoroutineContext getContext();

    void initCancellability();

    void invokeOnCancellation(@NotNull oc.l lVar);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    void resume(Object obj, @Nullable oc.l lVar);

    <R> void resume(R r10, @Nullable oc.q qVar);

    void resumeUndispatched(@NotNull CoroutineDispatcher coroutineDispatcher, Object obj);

    void resumeUndispatchedWithException(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Throwable th);

    @Override // jc.c
    /* synthetic */ void resumeWith(@NotNull Object obj);

    @Nullable
    Object tryResume(Object obj, @Nullable Object obj2);

    @Nullable
    <R> Object tryResume(R r10, @Nullable Object obj, @Nullable oc.q qVar);

    @Nullable
    Object tryResumeWithException(@NotNull Throwable th);
}
