package io.bidmachine.rendering.internal.meanbackground;

import io.bidmachine.util.log.LoggerInstance;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f64212b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LoggerInstance f64213a;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f64215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f64216c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f64217d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f64219f;

        b(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64217d = obj;
            this.f64219f |= Integer.MIN_VALUE;
            return l.this.a(null, null, this);
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f64220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f64221b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, long j10) {
            super(0);
            this.f64220a = str;
            this.f64221b = j10;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f64220a + " took " + (System.currentTimeMillis() - this.f64221b) + " ms";
        }
    }

    public l(LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f64213a = logger;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r7, oc.l r8, jc.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof io.bidmachine.rendering.internal.meanbackground.l.b
            if (r0 == 0) goto L13
            r0 = r9
            io.bidmachine.rendering.internal.meanbackground.l$b r0 = (io.bidmachine.rendering.internal.meanbackground.l.b) r0
            int r1 = r0.f64219f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64219f = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.meanbackground.l$b r0 = new io.bidmachine.rendering.internal.meanbackground.l$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f64217d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64219f
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            long r7 = r0.f64216c
            java.lang.Object r1 = r0.f64215b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f64214a
            io.bidmachine.rendering.internal.meanbackground.l r0 = (io.bidmachine.rendering.internal.meanbackground.l) r0
            kotlin.ResultKt.throwOnFailure(r9)
            r4 = r7
            r7 = r1
            goto L54
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            long r4 = java.lang.System.currentTimeMillis()
            r0.f64214a = r6
            r0.f64215b = r7
            r0.f64216c = r4
            r0.f64219f = r3
            java.lang.Object r9 = r8.invoke(r0)
            if (r9 != r1) goto L53
            return r1
        L53:
            r0 = r6
        L54:
            io.bidmachine.util.log.LoggerInstance r8 = r0.f64213a
            io.bidmachine.rendering.internal.meanbackground.l$c r0 = new io.bidmachine.rendering.internal.meanbackground.l$c
            r0.<init>(r7, r4)
            java.lang.String r7 = "MeanPerformanceMeasurer"
            r8.d(r7, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.l.a(java.lang.String, oc.l, jc.c):java.lang.Object");
    }
}
