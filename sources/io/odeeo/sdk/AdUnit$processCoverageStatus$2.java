package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$processCoverageStatus$2", f = "AdUnit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnit$processCoverageStatus$2 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f76527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdUnitBase<?> f76529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$processCoverageStatus$2(boolean z10, AdUnit adUnit, AdUnitBase<?> adUnitBase, jc.c<? super AdUnit$processCoverageStatus$2> cVar) {
        super(2, cVar);
        this.f76527b = z10;
        this.f76528c = adUnit;
        this.f76529d = adUnitBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$processCoverageStatus$2(this.f76527b, this.f76528c, this.f76529d, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.f76526a != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("runRootViewChecker isCovered: ", Boxing.boxBoolean(this.f76527b)));
        if (this.f76527b) {
            this.f76528c.sendInternalTrackingEvent$odeeoSdk_release(p.f76827x);
            if (this.f76529d.isStartedPlaying()) {
                this.f76529d.pause(AdUnit.StateChangeReason.AdCovered);
            } else {
                this.f76529d.pauseWhenReady$odeeoSdk_release(AdUnit.StateChangeReason.AdCovered);
            }
            this.f76528c.setWasCovered$odeeoSdk_release(true);
        } else if (this.f76528c.getWasCovered$odeeoSdk_release() && AdPlaybackStateManager.INSTANCE.isResumeAllowedFor(this.f76528c.getAdRequestType$odeeoSdk_release())) {
            this.f76528c.sendInternalTrackingEvent$odeeoSdk_release(p.f76828y);
            this.f76529d.setIsAudioFocused$odeeoSdk_release(true);
            this.f76529d.resume(AdUnit.StateChangeReason.AdUncovered);
            this.f76528c.setWasCovered$odeeoSdk_release(false);
        }
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$processCoverageStatus$2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
