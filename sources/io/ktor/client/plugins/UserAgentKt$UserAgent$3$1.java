package io.ktor.client.plugins;

import io.ktor.client.request.UtilsKt;
import io.ktor.http.HttpHeaders;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.UserAgentKt$UserAgent$3$1", f = "UserAgent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UserAgentKt$UserAgent$3$1 extends SuspendLambda implements oc.r {
    final /* synthetic */ String $agent;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserAgentKt$UserAgent$3$1(String str, jc.c cVar) {
        super(4, cVar);
        this.$agent = str;
    }

    @Override // oc.r
    public final Object invoke(io.ktor.client.plugins.api.j jVar, io.ktor.client.request.a aVar, Object obj, jc.c<? super kotlin.m> cVar) {
        UserAgentKt$UserAgent$3$1 userAgentKt$UserAgent$3$1 = new UserAgentKt$UserAgent$3$1(this.$agent, cVar);
        userAgentKt$UserAgent$3$1.L$0 = aVar;
        return userAgentKt$UserAgent$3$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        io.ktor.client.request.a aVar = (io.ktor.client.request.a) this.L$0;
        UserAgentKt.f68833a.trace("Adding User-Agent header: agent for " + aVar.getUrl());
        UtilsKt.header(aVar, HttpHeaders.f69372a.getUserAgent(), this.$agent);
        return kotlin.m.f77947a;
    }
}
