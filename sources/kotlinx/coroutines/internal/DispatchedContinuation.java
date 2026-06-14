package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.c1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DispatchedContinuation<T> extends kotlinx.coroutines.w implements kotlin.coroutines.jvm.internal.b, jc.c<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78921i = AtomicReferenceFieldUpdater.newUpdater(DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CoroutineDispatcher f78922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jc.c f78923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f78924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f78925h;

    public DispatchedContinuation(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull jc.c<? super T> cVar) {
        super(-1);
        this.f78922e = coroutineDispatcher;
        this.f78923f = cVar;
        this.f78924g = DispatchedContinuationKt.f78926a;
        this.f78925h = ThreadContextKt.threadContextElements(getContext());
    }

    private final CancellableContinuationImpl a() {
        Object obj = f78921i.get(this);
        if (obj instanceof CancellableContinuationImpl) {
            return (CancellableContinuationImpl) obj;
        }
        return null;
    }

    public static /* synthetic */ void get_state$kotlinx_coroutines_core$annotations() {
    }

    public final void awaitReusability$kotlinx_coroutines_core() {
        while (f78921i.get(this) == DispatchedContinuationKt.f78927b) {
        }
    }

    @Nullable
    public final CancellableContinuationImpl<T> claimReusableCancellableContinuation$kotlinx_coroutines_core() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78921i;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f78921i.set(this, DispatchedContinuationKt.f78927b);
                return null;
            }
            if (obj instanceof CancellableContinuationImpl) {
                if (androidx.concurrent.futures.a.a(f78921i, this, obj, DispatchedContinuationKt.f78927b)) {
                    return (CancellableContinuationImpl) obj;
                }
            } else if (obj != DispatchedContinuationKt.f78927b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void dispatchYield$kotlinx_coroutines_core(@NotNull CoroutineContext coroutineContext, T t10) {
        this.f78924g = t10;
        this.f79148c = 1;
        this.f78922e.dispatchYield(coroutineContext, this);
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public kotlin.coroutines.jvm.internal.b getCallerFrame() {
        jc.c cVar = this.f78923f;
        if (cVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) cVar;
        }
        return null;
    }

    @Override // jc.c
    @NotNull
    public CoroutineContext getContext() {
        return this.f78923f.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final boolean isReusable$kotlinx_coroutines_core() {
        return f78921i.get(this) != null;
    }

    public final boolean postponeCancellation$kotlinx_coroutines_core(@NotNull Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78921i;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            u uVar = DispatchedContinuationKt.f78927b;
            if (Intrinsics.areEqual(obj, uVar)) {
                if (androidx.concurrent.futures.a.a(f78921i, this, uVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.a.a(f78921i, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void release$kotlinx_coroutines_core() {
        awaitReusability$kotlinx_coroutines_core();
        CancellableContinuationImpl cancellableContinuationImplA = a();
        if (cancellableContinuationImplA != null) {
            cancellableContinuationImplA.detachChild$kotlinx_coroutines_core();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008b A[Catch: all -> 0x0061, DONT_GENERATE, TryCatch #1 {all -> 0x0061, blocks: (B:9:0x0038, B:11:0x0046, B:13:0x004c, B:28:0x0091, B:16:0x0063, B:18:0x0073, B:22:0x0080, B:24:0x0085, B:27:0x008e, B:26:0x008b, B:33:0x00a2, B:35:0x00a7, B:38:0x00b0, B:39:0x00b3, B:37:0x00ad, B:21:0x0079), top: B:48:0x0038, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resumeCancellableWith$kotlinx_coroutines_core(@org.jetbrains.annotations.NotNull java.lang.Object r7) throws kotlinx.coroutines.DispatchException {
        /*
            r6 = this;
            java.lang.Object r0 = kotlinx.coroutines.CompletionStateKt.toState(r7)
            kotlinx.coroutines.CoroutineDispatcher r1 = r6.f78922e
            kotlin.coroutines.CoroutineContext r2 = r6.getContext()
            boolean r1 = kotlinx.coroutines.internal.DispatchedContinuationKt.safeIsDispatchNeeded(r1, r2)
            r2 = 1
            if (r1 == 0) goto L20
            r6.f78924g = r0
            r6.f79148c = r2
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.f78922e
            kotlin.coroutines.CoroutineContext r0 = r6.getContext()
            kotlinx.coroutines.internal.DispatchedContinuationKt.safeDispatch(r7, r0, r6)
            goto Lbb
        L20:
            kotlinx.coroutines.c1 r1 = kotlinx.coroutines.c1.f78461a
            kotlinx.coroutines.EventLoop r1 = r1.getEventLoop$kotlinx_coroutines_core()
            boolean r3 = r1.isUnconfinedLoopActive()
            if (r3 == 0) goto L35
            r6.f78924g = r0
            r6.f79148c = r2
            r1.dispatchUnconfined(r6)
            goto Lbb
        L35:
            r1.incrementUseCount(r2)
            kotlin.coroutines.CoroutineContext r3 = r6.getContext()     // Catch: java.lang.Throwable -> L61
            kotlinx.coroutines.Job$a r4 = kotlinx.coroutines.Job.Q8     // Catch: java.lang.Throwable -> L61
            kotlin.coroutines.CoroutineContext$Element r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L61
            kotlinx.coroutines.Job r3 = (kotlinx.coroutines.Job) r3     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L63
            boolean r4 = r3.isActive()     // Catch: java.lang.Throwable -> L61
            if (r4 != 0) goto L63
            java.util.concurrent.CancellationException r7 = r3.getCancellationException()     // Catch: java.lang.Throwable -> L61
            r6.cancelCompletedResult$kotlinx_coroutines_core(r0, r7)     // Catch: java.lang.Throwable -> L61
            kotlin.Result$a r0 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = kotlin.Result.m8231constructorimpl(r7)     // Catch: java.lang.Throwable -> L61
            r6.resumeWith(r7)     // Catch: java.lang.Throwable -> L61
            goto L91
        L61:
            r7 = move-exception
            goto Lb4
        L63:
            jc.c r0 = r6.f78923f     // Catch: java.lang.Throwable -> L61
            java.lang.Object r3 = r6.f78925h     // Catch: java.lang.Throwable -> L61
            kotlin.coroutines.CoroutineContext r4 = r0.getContext()     // Catch: java.lang.Throwable -> L61
            java.lang.Object r3 = kotlinx.coroutines.internal.ThreadContextKt.updateThreadContext(r4, r3)     // Catch: java.lang.Throwable -> L61
            kotlinx.coroutines.internal.u r5 = kotlinx.coroutines.internal.ThreadContextKt.f78950a     // Catch: java.lang.Throwable -> L61
            if (r3 == r5) goto L78
            kotlinx.coroutines.h1 r0 = kotlinx.coroutines.CoroutineContextKt.updateUndispatchedCompletion(r0, r4, r3)     // Catch: java.lang.Throwable -> L61
            goto L79
        L78:
            r0 = 0
        L79:
            jc.c r5 = r6.f78923f     // Catch: java.lang.Throwable -> La1
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> La1
            kotlin.m r7 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> La1
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L8b
            boolean r7 = r0.clearThreadContext()     // Catch: java.lang.Throwable -> L61
            if (r7 == 0) goto L8e
        L8b:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r4, r3)     // Catch: java.lang.Throwable -> L61
        L8e:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)     // Catch: java.lang.Throwable -> L61
        L91:
            boolean r7 = r1.processUnconfinedEvent()     // Catch: java.lang.Throwable -> L61
            if (r7 != 0) goto L91
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
        L9a:
            r1.decrementUseCount(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            goto Lbb
        La1:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto Lad
            boolean r0 = r0.clearThreadContext()     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto Lb0
        Lad:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r4, r3)     // Catch: java.lang.Throwable -> L61
        Lb0:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)     // Catch: java.lang.Throwable -> L61
            throw r7     // Catch: java.lang.Throwable -> L61
        Lb4:
            r6.handleFatalException$kotlinx_coroutines_core(r7)     // Catch: java.lang.Throwable -> Lbc
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            goto L9a
        Lbb:
            return
        Lbc:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.decrementUseCount(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.DispatchedContinuation.resumeCancellableWith$kotlinx_coroutines_core(java.lang.Object):void");
    }

    public final boolean resumeCancelled$kotlinx_coroutines_core(@Nullable Object obj) {
        Job job = (Job) getContext().get(Job.Q8);
        if (job == null || job.isActive()) {
            return false;
        }
        CancellationException cancellationException = job.getCancellationException();
        cancelCompletedResult$kotlinx_coroutines_core(obj, cancellationException);
        Result.a aVar = Result.f77513a;
        resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(cancellationException)));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resumeUndispatchedWith$kotlinx_coroutines_core(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            jc.c r0 = r5.f78923f
            java.lang.Object r1 = r5.f78925h
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            java.lang.Object r1 = kotlinx.coroutines.internal.ThreadContextKt.updateThreadContext(r2, r1)
            kotlinx.coroutines.internal.u r3 = kotlinx.coroutines.internal.ThreadContextKt.f78950a
            if (r1 == r3) goto L15
            kotlinx.coroutines.h1 r0 = kotlinx.coroutines.CoroutineContextKt.updateUndispatchedCompletion(r0, r2, r1)
            goto L16
        L15:
            r0 = 0
        L16:
            r3 = 1
            jc.c r4 = r5.f78923f     // Catch: java.lang.Throwable -> L30
            r4.resumeWith(r6)     // Catch: java.lang.Throwable -> L30
            kotlin.m r6 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L30
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            if (r0 == 0) goto L29
            boolean r6 = r0.clearThreadContext()
            if (r6 == 0) goto L2c
        L29:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r2, r1)
        L2c:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return
        L30:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            if (r0 == 0) goto L3c
            boolean r0 = r0.clearThreadContext()
            if (r0 == 0) goto L3f
        L3c:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r2, r1)
        L3f:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.DispatchedContinuation.resumeUndispatchedWith$kotlinx_coroutines_core(java.lang.Object):void");
    }

    @Override // jc.c
    public void resumeWith(@NotNull Object obj) throws DispatchException {
        Object state = CompletionStateKt.toState(obj);
        if (DispatchedContinuationKt.safeIsDispatchNeeded(this.f78922e, getContext())) {
            this.f78924g = state;
            this.f79148c = 0;
            DispatchedContinuationKt.safeDispatch(this.f78922e, getContext(), this);
            return;
        }
        EventLoop eventLoop$kotlinx_coroutines_core = c1.f78461a.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            this.f78924g = state;
            this.f79148c = 0;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(this);
            return;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            CoroutineContext context = getContext();
            Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, this.f78925h);
            try {
                this.f78923f.resumeWith(obj);
                kotlin.m mVar = kotlin.m.f77947a;
                while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent()) {
                }
            } finally {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // kotlinx.coroutines.w
    @Nullable
    public Object takeState$kotlinx_coroutines_core() {
        Object obj = this.f78924g;
        this.f78924g = DispatchedContinuationKt.f78926a;
        return obj;
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.f78922e + ", " + DebugStringsKt.toDebugString(this.f78923f) + ']';
    }

    @Nullable
    public final Throwable tryReleaseClaimedContinuation$kotlinx_coroutines_core(@NotNull CancellableContinuation cancellableContinuation) {
        u uVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78921i;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            uVar = DispatchedContinuationKt.f78927b;
            if (obj != uVar) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.a.a(f78921i, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(f78921i, this, uVar, cancellableContinuation));
        return null;
    }

    @Override // kotlinx.coroutines.w
    @NotNull
    public jc.c<T> getDelegate$kotlinx_coroutines_core() {
        return this;
    }
}
