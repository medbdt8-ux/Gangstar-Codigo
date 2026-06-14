package io.ktor.client.plugins.sse;

import io.ktor.client.statement.HttpStatement;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: renamed from: io.ktor.client.plugins.sse.BuildersKt$serverSentEventsSession-mY9Nd3A$$inlined$processSession-rp2poPw$1, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.sse.BuildersKt$processSession$2", f = "builders.kt", i = {0, 1, 1}, l = {1121, 1124, 1136, 1136}, m = "invokeSuspend", n = {"this_$iv", "this_$iv", "response$iv"}, s = {"L$0", "L$0", "L$2"})
public final class BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ CompletableDeferred $sessionDeferred;
    final /* synthetic */ HttpStatement $statement;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1(HttpStatement httpStatement, CompletableDeferred completableDeferred, jc.c cVar) {
        super(2, cVar);
        this.$statement = httpStatement;
        this.$sessionDeferred = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1(this.$statement, this.$sessionDeferred, cVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:64)|(1:(1:(1:(1:(2:8|9)(3:10|11|55))(4:17|18|62|63))(4:20|65|21|(5:44|45|(1:47)|62|63)(2:48|49)))(2:25|26))(4:28|29|30|(1:32)(1:33))|34|66|35|68|36|39|(1:41)(2:42|(0)(0))|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|64|(1:(1:(1:(1:(2:8|9)(3:10|11|55))(4:17|18|62|63))(4:20|65|21|(5:44|45|(1:47)|62|63)(2:48|49)))(2:25|26))(4:28|29|30|(1:32)(1:33))|34|66|35|68|36|39|(1:41)(2:42|(0)(0))|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b9, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:21:0x0043, B:44:0x009a, B:48:0x00b0, B:49:0x00b7), top: B:65:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0 A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #2 {all -> 0x0047, blocks: (B:21:0x0043, B:44:0x009a, B:48:0x00b0, B:49:0x00b7), top: B:65:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
        return ((BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
