package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.callbackData.AdData;
import io.odeeo.sdk.callbackData.ImpressionData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface AdListener extends n {
    void onAvailabilityChanged(boolean z10, @NotNull AdData adData);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onClick();

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onClose(@NotNull AdUnit.CloseReason closeReason);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onImpression(@NotNull ImpressionData impressionData);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onMute(boolean z10);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onPause(@NotNull AdUnit.StateChangeReason stateChangeReason);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onResume(@NotNull AdUnit.StateChangeReason stateChangeReason);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onReward(float f10);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onRewardedPopupAppear();

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onRewardedPopupClosed(@NotNull AdUnit.CloseReason closeReason);

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onShow();

    @Override // io.odeeo.sdk.n
    /* synthetic */ void onShowFailed(@NotNull String str, @NotNull AdUnit.ErrorShowReason errorShowReason, @Nullable String str2);
}
