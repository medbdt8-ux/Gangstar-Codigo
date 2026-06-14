package kotlinx.coroutines.flow.internal;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SafeCollector<T> extends ContinuationImpl implements kotlinx.coroutines.flow.f, kotlin.coroutines.jvm.internal.b {

    @NotNull
    public final CoroutineContext collectContext;
    public final int collectContextSize;

    @NotNull
    public final kotlinx.coroutines.flow.f collector;

    @Nullable
    private jc.c<? super kotlin.m> completion_;

    @Nullable
    private CoroutineContext lastEmissionContext;

    public SafeCollector(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull CoroutineContext coroutineContext) {
        super(f.f78879a, EmptyCoroutineContext.f77715a);
        this.collector = fVar;
        this.collectContext = coroutineContext;
        this.collectContextSize = ((Number) coroutineContext.fold(0, new p() { // from class: kotlinx.coroutines.flow.internal.i
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SafeCollector.c(((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue();
    }

    private final void b(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Object obj) {
        if (coroutineContext2 instanceof d) {
            e((d) coroutineContext2, obj);
        }
        SafeCollector_commonKt.checkContext(this, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(int i10, CoroutineContext.Element element) {
        return i10 + 1;
    }

    private final Object d(jc.c cVar, Object obj) {
        CoroutineContext context = cVar.getContext();
        JobKt.ensureActive(context);
        CoroutineContext coroutineContext = this.lastEmissionContext;
        if (coroutineContext != context) {
            b(context, coroutineContext, obj);
            this.lastEmissionContext = context;
        }
        this.completion_ = cVar;
        q qVar = SafeCollectorKt.f78870a;
        kotlinx.coroutines.flow.f fVar = this.collector;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = qVar.invoke(fVar, obj, this);
        if (!Intrinsics.areEqual(objInvoke, kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED())) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    private final void e(d dVar, Object obj) {
        throw new IllegalStateException(kotlin.text.j.trimIndent("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + dVar.f78878b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object emit(T t10, @NotNull jc.c<? super kotlin.m> cVar) {
        try {
            Object objD = d(cVar, t10);
            if (objD == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return objD == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objD : kotlin.m.f77947a;
        } catch (Throwable th) {
            this.lastEmissionContext = new d(th, cVar.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.b
    @Nullable
    public kotlin.coroutines.jvm.internal.b getCallerFrame() {
        jc.c<? super kotlin.m> cVar = this.completion_;
        if (cVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl, jc.c
    @NotNull
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.lastEmissionContext;
        return coroutineContext == null ? EmptyCoroutineContext.f77715a : coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.b
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected Object invokeSuspend(Object obj) {
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
        if (thM8234exceptionOrNullimpl != null) {
            this.lastEmissionContext = new d(thM8234exceptionOrNullimpl, getContext());
        }
        jc.c<? super kotlin.m> cVar = this.completion_;
        if (cVar != null) {
            cVar.resumeWith(obj);
        }
        return kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
