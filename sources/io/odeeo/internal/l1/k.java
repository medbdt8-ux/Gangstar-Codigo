package io.odeeo.internal.l1;

import android.app.Activity;
import android.view.View;
import io.odeeo.sdk.displaybanner.listener.DisplayListener;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface k {
    @NotNull
    View createDisplayBannerView();

    void destroyAd();

    @Nullable
    Activity getActivity();

    @NotNull
    View getExistingDisplayBannerView();

    @NotNull
    io.odeeo.internal.q1.a getState();

    boolean isAdAvailable();

    void loadAd();

    void removeAd();

    void setAdapterInformation(@NotNull io.odeeo.internal.b1.a aVar);

    void setCustomTag(@NotNull String str);

    void setListener(@Nullable DisplayListener displayListener);

    void showAd();

    void triggerMultipleLoadAdCallsDuringHoldError();
}
