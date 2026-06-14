package com.ironsource.adapters.custom.kidoz.utils;

import android.app.Activity;
import android.util.Log;
import android.widget.FrameLayout;
import com.ironsource.Df;
import com.ironsource.adapters.custom.kidoz.KidozCustomBanner;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.kpadplayer.general.utils.ScreenUtils;
import net.kidoz.ads.banner.KidozBannerAdCallback;
import net.kidoz.ads.banner.KidozBannerView;
import net.kidoz.sdk.KidozError;

/* JADX INFO: loaded from: classes7.dex */
public class BannerLifecycleHandler implements KidozBannerAdCallback {
    protected final String TAG = KidozCustomBanner.TAG;
    KidozBannerView bannerView;
    private Activity mActivity;
    private final BannerAdListener mIronSourceListener;

    public BannerLifecycleHandler(Activity activity, BannerAdListener bannerAdListener) {
        this.mIronSourceListener = bannerAdListener;
        this.mActivity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$closeAd$1() {
        this.bannerView.close();
        this.bannerView = null;
        this.mActivity = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadAd$0() {
        KidozBannerView kidozBannerView = new KidozBannerView(this.mActivity);
        this.bannerView = kidozBannerView;
        kidozBannerView.setLayoutWithoutShowing();
        this.bannerView.setBannerCallback(this);
        this.bannerView.load();
    }

    private void runOnUiThread(Runnable runnable) {
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(runnable);
        }
    }

    public void closeAd() {
        Log.d(this.TAG, "closeAd");
        runOnUiThread(new Runnable() { // from class: com.ironsource.adapters.custom.kidoz.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f36393a.lambda$closeAd$1();
            }
        });
    }

    public void loadAd() {
        Log.d(this.TAG, "loadAd");
        runOnUiThread(new Runnable() { // from class: com.ironsource.adapters.custom.kidoz.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f36394a.lambda$loadAd$0();
            }
        });
    }

    @Override // net.kidoz.ads.banner.KidozBannerAdCallback
    public void onAdClosed() {
        Log.d(this.TAG, "Banner onAdClosed");
    }

    @Override // net.kidoz.ads.banner.KidozBannerAdCallback
    public void onAdFailedToLoad(KidozError kidozError) {
        Log.d(this.TAG, "onAdFailedToLoad::" + kidozError.toString());
        this.mIronSourceListener.onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL, kidozError.getCode(), kidozError.getMessage());
    }

    @Override // net.kidoz.ads.banner.KidozBannerAdCallback
    public void onAdFailedToShow(KidozError kidozError) {
        Log.d(this.TAG, "onAdFailedToShow::" + kidozError.toString());
        this.mIronSourceListener.onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED, kidozError.getCode(), kidozError.getMessage());
    }

    @Override // net.kidoz.ads.banner.KidozBannerAdCallback
    public void onAdImpression() {
        Log.d(this.TAG, "onAdImpression");
    }

    @Override // net.kidoz.ads.banner.KidozBannerAdCallback
    public void onAdLoaded() {
        Log.d(this.TAG, Df.f34663j);
    }

    @Override // net.kidoz.ads.banner.KidozBannerAdCallback
    public void onAdShown() {
        Log.d(this.TAG, "onAdShown");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ScreenUtils.convertDpToPixel(320.0f), (int) ScreenUtils.convertDpToPixel(50.0f));
        layoutParams.gravity = 17;
        this.mIronSourceListener.onAdLoadSuccess(this.bannerView, layoutParams);
        this.mIronSourceListener.onAdOpened();
    }
}
