package com.audiomob.sdk.services.exceptionhandler;

import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.data.responses.ErrorReportSuccessResponse;
import com.audiomob.sdk.services.exceptionhandler.ErrorReporter;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.audiomob.sdk.services.exceptionhandler.ErrorHandlerImpl$recordError$1$result$1", f = "ErrorHandler.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
final class ErrorHandlerImpl$recordError$1$result$1 extends SuspendLambda implements p {
    final /* synthetic */ String $adRequestId;
    final /* synthetic */ Object $audiomobError;
    int label;
    final /* synthetic */ ErrorHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ErrorHandlerImpl$recordError$1$result$1(ErrorHandlerImpl errorHandlerImpl, Object obj, String str, jc.c<? super ErrorHandlerImpl$recordError$1$result$1> cVar) {
        super(2, cVar);
        this.this$0 = errorHandlerImpl;
        this.$audiomobError = obj;
        this.$adRequestId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new ErrorHandlerImpl$recordError$1$result$1(this.this$0, this.$audiomobError, this.$adRequestId, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ErrorReporter errorReporter = this.this$0.errorReporter;
            AudiomobError audiomobError = (AudiomobError) this.$audiomobError;
            String str = this.$adRequestId;
            this.label = 1;
            obj = ErrorReporter.DefaultImpls.reportError$default(errorReporter, audiomobError, null, str, this, 2, null);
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
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Resource<Response<ErrorReportSuccessResponse>>> cVar) {
        return ((ErrorHandlerImpl$recordError$1$result$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
