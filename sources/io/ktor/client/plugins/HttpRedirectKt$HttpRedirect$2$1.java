package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.Send;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpRedirectKt$HttpRedirect$2$1", f = "HttpRedirect.kt", i = {0, 0}, l = {103, 108}, m = "invokeSuspend", n = {"$this$on", "request"}, s = {"L$0", "L$1"})
final class HttpRedirectKt$HttpRedirect$2$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ boolean $allowHttpsDowngrade;
    final /* synthetic */ boolean $checkHttpMethod;
    final /* synthetic */ io.ktor.client.plugins.api.d $this_createClientPlugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRedirectKt$HttpRedirect$2$1(boolean z10, boolean z11, io.ktor.client.plugins.api.d dVar, jc.c cVar) {
        super(3, cVar);
        this.$checkHttpMethod = z10;
        this.$allowHttpsDowngrade = z11;
        this.$this_createClientPlugin = dVar;
    }

    @Override // oc.q
    public final Object invoke(Send.a aVar, io.ktor.client.request.a aVar2, jc.c<? super HttpClientCall> cVar) {
        HttpRedirectKt$HttpRedirect$2$1 httpRedirectKt$HttpRedirect$2$1 = new HttpRedirectKt$HttpRedirect$2$1(this.$checkHttpMethod, this.$allowHttpsDowngrade, this.$this_createClientPlugin, cVar);
        httpRedirectKt$HttpRedirect$2$1.L$0 = aVar;
        httpRedirectKt$HttpRedirect$2$1.L$1 = aVar2;
        return httpRedirectKt$HttpRedirect$2$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.client.request.a aVar;
        Send.a aVar2;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Send.a aVar3 = (Send.a) this.L$0;
            io.ktor.client.request.a aVar4 = (io.ktor.client.request.a) this.L$1;
            this.L$0 = aVar3;
            this.L$1 = aVar4;
            this.label = 1;
            Object objProceed = aVar3.proceed(aVar4, this);
            if (objProceed == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar4;
            aVar2 = aVar3;
            obj = objProceed;
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            io.ktor.client.request.a aVar5 = (io.ktor.client.request.a) this.L$1;
            aVar2 = (Send.a) this.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar5;
        }
        HttpClientCall httpClientCall = (HttpClientCall) obj;
        if (this.$checkHttpMethod && !HttpRedirectKt.f68786a.contains(httpClientCall.getRequest().getMethod())) {
            return httpClientCall;
        }
        boolean z10 = this.$allowHttpsDowngrade;
        HttpClient client = this.$this_createClientPlugin.getClient();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        obj = HttpRedirectKt.c(aVar2, aVar, httpClientCall, z10, client, this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
