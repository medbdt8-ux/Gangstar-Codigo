package app.cash.zipline.internal.bridge;

import app.cash.zipline.internal.bridge.StateFlowZiplineService;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class StateFlowSerializer$toZiplineService$1 implements StateFlowZiplineService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kotlinx.coroutines.flow.u f4772a;

    /* synthetic */ class a implements kotlinx.coroutines.flow.f, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FlowZiplineCollector f4773a;

        a(FlowZiplineCollector flowZiplineCollector) {
            this.f4773a = flowZiplineCollector;
        }

        @Override // kotlinx.coroutines.flow.f
        public final Object emit(Object obj, jc.c<? super kotlin.m> cVar) {
            Object objEmit = this.f4773a.emit(obj, cVar);
            return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : kotlin.m.f77947a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof kotlinx.coroutines.flow.f) && (obj instanceof kotlin.jvm.internal.m)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.m
        public final kotlin.d getFunctionDelegate() {
            return new FunctionReferenceImpl(2, this.f4773a, FlowZiplineCollector.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    StateFlowSerializer$toZiplineService$1(kotlinx.coroutines.flow.u uVar) {
        this.f4772a = uVar;
    }

    @Override // app.cash.zipline.internal.bridge.StateFlowZiplineService, app.cash.zipline.internal.bridge.FlowZiplineService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    public void close() {
        StateFlowZiplineService.DefaultImpls.close(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // app.cash.zipline.internal.bridge.StateFlowZiplineService, app.cash.zipline.internal.bridge.FlowZiplineService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(app.cash.zipline.internal.bridge.FlowZiplineCollector r5, jc.c<? super kotlin.m> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1$collect$1
            if (r0 == 0) goto L13
            r0 = r6
            app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1$collect$1 r0 = (app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1$collect$1 r0 = new app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1$collect$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            java.lang.Object r5 = r0.L$0
            app.cash.zipline.internal.bridge.FlowZiplineCollector r5 = (app.cash.zipline.internal.bridge.FlowZiplineCollector) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L35
            goto L4c
        L35:
            r6 = move-exception
            goto L52
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.u r6 = r4.f4772a     // Catch: java.lang.Throwable -> L35
            app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1$a r2 = new app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1$a     // Catch: java.lang.Throwable -> L35
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L35
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L35
            r0.label = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r6 = r6.collect(r2, r0)     // Catch: java.lang.Throwable -> L35
            if (r6 != r1) goto L4c
            return r1
        L4c:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L35
            r6.<init>()     // Catch: java.lang.Throwable -> L35
            throw r6     // Catch: java.lang.Throwable -> L35
        L52:
            r5.close()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.StateFlowSerializer$toZiplineService$1.collect(app.cash.zipline.internal.bridge.FlowZiplineCollector, jc.c):java.lang.Object");
    }

    @Override // app.cash.zipline.internal.bridge.StateFlowZiplineService
    public Object getValue() {
        return this.f4772a.getValue();
    }

    public String toString() {
        return this.f4772a.toString();
    }
}
