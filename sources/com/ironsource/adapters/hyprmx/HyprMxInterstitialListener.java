package com.ironsource.adapters.hyprmx;

import androidx.annotation.NonNull;
import com.hyprmx.android.sdk.core.HyprMXErrors;
import com.hyprmx.android.sdk.placement.HyprMXPlacementExpiryListener;
import com.hyprmx.android.sdk.placement.HyprMXShowListener;
import com.hyprmx.android.sdk.placement.Placement;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class HyprMxInterstitialListener implements HyprMXShowListener, HyprMXPlacementExpiryListener {
    private WeakReference<HyprMXAdapter> mAdapter;
    private InterstitialSmashListener mListener;
    private String mPropertyId;

    HyprMxInterstitialListener(HyprMXAdapter hyprMXAdapter, InterstitialSmashListener interstitialSmashListener, String str) {
        this.mAdapter = new WeakReference<>(hyprMXAdapter);
        this.mListener = interstitialSmashListener;
        this.mPropertyId = str;
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdClosed(@NonNull Placement placement, boolean z10) {
        IronLog.ADAPTER_CALLBACK.verbose("propertyId = " + this.mPropertyId);
        InterstitialSmashListener interstitialSmashListener = this.mListener;
        if (interstitialSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            interstitialSmashListener.onInterstitialAdClosed();
        }
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdDisplayError(@NonNull Placement placement, @NonNull HyprMXErrors hyprMXErrors) {
        IronLog.ADAPTER_CALLBACK.error("propertyId = " + this.mPropertyId + ", error = " + hyprMXErrors);
        InterstitialSmashListener interstitialSmashListener = this.mListener;
        if (interstitialSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
            return;
        }
        interstitialSmashListener.onInterstitialAdShowFailed(new IronSourceError(hyprMXErrors.ordinal(), this.mAdapter.get().getProviderName() + " onAdDisplayError " + placement));
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXPlacementExpiryListener
    public void onAdExpired(@NonNull Placement placement) {
        IronLog.ADAPTER_CALLBACK.error("propertyId = " + this.mPropertyId);
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdImpression(@NonNull Placement placement) {
        IronLog.ADAPTER_CALLBACK.verbose("propertyId = " + this.mPropertyId);
        InterstitialSmashListener interstitialSmashListener = this.mListener;
        if (interstitialSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            interstitialSmashListener.onInterstitialAdOpened();
            this.mListener.onInterstitialAdShowSucceeded();
        }
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdStarted(@NonNull Placement placement) {
        IronLog.ADAPTER_CALLBACK.verbose("propertyId = " + this.mPropertyId);
    }
}
