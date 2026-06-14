package io.bidmachine;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import io.bidmachine.AdResponseCacheParamsCollector;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.bidmachine.AdResponseCacheParamsCollector$Task", f = "AdResponseCacheParamsCollector.kt", i = {0, 0, 1}, l = {62, TokenParametersOuterClass$TokenParameters.COPPAAPPLIES_FIELD_NUMBER, 78}, m = "runTask", n = {"this", "$this$runTask_u24lambda_u244", "this"}, s = {"L$0", "L$3", "L$0"})
final class AdResponseCacheParamsCollector$Task$runTask$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdResponseCacheParamsCollector.Task this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdResponseCacheParamsCollector$Task$runTask$1(AdResponseCacheParamsCollector.Task task, jc.c cVar) {
        super(cVar);
        this.this$0 = task;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runTask(null, this);
    }
}
