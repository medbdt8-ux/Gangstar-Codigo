package com.ironsource.adapters.custom.kidoz;

import android.app.Activity;
import android.util.Log;
import com.ironsource.adapters.custom.kidoz.utils.RewardedLifecycleHandler;
import com.ironsource.mediationsdk.adunit.adapter.BaseRewardedVideo;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import net.kidoz.ads.fullscreen.rewarded.KidozRewardedAd;

/* JADX INFO: loaded from: classes7.dex */
public class KidozCustomRewardedVideo extends BaseRewardedVideo<KidozCustomAdapter> {
    public static final String TAG = "KidozCustomRewardedVideo";
    private RewardedLifecycleHandler rewardedLifecycleHandler;

    public KidozCustomRewardedVideo(NetworkSettings networkSettings) {
        super(networkSettings);
        Log.d(TAG, "constructor");
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public boolean isAdAvailable(AdData adData) {
        RewardedLifecycleHandler rewardedLifecycleHandler = this.rewardedLifecycleHandler;
        return rewardedLifecycleHandler != null && rewardedLifecycleHandler.isAdLoaded();
    }

    public void loadAd(AdData adData, Activity activity, RewardedVideoAdListener rewardedVideoAdListener) {
        Log.d(TAG, "loadAd");
        RewardedLifecycleHandler rewardedLifecycleHandler = new RewardedLifecycleHandler(rewardedVideoAdListener);
        this.rewardedLifecycleHandler = rewardedLifecycleHandler;
        KidozRewardedAd.load(activity, rewardedLifecycleHandler);
    }

    public void showAd(AdData adData, RewardedVideoAdListener rewardedVideoAdListener) {
        Log.d(TAG, "showAd");
        if (isAdAvailable(adData)) {
            this.rewardedLifecycleHandler.show(rewardedVideoAdListener);
        } else {
            rewardedVideoAdListener.onAdShowFailed(IronSourceError.ERROR_RV_SHOW_EXCEPTION, "Rewarded is not loaded");
        }
    }
}
