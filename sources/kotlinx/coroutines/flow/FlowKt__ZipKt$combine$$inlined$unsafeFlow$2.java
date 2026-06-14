package kotlinx.coroutines.flow;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt__ZipKt;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowKt__ZipKt$combine$$inlined$unsafeFlow$2 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e[] f78786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ oc.p f78787b;

    public FlowKt__ZipKt$combine$$inlined$unsafeFlow$2(e[] eVarArr, oc.p pVar) {
        this.f78786a = eVarArr;
        this.f78787b = pVar;
    }

    @Override // kotlinx.coroutines.flow.e
    public Object collect(f fVar, jc.c<? super kotlin.m> cVar) {
        e[] eVarArr = this.f78786a;
        Intrinsics.needClassReification();
        FlowKt__ZipKt.b bVar = new FlowKt__ZipKt.b(this.f78786a);
        Intrinsics.needClassReification();
        Object objCombineInternal = CombineKt.combineInternal(fVar, eVarArr, bVar, new FlowKt__ZipKt$combine$5$2(this.f78787b, null), cVar);
        return objCombineInternal == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCombineInternal : kotlin.m.f77947a;
    }

    public Object collect$$forInline(f fVar, jc.c cVar) {
        InlineMarker.mark(4);
        new ContinuationImpl(cVar) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$2.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__ZipKt$combine$$inlined$unsafeFlow$2.this.collect(null, this);
            }
        };
        InlineMarker.mark(5);
        e[] eVarArr = this.f78786a;
        Intrinsics.needClassReification();
        FlowKt__ZipKt.b bVar = new FlowKt__ZipKt.b(this.f78786a);
        Intrinsics.needClassReification();
        FlowKt__ZipKt$combine$5$2 flowKt__ZipKt$combine$5$2 = new FlowKt__ZipKt$combine$5$2(this.f78787b, null);
        InlineMarker.mark(0);
        CombineKt.combineInternal(fVar, eVarArr, bVar, flowKt__ZipKt$combine$5$2, cVar);
        InlineMarker.mark(1);
        return kotlin.m.f77947a;
    }
}
