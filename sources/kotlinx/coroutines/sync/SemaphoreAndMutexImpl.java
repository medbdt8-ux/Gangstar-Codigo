package kotlinx.coroutines.sync;

import com.google.common.util.concurrent.a1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.selects.i;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class SemaphoreAndMutexImpl {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f79115c = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f79116d = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f79117e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f79118f = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f79119g = AtomicIntegerFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f79120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f79121b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public SemaphoreAndMutexImpl(int i10, int i11) {
        this.f79120a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        h hVar = new h(0L, null, 2);
        this.head$volatile = hVar;
        this.tail$volatile = hVar;
        this._availablePermits$volatile = i10 - i11;
        this.f79121b = new q() { // from class: kotlinx.coroutines.sync.f
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SemaphoreAndMutexImpl.m(this.f79137a, (Throwable) obj, (m) obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(jc.c cVar) {
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        try {
            if (!d(orCreateCancellableContinuation)) {
                b(orCreateCancellableContinuation);
            }
            Object result = orCreateCancellableContinuation.getResult();
            if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : m.f77947a;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d(j1 j1Var) {
        Object objFindSegmentInternal;
        h hVar = (h) f79117e.get(this);
        long andIncrement = f79118f.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.f79122e;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f79117e;
        long j10 = andIncrement / ((long) SemaphoreKt.f79129f);
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(hVar, j10, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
                t tVarM8867getSegmentimpl = SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    t tVar = (t) atomicReferenceFieldUpdater.get(this);
                    if (tVar.f78991c >= tVarM8867getSegmentimpl.f78991c) {
                        break loop0;
                    }
                    if (!tVarM8867getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, tVar, tVarM8867getSegmentimpl)) {
                        if (tVar.decPointers$kotlinx_coroutines_core()) {
                            tVar.remove();
                        }
                    } else if (tVarM8867getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        tVarM8867getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        h hVar2 = (h) SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
        int i10 = (int) (andIncrement % ((long) SemaphoreKt.f79129f));
        if (a1.a(hVar2.getAcquirers(), i10, null, j1Var)) {
            j1Var.invokeOnCancellation(hVar2, i10);
            return true;
        }
        if (!a1.a(hVar2.getAcquirers(), i10, SemaphoreKt.f79125b, SemaphoreKt.f79126c)) {
            return false;
        }
        if (j1Var instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(j1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((CancellableContinuation) j1Var).resume(m.f77947a, this.f79121b);
        } else {
            if (!(j1Var instanceof i)) {
                throw new IllegalStateException(("unexpected: " + j1Var).toString());
            }
            ((i) j1Var).selectInRegistrationPhase(m.f77947a);
        }
        return true;
    }

    private final void e() {
        int i10;
        do {
            i10 = f79119g.get(this);
            if (i10 <= this.f79120a) {
                return;
            }
        } while (!f79119g.compareAndSet(this, i10, this.f79120a));
    }

    private final int f() {
        int andDecrement;
        do {
            andDecrement = f79119g.getAndDecrement(this);
        } while (andDecrement > this.f79120a);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m m(SemaphoreAndMutexImpl semaphoreAndMutexImpl, Throwable th, m mVar, CoroutineContext coroutineContext) {
        semaphoreAndMutexImpl.release();
        return m.f77947a;
    }

    private final boolean n(Object obj) {
        if (!(obj instanceof CancellableContinuation)) {
            if (obj instanceof i) {
                return ((i) obj).trySelect(this, m.f77947a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
        Object objTryResume = cancellableContinuation.tryResume(m.f77947a, null, this.f79121b);
        if (objTryResume == null) {
            return false;
        }
        cancellableContinuation.completeResume(objTryResume);
        return true;
    }

    private final boolean o() {
        Object objFindSegmentInternal;
        h hVar = (h) f79115c.get(this);
        long andIncrement = f79116d.getAndIncrement(this);
        long j10 = andIncrement / ((long) SemaphoreKt.f79129f);
        SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.f79123e;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f79115c;
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(hVar, j10, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
            if (SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
                break;
            }
            t tVarM8867getSegmentimpl = SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
            while (true) {
                t tVar = (t) atomicReferenceFieldUpdater.get(this);
                if (tVar.f78991c >= tVarM8867getSegmentimpl.f78991c) {
                    break loop0;
                }
                if (!tVarM8867getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, tVar, tVarM8867getSegmentimpl)) {
                    if (tVar.decPointers$kotlinx_coroutines_core()) {
                        tVar.remove();
                    }
                } else if (tVarM8867getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                    tVarM8867getSegmentimpl.remove();
                }
            }
        }
        h hVar2 = (h) SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
        hVar2.cleanPrev();
        if (hVar2.f78991c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) SemaphoreKt.f79129f));
        Object andSet = hVar2.getAcquirers().getAndSet(i10, SemaphoreKt.f79125b);
        if (andSet != null) {
            if (andSet == SemaphoreKt.f79128e) {
                return false;
            }
            return n(andSet);
        }
        int i11 = SemaphoreKt.f79124a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (hVar2.getAcquirers().get(i10) == SemaphoreKt.f79126c) {
                return true;
            }
        }
        return !a1.a(hVar2.getAcquirers(), i10, SemaphoreKt.f79125b, SemaphoreKt.f79127d);
    }

    @Nullable
    public final Object acquire(@NotNull jc.c<? super m> cVar) {
        if (f() > 0) {
            return m.f77947a;
        }
        Object objC = c(cVar);
        return objC == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objC : m.f77947a;
    }

    protected final void b(CancellableContinuation cancellableContinuation) {
        while (f() <= 0) {
            Intrinsics.checkNotNull(cancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (d((j1) cancellableContinuation)) {
                return;
            }
        }
        cancellableContinuation.resume(m.f77947a, this.f79121b);
    }

    public final int getAvailablePermits() {
        return Math.max(f79119g.get(this), 0);
    }

    protected final void l(i iVar, Object obj) {
        while (f() <= 0) {
            Intrinsics.checkNotNull(iVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (d((j1) iVar)) {
                return;
            }
        }
        iVar.selectInRegistrationPhase(m.f77947a);
    }

    public final void release() {
        do {
            int andIncrement = f79119g.getAndIncrement(this);
            if (andIncrement >= this.f79120a) {
                e();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f79120a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!o());
    }

    public final boolean tryAcquire() {
        while (true) {
            int i10 = f79119g.get(this);
            if (i10 > this.f79120a) {
                e();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f79119g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}
