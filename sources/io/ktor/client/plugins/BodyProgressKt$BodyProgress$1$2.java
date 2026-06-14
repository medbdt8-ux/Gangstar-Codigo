package io.ktor.client.plugins;

import io.ktor.client.statement.HttpResponse;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.BodyProgressKt$BodyProgress$1$2", f = "BodyProgress.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BodyProgressKt$BodyProgress$1$2 extends SuspendLambda implements oc.p {
    /* synthetic */ Object L$0;
    int label;

    BodyProgressKt$BodyProgress$1$2(jc.c cVar) {
        super(2, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        BodyProgressKt$BodyProgress$1$2 bodyProgressKt$BodyProgress$1$2 = new BodyProgressKt$BodyProgress$1$2(cVar);
        bodyProgressKt$BodyProgress$1$2.L$0 = obj;
        return bodyProgressKt$BodyProgress$1$2;
    }

    @Override // oc.p
    public final Object invoke(HttpResponse httpResponse, jc.c<? super HttpResponse> cVar) {
        return ((BodyProgressKt$BodyProgress$1$2) create(httpResponse, cVar)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        coil.intercept.a.a(((HttpResponse) this.L$0).getCall().getRequest().getAttributes().getOrNull(BodyProgressKt.f68741b));
        return null;
    }
}
