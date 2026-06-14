package io.odeeo.sdk;

import android.app.Activity;
import com.gameloft.adsmanager.JavaUtils;
import io.odeeo.internal.w1.a;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.callbackData.AdData;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$executeAdShowing$2", f = "AdUnit.kt", i = {0}, l = {JavaUtils.Constants.TABLET_WIDTH_DP}, m = "invokeSuspend", n = {"activity"}, s = {"L$0"})
public final class AdUnit$executeAdShowing$2 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f76484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f76485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f76486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f76487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ io.odeeo.internal.i1.c f76490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ io.odeeo.internal.d.o f76491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ io.odeeo.internal.c1.f f76492i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$executeAdShowing$2(AdUnit adUnit, io.odeeo.internal.i1.c cVar, io.odeeo.internal.d.o oVar, io.odeeo.internal.c1.f fVar, jc.c<? super AdUnit$executeAdShowing$2> cVar2) {
        super(2, cVar2);
        this.f76489f = adUnit;
        this.f76490g = cVar;
        this.f76491h = oVar;
        this.f76492i = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$executeAdShowing$2(this.f76489f, this.f76490g, this.f76491h, this.f76492i, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.m mVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f76488e;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Activity activity = this.f76489f.getActivityRef$odeeoSdk_release().get();
                if (activity == null) {
                    this.f76489f.logAndNotifyFailure$odeeoSdk_release("Activity reference is null", AdUnit.ErrorShowReason.GeneralError);
                    mVar = kotlin.m.f77947a;
                    return mVar;
                }
                AdUnit adUnit = this.f76489f;
                adUnit.L = adUnit.getActivityLifecycleListener$odeeoSdk_release();
                AdUnit adUnit2 = this.f76489f;
                adUnit2.setComponentCallbacks2$odeeoSdk_release(adUnit2.getComponentCallbacks2$odeeoSdk_release(activity));
                activity.registerComponentCallbacks(this.f76489f.getComponentCallbacks2$odeeoSdk_release());
                activity.getApplication().registerActivityLifecycleCallbacks(this.f76489f.L);
                AdUnit adUnit3 = this.f76489f;
                io.odeeo.internal.d.o oVar = this.f76491h;
                io.odeeo.internal.c1.f fVar = this.f76492i;
                this.f76484a = activity;
                this.f76485b = adUnit3;
                this.f76486c = oVar;
                this.f76487d = fVar;
                this.f76488e = 1;
                jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(this));
                adUnit3.executeAdShowingInternal$odeeoSdk_release(eVar, oVar, fVar, activity);
                Object orThrow = eVar.getOrThrow();
                if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AdUnitBase<?> adUnit$odeeoSdk_release = this.f76489f.getAdUnit$odeeoSdk_release();
            if (adUnit$odeeoSdk_release != null) {
                adUnit$odeeoSdk_release.setRootViewChecker$odeeoSdk_release(this.f76489f.createRootChecker$odeeoSdk_release());
            }
            if (!this.f76490g.getSkipCoverageLogic()) {
                this.f76489f.runRootViewChecker$odeeoSdk_release();
            }
            AdListener adListener$odeeoSdk_release = this.f76489f.getAdListener$odeeoSdk_release();
            if (adListener$odeeoSdk_release == null) {
                return null;
            }
            adListener$odeeoSdk_release.onAvailabilityChanged(false, new AdData(io.odeeo.internal.k2.l.f72887a.map(this.f76489f.getAdRequestType$odeeoSdk_release()), null, null, null, 0.0d, null, null, 126, null));
            mVar = kotlin.m.f77947a;
            return mVar;
        } catch (Exception e10) {
            a.C1045a.e$default(io.odeeo.internal.w1.b.f76269a, e10, (String) null, 2, (Object) null);
            this.f76489f.a(e10);
            return kotlin.m.f77947a;
        }
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$executeAdShowing$2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
