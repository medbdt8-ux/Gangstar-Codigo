package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.selects.SelectBuilder;
import kotlinx.coroutines.z;
import oc.l;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class SelectImplementation<R> implements kotlinx.coroutines.f, SelectBuilder, j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f79057g = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f79058a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f79060c;
    private volatile /* synthetic */ Object state$volatile = SelectKt.f79073b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f79059b = new ArrayList(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79061e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f79062f = SelectKt.f79076e;

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f79063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f79064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q f79065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f79066d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f79067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final q f79068f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Object f79069g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f79070h = -1;

        public a(@NotNull Object obj, @NotNull q qVar, @NotNull q qVar2, @Nullable Object obj2, @NotNull Object obj3, @Nullable q qVar3) {
            this.f79063a = obj;
            this.f79064b = qVar;
            this.f79065c = qVar2;
            this.f79066d = obj2;
            this.f79067e = obj3;
            this.f79068f = qVar3;
        }

        @Nullable
        public final q createOnCancellationAction(@NotNull i iVar, @Nullable Object obj) {
            q qVar = this.f79068f;
            if (qVar != null) {
                return (q) qVar.invoke(iVar, this.f79066d, obj);
            }
            return null;
        }

        public final void dispose() {
            Object obj = this.f79069g;
            SelectImplementation selectImplementation = SelectImplementation.this;
            if (obj instanceof t) {
                ((t) obj).onCancellation(this.f79070h, null, selectImplementation.getContext());
                return;
            }
            z zVar = obj instanceof z ? (z) obj : null;
            if (zVar != null) {
                zVar.dispose();
            }
        }

        @Nullable
        public final Object invokeBlock(@Nullable Object obj, @NotNull jc.c<? super R> cVar) {
            Object obj2 = this.f79067e;
            if (this.f79066d == SelectKt.getPARAM_CLAUSE_0()) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((l) obj2).invoke(cVar);
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((p) obj2).invoke(obj, cVar);
        }

        @Nullable
        public final Object processResult(@Nullable Object obj) {
            return this.f79065c.invoke(this.f79063a, this.f79066d, obj);
        }

        public final boolean tryRegisterAsWaiter(@NotNull SelectImplementation<R> selectImplementation) {
            this.f79064b.invoke(this.f79063a, selectImplementation, this.f79066d);
            return ((SelectImplementation) selectImplementation).f79062f == SelectKt.f79076e;
        }
    }

    public SelectImplementation(@NotNull CoroutineContext coroutineContext) {
        this.f79058a = coroutineContext;
    }

    private final void a(Object obj) {
        List list = this.f79059b;
        Intrinsics.checkNotNull(list);
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).f79063a == obj) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
            }
        }
    }

    private final void b(a aVar) {
        List<a> list = this.f79059b;
        if (list == null) {
            return;
        }
        for (a aVar2 : list) {
            if (aVar2 != aVar) {
                aVar2.dispose();
            }
        }
        f79057g.set(this, SelectKt.f79074c);
        this.f79062f = SelectKt.f79076e;
        this.f79059b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(jc.c cVar) {
        Object obj = f79057g.get(this);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        a aVar = (a) obj;
        Object obj2 = this.f79062f;
        b(aVar);
        return aVar.invokeBlock(aVar.processResult(obj2), cVar);
    }

    static /* synthetic */ Object d(SelectImplementation selectImplementation, jc.c cVar) {
        return selectImplementation.j() ? selectImplementation.c(cVar) : selectImplementation.e(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(jc.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L57
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.n(r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r2 = r5
        L4b:
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r2.c(r0)
            if (r6 != r1) goto L57
            return r1
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.e(jc.c):java.lang.Object");
    }

    private final a f(Object obj) {
        List list = this.f79059b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((a) next).f79063a == obj) {
                obj2 = next;
                break;
            }
        }
        a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g() {
        Object obj = f79057g.get(this);
        return obj == SelectKt.f79073b || (obj instanceof List);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        return f79057g.get(this) == SelectKt.f79075d;
    }

    private final boolean j() {
        return f79057g.get(this) instanceof a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(kotlinx.coroutines.selects.SelectImplementation.a r5, java.lang.Object r6, jc.c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L41
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r6 = r5.processResult(r6)
            r0.label = r3
            java.lang.Object r7 = r5.invokeBlock(r6, r0)
            if (r7 != r1) goto L41
            return r1
        L41:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.k(kotlinx.coroutines.selects.SelectImplementation$a, java.lang.Object, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(Object obj) {
        SelectImplementation<R>.a aVarF = f(obj);
        Intrinsics.checkNotNull(aVarF);
        aVarF.f79069g = null;
        aVarF.f79070h = -1;
        register(aVarF, true);
    }

    private final int m(Object obj, Object obj2) {
        while (true) {
            Object obj3 = f79057g.get(this);
            if (obj3 instanceof CancellableContinuation) {
                a aVarF = f(obj);
                if (aVarF == null) {
                    continue;
                } else {
                    q qVarCreateOnCancellationAction = aVarF.createOnCancellationAction(this, obj2);
                    if (androidx.concurrent.futures.a.a(f79057g, this, obj3, aVarF)) {
                        this.f79062f = obj2;
                        if (SelectKt.b((CancellableContinuation) obj3, qVarCreateOnCancellationAction)) {
                            return 0;
                        }
                        this.f79062f = SelectKt.f79076e;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.areEqual(obj3, SelectKt.f79074c) || (obj3 instanceof a)) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, SelectKt.f79075d)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, SelectKt.f79073b)) {
                    if (androidx.concurrent.futures.a.a(f79057g, this, obj3, b0.listOf(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (androidx.concurrent.futures.a.a(f79057g, this, obj3, b0.plus((Collection<? extends Object>) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r0 = r0.getResult();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        return kotlin.m.f77947a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(jc.c r6) {
        /*
            r5 = this;
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            jc.c r1 = kotlin.coroutines.intrinsics.a.intercepted(r6)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = access$getState$volatile$FU()
        L11:
            java.lang.Object r2 = r1.get(r5)
            kotlinx.coroutines.internal.u r3 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            if (r2 != r3) goto L29
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = access$getState$volatile$FU()
            boolean r2 = androidx.concurrent.futures.a.a(r3, r5, r2, r0)
            if (r2 == 0) goto L11
            kotlinx.coroutines.CancellableContinuationKt.invokeOnCancellation(r0, r5)
            goto L62
        L29:
            boolean r3 = r2 instanceof java.util.List
            if (r3 == 0) goto L4f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = access$getState$volatile$FU()
            kotlinx.coroutines.internal.u r4 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            boolean r3 = androidx.concurrent.futures.a.a(r3, r5, r2, r4)
            if (r3 == 0) goto L11
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L41:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L11
            java.lang.Object r3 = r2.next()
            access$reregisterClause(r5, r3)
            goto L41
        L4f:
            boolean r1 = r2 instanceof kotlinx.coroutines.selects.SelectImplementation.a
            if (r1 == 0) goto L79
            kotlin.m r1 = kotlin.m.f77947a
            kotlinx.coroutines.selects.SelectImplementation$a r2 = (kotlinx.coroutines.selects.SelectImplementation.a) r2
            java.lang.Object r3 = access$getInternalResult$p(r5)
            oc.q r2 = r2.createOnCancellationAction(r5, r3)
            r0.resume(r1, r2)
        L62:
            java.lang.Object r0 = r0.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L6f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L6f:
            java.lang.Object r6 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            if (r0 != r6) goto L76
            return r0
        L76:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        L79:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "unexpected state: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.n(jc.c):java.lang.Object");
    }

    public static /* synthetic */ void register$default(SelectImplementation selectImplementation, a aVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        selectImplementation.register(aVar, z10);
    }

    @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
    public void disposeOnCompletion(@NotNull z zVar) {
        this.f79060c = zVar;
    }

    @Nullable
    public Object doSelect(@NotNull jc.c<? super R> cVar) {
        return d(this, cVar);
    }

    @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
    @NotNull
    public CoroutineContext getContext() {
        return this.f79058a;
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(@NotNull f fVar, @NotNull p pVar) {
        SelectBuilder.DefaultImpls.invoke(this, fVar, pVar);
    }

    @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.j1
    public void invokeOnCancellation(@NotNull t tVar, int i10) {
        this.f79060c = tVar;
        this.f79061e = i10;
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public void onTimeout(long j10, @NotNull l lVar) {
        SelectBuilder.DefaultImpls.onTimeout(this, j10, lVar);
    }

    public final void register(@NotNull SelectImplementation<R>.a aVar, boolean z10) {
        if (f79057g.get(this) instanceof a) {
            return;
        }
        if (!z10) {
            a(aVar.f79063a);
        }
        if (!aVar.tryRegisterAsWaiter(this)) {
            f79057g.set(this, aVar);
            return;
        }
        if (!z10) {
            List list = this.f79059b;
            Intrinsics.checkNotNull(list);
            list.add(aVar);
        }
        aVar.f79069g = this.f79060c;
        aVar.f79070h = this.f79061e;
        this.f79060c = null;
        this.f79061e = -1;
    }

    @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
    public void selectInRegistrationPhase(@Nullable Object obj) {
        this.f79062f = obj;
    }

    @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
    public boolean trySelect(@NotNull Object obj, @Nullable Object obj2) {
        return m(obj, obj2) == 0;
    }

    @NotNull
    public final TrySelectDetailedResult trySelectDetailed(@NotNull Object obj, @Nullable Object obj2) {
        return SelectKt.a(m(obj, obj2));
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public void invoke(@NotNull b bVar, @NotNull l lVar) {
        register$default(this, new a(bVar.getClauseObject(), bVar.getRegFunc(), bVar.getProcessResFunc(), SelectKt.getPARAM_CLAUSE_0(), lVar, bVar.getOnCancellationConstructor()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <Q> void invoke(@NotNull d dVar, @NotNull p pVar) {
        register$default(this, new a(dVar.getClauseObject(), dVar.getRegFunc(), dVar.getProcessResFunc(), null, pVar, dVar.getOnCancellationConstructor()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(@NotNull f fVar, P p10, @NotNull p pVar) {
        register$default(this, new a(fVar.getClauseObject(), fVar.getRegFunc(), fVar.getProcessResFunc(), p10, pVar, fVar.getOnCancellationConstructor()), false, 1, null);
    }

    @Override // kotlinx.coroutines.f
    public void invoke(@Nullable Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f79057g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.f79074c) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj, SelectKt.f79075d));
        List list = this.f79059b;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).dispose();
        }
        this.f79062f = SelectKt.f79076e;
        this.f79059b = null;
    }
}
