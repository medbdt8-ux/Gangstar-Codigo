package io.odeeo.sdk;

import io.odeeo.internal.f2.a;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.advertisement.data.BidRequestData;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$DoubleRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$loadAd$1$requestData$1", f = "AdUnit.kt", i = {}, l = {1000}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnit$loadAd$1$requestData$1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdUnit.RequestType f76512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$DoubleRef f76513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$DoubleRef f76514e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$loadAd$1$requestData$1(AdUnit adUnit, AdUnit.RequestType requestType, Ref$DoubleRef ref$DoubleRef, Ref$DoubleRef ref$DoubleRef2, jc.c<? super AdUnit$loadAd$1$requestData$1> cVar) {
        super(2, cVar);
        this.f76511b = adUnit;
        this.f76512c = requestType;
        this.f76513d = ref$DoubleRef;
        this.f76514e = ref$DoubleRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$loadAd$1$requestData$1(this.f76511b, this.f76512c, this.f76513d, this.f76514e, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f76510a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        io.odeeo.internal.f2.a generateBidRequestDataUseCase$odeeoSdk_release = this.f76511b.getGenerateBidRequestDataUseCase$odeeoSdk_release();
        a.C0960a c0960a = new a.C0960a(this.f76512c, this.f76511b.Q, this.f76511b.f76444i, this.f76511b.f76459x, this.f76511b.getRetryAmount$odeeoSdk_release(), this.f76511b.getOdeeoAudioManager$odeeoSdk_release().getHeadphoneStatus$odeeoSdk_release(), this.f76513d.element, this.f76514e.element, null);
        this.f76510a = 1;
        Object objInvoke = generateBidRequestDataUseCase$odeeoSdk_release.invoke(c0960a, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super io.odeeo.internal.c.c<BidRequestData, ? extends Throwable>> cVar) {
        return ((AdUnit$loadAd$1$requestData$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
