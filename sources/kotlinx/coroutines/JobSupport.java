package kotlinx.coroutines;

import com.facebook.internal.AnalyticsEvents;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class JobSupport implements Job, ChildJob, ParentJob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78426a = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78427b = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    private static final class a extends CancellableContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final JobSupport f78428j;

        public a(@NotNull jc.c<Object> cVar, @NotNull JobSupport jobSupport) {
            super(cVar, 1);
            this.f78428j = jobSupport;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        @NotNull
        public Throwable getContinuationCancellationCause(@NotNull Job job) {
            Throwable rootCause;
            Object state$kotlinx_coroutines_core = this.f78428j.getState$kotlinx_coroutines_core();
            return (!(state$kotlinx_coroutines_core instanceof c) || (rootCause = ((c) state$kotlinx_coroutines_core).getRootCause()) == null) ? state$kotlinx_coroutines_core instanceof m ? ((m) state$kotlinx_coroutines_core).f79006a : job.getCancellationException() : rootCause;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        protected String p() {
            return "AwaitContinuation";
        }
    }

    private static final class b extends o0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final JobSupport f78429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final c f78430g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final k f78431h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Object f78432i;

        public b(@NotNull JobSupport jobSupport, @NotNull c cVar, @NotNull k kVar, @Nullable Object obj) {
            this.f78429f = jobSupport;
            this.f78430g = cVar;
            this.f78431h = kVar;
            this.f78432i = obj;
        }

        @Override // kotlinx.coroutines.o0
        public boolean getOnCancelling() {
            return false;
        }

        @Override // kotlinx.coroutines.o0
        public void invoke(@Nullable Throwable th) {
            this.f78429f.i(this.f78430g, this.f78431h, this.f78432i);
        }
    }

    private static final class c implements j0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f78433b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f78434c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f78435e = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0 f78436a;

        public c(@NotNull s0 s0Var, boolean z10, @Nullable Throwable th) {
            this.f78436a = s0Var;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList a() {
            return new ArrayList(4);
        }

        private final Object b() {
            return f78435e.get(this);
        }

        private final void f(Object obj) {
            f78435e.set(this, obj);
        }

        public final void addExceptionLocked(@NotNull Throwable th) {
            Throwable rootCause = getRootCause();
            if (rootCause == null) {
                setRootCause(th);
                return;
            }
            if (th == rootCause) {
                return;
            }
            Object objB = b();
            if (objB == null) {
                f(th);
                return;
            }
            if (objB instanceof Throwable) {
                if (th == objB) {
                    return;
                }
                ArrayList arrayListA = a();
                arrayListA.add(objB);
                arrayListA.add(th);
                f(arrayListA);
                return;
            }
            if (objB instanceof ArrayList) {
                ((ArrayList) objB).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objB).toString());
        }

        @Override // kotlinx.coroutines.j0
        @NotNull
        public s0 getList() {
            return this.f78436a;
        }

        @Nullable
        public final Throwable getRootCause() {
            return (Throwable) f78434c.get(this);
        }

        @Override // kotlinx.coroutines.j0
        public boolean isActive() {
            return getRootCause() == null;
        }

        public final boolean isCancelling() {
            return getRootCause() != null;
        }

        public final boolean isCompleting() {
            return f78433b.get(this) == 1;
        }

        public final boolean isSealed() {
            return b() == JobSupportKt.f78448e;
        }

        @NotNull
        public final List<Throwable> sealLocked(@Nullable Throwable th) {
            ArrayList arrayListA;
            Object objB = b();
            if (objB == null) {
                arrayListA = a();
            } else if (objB instanceof Throwable) {
                ArrayList arrayListA2 = a();
                arrayListA2.add(objB);
                arrayListA = arrayListA2;
            } else {
                if (!(objB instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objB).toString());
                }
                arrayListA = (ArrayList) objB;
            }
            Throwable rootCause = getRootCause();
            if (rootCause != null) {
                arrayListA.add(0, rootCause);
            }
            if (th != null && !Intrinsics.areEqual(th, rootCause)) {
                arrayListA.add(th);
            }
            f(JobSupportKt.f78448e);
            return arrayListA;
        }

        public final void setCompleting(boolean z10) {
            f78433b.set(this, z10 ? 1 : 0);
        }

        public final void setRootCause(@Nullable Throwable th) {
            f78434c.set(this, th);
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + isCancelling() + ", completing=" + isCompleting() + ", rootCause=" + getRootCause() + ", exceptions=" + b() + ", list=" + getList() + ']';
        }
    }

    private final class d extends o0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final kotlinx.coroutines.selects.i f78437f;

        public d(@NotNull kotlinx.coroutines.selects.i iVar) {
            this.f78437f = iVar;
        }

        @Override // kotlinx.coroutines.o0
        public boolean getOnCancelling() {
            return false;
        }

        @Override // kotlinx.coroutines.o0
        public void invoke(@Nullable Throwable th) {
            Object state$kotlinx_coroutines_core = JobSupport.this.getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof m)) {
                state$kotlinx_coroutines_core = JobSupportKt.unboxState(state$kotlinx_coroutines_core);
            }
            this.f78437f.trySelect(JobSupport.this, state$kotlinx_coroutines_core);
        }
    }

    private final class e extends o0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final kotlinx.coroutines.selects.i f78439f;

        public e(@NotNull kotlinx.coroutines.selects.i iVar) {
            this.f78439f = iVar;
        }

        @Override // kotlinx.coroutines.o0
        public boolean getOnCancelling() {
            return false;
        }

        @Override // kotlinx.coroutines.o0
        public void invoke(@Nullable Throwable th) {
            this.f78439f.trySelect(JobSupport.this, kotlin.m.f77947a);
        }
    }

    public JobSupport(boolean z10) {
        this._state$volatile = z10 ? JobSupportKt.f78450g : JobSupportKt.f78449f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object A(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof m) {
            throw ((m) obj2).f79006a;
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(kotlinx.coroutines.selects.i iVar, Object obj) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof j0)) {
                if (!(state$kotlinx_coroutines_core instanceof m)) {
                    state$kotlinx_coroutines_core = JobSupportKt.unboxState(state$kotlinx_coroutines_core);
                }
                iVar.selectInRegistrationPhase(state$kotlinx_coroutines_core);
                return;
            }
        } while (I(state$kotlinx_coroutines_core) < 0);
        iVar.disposeOnCompletion(JobKt__JobKt.invokeOnCompletion$default(this, false, new d(iVar), 1, null));
    }

    private final void F(c0 c0Var) {
        s0 s0Var = new s0();
        Object i0Var = s0Var;
        if (!c0Var.isActive()) {
            i0Var = new i0(s0Var);
        }
        androidx.concurrent.futures.a.a(f78426a, this, c0Var, i0Var);
    }

    private final void G(o0 o0Var) {
        o0Var.addOneIfEmpty(new s0());
        androidx.concurrent.futures.a.a(f78426a, this, o0Var, o0Var.getNextNode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(kotlinx.coroutines.selects.i iVar, Object obj) {
        if (u()) {
            iVar.disposeOnCompletion(JobKt__JobKt.invokeOnCompletion$default(this, false, new e(iVar), 1, null));
        } else {
            iVar.selectInRegistrationPhase(kotlin.m.f77947a);
        }
    }

    private final int I(Object obj) {
        if (obj instanceof c0) {
            if (((c0) obj).isActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.a.a(f78426a, this, obj, JobSupportKt.f78450g)) {
                return -1;
            }
            E();
            return 1;
        }
        if (!(obj instanceof i0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.a.a(f78426a, this, obj, ((i0) obj).getList())) {
            return -1;
        }
        E();
        return 1;
    }

    private final String J(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof j0 ? ((j0) obj).isActive() ? "Active" : "New" : obj instanceof m ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_COMPLETED;
        }
        c cVar = (c) obj;
        return cVar.isCancelling() ? "Cancelling" : cVar.isCompleting() ? "Completing" : "Active";
    }

    private final boolean L(j0 j0Var, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.a.a(f78426a, this, j0Var, JobSupportKt.boxIncomplete(obj))) {
            return false;
        }
        C(null);
        D(obj);
        h(j0Var, obj);
        return true;
    }

    private final boolean M(j0 j0Var, Throwable th) throws Throwable {
        s0 s0VarO = o(j0Var);
        if (s0VarO == null) {
            return false;
        }
        if (!androidx.concurrent.futures.a.a(f78426a, this, j0Var, new c(s0VarO, false, th))) {
            return false;
        }
        y(s0VarO, th);
        return true;
    }

    private final Object N(Object obj, Object obj2) throws Throwable {
        return !(obj instanceof j0) ? JobSupportKt.f78444a : ((!(obj instanceof c0) && !(obj instanceof o0)) || (obj instanceof k) || (obj2 instanceof m)) ? O((j0) obj, obj2) : L((j0) obj, obj2) ? obj2 : JobSupportKt.f78446c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object O(j0 j0Var, Object obj) throws Throwable {
        s0 s0VarO = o(j0Var);
        if (s0VarO == null) {
            return JobSupportKt.f78446c;
        }
        c cVar = j0Var instanceof c ? (c) j0Var : null;
        if (cVar == null) {
            cVar = new c(s0VarO, false, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (cVar) {
            if (cVar.isCompleting()) {
                return JobSupportKt.f78444a;
            }
            cVar.setCompleting(true);
            if (cVar != j0Var && !androidx.concurrent.futures.a.a(f78426a, this, j0Var, cVar)) {
                return JobSupportKt.f78446c;
            }
            boolean zIsCancelling = cVar.isCancelling();
            m mVar = obj instanceof m ? (m) obj : null;
            if (mVar != null) {
                cVar.addExceptionLocked(mVar.f79006a);
            }
            ?? rootCause = zIsCancelling ? 0 : cVar.getRootCause();
            ref$ObjectRef.element = rootCause;
            kotlin.m mVar2 = kotlin.m.f77947a;
            if (rootCause != 0) {
                y(s0VarO, rootCause);
            }
            k kVarX = x(s0VarO);
            if (kVarX != null && P(cVar, kVarX, obj)) {
                return JobSupportKt.f78445b;
            }
            s0VarO.close(2);
            k kVarX2 = x(s0VarO);
            return (kVarX2 == null || !P(cVar, kVarX2, obj)) ? k(cVar, obj) : JobSupportKt.f78445b;
        }
    }

    private final boolean P(c cVar, k kVar, Object obj) {
        while (JobKt.invokeOnCompletion(kVar.f78999f, false, new b(this, cVar, kVar, obj)) == t0.f79141a) {
            kVar = x(kVar);
            if (kVar == null) {
                return false;
            }
        }
        return true;
    }

    private final void a(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                kotlin.c.addSuppressed(th, th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d(jc.c cVar) {
        a aVar = new a(kotlin.coroutines.intrinsics.a.intercepted(cVar), this);
        aVar.initCancellability();
        CancellableContinuationKt.disposeOnCancellation(aVar, JobKt__JobKt.invokeOnCompletion$default(this, false, new w0(aVar), 1, null));
        Object result = aVar.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }

    public static /* synthetic */ JobCancellationException defaultCancellationException$kotlinx_coroutines_core$default(JobSupport jobSupport, String str, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            th = null;
        }
        if (str == null) {
            str = jobSupport.g();
        }
        return new JobCancellationException(str, th, jobSupport);
    }

    private final Object e(Object obj) throws Throwable {
        Object objN;
        do {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof j0) || ((state$kotlinx_coroutines_core instanceof c) && ((c) state$kotlinx_coroutines_core).isCompleting())) {
                return JobSupportKt.f78444a;
            }
            objN = N(state$kotlinx_coroutines_core, new m(j(obj), false, 2, null));
        } while (objN == JobSupportKt.f78446c);
        return objN;
    }

    private final boolean f(Throwable th) {
        if (t()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        ChildHandle parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        return (parentHandle$kotlinx_coroutines_core == null || parentHandle$kotlinx_coroutines_core == t0.f79141a) ? z10 : parentHandle$kotlinx_coroutines_core.childCancelled(th) || z10;
    }

    public static /* synthetic */ void getOnJoin$annotations() {
    }

    private final void h(j0 j0Var, Object obj) throws Throwable {
        ChildHandle parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            parentHandle$kotlinx_coroutines_core.dispose();
            setParentHandle$kotlinx_coroutines_core(t0.f79141a);
        }
        m mVar = obj instanceof m ? (m) obj : null;
        Throwable th = mVar != null ? mVar.f79006a : null;
        if (!(j0Var instanceof o0)) {
            s0 list = j0Var.getList();
            if (list != null) {
                z(list, th);
                return;
            }
            return;
        }
        try {
            ((o0) j0Var).invoke(th);
        } catch (Throwable th2) {
            handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException("Exception in completion handler " + j0Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(c cVar, k kVar, Object obj) {
        k kVarX = x(kVar);
        if (kVarX == null || !P(cVar, kVarX, obj)) {
            cVar.getList().close(2);
            k kVarX2 = x(kVar);
            if (kVarX2 == null || !P(cVar, kVarX2, obj)) {
                b(k(cVar, obj));
            }
        }
    }

    private final Throwable j(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(g(), null, this) : th;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((ParentJob) obj).getChildJobCancellationCause();
    }

    private final Object k(c cVar, Object obj) throws Throwable {
        boolean zIsCancelling;
        Throwable thM;
        m mVar = obj instanceof m ? (m) obj : null;
        Throwable th = mVar != null ? mVar.f79006a : null;
        synchronized (cVar) {
            zIsCancelling = cVar.isCancelling();
            List<Throwable> listSealLocked = cVar.sealLocked(th);
            thM = m(cVar, listSealLocked);
            if (thM != null) {
                a(thM, listSealLocked);
            }
        }
        if (thM != null && thM != th) {
            obj = new m(thM, false, 2, null);
        }
        if (thM != null && (f(thM) || r(thM))) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((m) obj).makeHandled();
        }
        if (!zIsCancelling) {
            C(thM);
        }
        D(obj);
        androidx.concurrent.futures.a.a(f78426a, this, cVar, JobSupportKt.boxIncomplete(obj));
        h(cVar, obj);
        return obj;
    }

    private final Throwable l(Object obj) {
        m mVar = obj instanceof m ? (m) obj : null;
        if (mVar != null) {
            return mVar.f79006a;
        }
        return null;
    }

    private final Throwable m(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.isCancelling()) {
                return new JobCancellationException(g(), null, this);
            }
            return null;
        }
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final s0 o(j0 j0Var) {
        s0 list = j0Var.getList();
        if (list != null) {
            return list;
        }
        if (j0Var instanceof c0) {
            return new s0();
        }
        if (j0Var instanceof o0) {
            G((o0) j0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + j0Var).toString());
    }

    public static /* synthetic */ CancellationException toCancellationException$default(JobSupport jobSupport, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return jobSupport.K(th, str);
    }

    private final boolean u() {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof j0)) {
                return false;
            }
        } while (I(state$kotlinx_coroutines_core) < 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v(jc.c cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationKt.disposeOnCancellation(cancellableContinuationImpl, JobKt__JobKt.invokeOnCompletion$default(this, false, new x0(cancellableContinuationImpl), 1, null));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : kotlin.m.f77947a;
    }

    private final Object w(Object obj) throws Throwable {
        Throwable thJ = null;
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof c) {
                synchronized (state$kotlinx_coroutines_core) {
                    if (((c) state$kotlinx_coroutines_core).isSealed()) {
                        return JobSupportKt.f78447d;
                    }
                    boolean zIsCancelling = ((c) state$kotlinx_coroutines_core).isCancelling();
                    if (obj != null || !zIsCancelling) {
                        if (thJ == null) {
                            thJ = j(obj);
                        }
                        ((c) state$kotlinx_coroutines_core).addExceptionLocked(thJ);
                    }
                    Throwable rootCause = zIsCancelling ? null : ((c) state$kotlinx_coroutines_core).getRootCause();
                    if (rootCause != null) {
                        y(((c) state$kotlinx_coroutines_core).getList(), rootCause);
                    }
                    return JobSupportKt.f78444a;
                }
            }
            if (!(state$kotlinx_coroutines_core instanceof j0)) {
                return JobSupportKt.f78447d;
            }
            if (thJ == null) {
                thJ = j(obj);
            }
            j0 j0Var = (j0) state$kotlinx_coroutines_core;
            if (!j0Var.isActive()) {
                Object objN = N(state$kotlinx_coroutines_core, new m(thJ, false, 2, null));
                if (objN == JobSupportKt.f78444a) {
                    throw new IllegalStateException(("Cannot happen in " + state$kotlinx_coroutines_core).toString());
                }
                if (objN != JobSupportKt.f78446c) {
                    return objN;
                }
            } else if (M(j0Var, thJ)) {
                return JobSupportKt.f78444a;
            }
        }
    }

    private final k x(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.isRemoved()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.getPrevNode();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.getNextNode();
            if (!lockFreeLinkedListNode.isRemoved()) {
                if (lockFreeLinkedListNode instanceof k) {
                    return (k) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof s0) {
                    return null;
                }
            }
        }
    }

    private final void y(s0 s0Var, Throwable th) throws Throwable {
        C(th);
        s0Var.close(4);
        Object next = s0Var.getNext();
        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) next; !Intrinsics.areEqual(nextNode, s0Var); nextNode = nextNode.getNextNode()) {
            if ((nextNode instanceof o0) && ((o0) nextNode).getOnCancelling()) {
                try {
                    ((o0) nextNode).invoke(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        kotlin.c.addSuppressed(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nextNode + " for " + this, th2);
                        kotlin.m mVar = kotlin.m.f77947a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            handleOnCompletionException$kotlinx_coroutines_core(completionHandlerException);
        }
        f(th);
    }

    private final void z(s0 s0Var, Throwable th) throws Throwable {
        s0Var.close(1);
        Object next = s0Var.getNext();
        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) next; !Intrinsics.areEqual(nextNode, s0Var); nextNode = nextNode.getNextNode()) {
            if (nextNode instanceof o0) {
                try {
                    ((o0) nextNode).invoke(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        kotlin.c.addSuppressed(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nextNode + " for " + this, th2);
                        kotlin.m mVar = kotlin.m.f77947a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            handleOnCompletionException$kotlinx_coroutines_core(completionHandlerException);
        }
    }

    protected void C(Throwable th) {
    }

    protected void D(Object obj) {
    }

    protected void E() {
    }

    protected final CancellationException K(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = g();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    public final ChildHandle attachChild(@NotNull ChildJob childJob) {
        k kVar = new k(childJob);
        kVar.setJob(this);
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof c0) {
                c0 c0Var = (c0) state$kotlinx_coroutines_core;
                if (!c0Var.isActive()) {
                    F(c0Var);
                } else if (androidx.concurrent.futures.a.a(f78426a, this, state$kotlinx_coroutines_core, kVar)) {
                    break;
                }
            } else {
                if (!(state$kotlinx_coroutines_core instanceof j0)) {
                    Object state$kotlinx_coroutines_core2 = getState$kotlinx_coroutines_core();
                    m mVar = state$kotlinx_coroutines_core2 instanceof m ? (m) state$kotlinx_coroutines_core2 : null;
                    kVar.invoke(mVar != null ? mVar.f79006a : null);
                    return t0.f79141a;
                }
                s0 list = ((j0) state$kotlinx_coroutines_core).getList();
                if (list == null) {
                    Intrinsics.checkNotNull(state$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    G((o0) state$kotlinx_coroutines_core);
                } else if (!list.addLast(kVar, 7)) {
                    boolean zAddLast = list.addLast(kVar, 3);
                    Object state$kotlinx_coroutines_core3 = getState$kotlinx_coroutines_core();
                    if (state$kotlinx_coroutines_core3 instanceof c) {
                        rootCause = ((c) state$kotlinx_coroutines_core3).getRootCause();
                    } else {
                        m mVar2 = state$kotlinx_coroutines_core3 instanceof m ? (m) state$kotlinx_coroutines_core3 : null;
                        if (mVar2 != null) {
                            rootCause = mVar2.f79006a;
                        }
                    }
                    kVar.invoke(rootCause);
                    if (!zAddLast) {
                        return t0.f79141a;
                    }
                }
            }
        }
        return kVar;
    }

    protected void b(Object obj) {
    }

    protected final Object c(jc.c cVar) throws Throwable {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof j0)) {
                if (state$kotlinx_coroutines_core instanceof m) {
                    throw ((m) state$kotlinx_coroutines_core).f79006a;
                }
                return JobSupportKt.unboxState(state$kotlinx_coroutines_core);
            }
        } while (I(state$kotlinx_coroutines_core) < 0);
        return d(cVar);
    }

    @Override // kotlinx.coroutines.Job
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    public final boolean cancelCoroutine(@Nullable Throwable th) {
        return cancelImpl$kotlinx_coroutines_core(th);
    }

    public final boolean cancelImpl$kotlinx_coroutines_core(@Nullable Object obj) throws Throwable {
        Object objW = JobSupportKt.f78444a;
        if (getOnCancelComplete$kotlinx_coroutines_core() && (objW = e(obj)) == JobSupportKt.f78445b) {
            return true;
        }
        if (objW == JobSupportKt.f78444a) {
            objW = w(obj);
        }
        if (objW == JobSupportKt.f78444a || objW == JobSupportKt.f78445b) {
            return true;
        }
        if (objW == JobSupportKt.f78447d) {
            return false;
        }
        b(objW);
        return true;
    }

    public void cancelInternal(@NotNull Throwable th) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(th);
    }

    public boolean childCancelled(@NotNull Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return cancelImpl$kotlinx_coroutines_core(th) && getHandlesException$kotlinx_coroutines_core();
    }

    @NotNull
    public final JobCancellationException defaultCancellationException$kotlinx_coroutines_core(@Nullable String str, @Nullable Throwable th) {
        if (str == null) {
            str = g();
        }
        return new JobCancellationException(str, th, this);
    }

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r10, @NotNull oc.p pVar) {
        return (R) Job.DefaultImpls.fold(this, r10, pVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String g() {
        return "Job was cancelled";
    }

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a aVar) {
        return (E) Job.DefaultImpls.get(this, aVar);
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    public final CancellationException getCancellationException() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof c)) {
            if (state$kotlinx_coroutines_core instanceof j0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (state$kotlinx_coroutines_core instanceof m) {
                return toCancellationException$default(this, ((m) state$kotlinx_coroutines_core).f79006a, null, 1, null);
            }
            return new JobCancellationException(DebugStringsKt.getClassSimpleName(this) + " has completed normally", null, this);
        }
        Throwable rootCause = ((c) state$kotlinx_coroutines_core).getRootCause();
        if (rootCause != null) {
            CancellationException cancellationExceptionK = K(rootCause, DebugStringsKt.getClassSimpleName(this) + " is cancelling");
            if (cancellationExceptionK != null) {
                return cancellationExceptionK;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // kotlinx.coroutines.ParentJob
    @NotNull
    public CancellationException getChildJobCancellationCause() {
        Throwable rootCause;
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof c) {
            rootCause = ((c) state$kotlinx_coroutines_core).getRootCause();
        } else if (state$kotlinx_coroutines_core instanceof m) {
            rootCause = ((m) state$kotlinx_coroutines_core).f79006a;
        } else {
            if (state$kotlinx_coroutines_core instanceof j0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + state$kotlinx_coroutines_core).toString());
            }
            rootCause = null;
        }
        CancellationException cancellationException = rootCause instanceof CancellationException ? (CancellationException) rootCause : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + J(state$kotlinx_coroutines_core), rootCause, this);
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    public final kotlin.sequences.f getChildren() {
        return kotlin.sequences.i.sequence(new JobSupport$children$1(this, null));
    }

    @Nullable
    public final Object getCompletedInternal$kotlinx_coroutines_core() throws Throwable {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof j0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (state$kotlinx_coroutines_core instanceof m) {
            throw ((m) state$kotlinx_coroutines_core).f79006a;
        }
        return JobSupportKt.unboxState(state$kotlinx_coroutines_core);
    }

    @Nullable
    public final Throwable getCompletionExceptionOrNull() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof j0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        return l(state$kotlinx_coroutines_core);
    }

    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.a getKey() {
        return Job.Q8;
    }

    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    public final kotlinx.coroutines.selects.b getOnJoin() {
        JobSupport$onJoin$1 jobSupport$onJoin$1 = JobSupport$onJoin$1.f78443e;
        Intrinsics.checkNotNull(jobSupport$onJoin$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new kotlinx.coroutines.selects.c(this, (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(jobSupport$onJoin$1, 3), null, 4, null);
    }

    @Override // kotlinx.coroutines.Job
    @Nullable
    public Job getParent() {
        ChildHandle parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            return parentHandle$kotlinx_coroutines_core.getParent();
        }
        return null;
    }

    @Nullable
    public final ChildHandle getParentHandle$kotlinx_coroutines_core() {
        return (ChildHandle) f78427b.get(this);
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        return f78426a.get(this);
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    public final z invokeOnCompletion(@NotNull oc.l lVar) {
        return invokeOnCompletionInternal$kotlinx_coroutines_core(true, new m0(lVar));
    }

    @NotNull
    public final z invokeOnCompletionInternal$kotlinx_coroutines_core(boolean z10, @NotNull o0 o0Var) {
        boolean z11;
        boolean zAddLast;
        o0Var.setJob(this);
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            z11 = true;
            if (!(state$kotlinx_coroutines_core instanceof c0)) {
                if (!(state$kotlinx_coroutines_core instanceof j0)) {
                    z11 = false;
                    break;
                }
                j0 j0Var = (j0) state$kotlinx_coroutines_core;
                s0 list = j0Var.getList();
                if (list == null) {
                    Intrinsics.checkNotNull(state$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    G((o0) state$kotlinx_coroutines_core);
                } else {
                    if (o0Var.getOnCancelling()) {
                        c cVar = j0Var instanceof c ? (c) j0Var : null;
                        Throwable rootCause = cVar != null ? cVar.getRootCause() : null;
                        if (rootCause != null) {
                            if (z10) {
                                o0Var.invoke(rootCause);
                            }
                            return t0.f79141a;
                        }
                        zAddLast = list.addLast(o0Var, 5);
                    } else {
                        zAddLast = list.addLast(o0Var, 1);
                    }
                    if (zAddLast) {
                        break;
                    }
                }
            } else {
                c0 c0Var = (c0) state$kotlinx_coroutines_core;
                if (!c0Var.isActive()) {
                    F(c0Var);
                } else if (androidx.concurrent.futures.a.a(f78426a, this, state$kotlinx_coroutines_core, o0Var)) {
                    break;
                }
            }
        }
        if (z11) {
            return o0Var;
        }
        if (z10) {
            Object state$kotlinx_coroutines_core2 = getState$kotlinx_coroutines_core();
            m mVar = state$kotlinx_coroutines_core2 instanceof m ? (m) state$kotlinx_coroutines_core2 : null;
            o0Var.invoke(mVar != null ? mVar.f79006a : null);
        }
        return t0.f79141a;
    }

    @Override // kotlinx.coroutines.Job, kotlinx.coroutines.ChildJob, kotlinx.coroutines.ParentJob
    public boolean isActive() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof j0) && ((j0) state$kotlinx_coroutines_core).isActive();
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof m) || ((state$kotlinx_coroutines_core instanceof c) && ((c) state$kotlinx_coroutines_core).isCancelling());
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCompleted() {
        return !(getState$kotlinx_coroutines_core() instanceof j0);
    }

    public final boolean isCompletedExceptionally() {
        return getState$kotlinx_coroutines_core() instanceof m;
    }

    @Override // kotlinx.coroutines.Job
    @Nullable
    public final Object join(@NotNull jc.c<? super kotlin.m> cVar) {
        if (u()) {
            Object objV = v(cVar);
            return objV == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objV : kotlin.m.f77947a;
        }
        JobKt.ensureActive(cVar.getContext());
        return kotlin.m.f77947a;
    }

    public final boolean makeCompleting$kotlinx_coroutines_core(@Nullable Object obj) throws Throwable {
        Object objN;
        do {
            objN = N(getState$kotlinx_coroutines_core(), obj);
            if (objN == JobSupportKt.f78444a) {
                return false;
            }
            if (objN == JobSupportKt.f78445b) {
                return true;
            }
        } while (objN == JobSupportKt.f78446c);
        b(objN);
        return true;
    }

    @Nullable
    public final Object makeCompletingOnce$kotlinx_coroutines_core(@Nullable Object obj) throws Throwable {
        Object objN;
        do {
            objN = N(getState$kotlinx_coroutines_core(), obj);
            if (objN == JobSupportKt.f78444a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, l(obj));
            }
        } while (objN == JobSupportKt.f78446c);
        return objN;
    }

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a aVar) {
        return Job.DefaultImpls.minusKey(this, aVar);
    }

    protected final kotlinx.coroutines.selects.d n() {
        JobSupport$onAwaitInternal$1 jobSupport$onAwaitInternal$1 = JobSupport$onAwaitInternal$1.f78441e;
        Intrinsics.checkNotNull(jobSupport$onAwaitInternal$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        oc.q qVar = (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(jobSupport$onAwaitInternal$1, 3);
        JobSupport$onAwaitInternal$2 jobSupport$onAwaitInternal$2 = JobSupport$onAwaitInternal$2.f78442e;
        Intrinsics.checkNotNull(jobSupport$onAwaitInternal$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.e(this, qVar, (oc.q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(jobSupport$onAwaitInternal$2, 3), null, 8, null);
    }

    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        return DebugStringsKt.getClassSimpleName(this);
    }

    @Override // kotlinx.coroutines.ChildJob
    public final void parentCancelled(@NotNull ParentJob parentJob) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(parentJob);
    }

    @Override // kotlinx.coroutines.Job, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return Job.DefaultImpls.plus(this, coroutineContext);
    }

    protected boolean r(Throwable th) {
        return false;
    }

    public final void removeNode$kotlinx_coroutines_core(@NotNull o0 o0Var) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof o0)) {
                if (!(state$kotlinx_coroutines_core instanceof j0) || ((j0) state$kotlinx_coroutines_core).getList() == null) {
                    return;
                }
                o0Var.mo8873remove();
                return;
            }
            if (state$kotlinx_coroutines_core != o0Var) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f78426a, this, state$kotlinx_coroutines_core, JobSupportKt.f78450g));
    }

    protected final void s(Job job) {
        if (job == null) {
            setParentHandle$kotlinx_coroutines_core(t0.f79141a);
            return;
        }
        job.start();
        ChildHandle childHandleAttachChild = job.attachChild(this);
        setParentHandle$kotlinx_coroutines_core(childHandleAttachChild);
        if (isCompleted()) {
            childHandleAttachChild.dispose();
            setParentHandle$kotlinx_coroutines_core(t0.f79141a);
        }
    }

    public final void setParentHandle$kotlinx_coroutines_core(@Nullable ChildHandle childHandle) {
        f78427b.set(this, childHandle);
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        int I;
        do {
            I = I(getState$kotlinx_coroutines_core());
            if (I == 0) {
                return false;
            }
        } while (I != 1);
        return true;
    }

    protected boolean t() {
        return false;
    }

    @NotNull
    public final String toDebugString() {
        return nameString$kotlinx_coroutines_core() + '{' + J(getState$kotlinx_coroutines_core()) + '}';
    }

    @NotNull
    public String toString() {
        return toDebugString() + '@' + DebugStringsKt.getHexAddress(this);
    }

    @Override // kotlinx.coroutines.Job
    public /* synthetic */ boolean cancel(Throwable th) throws Throwable {
        Throwable jobCancellationException;
        if (th == null || (jobCancellationException = toCancellationException$default(this, th, null, 1, null)) == null) {
            jobCancellationException = new JobCancellationException(g(), null, this);
        }
        cancelInternal(jobCancellationException);
        return true;
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    public Job plus(@NotNull Job job) {
        return Job.DefaultImpls.plus((Job) this, job);
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    public final z invokeOnCompletion(boolean z10, boolean z11, @NotNull oc.l lVar) {
        o0 m0Var;
        if (z10) {
            m0Var = new l0(lVar);
        } else {
            m0Var = new m0(lVar);
        }
        return invokeOnCompletionInternal$kotlinx_coroutines_core(z11, m0Var);
    }

    @Override // kotlinx.coroutines.Job
    public void cancel(@Nullable CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(g(), null, this);
        }
        cancelInternal(cancellationException);
    }

    public void handleOnCompletionException$kotlinx_coroutines_core(@NotNull Throwable th) throws Throwable {
        throw th;
    }
}
