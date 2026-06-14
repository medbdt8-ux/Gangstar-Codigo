package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ParentJob extends Job {

    public static final class DefaultImpls {
        public static <R> R fold(@NotNull ParentJob parentJob, R r10, @NotNull oc.p pVar) {
            return (R) Job.DefaultImpls.fold(parentJob, r10, pVar);
        }

        @Nullable
        public static <E extends CoroutineContext.Element> E get(@NotNull ParentJob parentJob, @NotNull CoroutineContext.a aVar) {
            return (E) Job.DefaultImpls.get(parentJob, aVar);
        }

        @NotNull
        public static CoroutineContext minusKey(@NotNull ParentJob parentJob, @NotNull CoroutineContext.a aVar) {
            return Job.DefaultImpls.minusKey(parentJob, aVar);
        }

        @NotNull
        public static CoroutineContext plus(@NotNull ParentJob parentJob, @NotNull CoroutineContext coroutineContext) {
            return Job.DefaultImpls.plus(parentJob, coroutineContext);
        }

        @NotNull
        public static Job plus(@NotNull ParentJob parentJob, @NotNull Job job) {
            return Job.DefaultImpls.plus((Job) parentJob, job);
        }
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* synthetic */ ChildHandle attachChild(@NotNull ChildJob childJob);

    @Override // kotlinx.coroutines.Job
    /* synthetic */ void cancel();

    @Override // kotlinx.coroutines.Job
    /* synthetic */ void cancel(@Nullable CancellationException cancellationException);

    @Override // kotlinx.coroutines.Job
    /* synthetic */ boolean cancel(Throwable th);

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    /* synthetic */ Object fold(Object obj, @NotNull oc.p pVar);

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    /* synthetic */ CoroutineContext.Element get(@NotNull CoroutineContext.a aVar);

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* synthetic */ CancellationException getCancellationException();

    @NotNull
    CancellationException getChildJobCancellationCause();

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* synthetic */ kotlin.sequences.f getChildren();

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element
    @NotNull
    /* synthetic */ CoroutineContext.a getKey();

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* synthetic */ kotlinx.coroutines.selects.b getOnJoin();

    @Override // kotlinx.coroutines.Job
    @Nullable
    /* synthetic */ Job getParent();

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* synthetic */ z invokeOnCompletion(@NotNull oc.l lVar);

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* synthetic */ z invokeOnCompletion(boolean z10, boolean z11, @NotNull oc.l lVar);

    /* synthetic */ boolean isActive();

    @Override // kotlinx.coroutines.Job
    /* synthetic */ boolean isCancelled();

    @Override // kotlinx.coroutines.Job
    /* synthetic */ boolean isCompleted();

    @Override // kotlinx.coroutines.Job
    @Nullable
    /* synthetic */ Object join(@NotNull jc.c cVar);

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext minusKey(@NotNull CoroutineContext.a aVar);

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext plus(@NotNull CoroutineContext coroutineContext);

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* synthetic */ Job plus(@NotNull Job job);

    @Override // kotlinx.coroutines.Job
    /* synthetic */ boolean start();
}
