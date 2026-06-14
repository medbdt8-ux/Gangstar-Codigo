package com.ironsource.adapters.custom.kidoz;

import android.app.Activity;
import android.util.Log;
import com.ironsource.adapters.custom.kidoz.utils.InterstitialLifecycleHandler;
import com.ironsource.mediationsdk.adunit.adapter.BaseInterstitial;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import net.kidoz.ads.fullscreen.interstial.KidozInterstitialAd;

/* JADX INFO: loaded from: classes7.dex */
public class KidozCustomInterstitial extends BaseInterstitial<KidozCustomAdapter> {
    public static final String TAG = "KidozCustomInterstitial";
    private InterstitialLifecycleHandler interstitialLifecycleHandler;

    public KidozCustomInterstitial(NetworkSettings networkSettings) {
        super(networkSettings);
        Log.d(TAG, "constructor");
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public boolean isAdAvailable(AdData adData) {
        InterstitialLifecycleHandler interstitialLifecycleHandler = this.interstitialLifecycleHandler;
        return interstitialLifecycleHandler != null && interstitialLifecycleHandler.isAdLoaded();
    }

    public void loadAd(AdData adData, Activity activity, InterstitialAdListener interstitialAdListener) {
        Log.d(TAG, "loadAd");
        InterstitialLifecycleHandler interstitialLifecycleHandler = new InterstitialLifecycleHandler(interstitialAdListener);
        this.interstitialLifecycleHandler = interstitialLifecycleHandler;
        KidozInterstitialAd.load(activity, interstitialLifecycleHandler);
    }

    public void showAd(AdData adData, InterstitialAdListener interstitialAdListener) {
        Log.d(TAG, "showAd");
        if (isAdAvailable(adData)) {
            this.interstitialLifecycleHandler.show(interstitialAdListener);
        } else {
            interstitialAdListener.onAdShowFailed(IronSourceError.ERROR_IS_SHOW_EXCEPTION, "Interstitial is not loaded");
        }
    }
}
