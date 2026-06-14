package io.ktor.client.plugins;

import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$1", f = "HttpCallValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HttpCallValidatorKt$HttpCallValidator$2$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ boolean $expectSuccess;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCallValidatorKt$HttpCallValidator$2$1(boolean z10, jc.c cVar) {
        super(2, cVar);
        this.$expectSuccess = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(boolean z10) {
        return z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        HttpCallValidatorKt$HttpCallValidator$2$1 httpCallValidatorKt$HttpCallValidator$2$1 = new HttpCallValidatorKt$HttpCallValidator$2$1(this.$expectSuccess, cVar);
        httpCallValidatorKt$HttpCallValidator$2$1.L$0 = obj;
        return httpCallValidatorKt$HttpCallValidator$2$1;
    }

    @Override // oc.p
    public final Object invoke(io.ktor.client.request.a aVar, jc.c<? super kotlin.m> cVar) {
        return ((HttpCallValidatorKt$HttpCallValidator$2$1) create(aVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Attributes attributes = ((io.ktor.client.request.a) this.L$0).getAttributes();
        AttributeKey<Boolean> expectSuccessAttributeKey = HttpCallValidatorKt.getExpectSuccessAttributeKey();
        final boolean z10 = this.$expectSuccess;
        attributes.computeIfAbsent(expectSuccessAttributeKey, new oc.a() { // from class: io.ktor.client.plugins.o
            @Override // oc.a
            public final Object invoke() {
                return Boolean.valueOf(HttpCallValidatorKt$HttpCallValidator$2$1.b(z10));
            }
        });
        return kotlin.m.f77947a;
    }
}
