package io.ktor.client.plugins;

import io.ktor.http.content.OutgoingContent;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.BodyProgressKt$BodyProgress$1$1", f = "BodyProgress.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BodyProgressKt$BodyProgress$1$1 extends SuspendLambda implements oc.q {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    BodyProgressKt$BodyProgress$1$1(jc.c cVar) {
        super(3, cVar);
    }

    @Override // oc.q
    public final Object invoke(io.ktor.client.request.a aVar, OutgoingContent outgoingContent, jc.c<? super OutgoingContent> cVar) {
        BodyProgressKt$BodyProgress$1$1 bodyProgressKt$BodyProgress$1$1 = new BodyProgressKt$BodyProgress$1$1(cVar);
        bodyProgressKt$BodyProgress$1$1.L$0 = aVar;
        bodyProgressKt$BodyProgress$1$1.L$1 = outgoingContent;
        return bodyProgressKt$BodyProgress$1$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        io.ktor.client.request.a aVar = (io.ktor.client.request.a) this.L$0;
        coil.intercept.a.a(aVar.getAttributes().getOrNull(BodyProgressKt.f68740a));
        return null;
    }
}
