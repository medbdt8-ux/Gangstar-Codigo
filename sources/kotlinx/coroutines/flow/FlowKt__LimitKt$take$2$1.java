package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes10.dex */
final class FlowKt__LimitKt$take$2$1 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref$IntRef f78686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f78687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f f78688c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Object f78689e;

    FlowKt__LimitKt$take$2$1(Ref$IntRef ref$IntRef, int i10, f fVar, Object obj) {
        this.f78686a = ref$IntRef;
        this.f78687b = i10;
        this.f78688c = fVar;
        this.f78689e = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, jc.c<? super kotlin.m> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.internal.Ref$IntRef r7 = r5.f78686a
            int r2 = r7.element
            int r2 = r2 + r4
            r7.element = r2
            int r7 = r5.f78687b
            if (r2 >= r7) goto L54
            kotlinx.coroutines.flow.f r7 = r5.f78688c
            r0.label = r4
            java.lang.Object r6 = r7.emit(r6, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        L54:
            kotlinx.coroutines.flow.f r7 = r5.f78688c
            java.lang.Object r2 = r5.f78689e
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt__LimitKt.access$emitAbort$FlowKt__LimitKt(r7, r6, r2, r0)
            if (r6 != r1) goto L61
            return r1
        L61:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1.emit(java.lang.Object, jc.c):java.lang.Object");
    }
}
