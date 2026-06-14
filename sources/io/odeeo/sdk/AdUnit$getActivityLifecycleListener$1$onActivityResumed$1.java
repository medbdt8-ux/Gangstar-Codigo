package io.odeeo.sdk;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$getActivityLifecycleListener$1$onActivityResumed$1", f = "AdUnit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnit$getActivityLifecycleListener$1$onActivityResumed$1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76497b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$getActivityLifecycleListener$1$onActivityResumed$1(AdUnit adUnit, jc.c<? super AdUnit$getActivityLifecycleListener$1$onActivityResumed$1> cVar) {
        super(2, cVar);
        this.f76497b = adUnit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$getActivityLifecycleListener$1$onActivityResumed$1(this.f76497b, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.f76496a != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.f76497b.K.onResume();
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$getActivityLifecycleListener$1$onActivityResumed$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
