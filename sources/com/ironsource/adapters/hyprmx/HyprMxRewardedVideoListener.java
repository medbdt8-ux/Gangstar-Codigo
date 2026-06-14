package com.ironsource.adapters.hyprmx;

import androidx.annotation.NonNull;
import com.hyprmx.android.sdk.core.HyprMXErrors;
import com.hyprmx.android.sdk.placement.HyprMXPlacementExpiryListener;
import com.hyprmx.android.sdk.placement.HyprMXRewardedShowListener;
import com.hyprmx.android.sdk.placement.Placement;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class HyprMxRewardedVideoListener implements HyprMXRewardedShowListener, HyprMXPlacementExpiryListener {
    private WeakReference<HyprMXAdapter> mAdapter;
    private RewardedVideoSmashListener mListener;
    private String mPropertyId;

    HyprMxRewardedVideoListener(HyprMXAdapter hyprMXAdapter, RewardedVideoSmashListener rewardedVideoSmashListener, String str) {
        this.mAdapter = new WeakReference<>(hyprMXAdapter);
        this.mListener = rewardedVideoSmashListener;
        this.mPropertyId = str;
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdClosed(@NonNull Placement placement, boolean z10) {
        IronLog.ADAPTER_CALLBACK.verbose("propertyId = " + this.mPropertyId);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mListener;
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            rewardedVideoSmashListener.onRewardedVideoAdClosed();
        }
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdDisplayError(@NonNull Placement placement, @NonNull HyprMXErrors hyprMXErrors) {
        IronLog.ADAPTER_CALLBACK.error("propertyId = " + this.mPropertyId + ", error = " + hyprMXErrors);
        if (this.mListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
            return;
        }
        WeakReference<HyprMXAdapter> weakReference = this.mAdapter;
        if (weakReference == null || weakReference.get() == null) {
            IronLog.INTERNAL.verbose("adapter is null");
            return;
        }
        this.mListener.onRewardedVideoAdShowFailed(new IronSourceError(hyprMXErrors.ordinal(), this.mAdapter.get().getProviderName() + " onAdDisplayError " + placement));
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXPlacementExpiryListener
    public void onAdExpired(@NonNull Placement placement) {
        IronLog.ADAPTER_CALLBACK.error("propertyId = " + this.mPropertyId);
        if (this.mListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
            return;
        }
        WeakReference<HyprMXAdapter> weakReference = this.mAdapter;
        if (weakReference == null || weakReference.get() == null) {
            IronLog.INTERNAL.verbose("adapter is null");
        } else {
            this.mListener.onRewardedVideoLoadFailed(new IronSourceError(IronSourceError.ERROR_RV_EXPIRED_ADS, "ads are expired"));
        }
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdImpression(@NonNull Placement placement) {
        IronLog.ADAPTER_CALLBACK.verbose("propertyId = " + this.mPropertyId);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mListener;
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            rewardedVideoSmashListener.onRewardedVideoAdOpened();
            this.mListener.onRewardedVideoAdStarted();
        }
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXRewardedShowListener
    public void onAdRewarded(@NonNull Placement placement, @NonNull String str, int i10) {
        IronLog.ADAPTER_CALLBACK.verbose("propertyId = " + this.mPropertyId);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mListener;
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            rewardedVideoSmashListener.onRewardedVideoAdRewarded();
        }
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXShowListener
    public void onAdStarted(@NonNull Placement placement) {
        IronLog.ADAPTER_CALLBACK.verbose("propertyId = " + this.mPropertyId);
    }
}
