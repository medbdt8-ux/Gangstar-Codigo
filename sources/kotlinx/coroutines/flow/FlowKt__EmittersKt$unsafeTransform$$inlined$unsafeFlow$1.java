package kotlinx.coroutines.flow;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f78663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ oc.q f78664b;

    public FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1(e eVar, oc.q qVar) {
        this.f78663a = eVar;
        this.f78664b = qVar;
    }

    @Override // kotlinx.coroutines.flow.e
    public Object collect(f fVar, jc.c<? super kotlin.m> cVar) {
        Object objCollect = this.f78663a.collect(new FlowKt__EmittersKt$unsafeTransform$1$1(this.f78664b, fVar), cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }

    public Object collect$$forInline(f fVar, jc.c cVar) {
        InlineMarker.mark(4);
        new ContinuationImpl(cVar) { // from class: kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1.this.collect(null, this);
            }
        };
        InlineMarker.mark(5);
        e eVar = this.f78663a;
        FlowKt__EmittersKt$unsafeTransform$1$1 flowKt__EmittersKt$unsafeTransform$1$1 = new FlowKt__EmittersKt$unsafeTransform$1$1(this.f78664b, fVar);
        InlineMarker.mark(0);
        eVar.collect(flowKt__EmittersKt$unsafeTransform$1$1, cVar);
        InlineMarker.mark(1);
        return kotlin.m.f77947a;
    }
}
