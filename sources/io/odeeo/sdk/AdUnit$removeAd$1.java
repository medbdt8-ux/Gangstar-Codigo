package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$removeAd$1", f = "AdUnit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnit$removeAd$1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76535b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$removeAd$1(AdUnit adUnit, jc.c<? super AdUnit$removeAd$1> cVar) {
        super(2, cVar);
        this.f76535b = adUnit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$removeAd$1(this.f76535b, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.f76534a != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            boolean z10 = this.f76535b.isStartedPlaying$odeeoSdk_release() && this.f76535b.getCurrentState$odeeoSdk_release() == AdUnit.AdState.READY;
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("removeAd is completed: ", Boxing.boxBoolean(z10)));
            if (z10) {
                AdUnitBase<?> adUnit$odeeoSdk_release = this.f76535b.getAdUnit$odeeoSdk_release();
                if (adUnit$odeeoSdk_release != null) {
                    adUnit$odeeoSdk_release.finishWithError(new io.odeeo.internal.f1.e(AdUnit.ERROR_STOPPED_MANUALLY, null));
                }
                this.f76535b.setCurrentState$odeeoSdk_release(AdUnit.AdState.NO_ADS);
                AdUnitBase<?> adUnit$odeeoSdk_release2 = this.f76535b.getAdUnit$odeeoSdk_release();
                if (adUnit$odeeoSdk_release2 != null) {
                    adUnit$odeeoSdk_release2.releaseAudioAd$odeeoSdk_release();
                }
                if (OdeeoSDK.INSTANCE.isSdkCurrenlyPaused$odeeoSdk_release()) {
                    final AdUnit adUnit = this.f76535b;
                    adUnit.setOnResumeCallback$odeeoSdk_release(new oc.a() { // from class: io.odeeo.sdk.AdUnit$removeAd$1.1
                        {
                            super(0);
                        }

                        @Override // oc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m8214invoke();
                            return kotlin.m.f77947a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m8214invoke() {
                            adUnit.loadAdIfEligible$odeeoSdk_release(AdUnit.RequestType.STANDARD);
                        }
                    });
                }
            }
            this.f76535b.setRemoveAdJob$odeeoSdk_release(null);
            return kotlin.m.f77947a;
        } catch (Throwable th) {
            this.f76535b.setRemoveAdJob$odeeoSdk_release(null);
            throw th;
        }
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$removeAd$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
