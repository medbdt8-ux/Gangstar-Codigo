package io.ktor.client.plugins;

import com.ironsource.Ee;
import io.ktor.client.statement.HttpResponse;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DoubleReceivePluginKt$SaveBody$1$1", f = "SaveBody.kt", i = {0, 0, 0}, l = {45, 52}, m = "invokeSuspend", n = {"$this$intercept", Ee.f34789n, "attributes"}, s = {"L$0", "L$1", "L$2"})
final class DoubleReceivePluginKt$SaveBody$1$1 extends SuspendLambda implements oc.q {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    DoubleReceivePluginKt$SaveBody$1$1(jc.c cVar) {
        super(3, cVar);
    }

    @Override // oc.q
    public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponse httpResponse, jc.c<? super kotlin.m> cVar) {
        DoubleReceivePluginKt$SaveBody$1$1 doubleReceivePluginKt$SaveBody$1$1 = new DoubleReceivePluginKt$SaveBody$1$1(cVar);
        doubleReceivePluginKt$SaveBody$1$1.L$0 = bVar;
        doubleReceivePluginKt$SaveBody$1$1.L$1 = httpResponse;
        return doubleReceivePluginKt$SaveBody$1$1.invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:(1:(3:6|41|42)(2:7|8))(3:9|53|10))(2:14|(4:16|(1:18)|19|20)(5:55|21|(1:23)|26|(1:28)(1:29)))|30|51|31|35|(1:37)|38|(1:40)|41|42) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cc, code lost:
    
        r6 = kotlin.Result.f77513a;
        r4 = kotlin.Result.m8231constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.DoubleReceivePluginKt$SaveBody$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
