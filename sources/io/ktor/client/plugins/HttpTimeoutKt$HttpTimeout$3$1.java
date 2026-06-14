package io.ktor.client.plugins;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.Send;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpTimeoutKt$HttpTimeout$3$1", f = "HttpTimeout.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
final class HttpTimeoutKt$HttpTimeout$3$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ Long $connectTimeoutMillis;
    final /* synthetic */ Long $requestTimeoutMillis;
    final /* synthetic */ Long $socketTimeoutMillis;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpTimeoutKt$HttpTimeout$3$1(Long l10, Long l11, Long l12, jc.c cVar) {
        super(3, cVar);
        this.$requestTimeoutMillis = l10;
        this.$connectTimeoutMillis = l11;
        this.$socketTimeoutMillis = l12;
    }

    @Override // oc.q
    public final Object invoke(Send.a aVar, io.ktor.client.request.a aVar2, jc.c<? super HttpClientCall> cVar) {
        HttpTimeoutKt$HttpTimeout$3$1 httpTimeoutKt$HttpTimeout$3$1 = new HttpTimeoutKt$HttpTimeout$3$1(this.$requestTimeoutMillis, this.$connectTimeoutMillis, this.$socketTimeoutMillis, cVar);
        httpTimeoutKt$HttpTimeout$3$1.L$0 = aVar;
        httpTimeoutKt$HttpTimeout$3$1.L$1 = aVar2;
        return httpTimeoutKt$HttpTimeout$3$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Send.a aVar = (Send.a) this.L$0;
            io.ktor.client.request.a aVar2 = (io.ktor.client.request.a) this.L$1;
            boolean zG = HttpTimeoutKt.g(aVar2);
            k0 k0Var = k0.f68977a;
            HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) aVar2.getCapabilityOrNull(k0Var);
            if (httpTimeoutConfig == null && HttpTimeoutKt.d(this.$requestTimeoutMillis, this.$connectTimeoutMillis, this.$socketTimeoutMillis, zG)) {
                httpTimeoutConfig = new HttpTimeoutConfig(null, null, null, 7, null);
                aVar2.setCapability(k0Var, httpTimeoutConfig);
            }
            if (httpTimeoutConfig != null) {
                Long l10 = this.$connectTimeoutMillis;
                Long l11 = this.$socketTimeoutMillis;
                Long l12 = this.$requestTimeoutMillis;
                Long connectTimeoutMillis = httpTimeoutConfig.getConnectTimeoutMillis();
                if (connectTimeoutMillis != null) {
                    l10 = connectTimeoutMillis;
                }
                httpTimeoutConfig.setConnectTimeoutMillis(l10);
                Long socketTimeoutMillis = httpTimeoutConfig.getSocketTimeoutMillis();
                if (socketTimeoutMillis != null) {
                    l11 = socketTimeoutMillis;
                }
                httpTimeoutConfig.setSocketTimeoutMillis(l11);
                if (zG) {
                    Long requestTimeoutMillis = httpTimeoutConfig.getRequestTimeoutMillis();
                    if (requestTimeoutMillis != null) {
                        l12 = requestTimeoutMillis;
                    }
                    httpTimeoutConfig.setRequestTimeoutMillis(l12);
                    HttpTimeoutKt.e(aVar, aVar2, httpTimeoutConfig.getRequestTimeoutMillis());
                }
            }
            this.L$0 = null;
            this.label = 1;
            obj = aVar.proceed(aVar2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
