package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class SharedFlowImpl<T> extends AbstractSharedFlow<r> implements l, kotlinx.coroutines.flow.a, FusibleFlow {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f78793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f78794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final BufferOverflow f78795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object[] f78796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f78797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f78798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f78799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f78800m;

    private static final class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SharedFlowImpl f78801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f78802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f78803c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final jc.c f78804e;

        public a(@NotNull SharedFlowImpl<?> sharedFlowImpl, long j10, @Nullable Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
            this.f78801a = sharedFlowImpl;
            this.f78802b = j10;
            this.f78803c = obj;
            this.f78804e = cVar;
        }

        @Override // kotlinx.coroutines.z
        public void dispose() {
            this.f78801a.f(this);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.f78471a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.f78473c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.f78472b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.SharedFlowImpl$collect$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {387, 394, 397}, m = "collect$suspendImpl", n = {"$this", "collector", "slot", "$this", "collector", "slot", "collectorJob", "$this", "collector", "slot", "collectorJob"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedFlowImpl.h(SharedFlowImpl.this, null, this);
        }
    }

    public SharedFlowImpl(int i10, int i11, @NotNull BufferOverflow bufferOverflow) {
        this.f78793f = i10;
        this.f78794g = i11;
        this.f78795h = bufferOverflow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long A(r rVar) {
        long j10 = rVar.f78894a;
        if (j10 < q()) {
            return j10;
        }
        if (this.f78794g <= 0 && j10 <= r() && this.f78800m != 0) {
            return j10;
        }
        return -1L;
    }

    private final Object B(r rVar) {
        Object obj;
        jc.c<kotlin.m>[] cVarArrUpdateCollectorIndexLocked$kotlinx_coroutines_core = kotlinx.coroutines.flow.internal.a.f78876a;
        synchronized (this) {
            try {
                long jA = A(rVar);
                if (jA < 0) {
                    obj = SharedFlowKt.f78805a;
                } else {
                    long j10 = rVar.f78894a;
                    Object objT = t(jA);
                    rVar.f78894a = jA + 1;
                    cVarArrUpdateCollectorIndexLocked$kotlinx_coroutines_core = updateCollectorIndexLocked$kotlinx_coroutines_core(j10);
                    obj = objT;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (jc.c<kotlin.m> cVar : cVarArrUpdateCollectorIndexLocked$kotlinx_coroutines_core) {
            if (cVar != null) {
                Result.a aVar = Result.f77513a;
                cVar.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
            }
        }
        return obj;
    }

    private final void C(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jR = r(); jR < jMin; jR++) {
            Object[] objArr = this.f78796i;
            Intrinsics.checkNotNull(objArr);
            SharedFlowKt.b(objArr, jR, null);
        }
        this.f78797j = j10;
        this.f78798k = j11;
        this.f78799l = (int) (j12 - jMin);
        this.f78800m = (int) (j13 - j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e(r rVar, jc.c cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        synchronized (this) {
            try {
                if (A(rVar) < 0) {
                    rVar.f78895b = cancellableContinuationImpl;
                } else {
                    Result.a aVar = Result.f77513a;
                    cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(a aVar) {
        synchronized (this) {
            if (aVar.f78802b < r()) {
                return;
            }
            Object[] objArr = this.f78796i;
            Intrinsics.checkNotNull(objArr);
            if (SharedFlowKt.a(objArr, aVar.f78802b) != aVar) {
                return;
            }
            SharedFlowKt.b(objArr, aVar.f78802b, SharedFlowKt.f78805a);
            g();
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    private final void g() {
        if (this.f78794g != 0 || this.f78800m > 1) {
            Object[] objArr = this.f78796i;
            Intrinsics.checkNotNull(objArr);
            while (this.f78800m > 0 && SharedFlowKt.a(objArr, (r() + ((long) w())) - 1) == SharedFlowKt.f78805a) {
                this.f78800m--;
                SharedFlowKt.b(objArr, r() + ((long) w()), null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object h(kotlinx.coroutines.flow.SharedFlowImpl r8, kotlinx.coroutines.flow.f r9, jc.c r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.h(kotlinx.coroutines.flow.SharedFlowImpl, kotlinx.coroutines.flow.f, jc.c):java.lang.Object");
    }

    private final void i(long j10) {
        kotlinx.coroutines.flow.internal.b[] bVarArr;
        if (((AbstractSharedFlow) this).f78837b != 0 && (bVarArr = ((AbstractSharedFlow) this).f78836a) != null) {
            for (kotlinx.coroutines.flow.internal.b bVar : bVarArr) {
                if (bVar != null) {
                    r rVar = (r) bVar;
                    long j11 = rVar.f78894a;
                    if (j11 >= 0 && j11 < j10) {
                        rVar.f78894a = j10;
                    }
                }
            }
        }
        this.f78798k = j10;
    }

    private final void l() {
        Object[] objArr = this.f78796i;
        Intrinsics.checkNotNull(objArr);
        SharedFlowKt.b(objArr, r(), null);
        this.f78799l--;
        long jR = r() + 1;
        if (this.f78797j < jR) {
            this.f78797j = jR;
        }
        if (this.f78798k < jR) {
            i(jR);
        }
    }

    static /* synthetic */ Object m(SharedFlowImpl sharedFlowImpl, Object obj, jc.c cVar) {
        if (sharedFlowImpl.tryEmit(obj)) {
            return kotlin.m.f77947a;
        }
        Object objN = sharedFlowImpl.n(obj, cVar);
        return objN == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objN : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n(Object obj, jc.c cVar) {
        jc.c[] cVarArrP;
        a aVar;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        jc.c[] cVarArrP2 = kotlinx.coroutines.flow.internal.a.f78876a;
        synchronized (this) {
            try {
                if (y(obj)) {
                    Result.a aVar2 = Result.f77513a;
                    cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
                    cVarArrP = p(cVarArrP2);
                    aVar = null;
                } else {
                    a aVar3 = new a(this, ((long) w()) + r(), obj, cancellableContinuationImpl);
                    o(aVar3);
                    this.f78800m++;
                    if (this.f78794g == 0) {
                        cVarArrP2 = p(cVarArrP2);
                    }
                    cVarArrP = cVarArrP2;
                    aVar = aVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            CancellableContinuationKt.disposeOnCancellation(cancellableContinuationImpl, aVar);
        }
        for (jc.c cVar2 : cVarArrP) {
            if (cVar2 != null) {
                Result.a aVar4 = Result.f77513a;
                cVar2.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(Object obj) {
        int iW = w();
        Object[] objArrX = this.f78796i;
        if (objArrX == null) {
            objArrX = x(null, 0, 2);
        } else if (iW >= objArrX.length) {
            objArrX = x(objArrX, iW, objArrX.length * 2);
        }
        SharedFlowKt.b(objArrX, r() + ((long) iW), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [jc.c[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final jc.c[] p(jc.c[] cVarArr) {
        kotlinx.coroutines.flow.internal.b[] bVarArr;
        r rVar;
        jc.c cVar;
        int length = cVarArr.length;
        if (((AbstractSharedFlow) this).f78837b != 0 && (bVarArr = ((AbstractSharedFlow) this).f78836a) != null) {
            int length2 = bVarArr.length;
            int i10 = 0;
            cVarArr = cVarArr;
            while (i10 < length2) {
                kotlinx.coroutines.flow.internal.b bVar = bVarArr[i10];
                if (bVar != null && (cVar = (rVar = (r) bVar).f78895b) != null && A(rVar) >= 0) {
                    int length3 = cVarArr.length;
                    cVarArr = cVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) cVarArr, Math.max(2, cVarArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        cVarArr = objArrCopyOf;
                    }
                    ((jc.c[]) cVarArr)[length] = cVar;
                    rVar.f78895b = null;
                    length++;
                }
                i10++;
                cVarArr = cVarArr;
            }
        }
        return (jc.c[]) cVarArr;
    }

    private final long q() {
        return r() + ((long) this.f78799l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long r() {
        return Math.min(this.f78798k, this.f78797j);
    }

    private final Object t(long j10) {
        Object[] objArr = this.f78796i;
        Intrinsics.checkNotNull(objArr);
        Object objA = SharedFlowKt.a(objArr, j10);
        return objA instanceof a ? ((a) objA).f78803c : objA;
    }

    private final long u() {
        return r() + ((long) this.f78799l) + ((long) this.f78800m);
    }

    private final int v() {
        return (int) ((r() + ((long) this.f78799l)) - this.f78797j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int w() {
        return this.f78799l + this.f78800m;
    }

    private final Object[] x(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f78796i = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jR = r();
        for (int i12 = 0; i12 < i10; i12++) {
            long j10 = ((long) i12) + jR;
            SharedFlowKt.b(objArr2, j10, SharedFlowKt.a(objArr, j10));
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean y(Object obj) {
        if (c() == 0) {
            return z(obj);
        }
        if (this.f78799l >= this.f78794g && this.f78798k <= this.f78797j) {
            int i10 = b.$EnumSwitchMapping$0[this.f78795h.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        o(obj);
        int i11 = this.f78799l + 1;
        this.f78799l = i11;
        if (i11 > this.f78794g) {
            l();
        }
        if (v() > this.f78793f) {
            C(this.f78797j + 1, this.f78798k, q(), u());
        }
        return true;
    }

    private final boolean z(Object obj) {
        if (this.f78793f == 0) {
            return true;
        }
        o(obj);
        int i10 = this.f78799l + 1;
        this.f78799l = i10;
        if (i10 > this.f78793f) {
            l();
        }
        this.f78798k = r() + ((long) this.f78799l);
        return true;
    }

    @Override // kotlinx.coroutines.flow.l, kotlinx.coroutines.flow.q, kotlinx.coroutines.flow.e
    @Nullable
    public Object collect(@NotNull f fVar, @NotNull jc.c<?> cVar) {
        return h(this, fVar, cVar);
    }

    @Override // kotlinx.coroutines.flow.l, kotlinx.coroutines.flow.f
    @Nullable
    public Object emit(T t10, @NotNull jc.c<? super kotlin.m> cVar) {
        return m(this, t10, cVar);
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    @NotNull
    public e fuse(@NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        return SharedFlowKt.fuseSharedFlow(this, coroutineContext, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.l, kotlinx.coroutines.flow.q
    @NotNull
    public List<T> getReplayCache() {
        synchronized (this) {
            int iV = v();
            if (iV == 0) {
                return b0.emptyList();
            }
            ArrayList arrayList = new ArrayList(iV);
            Object[] objArr = this.f78796i;
            Intrinsics.checkNotNull(objArr);
            for (int i10 = 0; i10 < iV; i10++) {
                arrayList.add(SharedFlowKt.a(objArr, this.f78797j + ((long) i10)));
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public r createSlot() {
        return new r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public r[] createSlotArray(int i10) {
        return new r[i10];
    }

    @Override // kotlinx.coroutines.flow.l
    public void resetReplayCache() {
        synchronized (this) {
            C(q(), this.f78798k, q(), u());
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    protected final Object s() {
        Object[] objArr = this.f78796i;
        Intrinsics.checkNotNull(objArr);
        return SharedFlowKt.a(objArr, (this.f78797j + ((long) v())) - 1);
    }

    @Override // kotlinx.coroutines.flow.l
    public boolean tryEmit(T t10) {
        int i10;
        boolean z10;
        jc.c[] cVarArrP = kotlinx.coroutines.flow.internal.a.f78876a;
        synchronized (this) {
            if (y(t10)) {
                cVarArrP = p(cVarArrP);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (jc.c cVar : cVarArrP) {
            if (cVar != null) {
                Result.a aVar = Result.f77513a;
                cVar.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
            }
        }
        return z10;
    }

    @NotNull
    public final jc.c<kotlin.m>[] updateCollectorIndexLocked$kotlinx_coroutines_core(long j10) {
        long j11;
        long j12;
        long j13;
        kotlinx.coroutines.flow.internal.b[] bVarArr;
        if (j10 > this.f78798k) {
            return kotlinx.coroutines.flow.internal.a.f78876a;
        }
        long jR = r();
        long j14 = ((long) this.f78799l) + jR;
        if (this.f78794g == 0 && this.f78800m > 0) {
            j14++;
        }
        if (((AbstractSharedFlow) this).f78837b != 0 && (bVarArr = ((AbstractSharedFlow) this).f78836a) != null) {
            for (kotlinx.coroutines.flow.internal.b bVar : bVarArr) {
                if (bVar != null) {
                    long j15 = ((r) bVar).f78894a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.f78798k) {
            return kotlinx.coroutines.flow.internal.a.f78876a;
        }
        long jQ = q();
        int iMin = c() > 0 ? Math.min(this.f78800m, this.f78794g - ((int) (jQ - j14))) : this.f78800m;
        jc.c<kotlin.m>[] cVarArr = kotlinx.coroutines.flow.internal.a.f78876a;
        long j16 = ((long) this.f78800m) + jQ;
        if (iMin > 0) {
            cVarArr = new jc.c[iMin];
            Object[] objArr = this.f78796i;
            Intrinsics.checkNotNull(objArr);
            long j17 = jQ;
            int i10 = 0;
            while (true) {
                if (jQ >= j16) {
                    j11 = j14;
                    j12 = j16;
                    break;
                }
                Object objA = SharedFlowKt.a(objArr, jQ);
                j11 = j14;
                kotlinx.coroutines.internal.u uVar = SharedFlowKt.f78805a;
                if (objA != uVar) {
                    Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objA;
                    int i11 = i10 + 1;
                    j12 = j16;
                    cVarArr[i10] = aVar.f78804e;
                    SharedFlowKt.b(objArr, jQ, uVar);
                    SharedFlowKt.b(objArr, j17, aVar.f78803c);
                    j13 = 1;
                    j17++;
                    if (i11 >= iMin) {
                        break;
                    }
                    i10 = i11;
                } else {
                    j12 = j16;
                    j13 = 1;
                }
                jQ += j13;
                j14 = j11;
                j16 = j12;
            }
            jQ = j17;
        } else {
            j11 = j14;
            j12 = j16;
        }
        int i12 = (int) (jQ - jR);
        long j18 = c() == 0 ? jQ : j11;
        long jMax = Math.max(this.f78797j, jQ - ((long) Math.min(this.f78793f, i12)));
        if (this.f78794g == 0 && jMax < j12) {
            Object[] objArr2 = this.f78796i;
            Intrinsics.checkNotNull(objArr2);
            if (Intrinsics.areEqual(SharedFlowKt.a(objArr2, jMax), SharedFlowKt.f78805a)) {
                jQ++;
                jMax++;
            }
        }
        C(jMax, j18, jQ, j12);
        g();
        return !(cVarArr.length == 0) ? p(cVarArr) : cVarArr;
    }

    public final long updateNewCollectorIndexLocked$kotlinx_coroutines_core() {
        long j10 = this.f78797j;
        if (j10 < this.f78798k) {
            this.f78798k = j10;
        }
        return j10;
    }
}
