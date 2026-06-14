package kotlinx.coroutines;

import com.facebook.internal.AnalyticsEvents;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.DispatchedContinuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class CancellableContinuationImpl<T> extends w implements CancellableContinuation, kotlin.coroutines.jvm.internal.b, j1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78379g = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78380h = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78381i = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final jc.c f78382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CoroutineContext f78383f;

    public CancellableContinuationImpl(@NotNull jc.c<? super T> cVar, int i10) {
        super(i10);
        this.f78382e = cVar;
        this.f78383f = cVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f78456a;
    }

    private final Void b(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void c(kotlinx.coroutines.internal.t tVar, Throwable th) {
        int i10 = f78379g.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            tVar.onCancellation(i10, th, getContext());
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean d(Throwable th) {
        if (!n()) {
            return false;
        }
        jc.c cVar = this.f78382e;
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((DispatchedContinuation) cVar).postponeCancellation$kotlinx_coroutines_core(th);
    }

    private final void e() {
        if (n()) {
            return;
        }
        detachChild$kotlinx_coroutines_core();
    }

    private final void f(int i10) {
        if (s()) {
            return;
        }
        DispatchedTaskKt.dispatch(this, i10);
    }

    private final z g() {
        return (z) f78381i.get(this);
    }

    private final String h() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return state$kotlinx_coroutines_core instanceof u0 ? "Active" : state$kotlinx_coroutines_core instanceof i ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_COMPLETED;
    }

    private final z l() {
        Job job = (Job) getContext().get(Job.Q8);
        if (job == null) {
            return null;
        }
        z zVarInvokeOnCompletion$default = JobKt__JobKt.invokeOnCompletion$default(job, false, new j(this), 1, null);
        androidx.concurrent.futures.a.a(f78381i, this, null, zVarInvokeOnCompletion$default);
        return zVarInvokeOnCompletion$default;
    }

    private final void m(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78380h;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof b) {
                if (androidx.concurrent.futures.a.a(f78380h, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof f) || (obj2 instanceof kotlinx.coroutines.internal.t)) {
                o(obj, obj2);
            } else {
                if (obj2 instanceof m) {
                    m mVar = (m) obj2;
                    if (!mVar.makeHandled()) {
                        o(obj, obj2);
                    }
                    if (obj2 instanceof i) {
                        if (!(obj2 instanceof m)) {
                            mVar = null;
                        }
                        Throwable th = mVar != null ? mVar.f79006a : null;
                        if (obj instanceof f) {
                            callCancelHandler((f) obj, th);
                            return;
                        } else {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            c((kotlinx.coroutines.internal.t) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj2;
                    if (completedContinuation.f78385b != null) {
                        o(obj, obj2);
                    }
                    if (obj instanceof kotlinx.coroutines.internal.t) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    f fVar = (f) obj;
                    if (completedContinuation.getCancelled()) {
                        callCancelHandler(fVar, completedContinuation.f78388e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.a.a(f78380h, this, obj2, CompletedContinuation.copy$default(completedContinuation, null, fVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof kotlinx.coroutines.internal.t) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.a.a(f78380h, this, obj2, new CompletedContinuation(obj2, (f) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean n() {
        if (DispatchedTaskKt.isReusableMode(this.f79148c)) {
            jc.c cVar = this.f78382e;
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((DispatchedContinuation) cVar).isReusable$kotlinx_coroutines_core()) {
                return true;
            }
        }
        return false;
    }

    private final void o(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m q(oc.l lVar, Throwable th, Object obj, CoroutineContext coroutineContext) {
        lVar.invoke(th);
        return kotlin.m.f77947a;
    }

    private final Object r(u0 u0Var, Object obj, int i10, oc.q qVar, Object obj2) {
        if (obj instanceof m) {
            return obj;
        }
        if (!DispatchedTaskKt.isCancellableMode(i10) && obj2 == null) {
            return obj;
        }
        if (qVar == null && !(u0Var instanceof f) && obj2 == null) {
            return obj;
        }
        return new CompletedContinuation(obj, u0Var instanceof f ? (f) u0Var : null, qVar, obj2, null, 16, null);
    }

    public static /* synthetic */ void resumeImpl$kotlinx_coroutines_core$default(CancellableContinuationImpl cancellableContinuationImpl, Object obj, int i10, oc.q qVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            qVar = null;
        }
        cancellableContinuationImpl.resumeImpl$kotlinx_coroutines_core(obj, i10, qVar);
    }

    private final boolean s() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f78379g;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f78379g.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final kotlinx.coroutines.internal.u t(Object obj, Object obj2, oc.q qVar) {
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78380h;
        do {
            obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof u0)) {
                if ((obj3 instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) obj3).f78387d == obj2) {
                    return h.f78909a;
                }
                return null;
            }
        } while (!androidx.concurrent.futures.a.a(f78380h, this, obj3, r((u0) obj3, obj, this.f79148c, qVar, obj2)));
        e();
        return h.f78909a;
    }

    private final boolean u() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f78379g;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f78379g.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    public final void callCancelHandler(@NotNull f fVar, @Nullable Throwable th) {
        try {
            fVar.invoke(th);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final <R> void callOnCancellation(@NotNull oc.q qVar, @NotNull Throwable th, R r10) {
        try {
            qVar.invoke(th, r10, getContext());
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public boolean cancel(@Nullable Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78380h;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof u0)) {
                return false;
            }
        } while (!androidx.concurrent.futures.a.a(f78380h, this, obj, new i(this, th, (obj instanceof f) || (obj instanceof kotlinx.coroutines.internal.t))));
        u0 u0Var = (u0) obj;
        if (u0Var instanceof f) {
            callCancelHandler((f) obj, th);
        } else if (u0Var instanceof kotlinx.coroutines.internal.t) {
            c((kotlinx.coroutines.internal.t) obj, th);
        }
        e();
        f(this.f79148c);
        return true;
    }

    @Override // kotlinx.coroutines.w
    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable Object obj, @NotNull Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78380h;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof u0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof m) {
                return;
            }
            if (obj2 instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj2;
                if (completedContinuation.getCancelled()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (androidx.concurrent.futures.a.a(f78380h, this, obj2, CompletedContinuation.copy$default(completedContinuation, null, null, null, null, th, 15, null))) {
                    completedContinuation.invokeHandlers(this, th);
                    return;
                }
            } else if (androidx.concurrent.futures.a.a(f78380h, this, obj2, new CompletedContinuation(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void completeResume(@NotNull Object obj) {
        f(this.f79148c);
    }

    public final void detachChild$kotlinx_coroutines_core() {
        z zVarG = g();
        if (zVarG == null) {
            return;
        }
        zVarG.dispose();
        f78381i.set(this, t0.f79141a);
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public kotlin.coroutines.jvm.internal.b getCallerFrame() {
        jc.c cVar = this.f78382e;
        if (cVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) cVar;
        }
        return null;
    }

    @Override // kotlinx.coroutines.CancellableContinuation, jc.c
    @NotNull
    public CoroutineContext getContext() {
        return this.f78383f;
    }

    @NotNull
    public Throwable getContinuationCancellationCause(@NotNull Job job) {
        return job.getCancellationException();
    }

    @Override // kotlinx.coroutines.w
    @NotNull
    public final jc.c<T> getDelegate$kotlinx_coroutines_core() {
        return this.f78382e;
    }

    @Override // kotlinx.coroutines.w
    @Nullable
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable Object obj) {
        Throwable exceptionalResult$kotlinx_coroutines_core = super.getExceptionalResult$kotlinx_coroutines_core(obj);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            return exceptionalResult$kotlinx_coroutines_core;
        }
        return null;
    }

    @Nullable
    public final Object getResult() {
        Job job;
        boolean zN = n();
        if (u()) {
            if (g() == null) {
                l();
            }
            if (zN) {
                releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            }
            return kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        }
        if (zN) {
            releaseClaimedReusableContinuation$kotlinx_coroutines_core();
        }
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof m) {
            throw ((m) state$kotlinx_coroutines_core).f79006a;
        }
        if (!DispatchedTaskKt.isCancellableMode(this.f79148c) || (job = (Job) getContext().get(Job.Q8)) == null || job.isActive()) {
            return getSuccessfulResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core);
        }
        CancellationException cancellationException = job.getCancellationException();
        cancelCompletedResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core, cancellationException);
        throw cancellationException;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        return f78380h.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.w
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable Object obj) {
        return obj instanceof CompletedContinuation ? (T) ((CompletedContinuation) obj).f78384a : obj;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void initCancellability() {
        z zVarL = l();
        if (zVarL != null && isCompleted()) {
            zVarL.dispose();
            f78381i.set(this, t0.f79141a);
        }
    }

    @Override // kotlinx.coroutines.j1
    public void invokeOnCancellation(@NotNull kotlinx.coroutines.internal.t tVar, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f78379g;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        m(tVar);
    }

    public final void invokeOnCancellationInternal$kotlinx_coroutines_core(@NotNull f fVar) {
        m(fVar);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public boolean isActive() {
        return getState$kotlinx_coroutines_core() instanceof u0;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public boolean isCancelled() {
        return getState$kotlinx_coroutines_core() instanceof i;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public boolean isCompleted() {
        return !(getState$kotlinx_coroutines_core() instanceof u0);
    }

    protected String p() {
        return "CancellableContinuation";
    }

    public final void parentCancelled$kotlinx_coroutines_core(@NotNull Throwable th) {
        if (d(th)) {
            return;
        }
        cancel(th);
        e();
    }

    public final void releaseClaimedReusableContinuation$kotlinx_coroutines_core() {
        Throwable thTryReleaseClaimedContinuation$kotlinx_coroutines_core;
        jc.c cVar = this.f78382e;
        DispatchedContinuation dispatchedContinuation = cVar instanceof DispatchedContinuation ? (DispatchedContinuation) cVar : null;
        if (dispatchedContinuation == null || (thTryReleaseClaimedContinuation$kotlinx_coroutines_core = dispatchedContinuation.tryReleaseClaimedContinuation$kotlinx_coroutines_core(this)) == null) {
            return;
        }
        detachChild$kotlinx_coroutines_core();
        cancel(thTryReleaseClaimedContinuation$kotlinx_coroutines_core);
    }

    public final boolean resetStateReusable() {
        Object obj = f78380h.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).f78387d != null) {
            detachChild$kotlinx_coroutines_core();
            return false;
        }
        f78379g.set(this, 536870911);
        f78380h.set(this, b.f78456a);
        return true;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void resume(T t10, @Nullable final oc.l lVar) {
        resumeImpl$kotlinx_coroutines_core(t10, this.f79148c, lVar != null ? new oc.q() { // from class: kotlinx.coroutines.g
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CancellableContinuationImpl.q(lVar, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        } : null);
    }

    public final <R> void resumeImpl$kotlinx_coroutines_core(R r10, int i10, @Nullable oc.q qVar) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78380h;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof u0)) {
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    if (iVar.makeResumed()) {
                        if (qVar != null) {
                            callOnCancellation(qVar, iVar.f79006a, r10);
                            return;
                        }
                        return;
                    }
                }
                b(r10);
                throw new KotlinNothingValueException();
            }
        } while (!androidx.concurrent.futures.a.a(f78380h, this, obj, r((u0) obj, r10, i10, qVar, null)));
        e();
        f(i10);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void resumeUndispatched(@NotNull CoroutineDispatcher coroutineDispatcher, T t10) {
        jc.c cVar = this.f78382e;
        DispatchedContinuation dispatchedContinuation = cVar instanceof DispatchedContinuation ? (DispatchedContinuation) cVar : null;
        resumeImpl$kotlinx_coroutines_core$default(this, t10, (dispatchedContinuation != null ? dispatchedContinuation.f78922e : null) == coroutineDispatcher ? 4 : this.f79148c, null, 4, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void resumeUndispatchedWithException(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Throwable th) {
        jc.c cVar = this.f78382e;
        DispatchedContinuation dispatchedContinuation = cVar instanceof DispatchedContinuation ? (DispatchedContinuation) cVar : null;
        resumeImpl$kotlinx_coroutines_core$default(this, new m(th, false, 2, null), (dispatchedContinuation != null ? dispatchedContinuation.f78922e : null) == coroutineDispatcher ? 4 : this.f79148c, null, 4, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation, jc.c
    public void resumeWith(@NotNull Object obj) {
        resumeImpl$kotlinx_coroutines_core$default(this, CompletionStateKt.toState(obj, this), this.f79148c, null, 4, null);
    }

    @Override // kotlinx.coroutines.w
    @Nullable
    public Object takeState$kotlinx_coroutines_core() {
        return getState$kotlinx_coroutines_core();
    }

    @NotNull
    public String toString() {
        return p() + '(' + DebugStringsKt.toDebugString(this.f78382e) + "){" + h() + "}@" + DebugStringsKt.getHexAddress(this);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    @Nullable
    public Object tryResume(T t10, @Nullable Object obj) {
        return t(t10, obj, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    @Nullable
    public Object tryResumeWithException(@NotNull Throwable th) {
        return t(new m(th, false, 2, null), null, null);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public <R extends T> void resume(R r10, @Nullable oc.q qVar) {
        resumeImpl$kotlinx_coroutines_core(r10, this.f79148c, qVar);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    @Nullable
    public <R extends T> Object tryResume(R r10, @Nullable Object obj, @Nullable oc.q qVar) {
        return t(r10, obj, qVar);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void invokeOnCancellation(@NotNull oc.l lVar) {
        CancellableContinuationKt.invokeOnCancellation(this, new f.a(lVar));
    }
}
