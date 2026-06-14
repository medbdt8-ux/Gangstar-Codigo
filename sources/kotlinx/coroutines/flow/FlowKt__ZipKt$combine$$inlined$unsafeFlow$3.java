package kotlinx.coroutines.flow;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt__ZipKt;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowKt__ZipKt$combine$$inlined$unsafeFlow$3 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e[] f78788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ oc.p f78789b;

    public FlowKt__ZipKt$combine$$inlined$unsafeFlow$3(e[] eVarArr, oc.p pVar) {
        this.f78788a = eVarArr;
        this.f78789b = pVar;
    }

    @Override // kotlinx.coroutines.flow.e
    public Object collect(f fVar, jc.c<? super kotlin.m> cVar) {
        e[] eVarArr = this.f78788a;
        Intrinsics.needClassReification();
        FlowKt__ZipKt.c cVar2 = new FlowKt__ZipKt.c(this.f78788a);
        Intrinsics.needClassReification();
        Object objCombineInternal = CombineKt.combineInternal(fVar, eVarArr, cVar2, new FlowKt__ZipKt$combine$6$2(this.f78789b, null), cVar);
        return objCombineInternal == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCombineInternal : kotlin.m.f77947a;
    }

    public Object collect$$forInline(f fVar, jc.c cVar) {
        InlineMarker.mark(4);
        new ContinuationImpl(cVar) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$3.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__ZipKt$combine$$inlined$unsafeFlow$3.this.collect(null, this);
            }
        };
        InlineMarker.mark(5);
        e[] eVarArr = this.f78788a;
        Intrinsics.needClassReification();
        FlowKt__ZipKt.c cVar2 = new FlowKt__ZipKt.c(this.f78788a);
        Intrinsics.needClassReification();
        FlowKt__ZipKt$combine$6$2 flowKt__ZipKt$combine$6$2 = new FlowKt__ZipKt$combine$6$2(this.f78789b, null);
        InlineMarker.mark(0);
        CombineKt.combineInternal(fVar, eVarArr, cVar2, flowKt__ZipKt$combine$6$2, cVar);
        InlineMarker.mark(1);
        return kotlin.m.f77947a;
    }
}
