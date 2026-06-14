package io.bidmachine;

import io.bidmachine.AdResponseCacheParamsCollector;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.bidmachine.AdResponseCacheParamsCollector$Task$runTask$3", f = "AdResponseCacheParamsCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AdResponseCacheParamsCollector$Task$runTask$3 extends SuspendLambda implements oc.p {
    final /* synthetic */ Map<String, Object> $cacheParams;
    int label;
    final /* synthetic */ AdResponseCacheParamsCollector.Task this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdResponseCacheParamsCollector$Task$runTask$3(AdResponseCacheParamsCollector.Task task, Map map, jc.c cVar) {
        super(2, cVar);
        this.this$0 = task;
        this.$cacheParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdResponseCacheParamsCollector$Task$runTask$3(this.this$0, this.$cacheParams, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.f55363e.onCollected(this.$cacheParams);
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdResponseCacheParamsCollector$Task$runTask$3) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
