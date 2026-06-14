package io.odeeo.sdk;

import android.view.View;
import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m extends l {

    @NotNull
    public final io.odeeo.internal.c1.f G;

    @NotNull
    public final e H;

    @NotNull
    public final io.odeeo.internal.l2.e I;

    @NotNull
    public final io.odeeo.internal.c2.e J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull io.odeeo.internal.c1.f viewModel, @NotNull e audioAd, @NotNull io.odeeo.internal.l2.e adView3, @Nullable n nVar, @NotNull View rootView, @NotNull String placementId, @NotNull String transactionId, @NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull io.odeeo.internal.h1.h odeeoSDKParameters, @NotNull oc.a onPageLoaded) {
        super(viewModel, audioAd, adView3, nVar, rootView, placementId, transactionId, eventTrackingManager, odeeoSDKParameters, onPageLoaded);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(audioAd, "audioAd");
        Intrinsics.checkNotNullParameter(adView3, "adView3");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
        Intrinsics.checkNotNullParameter(odeeoSDKParameters, "odeeoSDKParameters");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        this.G = viewModel;
        this.H = audioAd;
        this.I = adView3;
        this.J = eventTrackingManager;
    }

    @Override // io.odeeo.sdk.AdUnitBase
    @NotNull
    public AdUnit.RewardType g() {
        return getAdView$odeeoSdk_release().getRewardedData().getType();
    }

    @Override // io.odeeo.sdk.l, io.odeeo.sdk.AdUnitBase
    @NotNull
    public io.odeeo.internal.v1.b getAdUnitType() {
        return io.odeeo.internal.v1.b.RewardedAudioIconAd;
    }

    @NotNull
    public final io.odeeo.internal.l2.e getAdView3$odeeoSdk_release() {
        return this.I;
    }

    @Override // io.odeeo.sdk.l, io.odeeo.sdk.AdUnitBase
    public void play() {
        super.play();
        getLowVolumePopup$odeeoSdk_release().buildView(getAdView$odeeoSdk_release(), this.H);
    }
}
