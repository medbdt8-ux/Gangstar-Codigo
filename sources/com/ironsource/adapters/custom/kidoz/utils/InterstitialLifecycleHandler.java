package com.ironsource.adapters.custom.kidoz.utils;

import android.util.Log;
import com.ironsource.Df;
import com.ironsource.adapters.custom.kidoz.KidozCustomInterstitial;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronSourceError;
import net.kidoz.ads.fullscreen.interstial.KidozInterstitialAd;
import net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdCallback;
import net.kidoz.sdk.KidozError;

/* JADX INFO: loaded from: classes7.dex */
public class InterstitialLifecycleHandler implements KidozInterstitialAdCallback {
    protected final String TAG = KidozCustomInterstitial.TAG;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    KidozInterstitialAd f36391ad;
    protected AdapterAdInteractionListener mIronSourceListener;

    public InterstitialLifecycleHandler(AdapterAdInteractionListener adapterAdInteractionListener) {
        this.mIronSourceListener = adapterAdInteractionListener;
    }

    public boolean isAdLoaded() {
        KidozInterstitialAd kidozInterstitialAd = this.f36391ad;
        return kidozInterstitialAd != null && kidozInterstitialAd.isLoaded();
    }

    @Override // net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdCallback
    public void onAdClosed(KidozInterstitialAd kidozInterstitialAd) {
        Log.d(this.TAG, Df.f34660g);
        AdapterAdInteractionListener adapterAdInteractionListener = this.mIronSourceListener;
        if (adapterAdInteractionListener != null) {
            adapterAdInteractionListener.onAdClosed();
        }
    }

    @Override // net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdCallback
    public void onAdFailedToLoad(KidozError kidozError) {
        Log.d(this.TAG, "onAdFailedToLoad");
        this.mIronSourceListener.onAdLoadFailed(kidozError.getCode() == 10404 ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, kidozError.getCode(), kidozError.getMessage());
    }

    @Override // net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdCallback
    public void onAdFailedToShow(KidozInterstitialAd kidozInterstitialAd, KidozError kidozError) {
        Log.d(this.TAG, "onAdFailedToShow");
        AdapterAdInteractionListener adapterAdInteractionListener = this.mIronSourceListener;
        if (adapterAdInteractionListener != null) {
            adapterAdInteractionListener.onAdShowFailed(IronSourceError.ERROR_IS_SHOW_EXCEPTION, kidozError.toString());
        }
    }

    @Override // net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdCallback
    public void onAdImpression(KidozInterstitialAd kidozInterstitialAd) {
        Log.d(this.TAG, "onAdImpression");
    }

    @Override // net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdCallback
    public void onAdLoaded(KidozInterstitialAd kidozInterstitialAd) {
        Log.d(this.TAG, Df.f34663j);
        this.f36391ad = kidozInterstitialAd;
        AdapterAdInteractionListener adapterAdInteractionListener = this.mIronSourceListener;
        if (adapterAdInteractionListener != null) {
            adapterAdInteractionListener.onAdLoadSuccess();
        }
    }

    @Override // net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdCallback
    public void onAdShown(KidozInterstitialAd kidozInterstitialAd) {
        Log.d(this.TAG, "onAdShown");
        AdapterAdInteractionListener adapterAdInteractionListener = this.mIronSourceListener;
        if (adapterAdInteractionListener != null) {
            adapterAdInteractionListener.onAdOpened();
            this.mIronSourceListener.onAdShowSuccess();
        }
    }

    public void show(InterstitialAdListener interstitialAdListener) {
        Log.d(this.TAG, "show");
        this.mIronSourceListener = interstitialAdListener;
        this.f36391ad.show();
    }
}
