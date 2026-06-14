package io.ktor.client.plugins;

import io.ktor.client.request.HttpRequest;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpCallValidatorKt$HttpCallValidator$2$4", f = "HttpCallValidator.kt", i = {0}, l = {141}, m = "invokeSuspend", n = {"unwrappedCause"}, s = {"L$0"})
final class HttpCallValidatorKt$HttpCallValidator$2$4 extends SuspendLambda implements oc.q {
    final /* synthetic */ List<l> $callExceptionHandlers;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCallValidatorKt$HttpCallValidator$2$4(List list, jc.c cVar) {
        super(3, cVar);
        this.$callExceptionHandlers = list;
    }

    @Override // oc.q
    public final Object invoke(HttpRequest httpRequest, Throwable th, jc.c<? super Throwable> cVar) {
        HttpCallValidatorKt$HttpCallValidator$2$4 httpCallValidatorKt$HttpCallValidator$2$4 = new HttpCallValidatorKt$HttpCallValidator$2$4(this.$callExceptionHandlers, cVar);
        httpCallValidatorKt$HttpCallValidator$2$4.L$0 = httpRequest;
        httpCallValidatorKt$HttpCallValidator$2$4.L$1 = th;
        return httpCallValidatorKt$HttpCallValidator$2$4.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Throwable th = (Throwable) this.L$0;
            ResultKt.throwOnFailure(obj);
            return th;
        }
        ResultKt.throwOnFailure(obj);
        HttpRequest httpRequest = (HttpRequest) this.L$0;
        Throwable thUnwrapCancellationException = ExceptionUtilsJvmKt.unwrapCancellationException((Throwable) this.L$1);
        List<l> list = this.$callExceptionHandlers;
        this.L$0 = thUnwrapCancellationException;
        this.label = 1;
        return HttpCallValidatorKt.c(list, thUnwrapCancellationException, httpRequest, this) == coroutine_suspended ? coroutine_suspended : thUnwrapCancellationException;
    }
}
