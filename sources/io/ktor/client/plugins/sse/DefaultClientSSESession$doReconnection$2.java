package io.ktor.client.plugins.sse;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$doReconnection$2", f = "DefaultClientSSESession.kt", i = {0, 1, 1}, l = {95, 102}, m = "invokeSuspend", n = {"retries", "retries", "reconnectionRequest"}, s = {"L$0", "L$0", "L$1"})
final class DefaultClientSSESession$doReconnection$2 extends SuspendLambda implements oc.p {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DefaultClientSSESession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultClientSSESession$doReconnection$2(DefaultClientSSESession defaultClientSSESession, jc.c cVar) {
        super(2, cVar);
        this.this$0 = defaultClientSSESession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new DefaultClientSSESession$doReconnection$2(this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:28:0x00bb, B:30:0x00cb, B:31:0x00e3, B:33:0x00f6, B:34:0x00fc, B:19:0x0044, B:22:0x0061, B:24:0x0073, B:25:0x00a8, B:14:0x002b), top: B:48:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:28:0x00bb, B:30:0x00cb, B:31:0x00e3, B:33:0x00f6, B:34:0x00fc, B:19:0x0044, B:22:0x0061, B:24:0x0073, B:25:0x00a8, B:14:0x002b), top: B:48:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f6 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:28:0x00bb, B:30:0x00cb, B:31:0x00e3, B:33:0x00f6, B:34:0x00fc, B:19:0x0044, B:22:0x0061, B:24:0x0073, B:25:0x00a8, B:14:0x002b), top: B:48:0x0008 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b8 -> B:28:0x00bb). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession$doReconnection$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
        return ((DefaultClientSSESession$doReconnection$2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
