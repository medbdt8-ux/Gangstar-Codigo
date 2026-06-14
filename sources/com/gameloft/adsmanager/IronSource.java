package com.gameloft.adsmanager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.gameloft.adsmanager.JavaUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayConfiguration;
import com.unity3d.mediation.LevelPlayInitError;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.segment.LevelPlaySegment;
import com.unity3d.services.core.fid.Constants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class IronSource extends BaseAdsProvider {
    final int EXPECTED_ADQUALITY_PARAMS_SIZE;
    final int EXPECTED_CONFIG_SIZE;
    IronSourceBanner bannerObject;
    String bannerSdkLocation;
    volatile boolean enableIronSourceTestMode;
    boolean incentivizedLoading;
    boolean incentivizedObjectCreated;
    String incentivizedSdkLocation;
    boolean interstitialLoading;
    boolean interstitialObjectCreated;
    String interstitialSdkLocation;
    IronSourceIncentivized onScreenIncentivized;
    IronSourceInterstitial onScreenInterstitial;
    volatile boolean wasIronSourceSDKSuccessfullyInitialized;

    class a implements LevelPlayImpressionDataListener {
        a() {
        }

        @Override // com.unity3d.mediation.impression.LevelPlayImpressionDataListener
        public void onImpressionSuccess(@NonNull LevelPlayImpressionData levelPlayImpressionData) {
            JSONObject allData;
            if (levelPlayImpressionData == null || (allData = levelPlayImpressionData.getAllData()) == null) {
                return;
            }
            IronSource.this.OnImpressionData(allData.toString());
        }
    }

    class b implements LevelPlayInitListener {
        b() {
        }

        @Override // com.unity3d.mediation.LevelPlayInitListener
        public void onInitFailed(@NonNull LevelPlayInitError levelPlayInitError) {
            JavaUtils.AdsManagerLogInfo("IronSource.java", "onInitFailed", "OnConfigurationFailed");
            IronSource.this.OnConfigurationFailed();
        }

        @Override // com.unity3d.mediation.LevelPlayInitListener
        public void onInitSuccess(LevelPlayConfiguration levelPlayConfiguration) {
            IronSource.this.wasIronSourceSDKSuccessfullyInitialized = true;
            JavaUtils.AdsManagerLogInfo("IronSource.java", "onInitSuccess", "OnConfigurationSucceeded with AdQuality enable is " + levelPlayConfiguration.isAdQualityEnabled());
            IronSource.this.OnConfigurationSucceeded();
            if (IronSource.this.enableIronSourceTestMode) {
                LevelPlay.launchTestSuite(AdsManager.mainActivity);
            }
        }
    }

    public IronSource(long j10) {
        super(j10);
        this.EXPECTED_CONFIG_SIZE = 8;
        this.EXPECTED_ADQUALITY_PARAMS_SIZE = 4;
        this.enableIronSourceTestMode = false;
        this.wasIronSourceSDKSuccessfullyInitialized = false;
        this.bannerObject = null;
        this.bannerSdkLocation = "";
        this.onScreenInterstitial = null;
        this.interstitialSdkLocation = "";
        this.interstitialLoading = false;
        this.interstitialObjectCreated = false;
        this.onScreenIncentivized = null;
        this.incentivizedSdkLocation = "";
        this.incentivizedLoading = false;
        this.incentivizedObjectCreated = false;
    }

    public void Configure(String str, String str2, String[] strArr, String[] strArr2, String[] strArr3, int[] iArr, String[] strArr4, String[] strArr5, String[] strArr6) {
        Exception e10;
        if (AdsManager.mainActivity == null || AdsManager.parentViewGroup == null) {
            JavaUtils.AdsManagerLogError("IronSource.java", "Configure", "MainActivity or ParentViewGroup is null");
            OnConfigurationFailed();
            return;
        }
        if (iArr == null || iArr.length != 8) {
            JavaUtils.AdsManagerLogError("IronSource.java", "Configure", "Invalid configurationInfo");
            OnConfigurationFailed();
            return;
        }
        if (str == null || str.length() == 0) {
            JavaUtils.AdsManagerLogError("IronSource.java", "Configure", "Invalid appID");
            OnConfigurationFailed();
            return;
        }
        if (strArr6 == null || strArr6.length != 4) {
            JavaUtils.AdsManagerLogError("IronSource.java", "Configure", "Invalid adQuality params");
            OnConfigurationFailed();
            return;
        }
        if (strArr6[0].equals("")) {
            JavaUtils.AdsManagerLogError("IronSource.java", "Configure", "IronSource sdk cannot be initialized because the AdQuality sdk key is missing");
            OnConfigurationFailed();
            return;
        }
        boolean z10 = iArr[0] == 1;
        boolean z11 = iArr[1] == 1;
        boolean z12 = iArr[2] == 1;
        boolean z13 = iArr[3] == 1;
        boolean z14 = iArr[4] == 1;
        boolean z15 = iArr[5] == 1;
        this.enableIronSourceTestMode = iArr[6] == 1;
        boolean z16 = iArr[7] == 1;
        JavaUtils.PlacementState placementState = new JavaUtils.PlacementState(strArr);
        JavaUtils.PlacementState placementState2 = new JavaUtils.PlacementState(strArr3);
        boolean z17 = z15;
        JavaUtils.PlacementState placementState3 = new JavaUtils.PlacementState(strArr2);
        this.bannerSdkLocation = placementState.PopValidPlacement();
        this.interstitialSdkLocation = placementState2.PopValidPlacement();
        this.incentivizedSdkLocation = placementState3.PopValidPlacement();
        if (strArr5 != null && strArr5.length >= 2) {
            if (!strArr5[0].equals("")) {
                this.incentivizedSdkLocation = strArr5[0];
            }
            if (!strArr5[1].equals("")) {
                this.interstitialSdkLocation = strArr5[1];
            }
        }
        JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "Using incentivizedSdkLocation: (" + this.incentivizedSdkLocation + ")");
        JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "Using interstitialSdkLocation: (" + this.interstitialSdkLocation + ")");
        if (z16) {
            try {
                JavaUtils.AdsManagerLogWarning("IronSource.java", "Configure", "ADMOB TEST MODE ENABLED!");
                try {
                    int i10 = RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED;
                    Object objNewInstance = RequestConfiguration.Builder.class.newInstance();
                    objNewInstance.getClass().getMethod("setTestDeviceIds", List.class).invoke(objNewInstance, GetTestDevices());
                    MobileAds.class.getMethod("setRequestConfiguration", RequestConfiguration.class).invoke(null, objNewInstance.getClass().getMethod("build", null).invoke(objNewInstance, null));
                } catch (Exception e11) {
                    e11.printStackTrace();
                    System.out.println(e11.getLocalizedMessage());
                }
            } catch (Exception e12) {
                e10 = e12;
                JavaUtils.LogException("IronSource.java", "Configure", e10);
                OnConfigurationFailed();
                JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "OnConfigurationFailed");
                return;
            }
        }
        if (z12) {
            JavaUtils.AdsManagerLogWarning("IronSource.java", "Configure", "VERBOSE LOGS ENABLED!");
            try {
                PAGConfig.class.getMethod("debugLog", Boolean.TYPE).invoke(null, Boolean.TRUE);
            } catch (Exception e13) {
                e13.printStackTrace();
                System.out.println(e13.getLocalizedMessage());
            }
            try {
                String str3 = AppLovinSdk.VERSION;
                AppLovinSdkSettings.class.getMethod("setVerboseLogging", Boolean.TYPE).invoke(AppLovinSdk.class.getMethod("getSettings", null).invoke(AppLovinSdk.class.getMethod(Constants.GET_INSTANCE, Context.class).invoke(null, AdsManager.mainActivity), null), Boolean.TRUE);
            } catch (Exception e14) {
                e14.printStackTrace();
                System.out.println(e14.getLocalizedMessage());
            }
            try {
                InneractiveAdManager.class.getMethod("setLogLevel", Integer.TYPE).invoke(null, 2);
            } catch (Exception e15) {
                e15.printStackTrace();
                System.out.println(e15.getLocalizedMessage());
            }
            LevelPlay.setAdaptersDebug(true);
            LevelPlay.validateIntegration(AdsManager.mainActivity);
        }
        if (strArr4 != null && strArr4.length > 0) {
            for (String str4 : strArr4) {
                LevelPlaySegment levelPlaySegment = new LevelPlaySegment();
                levelPlaySegment.setSegmentName(str4);
                LevelPlay.setSegment(levelPlaySegment);
                JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "Using dynamic tag: (" + str4 + ")");
            }
        }
        if (!z10) {
            LevelPlay.setMetaData(com.ironsource.mediationsdk.metadata.a.f38141c, "true");
            LevelPlaySegment levelPlaySegment2 = new LevelPlaySegment();
            levelPlaySegment2.setSegmentName("optout");
            LevelPlay.setSegment(levelPlaySegment2);
            JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "Using the optout segment");
        }
        if (z11) {
            LevelPlaySegment levelPlaySegment3 = new LevelPlaySegment();
            levelPlaySegment3.setSegmentName("fanrestricted");
            LevelPlay.setSegment(levelPlaySegment3);
            JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "Using the fanrestricted segment");
        }
        boolean z18 = z12;
        boolean z19 = z10;
        if (z13) {
            JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "User set as COPPA");
            LevelPlay.setMetaData("Pangle_COPPA", "1");
            if (z14) {
                JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "Will enable Coppa Regulation for this COPPA user");
                LevelPlay.setMetaData("AdMob_TFCD", "true");
                LevelPlay.setMetaData("AdMob_TFUA", "true");
                if (z17) {
                    JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "AdMob_MaxContentRating MAX_AD_CONTENT_RATING_G");
                    LevelPlay.setMetaData("AdMob_MaxContentRating", "MAX_AD_CONTENT_RATING_G");
                } else {
                    JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "AdMob_MaxContentRating MAX_AD_CONTENT_RATING_PG");
                    LevelPlay.setMetaData("AdMob_MaxContentRating", "MAX_AD_CONTENT_RATING_PG");
                }
                LevelPlay.setMetaData("AppLovin_AgeRestrictedUser", "true");
                LevelPlay.setMetaData(com.ironsource.mediationsdk.metadata.a.f38141c, "true");
                LevelPlay.setMetaData(com.ironsource.mediationsdk.metadata.a.f38140b, "true");
                LevelPlay.setMetaData("UnityAds_coppa", "true");
                LevelPlay.setMetaData("Vungle_coppa", "true");
                LevelPlay.setMetaData("HyprMX_ageRestricted", "true");
                LevelPlay.setMetaData("DT_IsChild", "true");
                LevelPlay.setMetaData("Mintegral_COPPA", "true");
                LevelPlay.setMetaData("Moloco_COPPA", "true");
                LevelPlay.setMetaData("BidMachine_COPPA", "true");
            }
        } else {
            try {
                JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "User set as non COPPA");
                LevelPlay.setMetaData("Pangle_COPPA", "0");
                if (z14) {
                    JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "Will enable Coppa Regulation for this non COPPA user");
                    LevelPlay.setMetaData("AdMob_TFCD", TJAdUnitConstants.String.FALSE);
                    LevelPlay.setMetaData("AdMob_TFUA", TJAdUnitConstants.String.FALSE);
                    if (z17) {
                        JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "AdMob_MaxContentRating MAX_AD_CONTENT_RATING_G");
                        LevelPlay.setMetaData("AdMob_MaxContentRating", "MAX_AD_CONTENT_RATING_G");
                    } else {
                        JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "AdMob_MaxContentRating MAX_AD_CONTENT_RATING_MA");
                        LevelPlay.setMetaData("AdMob_MaxContentRating", "MAX_AD_CONTENT_RATING_MA");
                    }
                    LevelPlay.setMetaData("AppLovin_AgeRestrictedUser", TJAdUnitConstants.String.FALSE);
                    if (z17) {
                        LevelPlay.setMetaData(com.ironsource.mediationsdk.metadata.a.f38141c, "true");
                    }
                    LevelPlay.setMetaData(com.ironsource.mediationsdk.metadata.a.f38140b, TJAdUnitConstants.String.FALSE);
                    LevelPlay.setMetaData("UnityAds_coppa", TJAdUnitConstants.String.FALSE);
                    LevelPlay.setMetaData("Vungle_coppa", TJAdUnitConstants.String.FALSE);
                    LevelPlay.setMetaData("HyprMX_ageRestricted", TJAdUnitConstants.String.FALSE);
                    LevelPlay.setMetaData("Mintegral_COPPA", TJAdUnitConstants.String.FALSE);
                    LevelPlay.setMetaData("Moloco_COPPA", TJAdUnitConstants.String.FALSE);
                    LevelPlay.setMetaData("BidMachine_COPPA", TJAdUnitConstants.String.FALSE);
                }
            } catch (Exception e16) {
                e10 = e16;
                JavaUtils.LogException("IronSource.java", "Configure", e10);
                OnConfigurationFailed();
                JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "OnConfigurationFailed");
                return;
            }
        }
        LevelPlay.addImpressionDataListener(new a());
        LevelPlay.setConsent(z19);
        JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "User consent set= (" + z19 + ")");
        JavaUtils.AdsManagerLogInfo("IronSource.java", "Configure", "ApplicationID=(" + str + "), CustomID=(" + str2 + "), User consent set= (" + z19 + ")");
        if (this.enableIronSourceTestMode) {
            LevelPlay.setMetaData(com.ironsource.mediationsdk.metadata.a.f38144f, com.ironsource.mediationsdk.metadata.a.f38148j);
        }
        LevelPlay.init(AdsManager.mainActivity, new LevelPlayInitRequest.Builder(str).withUserId(str2).build(), new b());
        String str5 = strArr6[0];
        String str6 = strArr6[1];
        String str7 = strArr6[2];
        strArr6[3].equals("yes");
        ISAdQualityConfig.Builder builder = new ISAdQualityConfig.Builder();
        builder.setUserId(str6);
        if (z18) {
            builder.setLogLevel(ISAdQualityLogLevel.VERBOSE);
        }
        IronSourceAdQuality.getInstance().initialize(AdsManager.mainActivity, str5, builder.build());
    }

    @Override // com.gameloft.adsmanager.BaseAdsProvider, com.gameloft.adsmanager.AdsProviderInterface
    public void RequestBanner() {
        synchronized (this) {
            try {
                if (!this.bannerSdkLocation.isEmpty() && this.bannerObject == null) {
                    this.bannerObject = new IronSourceBanner(this, this.bannerSdkLocation);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.gameloft.adsmanager.BaseAdsProvider, com.gameloft.adsmanager.AdsProviderInterface
    public void RequestIncentivized() {
        synchronized (this) {
            try {
                if (!this.incentivizedSdkLocation.isEmpty() && !this.incentivizedLoading && !this.incentivizedObjectCreated) {
                    this.incentivizedLoading = true;
                    this.onScreenIncentivized = new IronSourceIncentivized(this, this.incentivizedSdkLocation);
                    JavaUtils.AdsManagerLogInfo("IronSource.java", "Load incentivized called : ", this.incentivizedSdkLocation);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.gameloft.adsmanager.BaseAdsProvider, com.gameloft.adsmanager.AdsProviderInterface
    public void RequestInterstitial() {
        synchronized (this) {
            try {
                if (!this.interstitialSdkLocation.isEmpty() && !this.interstitialLoading && !this.interstitialObjectCreated) {
                    this.interstitialLoading = true;
                    this.onScreenInterstitial = new IronSourceInterstitial(this, this.interstitialSdkLocation);
                    JavaUtils.AdsManagerLogInfo("IronSource.java", "Load interstitial called : ", this.interstitialSdkLocation);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.gameloft.adsmanager.BaseAdsProvider, com.gameloft.adsmanager.AdsProviderInterface
    public void RequestOfferWall() {
    }

    public void ResetIncentivized() {
        synchronized (this) {
            this.incentivizedObjectCreated = false;
            this.incentivizedLoading = false;
            this.onScreenIncentivized = null;
        }
    }

    public void ResetInterstitial() {
        synchronized (this) {
            this.interstitialObjectCreated = false;
            this.interstitialLoading = false;
            this.onScreenInterstitial = null;
        }
    }
}
