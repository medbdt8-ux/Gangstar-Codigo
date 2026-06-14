package com.gameloft.adsmanager;

import com.gameloft.adsmanager.Banner.BaseBannerObject;
import com.gameloft.adsmanager.Incentivized.BaseIncentivizedObject;
import com.gameloft.adsmanager.Interstitial.BaseInterstitialObject;
import com.gameloft.adsmanager.OfferWall.BaseOfferWallObject;

/* JADX INFO: loaded from: classes5.dex */
public interface AdsProviderAPIInterface {
    void OnBannerAvailable(BaseBannerObject baseBannerObject);

    void OnBannerLoadError(int i10, String str);

    void OnConfigurationFailed();

    void OnConfigurationSucceeded();

    void OnImpressionData(String str);

    void OnIncentivizedAvailable(BaseIncentivizedObject baseIncentivizedObject);

    void OnIncentivizedLoadError(int i10, String str);

    void OnInterstitialAvailable(BaseInterstitialObject baseInterstitialObject);

    void OnInterstitialLoadError(int i10, String str);

    void OnOfferWallAvailable(BaseOfferWallObject baseOfferWallObject);

    void OnOfferWallLoadError(int i10, String str);

    void OnPauseGameAudio();

    void OnResumeGameAudio();

    void OnTapjoyCurrencyBalance(String str, int i10);
}
