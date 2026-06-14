package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.DispatchException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class s extends AbstractCoroutine implements kotlin.coroutines.jvm.internal.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jc.c f78989e;

    public s(@NotNull CoroutineContext coroutineContext, @NotNull jc.c<Object> cVar) {
        super(coroutineContext, true, true);
        this.f78989e = cVar;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    protected void Q(Object obj) {
        jc.c cVar = this.f78989e;
        cVar.resumeWith(CompletionStateKt.recoverResult(obj, cVar));
    }

    public void afterCompletionUndispatched() {
    }

    @Override // kotlinx.coroutines.JobSupport
    protected void b(Object obj) throws DispatchException {
        DispatchedContinuationKt.resumeCancellableWith(kotlin.coroutines.intrinsics.a.intercepted(this.f78989e), CompletionStateKt.recoverResult(obj, this.f78989e));
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        jc.c cVar = this.f78989e;
        if (cVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.JobSupport
    protected final boolean t() {
        return true;
    }
}
