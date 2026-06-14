package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$setTimerWithDelay$2", f = "AdUnit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnit$setTimerWithDelay$2 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f76563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oc.a f76564d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$setTimerWithDelay$2(AdUnit adUnit, long j10, oc.a aVar, jc.c<? super AdUnit$setTimerWithDelay$2> cVar) {
        super(2, cVar);
        this.f76562b = adUnit;
        this.f76563c = j10;
        this.f76564d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$setTimerWithDelay$2(this.f76562b, this.f76563c, this.f76564d, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.f76561a != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            if (this.f76562b.getProgressTick$odeeoSdk_release() != null) {
                io.odeeo.internal.w1.b.f76269a.d("setTimerWithDelay: cancelling existing timer");
                AdUnit.RetryTimer progressTick$odeeoSdk_release = this.f76562b.getProgressTick$odeeoSdk_release();
                if (progressTick$odeeoSdk_release != null) {
                    progressTick$odeeoSdk_release.cancel();
                }
            }
            io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
            bVar.d("setTimerWithDelay: creating new retry timer");
            AdUnit adUnit = this.f76562b;
            AdUnit.RetryTimer retryTimer$odeeoSdk_release = adUnit.getRetryTimer$odeeoSdk_release(this.f76563c, this.f76564d);
            if (OdeeoSDK.INSTANCE.isSdkCurrenlyPaused$odeeoSdk_release()) {
                bVar.d("setTimerWithDelay: SDK is paused, timer will not start");
            } else {
                bVar.d("setTimerWithDelay: SDK not paused, starting timer");
                retryTimer$odeeoSdk_release.start();
            }
            adUnit.setProgressTick$odeeoSdk_release(retryTimer$odeeoSdk_release);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.e("setTimerWithDelay: error creating/starting retry timer", e10);
        }
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$setTimerWithDelay$2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
