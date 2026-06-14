package io.ktor.client.engine;

import io.ktor.client.engine.HttpClientEngine;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.s;
import la.u;
import la.x;
import oc.p;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$2", f = "HttpClientEngine.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
final class HttpClientEngine$executeWithinCallContext$2 extends SuspendLambda implements p {
    final /* synthetic */ u $requestData;
    int label;
    final /* synthetic */ HttpClientEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpClientEngine$executeWithinCallContext$2(HttpClientEngine httpClientEngine, u uVar, jc.c cVar) {
        super(2, cVar);
        this.this$0 = httpClientEngine;
        this.$requestData = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<m> create(Object obj, jc.c<?> cVar) {
        return new HttpClientEngine$executeWithinCallContext$2(this.this$0, this.$requestData, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (HttpClientEngine.DefaultImpls.c(this.this$0)) {
                throw new ClientEngineClosedException(null, 1, null);
            }
            HttpClientEngine httpClientEngine = this.this$0;
            u uVar = this.$requestData;
            this.label = 1;
            obj = httpClientEngine.execute(uVar, this);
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

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super x> cVar) {
        return ((HttpClientEngine$executeWithinCallContext$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
