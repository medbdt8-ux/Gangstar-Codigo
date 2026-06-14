package io.odeeo.sdk;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import io.odeeo.internal.d.o;
import io.odeeo.sdk.AdUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c2.e f76687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.h f76688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Context f76689c;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76690a;

        static {
            int[] iArr = new int[io.odeeo.internal.v1.b.values().length];
            iArr[io.odeeo.internal.v1.b.RewardedAudioBannerAd.ordinal()] = 1;
            iArr[io.odeeo.internal.v1.b.AudioBannerAd.ordinal()] = 2;
            iArr[io.odeeo.internal.v1.b.RewardedAudioIconAd.ordinal()] = 3;
            iArr[io.odeeo.internal.v1.b.AudioIconAd.ordinal()] = 4;
            f76690a = iArr;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.b$b, reason: collision with other inner class name */
    public static final class C1057b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AdUnit.ActionButtonType f76691a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1057b(AdUnit.ActionButtonType actionButtonType) {
            super(0);
            this.f76691a = actionButtonType;
        }

        @Override // oc.a
        @NotNull
        public final AdUnit.ActionButtonPosition invoke() {
            return this.f76691a == AdUnit.ActionButtonType.Mute ? AdUnit.ActionButtonPosition.TopRight : AdUnit.ActionButtonPosition.TopLeft;
        }
    }

    public b(@NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull io.odeeo.internal.h1.h odeeoSDKParameters, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
        Intrinsics.checkNotNullParameter(odeeoSDKParameters, "odeeoSDKParameters");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76687a = eventTrackingManager;
        this.f76688b = odeeoSDKParameters;
        this.f76689c = context;
    }

    @NotNull
    public final io.odeeo.internal.d.o buildExoPlayer$odeeoSdk_release() {
        io.odeeo.internal.d.l lVar = new io.odeeo.internal.d.l(this.f76689c.getApplicationContext());
        lVar.setEnableDecoderFallback(true);
        io.odeeo.internal.d.o oVarBuild = new o.c(this.f76689c.getApplicationContext(), lVar).setLooper(Looper.getMainLooper()).build();
        Intrinsics.checkNotNullExpressionValue(oVarBuild, "Builder(context.applicat…r())\n            .build()");
        return oVarBuild;
    }

    @NotNull
    /* JADX INFO: renamed from: create-qD2lw1A, reason: not valid java name */
    public final AdUnitBase<?> m8220createqD2lw1A(@NotNull String placementId, @NotNull io.odeeo.internal.v1.b adRequestType, @NotNull n audioListener, @NotNull io.odeeo.internal.c1.f odeeoViewModel, @NotNull Activity activity, @NotNull e audioAd, @NotNull g positionManager, @NotNull i visualizationManager, int i10, @NotNull AdUnit.ActionButtonType actionButtonType, float f10, @NotNull x rewardedData, @NotNull oc.a onPageLoadedFunc) {
        int i11;
        ViewParent viewParentCreateBannerView;
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(adRequestType, "adRequestType");
        Intrinsics.checkNotNullParameter(audioListener, "audioListener");
        Intrinsics.checkNotNullParameter(odeeoViewModel, "odeeoViewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(audioAd, "audioAd");
        Intrinsics.checkNotNullParameter(positionManager, "positionManager");
        Intrinsics.checkNotNullParameter(visualizationManager, "visualizationManager");
        Intrinsics.checkNotNullParameter(actionButtonType, "actionButtonType");
        Intrinsics.checkNotNullParameter(rewardedData, "rewardedData");
        Intrinsics.checkNotNullParameter(onPageLoadedFunc, "onPageLoadedFunc");
        View rootView = activity.getWindow().getDecorView().getRootView();
        io.odeeo.internal.i1.c cVarM8191getPlacementConfig00XPtyU = io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(placementId);
        int[] iArr = a.f76690a;
        int i12 = iArr[adRequestType.ordinal()];
        if (i12 == 1 || i12 == 2) {
            i11 = 1;
            viewParentCreateBannerView = positionManager.createBannerView(activity, visualizationManager.getVisualizationData().getProgressBarColor().getValue().intValue(), actionButtonType, f10, activity.getWindow().getAttributes().flags, rewardedData);
        } else {
            if (i12 != 3 && i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 1;
            viewParentCreateBannerView = positionManager.createIconView(activity, i10, visualizationManager.getVisualizationData().getProgressBarColor().getValue().intValue(), actionButtonType, f10, activity.getWindow().getAttributes().flags, positionManager.getEffectiveActionButtonPosition(new C1057b(actionButtonType)), rewardedData);
        }
        int i13 = iArr[adRequestType.ordinal()];
        if (i13 == i11) {
            String transactionId = cVarM8191getPlacementConfig00XPtyU.getTransactionId();
            io.odeeo.internal.c2.e eVar = this.f76687a;
            io.odeeo.internal.h1.h hVar = this.f76688b;
            Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
            return new k(odeeoViewModel, audioAd, (io.odeeo.internal.l2.b) viewParentCreateBannerView, audioListener, rootView, placementId, transactionId, eVar, hVar, onPageLoadedFunc);
        }
        if (i13 == 2) {
            String transactionId2 = cVarM8191getPlacementConfig00XPtyU.getTransactionId();
            io.odeeo.internal.c2.e eVar2 = this.f76687a;
            io.odeeo.internal.h1.h hVar2 = this.f76688b;
            Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
            j jVar = new j(odeeoViewModel, audioAd, (io.odeeo.internal.l2.b) viewParentCreateBannerView, audioListener, rootView, placementId, transactionId2, eVar2, hVar2, onPageLoadedFunc);
            AdPlaybackStateManager.INSTANCE.setPlainAdUnit(jVar);
            return jVar;
        }
        if (i13 == 3) {
            String transactionId3 = cVarM8191getPlacementConfig00XPtyU.getTransactionId();
            io.odeeo.internal.c2.e eVar3 = this.f76687a;
            io.odeeo.internal.h1.h hVar3 = this.f76688b;
            Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
            return new m(odeeoViewModel, audioAd, (io.odeeo.internal.l2.e) viewParentCreateBannerView, audioListener, rootView, placementId, transactionId3, eVar3, hVar3, onPageLoadedFunc);
        }
        if (i13 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String transactionId4 = cVarM8191getPlacementConfig00XPtyU.getTransactionId();
        io.odeeo.internal.c2.e eVar4 = this.f76687a;
        io.odeeo.internal.h1.h hVar4 = this.f76688b;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        l lVar = new l(odeeoViewModel, audioAd, (io.odeeo.internal.l2.e) viewParentCreateBannerView, audioListener, rootView, placementId, transactionId4, eVar4, hVar4, onPageLoadedFunc);
        AdPlaybackStateManager.INSTANCE.setPlainAdUnit(lVar);
        return lVar;
    }
}
