package io.bidmachine.cache;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter", f = "AdaptiveResourcesCacheParamsAdapter.kt", i = {}, l = {95}, m = "getMetaData", n = {}, s = {})
final class AdaptiveResourcesCacheParamsAdapter$getMetaData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdaptiveResourcesCacheParamsAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdaptiveResourcesCacheParamsAdapter$getMetaData$1(AdaptiveResourcesCacheParamsAdapter adaptiveResourcesCacheParamsAdapter, jc.c cVar) {
        super(cVar);
        this.this$0 = adaptiveResourcesCacheParamsAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(null, null, this);
    }
}
