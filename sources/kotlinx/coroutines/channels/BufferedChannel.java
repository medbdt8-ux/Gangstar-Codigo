package kotlinx.coroutines.channels;

import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class BufferedChannel<E> implements Channel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f78476e = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f78477f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f78478g = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f78479h = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78480i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78481j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78482k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78483l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78484m = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oc.l f78486b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.q f78487c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    private final class BufferedChannelIterator implements ChannelIterator, j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f78488a = BufferedChannelKt.f78516p;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CancellableContinuationImpl f78489b;

        public BufferedChannelIterator() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object a(h hVar, int i10, long j10, jc.c cVar) {
            Boolean boolBoxBoolean;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(kotlin.coroutines.intrinsics.a.intercepted(cVar));
            try {
                this.f78489b = orCreateCancellableContinuation;
                Object objG0 = bufferedChannel.G0(hVar, i10, j10, this);
                if (objG0 == BufferedChannelKt.f78513m) {
                    bufferedChannel.h0(this, hVar, i10);
                } else {
                    oc.q qVarE = null;
                    if (objG0 == BufferedChannelKt.f78515o) {
                        if (j10 < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                            hVar.cleanPrev();
                        }
                        h hVar2 = (h) BufferedChannel.A().get(bufferedChannel);
                        while (true) {
                            if (bufferedChannel.isClosedForReceive()) {
                                c();
                                break;
                            }
                            long andIncrement = BufferedChannel.B().getAndIncrement(bufferedChannel);
                            int i11 = BufferedChannelKt.f78502b;
                            long j11 = andIncrement / ((long) i11);
                            int i12 = (int) (andIncrement % ((long) i11));
                            if (hVar2.f78991c != j11) {
                                h hVarR = bufferedChannel.r(j11, hVar2);
                                if (hVarR != null) {
                                    hVar2 = hVarR;
                                }
                            }
                            Object objG02 = bufferedChannel.G0(hVar2, i12, andIncrement, this);
                            if (objG02 == BufferedChannelKt.f78513m) {
                                bufferedChannel.h0(this, hVar2, i12);
                                break;
                            }
                            if (objG02 == BufferedChannelKt.f78515o) {
                                if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                                    hVar2.cleanPrev();
                                }
                            } else {
                                if (objG02 == BufferedChannelKt.f78514n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                hVar2.cleanPrev();
                                this.f78488a = objG02;
                                this.f78489b = null;
                                boolBoxBoolean = Boxing.boxBoolean(true);
                                oc.l lVar = bufferedChannel.f78486b;
                                if (lVar != null) {
                                    qVarE = bufferedChannel.e(lVar, objG02);
                                }
                            }
                        }
                    } else {
                        hVar.cleanPrev();
                        this.f78488a = objG0;
                        this.f78489b = null;
                        boolBoxBoolean = Boxing.boxBoolean(true);
                        oc.l lVar2 = bufferedChannel.f78486b;
                        if (lVar2 != null) {
                            qVarE = bufferedChannel.e(lVar2, objG0);
                        }
                    }
                    orCreateCancellableContinuation.resume(boolBoxBoolean, qVarE);
                }
                Object result = orCreateCancellableContinuation.getResult();
                if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(cVar);
                }
                return result;
            } catch (Throwable th) {
                orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                throw th;
            }
        }

        private final boolean b() throws Throwable {
            this.f78488a = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable thW = BufferedChannel.this.w();
            if (thW == null) {
                return false;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(thW);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c() {
            CancellableContinuationImpl cancellableContinuationImpl = this.f78489b;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.f78489b = null;
            this.f78488a = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable thW = BufferedChannel.this.w();
            if (thW == null) {
                Result.a aVar = Result.f77513a;
                cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(Boolean.FALSE));
            } else {
                Result.a aVar2 = Result.f77513a;
                cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(thW)));
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Nullable
        public Object hasNext(@NotNull jc.c<? super Boolean> cVar) throws Throwable {
            boolean zB = true;
            if (this.f78488a == BufferedChannelKt.f78516p || this.f78488a == BufferedChannelKt.getCHANNEL_CLOSED()) {
                BufferedChannel bufferedChannel = BufferedChannel.this;
                h hVar = (h) BufferedChannel.A().get(bufferedChannel);
                while (true) {
                    if (bufferedChannel.isClosedForReceive()) {
                        zB = b();
                        break;
                    }
                    long andIncrement = BufferedChannel.B().getAndIncrement(bufferedChannel);
                    int i10 = BufferedChannelKt.f78502b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (hVar.f78991c != j10) {
                        h hVarR = bufferedChannel.r(j10, hVar);
                        if (hVarR == null) {
                            continue;
                        } else {
                            hVar = hVarR;
                        }
                    }
                    Object objG0 = bufferedChannel.G0(hVar, i11, andIncrement, null);
                    if (objG0 == BufferedChannelKt.f78513m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objG0 == BufferedChannelKt.f78515o) {
                        if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                            hVar.cleanPrev();
                        }
                    } else {
                        if (objG0 == BufferedChannelKt.f78514n) {
                            return a(hVar, i11, andIncrement, cVar);
                        }
                        hVar.cleanPrev();
                        this.f78488a = objG0;
                    }
                }
            }
            return Boxing.boxBoolean(zB);
        }

        @Override // kotlinx.coroutines.j1
        public void invokeOnCancellation(@NotNull t tVar, int i10) {
            CancellableContinuationImpl cancellableContinuationImpl = this.f78489b;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.invokeOnCancellation(tVar, i10);
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public /* synthetic */ Object next(jc.c cVar) {
            return ChannelIterator.DefaultImpls.next(this, cVar);
        }

        public final boolean tryResumeHasNext(E e10) {
            CancellableContinuationImpl cancellableContinuationImpl = this.f78489b;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.f78489b = null;
            this.f78488a = e10;
            Boolean bool = Boolean.TRUE;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            oc.l lVar = bufferedChannel.f78486b;
            return BufferedChannelKt.e(cancellableContinuationImpl, bool, lVar != null ? bufferedChannel.e(lVar, e10) : null);
        }

        public final void tryResumeHasNextOnClosedChannel() {
            CancellableContinuationImpl cancellableContinuationImpl = this.f78489b;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.f78489b = null;
            this.f78488a = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable thW = BufferedChannel.this.w();
            if (thW == null) {
                Result.a aVar = Result.f77513a;
                cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(Boolean.FALSE));
            } else {
                Result.a aVar2 = Result.f77513a;
                cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(thW)));
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public E next() throws Throwable {
            E e10 = (E) this.f78488a;
            if (e10 == BufferedChannelKt.f78516p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f78488a = BufferedChannelKt.f78516p;
            if (e10 != BufferedChannelKt.getCHANNEL_CLOSED()) {
                return e10;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(BufferedChannel.this.z());
        }
    }

    private static final class a implements j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ CancellableContinuationImpl f78491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CancellableContinuation f78492b;

        public a(@NotNull CancellableContinuation cancellableContinuation) {
            Intrinsics.checkNotNull(cancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.f78491a = (CancellableContinuationImpl) cancellableContinuation;
            this.f78492b = cancellableContinuation;
        }

        @NotNull
        public final CancellableContinuation getCont() {
            return this.f78492b;
        }

        @Override // kotlinx.coroutines.j1
        public void invokeOnCancellation(@NotNull t tVar, int i10) {
            this.f78491a.invokeOnCancellation(tVar, i10);
        }
    }

    public BufferedChannel(int i10, @Nullable oc.l lVar) {
        this.f78485a = i10;
        this.f78486b = lVar;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = BufferedChannelKt.d(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = u();
        h hVar = new h(0L, null, this, 3);
        this.sendSegment$volatile = hVar;
        this.receiveSegment$volatile = hVar;
        if (O()) {
            hVar = BufferedChannelKt.f78501a;
            Intrinsics.checkNotNull(hVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = hVar;
        this.f78487c = lVar != null ? new oc.q() { // from class: kotlinx.coroutines.channels.d
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BufferedChannel.f0(this.f78536a, (kotlinx.coroutines.selects.i) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = BufferedChannelKt.f78519s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater A() {
        return f78481j;
    }

    private final boolean A0(long j10) {
        if (M(j10)) {
            return false;
        }
        return !h(j10 & 1152921504606846975L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater B() {
        return f78477f;
    }

    private final boolean B0(Object obj, Object obj2) {
        if (obj instanceof kotlinx.coroutines.selects.i) {
            return ((kotlinx.coroutines.selects.i) obj).trySelect(this, obj2);
        }
        if (obj instanceof q) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuationImpl cancellableContinuationImpl = ((q) obj).f78551a;
            ChannelResult channelResultM8824boximpl = ChannelResult.m8824boximpl(ChannelResult.f78523b.m8839successJP2dKIU(obj2));
            oc.l lVar = this.f78486b;
            return BufferedChannelKt.e(cancellableContinuationImpl, channelResultM8824boximpl, (oc.q) (lVar != null ? g(lVar) : null));
        }
        if (obj instanceof BufferedChannelIterator) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((BufferedChannelIterator) obj).tryResumeHasNext(obj2);
        }
        if (obj instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
            oc.l lVar2 = this.f78486b;
            return BufferedChannelKt.e(cancellableContinuation, obj2, (oc.q) (lVar2 != null ? d(lVar2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final boolean C0(Object obj, h hVar, int i10) {
        if (obj instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.f((CancellableContinuation) obj, kotlin.m.f77947a, null, 2, null);
        }
        if (obj instanceof kotlinx.coroutines.selects.i) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            TrySelectDetailedResult trySelectDetailedResultTrySelectDetailed = ((SelectImplementation) obj).trySelectDetailed(this, kotlin.m.f77947a);
            if (trySelectDetailedResultTrySelectDetailed == TrySelectDetailedResult.f79080b) {
                hVar.cleanElement$kotlinx_coroutines_core(i10);
            }
            return trySelectDetailedResultTrySelectDetailed == TrySelectDetailedResult.f79079a;
        }
        if (obj instanceof a) {
            return BufferedChannelKt.f(((a) obj).getCont(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final boolean E0(h hVar, int i10, long j10) {
        Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
        if (!(state$kotlinx_coroutines_core instanceof j1) || j10 < f78477f.get(this) || !hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78507g)) {
            return F0(hVar, i10, j10);
        }
        if (C0(state$kotlinx_coroutines_core, hVar, i10)) {
            hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78504d);
            return true;
        }
        hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78510j);
        hVar.onCancelledRequest(i10, false);
        return false;
    }

    private final boolean F0(h hVar, int i10, long j10) {
        while (true) {
            Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
            if (state$kotlinx_coroutines_core instanceof j1) {
                if (j10 < f78477f.get(this)) {
                    if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, new r((j1) state$kotlinx_coroutines_core))) {
                        return true;
                    }
                } else if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78507g)) {
                    if (C0(state$kotlinx_coroutines_core, hVar, i10)) {
                        hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78504d);
                        return true;
                    }
                    hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78510j);
                    hVar.onCancelledRequest(i10, false);
                    return false;
                }
            } else {
                if (state$kotlinx_coroutines_core == BufferedChannelKt.f78510j) {
                    return false;
                }
                if (state$kotlinx_coroutines_core == null) {
                    if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78505e)) {
                        return true;
                    }
                } else {
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.f78504d || state$kotlinx_coroutines_core == BufferedChannelKt.f78508h || state$kotlinx_coroutines_core == BufferedChannelKt.f78509i || state$kotlinx_coroutines_core == BufferedChannelKt.f78511k || state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED()) {
                        return true;
                    }
                    if (state$kotlinx_coroutines_core != BufferedChannelKt.f78506f) {
                        throw new IllegalStateException(("Unexpected cell state: " + state$kotlinx_coroutines_core).toString());
                    }
                }
            }
        }
    }

    private final void G(long j10) {
        if ((f78479h.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f78479h.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object G0(h hVar, int i10, long j10, Object obj) {
        Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
        if (state$kotlinx_coroutines_core == null) {
            if (j10 >= (f78476e.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.f78514n;
                }
                if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, obj)) {
                    p();
                    return BufferedChannelKt.f78513m;
                }
            }
        } else if (state$kotlinx_coroutines_core == BufferedChannelKt.f78504d && hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78509i)) {
            p();
            return hVar.retrieveElement$kotlinx_coroutines_core(i10);
        }
        return H0(hVar, i10, j10, obj);
    }

    static /* synthetic */ void H(BufferedChannel bufferedChannel, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        bufferedChannel.G(j10);
    }

    private final Object H0(h hVar, int i10, long j10, Object obj) {
        while (true) {
            Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
            if (state$kotlinx_coroutines_core == null || state$kotlinx_coroutines_core == BufferedChannelKt.f78505e) {
                if (j10 < (f78476e.get(this) & 1152921504606846975L)) {
                    if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78508h)) {
                        p();
                        return BufferedChannelKt.f78515o;
                    }
                } else {
                    if (obj == null) {
                        return BufferedChannelKt.f78514n;
                    }
                    if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, obj)) {
                        p();
                        return BufferedChannelKt.f78513m;
                    }
                }
            } else {
                if (state$kotlinx_coroutines_core != BufferedChannelKt.f78504d) {
                    if (state$kotlinx_coroutines_core != BufferedChannelKt.f78510j && state$kotlinx_coroutines_core != BufferedChannelKt.f78508h) {
                        if (state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED()) {
                            p();
                            return BufferedChannelKt.f78515o;
                        }
                        if (state$kotlinx_coroutines_core != BufferedChannelKt.f78507g && hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78506f)) {
                            boolean z10 = state$kotlinx_coroutines_core instanceof r;
                            if (z10) {
                                state$kotlinx_coroutines_core = ((r) state$kotlinx_coroutines_core).f78552a;
                            }
                            if (C0(state$kotlinx_coroutines_core, hVar, i10)) {
                                hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78509i);
                                p();
                                return hVar.retrieveElement$kotlinx_coroutines_core(i10);
                            }
                            hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78510j);
                            hVar.onCancelledRequest(i10, false);
                            if (z10) {
                                p();
                            }
                            return BufferedChannelKt.f78515o;
                        }
                    }
                    return BufferedChannelKt.f78515o;
                }
                if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78509i)) {
                    p();
                    return hVar.retrieveElement$kotlinx_coroutines_core(i10);
                }
            }
        }
    }

    private final void I() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78484m;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannelKt.f78517q : BufferedChannelKt.f78518r));
        if (obj == null) {
            return;
        }
        ((oc.l) obj).invoke(w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int I0(h hVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        hVar.storeElement$kotlinx_coroutines_core(i10, obj);
        if (z10) {
            return J0(hVar, i10, obj, j10, obj2, z10);
        }
        Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
        if (state$kotlinx_coroutines_core == null) {
            if (h(j10)) {
                if (hVar.casState$kotlinx_coroutines_core(i10, null, BufferedChannelKt.f78504d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (hVar.casState$kotlinx_coroutines_core(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (state$kotlinx_coroutines_core instanceof j1) {
            hVar.cleanElement$kotlinx_coroutines_core(i10);
            if (B0(state$kotlinx_coroutines_core, obj)) {
                hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78509i);
                d0();
                return 0;
            }
            if (hVar.getAndSetState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78511k) != BufferedChannelKt.f78511k) {
                hVar.onCancelledRequest(i10, true);
            }
            return 5;
        }
        return J0(hVar, i10, obj, j10, obj2, z10);
    }

    private final boolean J(h hVar, int i10, long j10) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
            if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != BufferedChannelKt.f78505e) {
                if (state$kotlinx_coroutines_core == BufferedChannelKt.f78504d) {
                    return true;
                }
                if (state$kotlinx_coroutines_core == BufferedChannelKt.f78510j || state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED() || state$kotlinx_coroutines_core == BufferedChannelKt.f78509i || state$kotlinx_coroutines_core == BufferedChannelKt.f78508h) {
                    return false;
                }
                if (state$kotlinx_coroutines_core == BufferedChannelKt.f78507g) {
                    return true;
                }
                return state$kotlinx_coroutines_core != BufferedChannelKt.f78506f && j10 == getReceiversCounter$kotlinx_coroutines_core();
            }
        } while (!hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78508h));
        p();
        return false;
    }

    private final int J0(h hVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
            if (state$kotlinx_coroutines_core == null) {
                if (!h(j10) || z10) {
                    if (z10) {
                        if (hVar.casState$kotlinx_coroutines_core(i10, null, BufferedChannelKt.f78510j)) {
                            hVar.onCancelledRequest(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (hVar.casState$kotlinx_coroutines_core(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (hVar.casState$kotlinx_coroutines_core(i10, null, BufferedChannelKt.f78504d)) {
                    return 1;
                }
            } else {
                if (state$kotlinx_coroutines_core != BufferedChannelKt.f78505e) {
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.f78511k) {
                        hVar.cleanElement$kotlinx_coroutines_core(i10);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.f78508h) {
                        hVar.cleanElement$kotlinx_coroutines_core(i10);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED()) {
                        hVar.cleanElement$kotlinx_coroutines_core(i10);
                        n();
                        return 4;
                    }
                    hVar.cleanElement$kotlinx_coroutines_core(i10);
                    if (state$kotlinx_coroutines_core instanceof r) {
                        state$kotlinx_coroutines_core = ((r) state$kotlinx_coroutines_core).f78552a;
                    }
                    if (B0(state$kotlinx_coroutines_core, obj)) {
                        hVar.setState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78509i);
                        d0();
                        return 0;
                    }
                    if (hVar.getAndSetState$kotlinx_coroutines_core(i10, BufferedChannelKt.f78511k) != BufferedChannelKt.f78511k) {
                        hVar.onCancelledRequest(i10, true);
                    }
                    return 5;
                }
                if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.f78504d)) {
                    return 1;
                }
            }
        }
    }

    private final boolean K(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            m(j10 & 1152921504606846975L);
            if (z10 && hasElements$kotlinx_coroutines_core()) {
                return false;
            }
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i10).toString());
            }
            l(j10 & 1152921504606846975L);
        }
        return true;
    }

    private final void K0(long j10) {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78477f;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
        } while (!f78477f.compareAndSet(this, j11, j10));
    }

    private final boolean L(long j10) {
        return K(j10, true);
    }

    private final void L0(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78476e;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!f78476e.compareAndSet(this, j11, BufferedChannelKt.b(j12, (int) (j11 >> 60))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean M(long j10) {
        return K(j10, false);
    }

    private final boolean O() {
        long jU = u();
        return jU == 0 || jU == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r8 = (kotlinx.coroutines.channels.h) r8.getPrev();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long P(kotlinx.coroutines.channels.h r8) {
        /*
            r7 = this;
        L0:
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.f78502b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3c
            long r3 = r8.f78991c
            int r5 = kotlinx.coroutines.channels.BufferedChannelKt.f78502b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r7.getReceiversCounter$kotlinx_coroutines_core()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L1a
            return r1
        L1a:
            java.lang.Object r1 = r8.getState$kotlinx_coroutines_core(r0)
            if (r1 == 0) goto L2c
            kotlinx.coroutines.internal.u r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            if (r1 != r2) goto L27
            goto L2c
        L27:
            kotlinx.coroutines.internal.u r2 = kotlinx.coroutines.channels.BufferedChannelKt.f78504d
            if (r1 != r2) goto L39
            return r3
        L2c:
            kotlinx.coroutines.internal.u r2 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r1 = r8.casState$kotlinx_coroutines_core(r0, r1, r2)
            if (r1 == 0) goto L1a
            r8.onSlotCleaned()
        L39:
            int r0 = r0 + (-1)
            goto L4
        L3c:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r8 = r8.getPrev()
            kotlinx.coroutines.channels.h r8 = (kotlinx.coroutines.channels.h) r8
            if (r8 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.P(kotlinx.coroutines.channels.h):long");
    }

    private final void Q() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78476e;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, BufferedChannelKt.b(1152921504606846975L & j10, 1)));
    }

    private final void R() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78476e;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, BufferedChannelKt.b(1152921504606846975L & j10, 3)));
    }

    private final void S() {
        long j10;
        long jB;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78476e;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jB = BufferedChannelKt.b(j10 & 1152921504606846975L, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jB = BufferedChannelKt.b(j10 & 1152921504606846975L, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jB));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void T(long r5, kotlinx.coroutines.channels.h r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f78991c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r7.getNext()
            kotlinx.coroutines.channels.h r0 = (kotlinx.coroutines.channels.h) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.isRemoved()
            if (r5 == 0) goto L22
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r5 = r7.getNext()
            kotlinx.coroutines.channels.h r5 = (kotlinx.coroutines.channels.h) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = v()
        L26:
            java.lang.Object r6 = r5.get(r4)
            kotlinx.coroutines.internal.t r6 = (kotlinx.coroutines.internal.t) r6
            long r0 = r6.f78991c
            long r2 = r7.f78991c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L35
            goto L4b
        L35:
            boolean r0 = r7.tryIncPointers$kotlinx_coroutines_core()
            if (r0 != 0) goto L3c
            goto L11
        L3c:
            boolean r0 = androidx.concurrent.futures.a.a(r5, r4, r6, r7)
            if (r0 == 0) goto L4c
            boolean r5 = r6.decPointers$kotlinx_coroutines_core()
            if (r5 == 0) goto L4b
            r6.remove()
        L4b:
            return
        L4c:
            boolean r6 = r7.decPointers$kotlinx_coroutines_core()
            if (r6 == 0) goto L26
            r7.remove()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.T(long, kotlinx.coroutines.channels.h):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(Throwable th, Object obj, CoroutineContext coroutineContext) {
        oc.l lVar = this.f78486b;
        Intrinsics.checkNotNull(lVar);
        Object objM8829getOrNullimpl = ChannelResult.m8829getOrNullimpl(obj);
        Intrinsics.checkNotNull(objM8829getOrNullimpl);
        OnUndeliveredElementKt.callUndeliveredElement(lVar, objM8829getOrNullimpl, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V(Throwable th, Object obj, CoroutineContext coroutineContext) {
        oc.l lVar = this.f78486b;
        Intrinsics.checkNotNull(lVar);
        OnUndeliveredElementKt.callUndeliveredElement(lVar, obj, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(CancellableContinuation cancellableContinuation) {
        Result.a aVar = Result.f77513a;
        cancellableContinuation.resumeWith(Result.m8231constructorimpl(ChannelResult.m8824boximpl(ChannelResult.f78523b.m8837closedJP2dKIU(w()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(CancellableContinuation cancellableContinuation) {
        Result.a aVar = Result.f77513a;
        cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(z())));
    }

    private final void Z(kotlinx.coroutines.selects.i iVar) {
        iVar.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    private final void a0(Object obj, kotlinx.coroutines.selects.i iVar) {
        oc.l lVar = this.f78486b;
        if (lVar != null) {
            OnUndeliveredElementKt.callUndeliveredElement(lVar, obj, iVar.getContext());
        }
        iVar.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object b0(Object obj, jc.c cVar) {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        oc.l lVar = this.f78486b;
        if (lVar == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(lVar, obj, null, 2, null)) == null) {
            Throwable thC = C();
            Result.a aVar = Result.f77513a;
            cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(thC)));
        } else {
            kotlin.c.addSuppressed(undeliveredElementExceptionCallUndeliveredElementCatchingException$default, C());
            Result.a aVar2 = Result.f77513a;
            cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(undeliveredElementExceptionCallUndeliveredElementCatchingException$default)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(Object obj, CancellableContinuation cancellableContinuation) {
        oc.l lVar = this.f78486b;
        if (lVar != null) {
            OnUndeliveredElementKt.callUndeliveredElement(lVar, obj, cancellableContinuation.getContext());
        }
        Throwable thC = C();
        Result.a aVar = Result.f77513a;
        cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(thC)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KFunction d(oc.l lVar) {
        return new BufferedChannel$bindCancellationFun$2(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final oc.q e(final oc.l lVar, final Object obj) {
        return new oc.q() { // from class: kotlinx.coroutines.channels.e
            @Override // oc.q
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return BufferedChannel.f(lVar, obj, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(oc.l lVar, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        OnUndeliveredElementKt.callUndeliveredElement(lVar, obj, coroutineContext);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oc.q f0(final BufferedChannel bufferedChannel, final kotlinx.coroutines.selects.i iVar, Object obj, final Object obj2) {
        return new oc.q() { // from class: kotlinx.coroutines.channels.f
            @Override // oc.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return BufferedChannel.g0(obj2, bufferedChannel, iVar, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KFunction g(oc.l lVar) {
        return new BufferedChannel$bindCancellationFunResult$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m g0(Object obj, BufferedChannel bufferedChannel, kotlinx.coroutines.selects.i iVar, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        if (obj != BufferedChannelKt.getCHANNEL_CLOSED()) {
            OnUndeliveredElementKt.callUndeliveredElement(bufferedChannel.f78486b, obj, iVar.getContext());
        }
        return kotlin.m.f77947a;
    }

    public static /* synthetic */ void getOnReceive$annotations() {
    }

    public static /* synthetic */ void getOnReceiveCatching$annotations() {
    }

    public static /* synthetic */ void getOnReceiveOrNull$annotations() {
    }

    public static /* synthetic */ void getOnSend$annotations() {
    }

    private final boolean h(long j10) {
        return j10 < u() || j10 < getReceiversCounter$kotlinx_coroutines_core() + ((long) this.f78485a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0(j1 j1Var, h hVar, int i10) {
        e0();
        j1Var.invokeOnCancellation(hVar, i10);
    }

    private final void i(h hVar, long j10) {
        Object objM8855constructorimpl$default = InlineList.m8855constructorimpl$default(null, 1, null);
        loop0: while (hVar != null) {
            for (int i10 = BufferedChannelKt.f78502b - 1; -1 < i10; i10--) {
                if ((hVar.f78991c * ((long) BufferedChannelKt.f78502b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i10);
                    if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != BufferedChannelKt.f78505e) {
                        if (!(state$kotlinx_coroutines_core instanceof r)) {
                            if (!(state$kotlinx_coroutines_core instanceof j1)) {
                                break;
                            }
                            if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                                objM8855constructorimpl$default = InlineList.m8860plusFjFbRPM(objM8855constructorimpl$default, state$kotlinx_coroutines_core);
                                hVar.onCancelledRequest(i10, true);
                                break;
                            }
                        } else {
                            if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                                objM8855constructorimpl$default = InlineList.m8860plusFjFbRPM(objM8855constructorimpl$default, ((r) state$kotlinx_coroutines_core).f78552a);
                                hVar.onCancelledRequest(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (hVar.casState$kotlinx_coroutines_core(i10, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                            hVar.onSlotCleaned();
                            break;
                        }
                    }
                }
            }
            hVar = (h) hVar.getPrev();
        }
        if (objM8855constructorimpl$default != null) {
            if (!(objM8855constructorimpl$default instanceof ArrayList)) {
                u0((j1) objM8855constructorimpl$default);
                return;
            }
            Intrinsics.checkNotNull(objM8855constructorimpl$default, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM8855constructorimpl$default;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                u0((j1) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(j1 j1Var, h hVar, int i10) {
        j1Var.invokeOnCancellation(hVar, i10 + BufferedChannelKt.f78502b);
    }

    public static /* synthetic */ void isClosedForReceive$annotations() {
    }

    public static /* synthetic */ void isClosedForSend$annotations() {
    }

    public static /* synthetic */ void isEmpty$annotations() {
    }

    private final h j() {
        Object obj = f78482k.get(this);
        h hVar = (h) f78480i.get(this);
        if (hVar.f78991c > ((h) obj).f78991c) {
            obj = hVar;
        }
        h hVar2 = (h) f78481j.get(this);
        if (hVar2.f78991c > ((h) obj).f78991c) {
            obj = hVar2;
        }
        return (h) ConcurrentLinkedListKt.close((ConcurrentLinkedListNode) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j0(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.getCHANNEL_CLOSED()) {
            return obj2;
        }
        throw z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object k0(Object obj, Object obj2) {
        return ChannelResult.m8824boximpl(obj2 == BufferedChannelKt.getCHANNEL_CLOSED() ? ChannelResult.f78523b.m8837closedJP2dKIU(w()) : ChannelResult.f78523b.m8839successJP2dKIU(obj2));
    }

    private final void l(long j10) {
        t0(m(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l0(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.getCHANNEL_CLOSED()) {
            return obj2;
        }
        if (w() == null) {
            return null;
        }
        throw z();
    }

    private final h m(long j10) {
        h hVarJ = j();
        if (N()) {
            long jP = P(hVarJ);
            if (jP != -1) {
                o(jP);
            }
        }
        i(hVarJ, j10);
        return hVarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m0(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.getCHANNEL_CLOSED()) {
            return this;
        }
        throw C();
    }

    private final void n() {
        isClosedForSend();
    }

    static /* synthetic */ Object n0(BufferedChannel bufferedChannel, jc.c cVar) throws Throwable {
        h hVar = (h) A().get(bufferedChannel);
        while (!bufferedChannel.isClosedForReceive()) {
            long andIncrement = B().getAndIncrement(bufferedChannel);
            int i10 = BufferedChannelKt.f78502b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (hVar.f78991c != j10) {
                h hVarR = bufferedChannel.r(j10, hVar);
                if (hVarR == null) {
                    continue;
                } else {
                    hVar = hVarR;
                }
            }
            Object objG0 = bufferedChannel.G0(hVar, i11, andIncrement, null);
            if (objG0 == BufferedChannelKt.f78513m) {
                throw new IllegalStateException("unexpected");
            }
            if (objG0 != BufferedChannelKt.f78515o) {
                if (objG0 == BufferedChannelKt.f78514n) {
                    return bufferedChannel.q0(hVar, i11, andIncrement, cVar);
                }
                hVar.cleanPrev();
                return objG0;
            }
            if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                hVar.cleanPrev();
            }
        }
        throw StackTraceRecoveryKt.recoverStackTrace(bufferedChannel.z());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object o0(kotlinx.coroutines.channels.BufferedChannel r13, jc.c r14) {
        /*
            boolean r0 = r14 instanceof kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            if (r0 == 0) goto L14
            r0 = r14
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = (kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = new kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.channels.ChannelResult r14 = (kotlinx.coroutines.channels.ChannelResult) r14
            java.lang.Object r13 = r14.m8836unboximpl()
            goto Lb2
        L32:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3a:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = access$getReceiveSegment$volatile$FU()
            java.lang.Object r14 = r14.get(r13)
            kotlinx.coroutines.channels.h r14 = (kotlinx.coroutines.channels.h) r14
        L47:
            boolean r1 = r13.isClosedForReceive()
            if (r1 == 0) goto L58
            kotlinx.coroutines.channels.ChannelResult$b r14 = kotlinx.coroutines.channels.ChannelResult.f78523b
            java.lang.Throwable r13 = r13.w()
            java.lang.Object r13 = r14.m8837closedJP2dKIU(r13)
            goto Lb2
        L58:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getReceivers$volatile$FU()
            long r4 = r1.getAndIncrement(r13)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.f78502b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.f78991c
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L77
            kotlinx.coroutines.channels.h r1 = access$findSegmentReceive(r13, r7, r14)
            if (r1 != 0) goto L76
            goto L47
        L76:
            r14 = r1
        L77:
            r12 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r10 = r4
            java.lang.Object r1 = access$updateCellReceive(r7, r8, r9, r10, r12)
            kotlinx.coroutines.internal.u r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r1 == r7) goto Lb3
            kotlinx.coroutines.internal.u r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r1 != r7) goto L98
            long r7 = r13.getSendersCounter$kotlinx_coroutines_core()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L47
            r14.cleanPrev()
            goto L47
        L98:
            kotlinx.coroutines.internal.u r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r1 != r7) goto La9
            r6.label = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.p0(r2, r3, r4, r6)
            if (r13 != r0) goto Lb2
            return r0
        La9:
            r14.cleanPrev()
            kotlinx.coroutines.channels.ChannelResult$b r13 = kotlinx.coroutines.channels.ChannelResult.f78523b
            java.lang.Object r13 = r13.m8839successJP2dKIU(r1)
        Lb2:
            return r13
        Lb3:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.o0(kotlinx.coroutines.channels.BufferedChannel, jc.c):java.lang.Object");
    }

    private final void p() {
        if (O()) {
            return;
        }
        h hVar = (h) f78482k.get(this);
        while (true) {
            long andIncrement = f78478g.getAndIncrement(this);
            int i10 = BufferedChannelKt.f78502b;
            long j10 = andIncrement / ((long) i10);
            if (getSendersCounter$kotlinx_coroutines_core() <= andIncrement) {
                if (hVar.f78991c < j10 && hVar.getNext() != null) {
                    T(j10, hVar);
                }
                H(this, 0L, 1, null);
                return;
            }
            if (hVar.f78991c != j10) {
                h hVarQ = q(j10, hVar, andIncrement);
                if (hVarQ == null) {
                    continue;
                } else {
                    hVar = hVarQ;
                }
            }
            if (E0(hVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                H(this, 0L, 1, null);
                return;
            }
            H(this, 0L, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p0(kotlinx.coroutines.channels.h r11, int r12, long r13, jc.c r15) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.p0(kotlinx.coroutines.channels.h, int, long, jc.c):java.lang.Object");
    }

    private final h q(long j10, h hVar, long j11) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78482k;
        oc.p pVar = (oc.p) BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(hVar, j10, pVar);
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
        if (SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
            n();
            T(j10, hVar);
            H(this, 0L, 1, null);
            return null;
        }
        h hVar2 = (h) SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
        if (hVar2.f78991c <= j10) {
            return hVar2;
        }
        long j12 = hVar2.f78991c;
        int i10 = BufferedChannelKt.f78502b;
        if (f78478g.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            G((hVar2.f78991c * ((long) i10)) - j11);
            return null;
        }
        H(this, 0L, 1, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q0(h hVar, int i10, long j10, jc.c cVar) {
        oc.q qVar;
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        try {
            Object objG0 = G0(hVar, i10, j10, orCreateCancellableContinuation);
            if (objG0 == BufferedChannelKt.f78513m) {
                h0(orCreateCancellableContinuation, hVar, i10);
            } else {
                if (objG0 == BufferedChannelKt.f78515o) {
                    if (j10 < getSendersCounter$kotlinx_coroutines_core()) {
                        hVar.cleanPrev();
                    }
                    h hVar2 = (h) A().get(this);
                    while (true) {
                        if (isClosedForReceive()) {
                            Y(orCreateCancellableContinuation);
                            break;
                        }
                        long andIncrement = B().getAndIncrement(this);
                        int i11 = BufferedChannelKt.f78502b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (hVar2.f78991c != j11) {
                            h hVarR = r(j11, hVar2);
                            if (hVarR != null) {
                                hVar2 = hVarR;
                            }
                        }
                        objG0 = G0(hVar2, i12, andIncrement, orCreateCancellableContinuation);
                        if (objG0 == BufferedChannelKt.f78513m) {
                            CancellableContinuationImpl cancellableContinuationImpl = orCreateCancellableContinuation != null ? orCreateCancellableContinuation : null;
                            if (cancellableContinuationImpl != null) {
                                h0(cancellableContinuationImpl, hVar2, i12);
                            }
                        } else if (objG0 == BufferedChannelKt.f78515o) {
                            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                                hVar2.cleanPrev();
                            }
                        } else {
                            if (objG0 == BufferedChannelKt.f78514n) {
                                throw new IllegalStateException("unexpected");
                            }
                            hVar2.cleanPrev();
                            oc.l lVar = this.f78486b;
                            qVar = (oc.q) (lVar != null ? d(lVar) : null);
                        }
                    }
                } else {
                    hVar.cleanPrev();
                    oc.l lVar2 = this.f78486b;
                    qVar = (oc.q) (lVar2 != null ? d(lVar2) : null);
                }
                orCreateCancellableContinuation.resume(objG0, qVar);
            }
            Object result = orCreateCancellableContinuation.getResult();
            if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return result;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h r(long j10, h hVar) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78481j;
        oc.p pVar = (oc.p) BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(hVar, j10, pVar);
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
        if (SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
            n();
            if (hVar.f78991c * ((long) BufferedChannelKt.f78502b) >= getSendersCounter$kotlinx_coroutines_core()) {
                return null;
            }
            hVar.cleanPrev();
            return null;
        }
        h hVar2 = (h) SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
        if (!O() && j10 <= u() / ((long) BufferedChannelKt.f78502b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f78482k;
            while (true) {
                t tVar2 = (t) atomicReferenceFieldUpdater2.get(this);
                if (tVar2.f78991c >= hVar2.f78991c || !hVar2.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater2, this, tVar2, hVar2)) {
                    if (tVar2.decPointers$kotlinx_coroutines_core()) {
                        tVar2.remove();
                    }
                } else if (hVar2.decPointers$kotlinx_coroutines_core()) {
                    hVar2.remove();
                }
            }
        }
        long j11 = hVar2.f78991c;
        if (j11 <= j10) {
            return hVar2;
        }
        int i10 = BufferedChannelKt.f78502b;
        K0(j11 * ((long) i10));
        if (hVar2.f78991c * ((long) i10) >= getSendersCounter$kotlinx_coroutines_core()) {
            return null;
        }
        hVar2.cleanPrev();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(kotlinx.coroutines.selects.i iVar, Object obj) {
        h hVar = (h) A().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = B().getAndIncrement(this);
            int i10 = BufferedChannelKt.f78502b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (hVar.f78991c != j10) {
                h hVarR = r(j10, hVar);
                if (hVarR == null) {
                    continue;
                } else {
                    hVar = hVarR;
                }
            }
            Object objG0 = G0(hVar, i11, andIncrement, iVar);
            if (objG0 == BufferedChannelKt.f78513m) {
                j1 j1Var = iVar instanceof j1 ? (j1) iVar : null;
                if (j1Var != null) {
                    h0(j1Var, hVar, i11);
                    return;
                }
                return;
            }
            if (objG0 != BufferedChannelKt.f78515o) {
                if (objG0 == BufferedChannelKt.f78514n) {
                    throw new IllegalStateException("unexpected");
                }
                hVar.cleanPrev();
                iVar.selectInRegistrationPhase(objG0);
                return;
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                hVar.cleanPrev();
            }
        }
        Z(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h s(long j10, h hVar) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78480i;
        oc.p pVar = (oc.p) BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(hVar, j10, pVar);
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
        if (SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
            n();
            if (hVar.f78991c * ((long) BufferedChannelKt.f78502b) >= getReceiversCounter$kotlinx_coroutines_core()) {
                return null;
            }
            hVar.cleanPrev();
            return null;
        }
        h hVar2 = (h) SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
        long j11 = hVar2.f78991c;
        if (j11 <= j10) {
            return hVar2;
        }
        int i10 = BufferedChannelKt.f78502b;
        L0(j11 * ((long) i10));
        if (hVar2.f78991c * ((long) i10) >= getReceiversCounter$kotlinx_coroutines_core()) {
            return null;
        }
        hVar2.cleanPrev();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r12 = (kotlinx.coroutines.channels.h) r12.getPrev();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void t0(kotlinx.coroutines.channels.h r12) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.t0(kotlinx.coroutines.channels.h):void");
    }

    private final long u() {
        return f78478g.get(this);
    }

    private final void u0(j1 j1Var) {
        w0(j1Var, true);
    }

    private final void v0(j1 j1Var) {
        w0(j1Var, false);
    }

    private final void w0(j1 j1Var, boolean z10) {
        if (j1Var instanceof a) {
            CancellableContinuation cont = ((a) j1Var).getCont();
            Result.a aVar = Result.f77513a;
            cont.resumeWith(Result.m8231constructorimpl(Boolean.FALSE));
            return;
        }
        if (j1Var instanceof CancellableContinuation) {
            jc.c cVar = (jc.c) j1Var;
            Result.a aVar2 = Result.f77513a;
            cVar.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(z10 ? z() : C())));
        } else if (j1Var instanceof q) {
            CancellableContinuationImpl cancellableContinuationImpl = ((q) j1Var).f78551a;
            Result.a aVar3 = Result.f77513a;
            cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(ChannelResult.m8824boximpl(ChannelResult.f78523b.m8837closedJP2dKIU(w()))));
        } else if (j1Var instanceof BufferedChannelIterator) {
            ((BufferedChannelIterator) j1Var).tryResumeHasNextOnClosedChannel();
        } else {
            if (j1Var instanceof kotlinx.coroutines.selects.i) {
                ((kotlinx.coroutines.selects.i) j1Var).trySelect(this, BufferedChannelKt.getCHANNEL_CLOSED());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + j1Var).toString());
        }
    }

    static /* synthetic */ Object x0(BufferedChannel bufferedChannel, Object obj, jc.c cVar) {
        h hVar = (h) f78480i.get(bufferedChannel);
        while (true) {
            long andIncrement = f78476e.getAndIncrement(bufferedChannel);
            long j10 = 1152921504606846975L & andIncrement;
            boolean zM = bufferedChannel.M(andIncrement);
            int i10 = BufferedChannelKt.f78502b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (hVar.f78991c != j11) {
                h hVarS = bufferedChannel.s(j11, hVar);
                if (hVarS != null) {
                    hVar = hVarS;
                } else if (zM) {
                    Object objB0 = bufferedChannel.b0(obj, cVar);
                    if (objB0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        return objB0;
                    }
                }
            }
            int iI0 = bufferedChannel.I0(hVar, i11, obj, j10, null, zM);
            if (iI0 == 0) {
                hVar.cleanPrev();
                break;
            }
            if (iI0 == 1) {
                break;
            }
            if (iI0 != 2) {
                if (iI0 == 3) {
                    Object objZ0 = bufferedChannel.z0(hVar, i11, obj, j10, cVar);
                    if (objZ0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        return objZ0;
                    }
                } else if (iI0 == 4) {
                    if (j10 < bufferedChannel.getReceiversCounter$kotlinx_coroutines_core()) {
                        hVar.cleanPrev();
                    }
                    Object objB02 = bufferedChannel.b0(obj, cVar);
                    if (objB02 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        return objB02;
                    }
                } else if (iI0 == 5) {
                    hVar.cleanPrev();
                }
            } else if (zM) {
                hVar.onSlotCleaned();
                Object objB03 = bufferedChannel.b0(obj, cVar);
                if (objB03 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    return objB03;
                }
            }
        }
        return kotlin.m.f77947a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        r0 = kotlin.Result.f77513a;
        r9.resumeWith(kotlin.Result.m8231constructorimpl(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object y0(kotlinx.coroutines.channels.BufferedChannel r18, java.lang.Object r19, jc.c r20) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.y0(kotlinx.coroutines.channels.BufferedChannel, java.lang.Object, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable z() {
        Throwable thW = w();
        return thW == null ? new ClosedReceiveChannelException("Channel was closed") : thW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z0(kotlinx.coroutines.channels.h r21, int r22, java.lang.Object r23, long r24, jc.c r26) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.z0(kotlinx.coroutines.channels.h, int, java.lang.Object, long, jc.c):java.lang.Object");
    }

    protected final Throwable C() {
        Throwable thW = w();
        return thW == null ? new ClosedSendChannelException("Channel was closed") : thW;
    }

    protected final Object D0(Object obj) {
        h hVar;
        Object obj2 = BufferedChannelKt.f78504d;
        h hVar2 = (h) f78480i.get(this);
        while (true) {
            long andIncrement = f78476e.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM = M(andIncrement);
            int i10 = BufferedChannelKt.f78502b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (hVar2.f78991c != j11) {
                h hVarS = s(j11, hVar2);
                if (hVarS != null) {
                    hVar = hVarS;
                } else if (zM) {
                    return ChannelResult.f78523b.m8837closedJP2dKIU(C());
                }
            } else {
                hVar = hVar2;
            }
            int iI0 = I0(hVar, i11, obj, j10, obj2, zM);
            if (iI0 == 0) {
                hVar.cleanPrev();
                return ChannelResult.f78523b.m8839successJP2dKIU(kotlin.m.f77947a);
            }
            if (iI0 == 1) {
                return ChannelResult.f78523b.m8839successJP2dKIU(kotlin.m.f77947a);
            }
            if (iI0 == 2) {
                if (zM) {
                    hVar.onSlotCleaned();
                    return ChannelResult.f78523b.m8837closedJP2dKIU(C());
                }
                j1 j1Var = obj2 instanceof j1 ? (j1) obj2 : null;
                if (j1Var != null) {
                    i0(j1Var, hVar, i11);
                }
                o((hVar.f78991c * ((long) i10)) + ((long) i11));
                return ChannelResult.f78523b.m8839successJP2dKIU(kotlin.m.f77947a);
            }
            if (iI0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iI0 == 4) {
                if (j10 < getReceiversCounter$kotlinx_coroutines_core()) {
                    hVar.cleanPrev();
                }
                return ChannelResult.f78523b.m8837closedJP2dKIU(C());
            }
            if (iI0 == 5) {
                hVar.cleanPrev();
            }
            hVar2 = hVar;
        }
    }

    protected boolean N() {
        return false;
    }

    protected void W() {
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public final boolean cancel(@Nullable Throwable th) {
        return cancelImpl$kotlinx_coroutines_core(th);
    }

    public boolean cancelImpl$kotlinx_coroutines_core(@Nullable Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return k(th, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkSegmentStructureInvariants() {
        if (O()) {
            if (f78482k.get(this) != BufferedChannelKt.f78501a) {
                throw new IllegalStateException(("bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: " + this).toString());
            }
        } else if (((h) f78481j.get(this)).f78991c > ((h) f78482k.get(this)).f78991c) {
            throw new IllegalStateException(("bufferEndSegment should not have lower id than receiveSegment.\nChannel state: " + this).toString());
        }
        List listListOf = b0.listOf((Object[]) new h[]{f78481j.get(this), f78480i.get(this), f78482k.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((h) obj) != BufferedChannelKt.f78501a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((h) next).f78991c;
            do {
                Object next2 = it.next();
                long j11 = ((h) next2).f78991c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        h hVar = (h) next;
        if (hVar.getPrev() != null) {
            throw new IllegalStateException(("All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: " + this).toString());
        }
        while (hVar.getNext() != null) {
            ConcurrentLinkedListNode next3 = hVar.getNext();
            Intrinsics.checkNotNull(next3);
            if (((h) next3).getPrev() != null) {
                ConcurrentLinkedListNode next4 = hVar.getNext();
                Intrinsics.checkNotNull(next4);
                if (((h) next4).getPrev() != hVar) {
                    throw new IllegalStateException(("The `segment.next.prev === segment` invariant is violated.\nChannel state: " + this).toString());
                }
            }
            int i10 = BufferedChannelKt.f78502b;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i12);
                if (!Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.f78504d) && !(state$kotlinx_coroutines_core instanceof j1)) {
                    if (Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.f78511k) || Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.f78510j) || Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                        if (hVar.getElement$kotlinx_coroutines_core(i12) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        i11++;
                    } else {
                        if (!Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.f78508h) && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.f78509i)) {
                            throw new IllegalStateException(("Unexpected segment cell state: " + state$kotlinx_coroutines_core + ".\nChannel state: " + this).toString());
                        }
                        if (hVar.getElement$kotlinx_coroutines_core(i12) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                }
            }
            if (i11 == BufferedChannelKt.f78502b && hVar != f78481j.get(this) && hVar != f78480i.get(this) && hVar != f78482k.get(this)) {
                throw new IllegalStateException(("Logically removed segment is reachable.\nChannel state: " + this).toString());
            }
            ConcurrentLinkedListNode next5 = hVar.getNext();
            Intrinsics.checkNotNull(next5);
            hVar = (h) next5;
        }
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public boolean close(@Nullable Throwable th) {
        return k(th, false);
    }

    protected void d0() {
    }

    protected void e0() {
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.d getOnReceive() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.f78493e;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        oc.q qVar = (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$1, 3);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.f78494e;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.e(this, qVar, (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$2, 3), this.f78487c);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.d getOnReceiveCatching() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.f78495e;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        oc.q qVar = (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.f78496e;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.e(this, qVar, (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$2, 3), this.f78487c);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.d getOnReceiveOrNull() {
        BufferedChannel$onReceiveOrNull$1 bufferedChannel$onReceiveOrNull$1 = BufferedChannel$onReceiveOrNull$1.f78497e;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveOrNull$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        oc.q qVar = (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveOrNull$1, 3);
        BufferedChannel$onReceiveOrNull$2 bufferedChannel$onReceiveOrNull$2 = BufferedChannel$onReceiveOrNull$2.f78498e;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveOrNull$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.e(this, qVar, (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveOrNull$2, 3), this.f78487c);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @NotNull
    public kotlinx.coroutines.selects.f getOnSend() {
        BufferedChannel$onSend$1 bufferedChannel$onSend$1 = BufferedChannel$onSend$1.f78499e;
        Intrinsics.checkNotNull(bufferedChannel$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        oc.q qVar = (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onSend$1, 3);
        BufferedChannel$onSend$2 bufferedChannel$onSend$2 = BufferedChannel$onSend$2.f78500e;
        Intrinsics.checkNotNull(bufferedChannel$onSend$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.g(this, qVar, (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onSend$2, 3), null, 8, null);
    }

    public final long getReceiversCounter$kotlinx_coroutines_core() {
        return f78477f.get(this);
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
        return f78476e.get(this) & 1152921504606846975L;
    }

    public final boolean hasElements$kotlinx_coroutines_core() {
        while (true) {
            h hVarR = (h) f78481j.get(this);
            long receiversCounter$kotlinx_coroutines_core = getReceiversCounter$kotlinx_coroutines_core();
            if (getSendersCounter$kotlinx_coroutines_core() <= receiversCounter$kotlinx_coroutines_core) {
                return false;
            }
            int i10 = BufferedChannelKt.f78502b;
            long j10 = receiversCounter$kotlinx_coroutines_core / ((long) i10);
            if (hVarR.f78991c == j10 || (hVarR = r(j10, hVarR)) != null) {
                hVarR.cleanPrev();
                if (J(hVarR, (int) (receiversCounter$kotlinx_coroutines_core % ((long) i10)), receiversCounter$kotlinx_coroutines_core)) {
                    return true;
                }
                f78477f.compareAndSet(this, receiversCounter$kotlinx_coroutines_core, 1 + receiversCounter$kotlinx_coroutines_core);
            } else if (((h) f78481j.get(this)).f78991c < j10) {
                return false;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(@NotNull oc.l lVar) {
        if (androidx.concurrent.futures.a.a(f78484m, this, null, lVar)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78484m;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.f78517q) {
                if (obj == BufferedChannelKt.f78518r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(f78484m, this, BufferedChannelKt.f78517q, BufferedChannelKt.f78518r));
        lVar.invoke(w());
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public boolean isClosedForReceive() {
        return L(f78476e.get(this));
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
        return M(f78476e.get(this));
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public boolean isEmpty() {
        if (isClosedForReceive() || hasElements$kotlinx_coroutines_core()) {
            return false;
        }
        return !isClosedForReceive();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public ChannelIterator iterator() {
        return new BufferedChannelIterator();
    }

    protected boolean k(Throwable th, boolean z10) {
        if (z10) {
            Q();
        }
        boolean zA = androidx.concurrent.futures.a.a(f78483l, this, BufferedChannelKt.f78519s, th);
        if (z10) {
            R();
        } else {
            S();
        }
        n();
        W();
        if (zA) {
            I();
        }
        return zA;
    }

    protected final void o(long j10) {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        h hVar = (h) f78481j.get(this);
        while (true) {
            long j11 = f78477f.get(this);
            if (j10 < Math.max(((long) this.f78485a) + j11, u())) {
                return;
            }
            if (f78477f.compareAndSet(this, j11, j11 + 1)) {
                int i10 = BufferedChannelKt.f78502b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (hVar.f78991c != j12) {
                    h hVarR = r(j12, hVar);
                    if (hVarR == null) {
                        continue;
                    } else {
                        hVar = hVarR;
                    }
                }
                Object objG0 = G0(hVar, i11, j11, null);
                if (objG0 != BufferedChannelKt.f78515o) {
                    hVar.cleanPrev();
                    oc.l lVar = this.f78486b;
                    if (lVar != null && (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(lVar, objG0, null, 2, null)) != null) {
                        throw undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
                    }
                } else if (j11 < getSendersCounter$kotlinx_coroutines_core()) {
                    hVar.cleanPrev();
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public boolean offer(E e10) {
        return Channel.DefaultImpls.offer(this, e10);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public E poll() {
        return (E) Channel.DefaultImpls.poll(this);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object receive(@NotNull jc.c<? super E> cVar) {
        return n0(this, cVar);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU */
    public Object mo8815receiveCatchingJP2dKIU(@NotNull jc.c<? super ChannelResult<? extends E>> cVar) {
        return o0(this, cVar);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object receiveOrNull(@NotNull jc.c<? super E> cVar) {
        return Channel.DefaultImpls.receiveOrNull(this, cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        r14.selectInRegistrationPhase(kotlin.m.f77947a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void s0(kotlinx.coroutines.selects.i r14, java.lang.Object r15) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$volatile$FU()
            java.lang.Object r0 = r0.get(r13)
            kotlinx.coroutines.channels.h r0 = (kotlinx.coroutines.channels.h) r0
        La:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$volatile$FU()
            long r1 = r1.getAndIncrement(r13)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r3 = r3 & r1
            boolean r1 = access$isClosedForSend0(r13, r1)
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.f78502b
            long r5 = (long) r2
            long r5 = r3 / r5
            long r7 = (long) r2
            long r7 = r3 % r7
            int r2 = (int) r7
            long r7 = r0.f78991c
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L39
            kotlinx.coroutines.channels.h r5 = access$findSegmentSend(r13, r5, r0)
            if (r5 != 0) goto L38
            if (r1 == 0) goto La
        L33:
            r13.a0(r15, r14)
            goto L8c
        L38:
            r0 = r5
        L39:
            r5 = r13
            r6 = r0
            r7 = r2
            r8 = r15
            r9 = r3
            r11 = r14
            r12 = r1
            int r5 = access$updateCellSend(r5, r6, r7, r8, r9, r11, r12)
            if (r5 == 0) goto L88
            r6 = 1
            if (r5 == r6) goto L82
            r6 = 2
            if (r5 == r6) goto L6e
            r1 = 3
            if (r5 == r1) goto L66
            r1 = 4
            if (r5 == r1) goto L5a
            r1 = 5
            if (r5 == r1) goto L56
            goto La
        L56:
            r0.cleanPrev()
            goto La
        L5a:
            long r1 = r13.getReceiversCounter$kotlinx_coroutines_core()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L33
            r0.cleanPrev()
            goto L33
        L66:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "unexpected"
            r14.<init>(r15)
            throw r14
        L6e:
            if (r1 == 0) goto L74
            r0.onSlotCleaned()
            goto L33
        L74:
            boolean r15 = r14 instanceof kotlinx.coroutines.j1
            if (r15 == 0) goto L7b
            kotlinx.coroutines.j1 r14 = (kotlinx.coroutines.j1) r14
            goto L7c
        L7b:
            r14 = 0
        L7c:
            if (r14 == 0) goto L8c
            access$prepareSenderForSuspension(r13, r14, r0, r2)
            goto L8c
        L82:
            kotlin.m r15 = kotlin.m.f77947a
            r14.selectInRegistrationPhase(r15)
            goto L8c
        L88:
            r0.cleanPrev()
            goto L82
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.s0(kotlinx.coroutines.selects.i, java.lang.Object):void");
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @Nullable
    public Object send(E e10, @NotNull jc.c<? super kotlin.m> cVar) {
        return x0(this, e10, cVar);
    }

    @Nullable
    public Object sendBroadcast$kotlinx_coroutines_core(E e10, @NotNull jc.c<? super Boolean> cVar) {
        return y0(this, e10, cVar);
    }

    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return A0(f78476e.get(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d7, code lost:
    
        r3 = (kotlinx.coroutines.channels.h) r3.getNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01de, code lost:
    
        if (r3 != null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.toString():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String toStringDebug$kotlinx_coroutines_core() {
        String strValueOf;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("S=" + getSendersCounter$kotlinx_coroutines_core() + ",R=" + getReceiversCounter$kotlinx_coroutines_core() + ",B=" + u() + ",B'=" + f78479h.get(this) + ",C=" + ((int) (f78476e.get(this) >> 60)) + ',');
        int i10 = (int) (f78476e.get(this) >> 60);
        if (i10 == 1) {
            sb2.append("CANCELLATION_STARTED,");
        } else if (i10 == 2) {
            sb2.append("CLOSED,");
        } else if (i10 == 3) {
            sb2.append("CANCELLED,");
        }
        sb2.append("SEND_SEGM=" + DebugStringsKt.getHexAddress(f78480i.get(this)) + ",RCV_SEGM=" + DebugStringsKt.getHexAddress(f78481j.get(this)));
        if (!O()) {
            sb2.append(",EB_SEGM=" + DebugStringsKt.getHexAddress(f78482k.get(this)));
        }
        sb2.append("  ");
        List listListOf = b0.listOf((Object[]) new h[]{f78481j.get(this), f78480i.get(this), f78482k.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((h) obj) != BufferedChannelKt.f78501a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((h) next).f78991c;
            do {
                Object next2 = it.next();
                long j11 = ((h) next2).f78991c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        h hVar = (h) next;
        do {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(DebugStringsKt.getHexAddress(hVar));
            sb3.append("=[");
            sb3.append(hVar.isRemoved() ? ProxyConfig.MATCH_ALL_SCHEMES : "");
            sb3.append(hVar.f78991c);
            sb3.append(",prev=");
            h hVar2 = (h) hVar.getPrev();
            sb3.append(hVar2 != null ? DebugStringsKt.getHexAddress(hVar2) : null);
            sb3.append(',');
            sb2.append(sb3.toString());
            int i11 = BufferedChannelKt.f78502b;
            for (int i12 = 0; i12 < i11; i12++) {
                Object state$kotlinx_coroutines_core = hVar.getState$kotlinx_coroutines_core(i12);
                Object element$kotlinx_coroutines_core = hVar.getElement$kotlinx_coroutines_core(i12);
                if (state$kotlinx_coroutines_core instanceof CancellableContinuation) {
                    strValueOf = "cont";
                } else if (state$kotlinx_coroutines_core instanceof kotlinx.coroutines.selects.i) {
                    strValueOf = "select";
                } else if (state$kotlinx_coroutines_core instanceof q) {
                    strValueOf = "receiveCatching";
                } else if (state$kotlinx_coroutines_core instanceof a) {
                    strValueOf = "send(broadcast)";
                } else if (state$kotlinx_coroutines_core instanceof r) {
                    strValueOf = "EB(" + state$kotlinx_coroutines_core + ')';
                } else {
                    strValueOf = String.valueOf(state$kotlinx_coroutines_core);
                }
                sb2.append('[' + i12 + "]=(" + strValueOf + ',' + element$kotlinx_coroutines_core + "),");
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("next=");
            h hVar3 = (h) hVar.getNext();
            sb4.append(hVar3 != null ? DebugStringsKt.getHexAddress(hVar3) : null);
            sb4.append("]  ");
            sb2.append(sb4.toString());
            hVar = (h) hVar.getNext();
        } while (hVar != null);
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* JADX INFO: renamed from: tryReceive-PtdJZtk */
    public Object mo8816tryReceivePtdJZtk() {
        h hVar;
        long j10 = f78477f.get(this);
        long j11 = f78476e.get(this);
        if (L(j11)) {
            return ChannelResult.f78523b.m8837closedJP2dKIU(w());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return ChannelResult.f78523b.m8838failurePtdJZtk();
        }
        Object obj = BufferedChannelKt.f78511k;
        h hVar2 = (h) A().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = B().getAndIncrement(this);
            int i10 = BufferedChannelKt.f78502b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (hVar2.f78991c != j12) {
                h hVarR = r(j12, hVar2);
                if (hVarR == null) {
                    continue;
                } else {
                    hVar = hVarR;
                }
            } else {
                hVar = hVar2;
            }
            Object objG0 = G0(hVar, i11, andIncrement, obj);
            if (objG0 == BufferedChannelKt.f78513m) {
                j1 j1Var = obj instanceof j1 ? (j1) obj : null;
                if (j1Var != null) {
                    h0(j1Var, hVar, i11);
                }
                waitExpandBufferCompletion$kotlinx_coroutines_core(andIncrement);
                hVar.onSlotCleaned();
                return ChannelResult.f78523b.m8838failurePtdJZtk();
            }
            if (objG0 != BufferedChannelKt.f78515o) {
                if (objG0 == BufferedChannelKt.f78514n) {
                    throw new IllegalStateException("unexpected");
                }
                hVar.cleanPrev();
                return ChannelResult.f78523b.m8839successJP2dKIU(objG0);
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                hVar.cleanPrev();
            }
            hVar2 = hVar;
        }
        return ChannelResult.f78523b.m8837closedJP2dKIU(w());
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return kotlinx.coroutines.channels.ChannelResult.f78523b.m8839successJP2dKIU(kotlin.m.f77947a);
     */
    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    @org.jetbrains.annotations.NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo8115trySendJP2dKIU(E r15) {
        /*
            r14 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = E()
            long r0 = r0.get(r14)
            boolean r0 = r14.A0(r0)
            if (r0 == 0) goto L15
            kotlinx.coroutines.channels.ChannelResult$b r15 = kotlinx.coroutines.channels.ChannelResult.f78523b
            java.lang.Object r15 = r15.m8838failurePtdJZtk()
            return r15
        L15:
            kotlinx.coroutines.internal.u r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$volatile$FU()
            java.lang.Object r0 = r0.get(r14)
            kotlinx.coroutines.channels.h r0 = (kotlinx.coroutines.channels.h) r0
        L23:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$volatile$FU()
            long r1 = r1.getAndIncrement(r14)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r9 = r1 & r3
            boolean r11 = access$isClosedForSend0(r14, r1)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.f78502b
            long r2 = (long) r1
            long r2 = r9 / r2
            long r4 = (long) r1
            long r4 = r9 % r4
            int r12 = (int) r4
            long r4 = r0.f78991c
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L5b
            kotlinx.coroutines.channels.h r1 = access$findSegmentSend(r14, r2, r0)
            if (r1 != 0) goto L59
            if (r11 == 0) goto L23
        L4d:
            kotlinx.coroutines.channels.ChannelResult$b r15 = kotlinx.coroutines.channels.ChannelResult.f78523b
            java.lang.Throwable r0 = r14.C()
            java.lang.Object r15 = r15.m8837closedJP2dKIU(r0)
            goto Lbc
        L59:
            r13 = r1
            goto L5c
        L5b:
            r13 = r0
        L5c:
            r0 = r14
            r1 = r13
            r2 = r12
            r3 = r15
            r4 = r9
            r6 = r8
            r7 = r11
            int r0 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lb8
            r1 = 1
            if (r0 == r1) goto Laf
            r1 = 2
            if (r0 == r1) goto L92
            r1 = 3
            if (r0 == r1) goto L8a
            r1 = 4
            if (r0 == r1) goto L7e
            r1 = 5
            if (r0 == r1) goto L79
            goto L7c
        L79:
            r13.cleanPrev()
        L7c:
            r0 = r13
            goto L23
        L7e:
            long r0 = r14.getReceiversCounter$kotlinx_coroutines_core()
            int r15 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r15 >= 0) goto L4d
            r13.cleanPrev()
            goto L4d
        L8a:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            r15.<init>(r0)
            throw r15
        L92:
            if (r11 == 0) goto L98
            r13.onSlotCleaned()
            goto L4d
        L98:
            boolean r15 = r8 instanceof kotlinx.coroutines.j1
            if (r15 == 0) goto L9f
            kotlinx.coroutines.j1 r8 = (kotlinx.coroutines.j1) r8
            goto La0
        L9f:
            r8 = 0
        La0:
            if (r8 == 0) goto La5
            access$prepareSenderForSuspension(r14, r8, r13, r12)
        La5:
            r13.onSlotCleaned()
            kotlinx.coroutines.channels.ChannelResult$b r15 = kotlinx.coroutines.channels.ChannelResult.f78523b
            java.lang.Object r15 = r15.m8838failurePtdJZtk()
            goto Lbc
        Laf:
            kotlinx.coroutines.channels.ChannelResult$b r15 = kotlinx.coroutines.channels.ChannelResult.f78523b
            kotlin.m r0 = kotlin.m.f77947a
            java.lang.Object r15 = r15.m8839successJP2dKIU(r0)
            goto Lbc
        Lb8:
            r13.cleanPrev()
            goto Laf
        Lbc:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.mo8115trySendJP2dKIU(java.lang.Object):java.lang.Object");
    }

    protected final Throwable w() {
        return (Throwable) f78483l.get(this);
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long j10) {
        long j11;
        long j12;
        if (O()) {
            return;
        }
        while (u() <= j10) {
        }
        int i10 = BufferedChannelKt.f78503c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jU = u();
            if (jU == (f78479h.get(this) & 4611686018427387903L) && jU == u()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78479h;
        do {
            j11 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, BufferedChannelKt.a(j11 & 4611686018427387903L, true)));
        while (true) {
            long jU2 = u();
            long j13 = f78479h.get(this);
            long j14 = j13 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j13) != 0;
            if (jU2 == j14 && jU2 == u()) {
                break;
            } else if (!z10) {
                f78479h.compareAndSet(this, j13, BufferedChannelKt.a(j14, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f78479h;
        do {
            j12 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j12, BufferedChannelKt.a(j12 & 4611686018427387903L, false)));
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel() {
        cancelImpl$kotlinx_coroutines_core(null);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(@Nullable CancellationException cancellationException) {
        cancelImpl$kotlinx_coroutines_core(cancellationException);
    }

    public /* synthetic */ BufferedChannel(int i10, oc.l lVar, int i11, kotlin.jvm.internal.l lVar2) {
        this(i10, (i11 & 2) != 0 ? null : lVar);
    }
}
