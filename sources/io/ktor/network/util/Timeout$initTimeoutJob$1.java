package io.ktor.network.util;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes10.dex */
@c(c = "io.ktor.network.util.Timeout$initTimeoutJob$1", f = "Utils.kt", i = {}, l = {55, 57, 58}, m = "invokeSuspend", n = {}, s = {})
final class Timeout$initTimeoutJob$1 extends SuspendLambda implements p {
    int label;
    final /* synthetic */ Timeout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Timeout$initTimeoutJob$1(Timeout timeout, jc.c cVar) {
        super(2, cVar);
        this.this$0 = timeout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<m> create(Object obj, jc.c<?> cVar) {
        return new Timeout$initTimeoutJob$1(this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L8a
            goto L8a
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L8a
            goto L72
        L22:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L8a
            goto L29
        L26:
            kotlin.ResultKt.throwOnFailure(r10)
        L29:
            io.ktor.network.util.Timeout r10 = r9.this$0     // Catch: java.lang.Throwable -> L8a
            int r10 = r10.isStarted     // Catch: java.lang.Throwable -> L8a
            if (r10 != 0) goto L41
            io.ktor.network.util.Timeout r10 = r9.this$0     // Catch: java.lang.Throwable -> L8a
            oc.a r1 = io.ktor.network.util.Timeout.access$getClock$p(r10)     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Throwable -> L8a
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L8a
            long r5 = r1.longValue()     // Catch: java.lang.Throwable -> L8a
            r10.lastActivityTime = r5     // Catch: java.lang.Throwable -> L8a
        L41:
            io.ktor.network.util.Timeout r10 = r9.this$0     // Catch: java.lang.Throwable -> L8a
            long r5 = r10.lastActivityTime     // Catch: java.lang.Throwable -> L8a
            io.ktor.network.util.Timeout r10 = r9.this$0     // Catch: java.lang.Throwable -> L8a
            long r7 = io.ktor.network.util.Timeout.access$getTimeoutMs$p(r10)     // Catch: java.lang.Throwable -> L8a
            long r5 = r5 + r7
            io.ktor.network.util.Timeout r10 = r9.this$0     // Catch: java.lang.Throwable -> L8a
            oc.a r10 = io.ktor.network.util.Timeout.access$getClock$p(r10)     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = r10.invoke()     // Catch: java.lang.Throwable -> L8a
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Throwable -> L8a
            long r7 = r10.longValue()     // Catch: java.lang.Throwable -> L8a
            long r5 = r5 - r7
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 > 0) goto L81
            io.ktor.network.util.Timeout r10 = r9.this$0     // Catch: java.lang.Throwable -> L8a
            int r10 = r10.isStarted     // Catch: java.lang.Throwable -> L8a
            if (r10 == 0) goto L81
            r9.label = r3     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = kotlinx.coroutines.YieldKt.yield(r9)     // Catch: java.lang.Throwable -> L8a
            if (r10 != r0) goto L72
            return r0
        L72:
            io.ktor.network.util.Timeout r10 = r9.this$0     // Catch: java.lang.Throwable -> L8a
            oc.l r10 = io.ktor.network.util.Timeout.access$getOnTimeout$p(r10)     // Catch: java.lang.Throwable -> L8a
            r9.label = r2     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = r10.invoke(r9)     // Catch: java.lang.Throwable -> L8a
            if (r10 != r0) goto L8a
            return r0
        L81:
            r9.label = r4     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r5, r9)     // Catch: java.lang.Throwable -> L8a
            if (r10 != r0) goto L29
            return r0
        L8a:
            kotlin.m r10 = kotlin.m.f77947a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.util.Timeout$initTimeoutJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super m> cVar) {
        return ((Timeout$initTimeoutJob$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
