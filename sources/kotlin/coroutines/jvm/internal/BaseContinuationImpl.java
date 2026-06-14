package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class BaseContinuationImpl implements jc.c<Object>, b, Serializable {

    @Nullable
    private final jc.c<Object> completion;

    public BaseContinuationImpl(@Nullable jc.c<Object> cVar) {
        this.completion = cVar;
    }

    @NotNull
    public jc.c<m> create(@NotNull jc.c<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public b getCallerFrame() {
        jc.c<Object> cVar = this.completion;
        if (cVar instanceof b) {
            return (b) cVar;
        }
        return null;
    }

    @Nullable
    public final jc.c<Object> getCompletion() {
        return this.completion;
    }

    @Override // jc.c
    @NotNull
    public abstract /* synthetic */ CoroutineContext getContext();

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return DebugMetadataKt.getStackTraceElement(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected void releaseIntercepted() {
    }

    @Override // jc.c
    public final void resumeWith(@NotNull Object obj) {
        Object objInvokeSuspend;
        jc.c<Object> cVar = this;
        while (true) {
            DebugProbesKt.probeCoroutineResumed(cVar);
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) cVar;
            jc.c<Object> cVar2 = baseContinuationImpl.completion;
            Intrinsics.checkNotNull(cVar2);
            try {
                objInvokeSuspend = baseContinuationImpl.invokeSuspend(obj);
            } catch (Throwable th) {
                Result.a aVar = Result.f77513a;
                obj = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            if (objInvokeSuspend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                return;
            }
            obj = Result.m8231constructorimpl(objInvokeSuspend);
            baseContinuationImpl.releaseIntercepted();
            if (!(cVar2 instanceof BaseContinuationImpl)) {
                cVar2.resumeWith(obj);
                return;
            }
            cVar = cVar2;
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    @NotNull
    public jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
