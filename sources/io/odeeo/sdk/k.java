package io.odeeo.sdk;

import android.view.View;
import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k extends j {

    @NotNull
    public final io.odeeo.internal.c1.f E;

    @NotNull
    public final e F;

    @NotNull
    public final io.odeeo.internal.l2.b G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull io.odeeo.internal.c1.f adViewModel, @NotNull e audioAd, @NotNull io.odeeo.internal.l2.b adView3, @Nullable n nVar, @NotNull View rootView, @NotNull String placementId, @NotNull String transactionId, @NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull io.odeeo.internal.h1.h odeeoSDKParameters, @NotNull oc.a onPageLoaded) {
        super(adViewModel, audioAd, adView3, nVar, rootView, placementId, transactionId, eventTrackingManager, odeeoSDKParameters, onPageLoaded);
        Intrinsics.checkNotNullParameter(adViewModel, "adViewModel");
        Intrinsics.checkNotNullParameter(audioAd, "audioAd");
        Intrinsics.checkNotNullParameter(adView3, "adView3");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
        Intrinsics.checkNotNullParameter(odeeoSDKParameters, "odeeoSDKParameters");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        this.E = adViewModel;
        this.F = audioAd;
        this.G = adView3;
    }

    @Override // io.odeeo.sdk.AdUnitBase
    @NotNull
    public AdUnit.RewardType g() {
        return getAdView$odeeoSdk_release().getRewardedData().getType();
    }

    @Override // io.odeeo.sdk.j, io.odeeo.sdk.AdUnitBase
    @NotNull
    public io.odeeo.internal.v1.b getAdUnitType() {
        return io.odeeo.internal.v1.b.RewardedAudioBannerAd;
    }

    @NotNull
    public final io.odeeo.internal.l2.b getAdView3$odeeoSdk_release() {
        return this.G;
    }

    @Override // io.odeeo.sdk.j, io.odeeo.sdk.AdUnitBase
    public void play() {
        super.play();
        getLowVolumePopup$odeeoSdk_release().buildView(getAdView$odeeoSdk_release(), this.F);
    }
}
