package com.ironsource.adapters.custom.kidoz.utils;

import android.util.Log;
import com.ironsource.Df;
import com.ironsource.adapters.custom.kidoz.KidozCustomRewardedVideo;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronSourceError;
import net.kidoz.ads.fullscreen.rewarded.KidozRewardedAd;
import net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback;
import net.kidoz.sdk.KidozError;

/* JADX INFO: loaded from: classes7.dex */
public class RewardedLifecycleHandler implements KidozRewardedAdCallback {
    protected final String TAG = KidozCustomRewardedVideo.TAG;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    KidozRewardedAd f36392ad;
    protected RewardedVideoAdListener mIronSourceListener;

    public RewardedLifecycleHandler(RewardedVideoAdListener rewardedVideoAdListener) {
        this.mIronSourceListener = rewardedVideoAdListener;
    }

    public boolean isAdLoaded() {
        KidozRewardedAd kidozRewardedAd = this.f36392ad;
        return kidozRewardedAd != null && kidozRewardedAd.isLoaded();
    }

    @Override // net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback
    public void onAdClosed(KidozRewardedAd kidozRewardedAd) {
        Log.d(this.TAG, Df.f34660g);
        RewardedVideoAdListener rewardedVideoAdListener = this.mIronSourceListener;
        if (rewardedVideoAdListener != null) {
            rewardedVideoAdListener.onAdClosed();
        }
    }

    @Override // net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback
    public void onAdFailedToLoad(KidozError kidozError) {
        Log.d(this.TAG, "onAdFailedToLoad");
        this.mIronSourceListener.onAdLoadFailed(kidozError.getCode() == 10404 ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, kidozError.getCode(), kidozError.getMessage());
    }

    @Override // net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback
    public void onAdFailedToShow(KidozRewardedAd kidozRewardedAd, KidozError kidozError) {
        Log.d(this.TAG, "onAdFailedToShow");
        RewardedVideoAdListener rewardedVideoAdListener = this.mIronSourceListener;
        if (rewardedVideoAdListener != null) {
            rewardedVideoAdListener.onAdShowFailed(IronSourceError.ERROR_IS_SHOW_EXCEPTION, kidozError.toString());
        }
    }

    @Override // net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback
    public void onAdImpression(KidozRewardedAd kidozRewardedAd) {
        Log.d(this.TAG, "onAdImpression");
    }

    @Override // net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback
    public void onAdLoaded(KidozRewardedAd kidozRewardedAd) {
        Log.d(this.TAG, Df.f34663j);
        this.f36392ad = kidozRewardedAd;
        RewardedVideoAdListener rewardedVideoAdListener = this.mIronSourceListener;
        if (rewardedVideoAdListener != null) {
            rewardedVideoAdListener.onAdLoadSuccess();
        }
    }

    @Override // net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback
    public void onAdShown(KidozRewardedAd kidozRewardedAd) {
        Log.d(this.TAG, "onAdShown");
        RewardedVideoAdListener rewardedVideoAdListener = this.mIronSourceListener;
        if (rewardedVideoAdListener != null) {
            rewardedVideoAdListener.onAdOpened();
            this.mIronSourceListener.onAdShowSuccess();
        }
    }

    @Override // net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdCallback
    public void onRewardReceived(KidozRewardedAd kidozRewardedAd) {
        Log.d(this.TAG, "onRewardReceived");
        RewardedVideoAdListener rewardedVideoAdListener = this.mIronSourceListener;
        if (rewardedVideoAdListener != null) {
            rewardedVideoAdListener.onAdRewarded();
        }
    }

    public void show(RewardedVideoAdListener rewardedVideoAdListener) {
        Log.d(this.TAG, "show");
        this.mIronSourceListener = rewardedVideoAdListener;
        this.f36392ad.show();
    }
}
