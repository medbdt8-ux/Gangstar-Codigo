package io.ktor.client.plugins;

import androidx.core.app.NotificationCompat;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.Send;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1", f = "HttpRequestRetry.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {352, 355, 371}, m = "invokeSuspend", n = {"$this$on", "request", "shouldRetry", "shouldRetryOnException", "delayMillis", "modifyRequest", "subRequest", "retryCount", "maxRetries", "$this$on", "request", "shouldRetry", "shouldRetryOnException", "delayMillis", "modifyRequest", NotificationCompat.CATEGORY_CALL, "subRequest", "retryCount", "maxRetries", "$this$on", "request", "shouldRetry", "shouldRetryOnException", "delayMillis", "modifyRequest", "lastRetryData", "retryCount", "maxRetries"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
final class HttpRequestRetryKt$HttpRequestRetry$2$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ oc.p $delay;
    final /* synthetic */ oc.p $delayMillis;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ oc.p $modifyRequest;
    final /* synthetic */ oc.q $shouldRetry;
    final /* synthetic */ oc.q $shouldRetryOnException;
    final /* synthetic */ io.ktor.client.plugins.api.d $this_createClientPlugin;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRequestRetryKt$HttpRequestRetry$2$1(oc.q qVar, oc.q qVar2, int i10, oc.p pVar, oc.p pVar2, io.ktor.client.plugins.api.d dVar, oc.p pVar3, jc.c cVar) {
        super(3, cVar);
        this.$shouldRetry = qVar;
        this.$shouldRetryOnException = qVar2;
        this.$maxRetries = i10;
        this.$delayMillis = pVar;
        this.$modifyRequest = pVar2;
        this.$this_createClientPlugin = dVar;
        this.$delay = pVar3;
    }

    @Override // oc.q
    public final Object invoke(Send.a aVar, io.ktor.client.request.a aVar2, jc.c<? super HttpClientCall> cVar) {
        HttpRequestRetryKt$HttpRequestRetry$2$1 httpRequestRetryKt$HttpRequestRetry$2$1 = new HttpRequestRetryKt$HttpRequestRetry$2$1(this.$shouldRetry, this.$shouldRetryOnException, this.$maxRetries, this.$delayMillis, this.$modifyRequest, this.$this_createClientPlugin, this.$delay, cVar);
        httpRequestRetryKt$HttpRequestRetry$2$1.L$0 = aVar;
        httpRequestRetryKt$HttpRequestRetry$2$1.L$1 = aVar2;
        return httpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0157 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0160 A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #1 {all -> 0x013a, blocks: (B:38:0x0125, B:41:0x013d, B:44:0x0158, B:46:0x0160), top: B:64:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0183 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #0 {all -> 0x0078, blocks: (B:48:0x0179, B:52:0x0183, B:12:0x0073, B:17:0x00a2), top: B:63:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01f4 -> B:8:0x0039). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
