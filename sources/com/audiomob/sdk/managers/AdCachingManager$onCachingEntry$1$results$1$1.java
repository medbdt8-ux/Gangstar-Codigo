package com.audiomob.sdk.managers;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.AdCachingManager$onCachingEntry$1$results$1$1", f = "AdCachingManager.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
final class AdCachingManager$onCachingEntry$1$results$1$1 extends SuspendLambda implements p {
    final /* synthetic */ String $adUnit;
    int label;
    final /* synthetic */ AdCachingManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdCachingManager$onCachingEntry$1$results$1$1(AdCachingManager adCachingManager, String str, jc.c<? super AdCachingManager$onCachingEntry$1$results$1$1> cVar) {
        super(2, cVar);
        this.this$0 = adCachingManager;
        this.$adUnit = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdCachingManager$onCachingEntry$1$results$1$1(this.this$0, this.$adUnit, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            AdCachingManager adCachingManager = this.this$0;
            String str = this.$adUnit;
            this.label = 1;
            obj = adCachingManager.requestAdForUnit(str, this);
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
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super CacheResult> cVar) {
        return ((AdCachingManager$onCachingEntry$1$results$1$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
