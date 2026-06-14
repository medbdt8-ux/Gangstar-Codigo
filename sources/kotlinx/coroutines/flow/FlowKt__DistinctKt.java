package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__DistinctKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final oc.l f78651a = new oc.l() { // from class: kotlinx.coroutines.flow.i
        @Override // oc.l
        public final Object invoke(Object obj) {
            return FlowKt__DistinctKt.d(obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final oc.p f78652b = new oc.p() { // from class: kotlinx.coroutines.flow.j
        @Override // oc.p
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(FlowKt__DistinctKt.c(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }

    @NotNull
    public static final <T> e distinctUntilChanged(@NotNull e eVar) {
        return eVar instanceof u ? eVar : e(eVar, f78651a, f78652b);
    }

    @NotNull
    public static final <T, K> e distinctUntilChangedBy(@NotNull e eVar, @NotNull oc.l lVar) {
        return e(eVar, lVar, f78652b);
    }

    private static final e e(e eVar, oc.l lVar, oc.p pVar) {
        if (eVar instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) eVar;
            if (distinctFlowImpl.f78625b == lVar && distinctFlowImpl.f78626c == pVar) {
                return eVar;
            }
        }
        return new DistinctFlowImpl(eVar, lVar, pVar);
    }

    @NotNull
    public static final <T> e distinctUntilChanged(@NotNull e eVar, @NotNull oc.p pVar) {
        oc.l lVar = f78651a;
        Intrinsics.checkNotNull(pVar, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        return e(eVar, lVar, (oc.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2));
    }
}
