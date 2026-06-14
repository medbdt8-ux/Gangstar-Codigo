package com.kpadplayer.sdk.platforms;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.ads.banner.KPBannerView;
import com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAd;
import com.unity3d.player.UnityPlayer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseUnityBridge {
    private static final int BANNER_DEFAULT_GRAVITY = 80;
    private static final int BANNER_POSITION_BOTTOM = 1;
    private static final int BANNER_POSITION_BOTTOM_CENTER = 1;
    private static final int BANNER_POSITION_BOTTOM_LEFT = 4;
    private static final int BANNER_POSITION_BOTTOM_RIGHT = 5;
    private static final int BANNER_POSITION_TOP = 0;
    private static final int BANNER_POSITION_TOP_CENTER = 0;
    private static final int BANNER_POSITION_TOP_LEFT = 2;
    private static final int BANNER_POSITION_TOP_RIGHT = 3;
    protected static final String ERROR_ACTIVITY_REQUIRED = "KPAdPlayer requires an Activity context in order to function properly.";
    private static final String TAG = "BaseUnityBridge";
    protected Activity mActivity;
    protected boolean mAutoShowBanner;
    protected KPBannerView mBannerView;
    private FrameLayout mContainer;
    protected String mGameObject;
    protected KPFullScreenAd mInterstitialAd;
    protected KPFullScreenAd mRewardedAd;
    private String ON_SDK_INIT_SUCCESS = "initSuccessCallback";
    private String ON_SDK_INIT_ERROR = "initErrorCallback";
    private String ON_INTERSTITIAL_LOADED = "interstitialLoadedCallBack";
    private String ON_INTERSTITIAL_FAILED_TO_LOAD = "interstitialFailedToLoadCallBack";
    private String ON_INTERSTITIAL_SHOWN = "interstitialShownCallBack";
    private String ON_INTERSTITIAL_FAILED_TO_SHOW = "interstitialFailedToShowCallBack";
    private String ON_INTERSTITIAL_IMPRESSION = "interstitialImpressionCallBack";
    private String ON_INTERSTITIAL_CLOSED = "interstitialClosedCallBack";
    private String ON_REWARDED_LOADED = "rewardedLoadedCallBack";
    private String ON_REWARDED_FAILED_TO_LOAD = "rewardedFailedToLoadCallBack";
    private String ON_REWARDED_SHOWN = "rewardedShownCallBack";
    private String ON_REWARDED_FAILED_TO_SHOW = "rewardedFailedToShowCallBack";
    private String ON_REWARDED_IMPRESSION = "rewardedImpressionCallBack";
    private String ON_REWARDED_RECEIVED = "rewardedReceivedCallBack";
    private String ON_REWARDED_CLOSED = "rewardedClosedCallBack";
    private String ON_BANNER_LOADED = "bannerLoadedCallBack";
    private String ON_BANNER_FAILED_TO_LOAD = "bannerFailedToLoadCallBack";
    private String ON_BANNER_SHOWN = "bannerShownCallBack";
    private String ON_BANNER_FAILED_TO_SHOW = "bannerFailedToShowCallBack";
    private String ON_BANNER_IMPRESSION = "bannerImpressionCallBack";
    private String ON_BANNER_CLOSED = "bannerClosedCallBack";
    private boolean isContainerAdded = false;

    public BaseUnityBridge(Context context) {
        if (!(context instanceof Activity)) {
            KPLogger.e(ERROR_ACTIVITY_REQUIRED);
        } else {
            this.mActivity = (Activity) context;
            this.mContainer = new FrameLayout(this.mActivity);
        }
    }

    private void addContainerIfNeeded() {
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.BaseUnityBridge.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseUnityBridge.this.isContainerAdded) {
                    return;
                }
                BaseUnityBridge baseUnityBridge = BaseUnityBridge.this;
                baseUnityBridge.mActivity.addContentView(baseUnityBridge.mContainer, new ViewGroup.LayoutParams(-1, -1));
                BaseUnityBridge.this.isContainerAdded = true;
                BaseUnityBridge.this.mContainer.bringToFront();
            }
        });
    }

    private int getGravityForPosition(int i10) {
        if (i10 == 0) {
            return 48;
        }
        if (i10 == 2) {
            return 51;
        }
        if (i10 == 3) {
            return 53;
        }
        if (i10 == 4) {
            return 83;
        }
        if (i10 != 5) {
            return BANNER_DEFAULT_GRAVITY;
        }
        return 85;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isChildViewExistsInContainer(View view) {
        FrameLayout frameLayout = this.mContainer;
        if (frameLayout == null || frameLayout.getChildCount() <= 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.mContainer.getChildCount(); i10++) {
            if (this.mContainer.getChildAt(i10) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadBannerAd$2(int i10) {
        loadBannerAd_();
        this.mBannerView.setBannerPosition(bannerPositionConverter(i10));
        this.mBannerView.setAutoShow(false);
        this.mBannerView.load();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showBannerAd$3() {
        try {
            if (!isChildViewExistsInContainer(this.mBannerView)) {
                this.mContainer.addView(this.mBannerView, new FrameLayout.LayoutParams(-1, -2));
                this.mBannerView.bringToFront();
            }
            KPBannerView kPBannerView = this.mBannerView;
            if (kPBannerView != null) {
                kPBannerView.bringToFront();
                KPLogger.d(TAG, "BasePlatformBridge | showBannerAd() | showing..");
                this.mBannerView.show();
            }
        } catch (Throwable th) {
            KPLogger.e(TAG, "Failed to show banner " + th.getMessage());
        }
    }

    protected KPBannerView.Position bannerPositionConverter(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? KPBannerView.Position.BOTTOM_CENTER : KPBannerView.Position.BOTTOM_RIGHT : KPBannerView.Position.BOTTOM_LEFT : KPBannerView.Position.TOP_RIGHT : KPBannerView.Position.TOP_LEFT : KPBannerView.Position.BOTTOM_CENTER : KPBannerView.Position.TOP_CENTER;
    }

    public boolean getIsInterstitialLoaded() {
        KPFullScreenAd kPFullScreenAd = this.mInterstitialAd;
        return kPFullScreenAd != null && kPFullScreenAd.isLoaded();
    }

    public boolean getIsRewardedLoaded() {
        KPFullScreenAd kPFullScreenAd = this.mRewardedAd;
        return kPFullScreenAd != null && kPFullScreenAd.isLoaded();
    }

    public abstract String getSDKVersion();

    public void hideBannerAd() {
        KPLogger.d(TAG, "BasePlatformBridge | hideBannerAd()");
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.BaseUnityBridge.2
            @Override // java.lang.Runnable
            public void run() {
                if (BaseUnityBridge.this.mBannerView != null) {
                    KPLogger.d(BaseUnityBridge.TAG, "BasePlatformBridge | hideBannerAd() | hiding..");
                    BaseUnityBridge.this.mBannerView.close();
                    BaseUnityBridge baseUnityBridge = BaseUnityBridge.this;
                    if (baseUnityBridge.isChildViewExistsInContainer(baseUnityBridge.mBannerView)) {
                        BaseUnityBridge.this.mContainer.removeView(BaseUnityBridge.this.mBannerView);
                    }
                    BaseUnityBridge.this.mBannerView = null;
                }
            }
        });
    }

    public abstract boolean isInitialised();

    public void loadBannerAd(boolean z10, final int i10) {
        this.mAutoShowBanner = z10;
        addContainerIfNeeded();
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f40064a.lambda$loadBannerAd$2(i10);
            }
        });
    }

    protected abstract void loadBannerAd_();

    public void loadInterstitialAd() {
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f40066a.lambda$loadInterstitialAd$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: loadInterstitialAd_, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$loadInterstitialAd$0();

    public void loadRewardedAd() {
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f40062a.lambda$loadRewardedAd$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: loadRewardedAd_, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$loadRewardedAd$1();

    protected void onBannerClosed() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_BANNER_CLOSED, "Banner Close");
        }
    }

    protected void onBannerFailedToLoad(String str) {
        String str2 = this.mGameObject;
        if (str2 != null) {
            UnityPlayer.UnitySendMessage(str2, this.ON_BANNER_FAILED_TO_LOAD, str);
        }
    }

    protected void onBannerFailedToShow(String str) {
        String str2 = this.mGameObject;
        if (str2 != null) {
            UnityPlayer.UnitySendMessage(str2, this.ON_BANNER_FAILED_TO_SHOW, str);
        }
    }

    protected void onBannerImpression() {
        UnityPlayer.UnitySendMessage(this.mGameObject, this.ON_BANNER_IMPRESSION, "");
    }

    protected void onBannerLoaded() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_BANNER_LOADED, "Banner loaded");
        }
    }

    protected void onBannerShown() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_BANNER_SHOWN, "");
        }
    }

    protected void onInterstitialClosed() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_INTERSTITIAL_CLOSED, "Interstitial Closed");
        }
    }

    protected void onInterstitialFailedToLoad(String str) {
        String str2 = this.mGameObject;
        if (str2 != null) {
            UnityPlayer.UnitySendMessage(str2, this.ON_INTERSTITIAL_FAILED_TO_LOAD, str);
        }
    }

    protected void onInterstitialFailedToShow(String str) {
        String str2 = this.mGameObject;
        if (str2 != null) {
            UnityPlayer.UnitySendMessage(str2, this.ON_INTERSTITIAL_FAILED_TO_SHOW, str);
        }
    }

    protected void onInterstitialImpression() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_INTERSTITIAL_IMPRESSION, "");
        }
    }

    protected void onInterstitialLoaded() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_INTERSTITIAL_LOADED, "Interstitial loaded");
        }
    }

    protected void onInterstitialShown() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_INTERSTITIAL_SHOWN, "Interstitial Opened");
        }
    }

    protected void onRewardedClosed() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_REWARDED_CLOSED, "Rewarded Closed");
        }
    }

    protected void onRewardedFailedToLoad(String str) {
        String str2 = this.mGameObject;
        if (str2 != null) {
            UnityPlayer.UnitySendMessage(str2, this.ON_REWARDED_FAILED_TO_LOAD, str);
        }
    }

    protected void onRewardedFailedToShow(String str) {
        String str2 = this.mGameObject;
        if (str2 != null) {
            UnityPlayer.UnitySendMessage(str2, this.ON_REWARDED_FAILED_TO_SHOW, str);
        }
    }

    protected void onRewardedImpression() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_REWARDED_IMPRESSION, "");
        }
    }

    protected void onRewardedLoaded() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_REWARDED_LOADED, "Rewarded loaded");
        }
    }

    protected void onRewardedReceived() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_REWARDED_RECEIVED, IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
        }
    }

    protected void onRewardedShown() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_REWARDED_SHOWN, "Rewarded Opened");
        }
    }

    protected void onSDKInitError(String str) {
        String str2 = this.mGameObject;
        if (str2 != null) {
            UnityPlayer.UnitySendMessage(str2, this.ON_SDK_INIT_ERROR, "Init Error: " + str);
        }
    }

    protected void onSDKInitSuccess() {
        String str = this.mGameObject;
        if (str != null) {
            UnityPlayer.UnitySendMessage(str, this.ON_SDK_INIT_SUCCESS, "Init Success");
        }
    }

    public void printToastLog(final String str) {
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.BaseUnityBridge.4
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(BaseUnityBridge.this.mActivity, str, 0).show();
            }
        });
    }

    public void setBannerPosition(final int i10) {
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.BaseUnityBridge.1
            @Override // java.lang.Runnable
            public void run() {
                BaseUnityBridge baseUnityBridge = BaseUnityBridge.this;
                KPBannerView kPBannerView = baseUnityBridge.mBannerView;
                if (kPBannerView != null) {
                    kPBannerView.setBannerPosition(baseUnityBridge.bannerPositionConverter(i10));
                }
            }
        });
    }

    public void showBannerAd() {
        KPLogger.d(TAG, "showBannerAd");
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.platforms.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f40063a.lambda$showBannerAd$3();
            }
        });
    }

    public void showInterstitial() {
        if (getIsInterstitialLoaded()) {
            this.mInterstitialAd.show();
        }
    }

    public void showRewarded() {
        this.mRewardedAd.show();
    }
}
