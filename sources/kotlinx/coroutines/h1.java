package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h1 extends kotlinx.coroutines.internal.s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ThreadLocal f78911f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public h1(@NotNull CoroutineContext coroutineContext, @NotNull jc.c<Object> cVar) {
        i1 i1Var = i1.f78914a;
        super(coroutineContext.get(i1Var) == null ? coroutineContext.plus(i1Var) : coroutineContext, cVar);
        this.f78911f = new ThreadLocal();
        if (cVar.getContext().get(ContinuationInterceptor.O8) instanceof CoroutineDispatcher) {
            return;
        }
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(coroutineContext, null);
        ThreadContextKt.restoreThreadContext(coroutineContext, objUpdateThreadContext);
        saveThreadContext(coroutineContext, objUpdateThreadContext);
    }

    private final void S() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f78911f.get();
            if (pair != null) {
                ThreadContextKt.restoreThreadContext((CoroutineContext) pair.component1(), pair.component2());
            }
            this.f78911f.remove();
        }
    }

    @Override // kotlinx.coroutines.internal.s, kotlinx.coroutines.AbstractCoroutine
    protected void Q(Object obj) {
        S();
        Object objRecoverResult = CompletionStateKt.recoverResult(obj, this.f78989e);
        jc.c cVar = this.f78989e;
        CoroutineContext context = cVar.getContext();
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, null);
        h1 h1VarUpdateUndispatchedCompletion = objUpdateThreadContext != ThreadContextKt.f78950a ? CoroutineContextKt.updateUndispatchedCompletion(cVar, context, objUpdateThreadContext) : null;
        try {
            this.f78989e.resumeWith(objRecoverResult);
            kotlin.m mVar = kotlin.m.f77947a;
        } finally {
            if (h1VarUpdateUndispatchedCompletion == null || h1VarUpdateUndispatchedCompletion.clearThreadContext()) {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
            }
        }
    }

    @Override // kotlinx.coroutines.internal.s
    public void afterCompletionUndispatched() {
        S();
    }

    public final boolean clearThreadContext() {
        boolean z10 = this.threadLocalIsSet && this.f78911f.get() == null;
        this.f78911f.remove();
        return !z10;
    }

    public final void saveThreadContext(@NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        this.threadLocalIsSet = true;
        this.f78911f.set(TuplesKt.to(coroutineContext, obj));
    }
}
