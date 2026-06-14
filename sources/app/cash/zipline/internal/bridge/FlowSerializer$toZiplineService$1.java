package app.cash.zipline.internal.bridge;

import app.cash.zipline.internal.bridge.FlowZiplineService;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class FlowSerializer$toZiplineService$1 implements FlowZiplineService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kotlinx.coroutines.flow.e f4721a;

    /* synthetic */ class a implements kotlinx.coroutines.flow.f, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FlowZiplineCollector f4722a;

        a(FlowZiplineCollector flowZiplineCollector) {
            this.f4722a = flowZiplineCollector;
        }

        @Override // kotlinx.coroutines.flow.f
        public final Object emit(Object obj, jc.c<? super kotlin.m> cVar) {
            Object objEmit = this.f4722a.emit(obj, cVar);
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
            return new FunctionReferenceImpl(2, this.f4722a, FlowZiplineCollector.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    FlowSerializer$toZiplineService$1(kotlinx.coroutines.flow.e eVar) {
        this.f4721a = eVar;
    }

    @Override // app.cash.zipline.internal.bridge.FlowZiplineService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    public void close() {
        FlowZiplineService.DefaultImpls.close(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [app.cash.zipline.internal.bridge.FlowZiplineCollector, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [app.cash.zipline.internal.bridge.FlowZiplineCollector] */
    /* JADX WARN: Type inference failed for: r5v2, types: [app.cash.zipline.internal.bridge.FlowZiplineCollector] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, kotlin.m] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // app.cash.zipline.internal.bridge.FlowZiplineService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(app.cash.zipline.internal.bridge.FlowZiplineCollector r5, jc.c<? super kotlin.m> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1$collect$1
            if (r0 == 0) goto L13
            r0 = r6
            app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1$collect$1 r0 = (app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1$collect$1 r0 = new app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1$collect$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$0
            app.cash.zipline.internal.bridge.FlowZiplineCollector r5 = (app.cash.zipline.internal.bridge.FlowZiplineCollector) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4c
        L2d:
            r6 = move-exception
            goto L52
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.e r6 = r4.f4721a     // Catch: java.lang.Throwable -> L2d
            app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1$a r2 = new app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1$a     // Catch: java.lang.Throwable -> L2d
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L2d
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2d
            r0.label = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r6 = r6.collect(r2, r0)     // Catch: java.lang.Throwable -> L2d
            if (r6 != r1) goto L4c
            return r1
        L4c:
            r5.close()
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        L52:
            r5.close()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.FlowSerializer$toZiplineService$1.collect(app.cash.zipline.internal.bridge.FlowZiplineCollector, jc.c):java.lang.Object");
    }

    public String toString() {
        return this.f4721a.toString();
    }
}
