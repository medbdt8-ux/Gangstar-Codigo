package io.odeeo.sdk;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$startSubscriptionToLifecycleState$1", f = "AdUnit.kt", i = {}, l = {1048}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnit$startSubscriptionToLifecycleState$1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76570b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$startSubscriptionToLifecycleState$1(AdUnit adUnit, jc.c<? super AdUnit$startSubscriptionToLifecycleState$1> cVar) {
        super(2, cVar);
        this.f76570b = adUnit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$startSubscriptionToLifecycleState$1(this.f76570b, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f76569a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.e eVarDrop = FlowKt.drop(OdeeoSDK.INSTANCE.isPausedFlow$odeeoSdk_release(), 1);
            final AdUnit adUnit = this.f76570b;
            kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: io.odeeo.sdk.AdUnit$startSubscriptionToLifecycleState$1.1
                @Override // kotlinx.coroutines.flow.f
                public /* bridge */ /* synthetic */ Object emit(Object obj2, jc.c cVar) {
                    return emit(((Boolean) obj2).booleanValue(), (jc.c<? super kotlin.m>) cVar);
                }

                @Nullable
                public final Object emit(boolean z10, @NotNull jc.c<? super kotlin.m> cVar) {
                    if (z10) {
                        adUnit.onPause();
                    } else {
                        adUnit.onResume();
                    }
                    return kotlin.m.f77947a;
                }
            };
            this.f76569a = 1;
            if (eVarDrop.collect(fVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$startSubscriptionToLifecycleState$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
