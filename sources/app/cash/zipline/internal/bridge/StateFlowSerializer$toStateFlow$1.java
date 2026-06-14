package app.cash.zipline.internal.bridge;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class StateFlowSerializer$toStateFlow$1 implements kotlinx.coroutines.flow.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ StateFlowZiplineService f4770a;

    StateFlowSerializer$toStateFlow$1(StateFlowZiplineService stateFlowZiplineService) {
        this.f4770a = stateFlowZiplineService;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.u, kotlinx.coroutines.flow.q, kotlinx.coroutines.flow.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(kotlinx.coroutines.flow.f r6, jc.c<?> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$1
            if (r0 == 0) goto L13
            r0 = r7
            app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$1 r0 = (app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$1 r0 = new app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$2 r7 = new app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1$collect$2
            app.cash.zipline.internal.bridge.StateFlowZiplineService r2 = r5.f4770a
            r4 = 0
            r7.<init>(r2, r4)
            kotlinx.coroutines.flow.e r7 = kotlinx.coroutines.flow.FlowKt.channelFlow(r7)
            r0.label = r3
            java.lang.Object r6 = r7.collect(r6, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            java.lang.AssertionError r6 = new java.lang.AssertionError
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.StateFlowSerializer$toStateFlow$1.collect(kotlinx.coroutines.flow.f, jc.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.u, kotlinx.coroutines.flow.q
    public List<Object> getReplayCache() {
        return kotlin.collections.b0.listOf(getValue());
    }

    @Override // kotlinx.coroutines.flow.u
    public Object getValue() {
        return this.f4770a.getValue();
    }
}
