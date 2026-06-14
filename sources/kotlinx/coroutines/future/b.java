package kotlinx.coroutines.future;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.coroutines.CoroutineContext;
import kotlin.m;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class b extends AbstractCoroutine implements BiFunction {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CompletableFuture f78905e;

    public b(@NotNull CoroutineContext coroutineContext, @NotNull CompletableFuture<Object> completableFuture) {
        super(coroutineContext, true, true);
        this.f78905e = completableFuture;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    protected void R(Throwable th, boolean z10) {
        this.f78905e.completeExceptionally(th);
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
        apply(obj, (Throwable) obj2);
        return m.f77947a;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    protected void onCompleted(Object obj) {
        this.f78905e.complete(obj);
    }

    public void apply(@Nullable Object obj, @Nullable Throwable th) {
        Job.DefaultImpls.cancel$default((Job) this, (CancellationException) null, 1, (Object) null);
    }
}
