package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractCoroutine<T> extends JobSupport implements Job, jc.c<T>, s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f78369c;

    public AbstractCoroutine(@NotNull CoroutineContext coroutineContext, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            s((Job) coroutineContext.get(Job.Q8));
        }
        this.f78369c = coroutineContext.plus(this);
    }

    public static /* synthetic */ void getContext$annotations() {
    }

    @Override // kotlinx.coroutines.JobSupport
    protected final void D(Object obj) {
        if (!(obj instanceof m)) {
            onCompleted(obj);
        } else {
            m mVar = (m) obj;
            R(mVar.f79006a, mVar.getHandled());
        }
    }

    protected void Q(Object obj) {
        b(obj);
    }

    protected void R(Throwable th, boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.JobSupport
    public String g() {
        return DebugStringsKt.getClassSimpleName(this) + " was cancelled";
    }

    @Override // jc.c
    @NotNull
    public final CoroutineContext getContext() {
        return this.f78369c;
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f78369c;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void handleOnCompletionException$kotlinx_coroutines_core(@NotNull Throwable th) {
        CoroutineExceptionHandlerKt.handleCoroutineException(this.f78369c, th);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job, kotlinx.coroutines.ChildJob, kotlinx.coroutines.ParentJob
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.JobSupport
    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        String coroutineName = CoroutineContextKt.getCoroutineName(this.f78369c);
        if (coroutineName == null) {
            return super.nameString$kotlinx_coroutines_core();
        }
        return '\"' + coroutineName + "\":" + super.nameString$kotlinx_coroutines_core();
    }

    protected void onCompleted(Object obj) {
    }

    @Override // jc.c
    public final void resumeWith(@NotNull Object obj) throws Throwable {
        Object objMakeCompletingOnce$kotlinx_coroutines_core = makeCompletingOnce$kotlinx_coroutines_core(CompletionStateKt.toState(obj));
        if (objMakeCompletingOnce$kotlinx_coroutines_core == JobSupportKt.f78445b) {
            return;
        }
        Q(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    public final <R> void start(@NotNull CoroutineStart coroutineStart, R r10, @NotNull oc.p pVar) {
        coroutineStart.invoke(pVar, r10, this);
    }
}
