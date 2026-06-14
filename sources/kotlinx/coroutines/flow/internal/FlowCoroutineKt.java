package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowCoroutineKt {

    public static final class a implements kotlinx.coroutines.flow.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f78869a;

        public a(q qVar) {
            this.f78869a = qVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(kotlinx.coroutines.flow.f fVar, jc.c<? super kotlin.m> cVar) {
            Object objFlowScope = FlowCoroutineKt.flowScope(new FlowCoroutineKt$scopedFlow$1$1(this.f78869a, fVar, null), cVar);
            return objFlowScope == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlowScope : kotlin.m.f77947a;
        }
    }

    @Nullable
    public static final <R> Object flowScope(@NotNull p pVar, @NotNull jc.c<? super R> cVar) {
        e eVar = new e(cVar.getContext(), cVar);
        Object objStartUndispatchedOrReturn = UndispatchedKt.startUndispatchedOrReturn(eVar, eVar, pVar);
        if (objStartUndispatchedOrReturn == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return objStartUndispatchedOrReturn;
    }

    @NotNull
    public static final <R> kotlinx.coroutines.flow.e scopedFlow(@NotNull q qVar) {
        return new a(qVar);
    }
}
