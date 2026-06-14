package com.ironsource.adapters.hyprmx;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import com.hyprmx.android.sdk.banner.HyprMXBannerSize;
import com.hyprmx.android.sdk.banner.HyprMXBannerView;
import com.hyprmx.android.sdk.consent.ConsentStatus;
import com.hyprmx.android.sdk.core.HyprMX;
import com.hyprmx.android.sdk.core.HyprMXIf;
import com.hyprmx.android.sdk.core.InitResult;
import com.hyprmx.android.sdk.placement.HyprMXLoadAdListener;
import com.hyprmx.android.sdk.placement.Placement;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlay;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HyprMXAdapter extends AbstractAdapter implements INetworkInitCallbackListener {
    private static final String GitHash = "9f697d2";
    private static final String META_DATA_HYPRMX_AGE_RESTRICTION_KEY = "HyprMX_ageRestricted";
    private static final String VERSION = "5.0.0";
    private final String KEY_DISTRIBUTOR_ID;
    private final String KEY_PROPERTY_ID;
    private final String MEDIATION_SERVICE_NAME;
    String mInterstitialPropertyId;
    protected ConcurrentHashMap<String, HyprMXBannerView> mPropertyIdToBannerAdView;
    protected ConcurrentHashMap<String, ISBannerSize> mPropertyIdToBannerSize;
    protected ConcurrentHashMap<String, BannerSmashListener> mPropertyIdToBannerSmashListener;
    protected ConcurrentHashMap<String, InterstitialSmashListener> mPropertyIdToInterstitialSmashListener;
    protected ConcurrentHashMap<String, Placement> mPropertyIdToRewardedVideoAd;
    protected ConcurrentHashMap<String, RewardedVideoSmashListener> mPropertyIdToRewardedVideoSmashListener;
    protected CopyOnWriteArraySet<String> mRewardedVideoPropertiesForInitCallbacks;
    protected String mRewardedVideoPropertyId;
    private static EInitState mInitState = EInitState.NOT_INIT;
    private static AtomicBoolean mInitCalled = new AtomicBoolean(false);
    private static final HyprMXAdHolder<Placement> mRewardedVideoAds = new HyprMXAdHolder<>();
    private static final HyprMXAdHolder<Placement> mInterstitialAds = new HyprMXAdHolder<>();
    private static HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    /* JADX INFO: renamed from: com.ironsource.adapters.hyprmx.HyprMXAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState;

        static {
            int[] iArr = new int[EInitState.values().length];
            $SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState = iArr;
            try {
                iArr[EInitState.NOT_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState[EInitState.INIT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState[EInitState.INIT_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState[EInitState.INIT_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private enum EInitState {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_SUCCESS,
        INIT_FAIL
    }

    private HyprMXAdapter(String str) {
        super(str);
        this.KEY_PROPERTY_ID = "propertyId";
        this.KEY_DISTRIBUTOR_ID = "distributorId";
        this.MEDIATION_SERVICE_NAME = "ironsource";
        this.mInterstitialPropertyId = null;
        this.mPropertyIdToRewardedVideoSmashListener = new ConcurrentHashMap<>();
        this.mPropertyIdToRewardedVideoAd = new ConcurrentHashMap<>();
        this.mRewardedVideoPropertiesForInitCallbacks = new CopyOnWriteArraySet<>();
        this.mPropertyIdToInterstitialSmashListener = new ConcurrentHashMap<>();
        this.mPropertyIdToBannerSmashListener = new ConcurrentHashMap<>();
        this.mPropertyIdToBannerAdView = new ConcurrentHashMap<>();
        this.mPropertyIdToBannerSize = new ConcurrentHashMap<>();
    }

    private void collectBiddingData(BiddingDataCallback biddingDataCallback) {
        if (mInitState != EInitState.INIT_SUCCESS) {
            IronLog.INTERNAL.verbose("returning null as token since init is not successful");
            biddingDataCallback.onFailure("returning null as token since init is not successful - HyprMX");
            return;
        }
        String strSessionToken = HyprMX.INSTANCE.sessionToken();
        if (strSessionToken == null || strSessionToken.isEmpty()) {
            IronLog.INTERNAL.verbose("failed to receive token - returned null/empty token");
            biddingDataCallback.onFailure("failed to receive token - returned null/empty token - HyprMX");
            return;
        }
        IronLog.ADAPTER_API.verbose("token = " + strSessionToken);
        Map<String, Object> map = new HashMap<>();
        map.put("token", strSessionToken);
        biddingDataCallback.onSuccess(map);
    }

    public static String getAdapterSDKVersion() {
        return "6.4.3";
    }

    private HyprMXBannerSize getBannerSize(ISBannerSize iSBannerSize) {
        String description = iSBannerSize.getDescription();
        description.hashCode();
        switch (description) {
            case "RECTANGLE":
                return HyprMXBannerSize.HyprMXAdSizeMediumRectangle.INSTANCE;
            case "SMART":
                return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? HyprMXBannerSize.HyprMXAdSizeLeaderboard.INSTANCE : HyprMXBannerSize.HyprMXAdSizeBanner.INSTANCE;
            case "BANNER":
                return HyprMXBannerSize.HyprMXAdSizeBanner.INSTANCE;
            default:
                return null;
        }
    }

    private String getHyprMxAdapterVersion() {
        IronLog.INTERNAL.verbose("adapterVersion = 5.0.0");
        return "5.0.0";
    }

    public static IntegrationData getIntegrationData(Context context) {
        return new IntegrationData("HyprMX", "5.0.0");
    }

    private String getInterstitialPropertyId() {
        return this.mInterstitialPropertyId;
    }

    private String getMediationSDKVersion() {
        String sdkVersion = LevelPlay.getSdkVersion();
        IronLog.INTERNAL.verbose("mediationVersion = " + sdkVersion);
        return sdkVersion;
    }

    private String getRewardedPropertyId() {
        return this.mRewardedVideoPropertyId;
    }

    private void initBannersInternal(JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        String strOptString = jSONObject.optString("distributorId");
        String strOptString2 = jSONObject.optString("propertyId");
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("null distributorId");
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("missing credentials - distributorId", "Banner"));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error("null propertyId");
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("missing credentials - propertyId", "Banner"));
            return;
        }
        IronLog.ADAPTER_API.verbose("propertyId = " + strOptString2);
        int i10 = AnonymousClass1.$SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState[mInitState.ordinal()];
        if (i10 == 1 || i10 == 2) {
            initSDK(strOptString);
        } else if (i10 == 3) {
            bannerSmashListener.onBannerInitSuccess();
        } else {
            if (i10 != 4) {
                return;
            }
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("HyprMX SDK failed to initiate", "Banner"));
        }
    }

    private void initSDK(String str) {
        IronLog ironLog = IronLog.ADAPTER_API;
        ironLog.verbose();
        if (mInitState == EInitState.NOT_INIT || mInitState == EInitState.INIT_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (mInitCalled.compareAndSet(false, true)) {
            ironLog.verbose("initializing sdk with distributorId=" + str);
            HyprMXLog.enableDebugLogs(isAdaptersDebugEnabled());
            setInitState(EInitState.INIT_IN_PROGRESS);
            HyprMX hyprMX = HyprMX.INSTANCE;
            hyprMX.setMediationProvider("ironsource", getMediationSDKVersion(), getHyprMxAdapterVersion());
            hyprMX.initialize(ContextProvider.getInstance().getApplicationContext(), str, new HyprMXIf.HyprMXInitializationListener() { // from class: com.ironsource.adapters.hyprmx.b
                @Override // com.hyprmx.android.sdk.core.HyprMXIf.HyprMXInitializationListener
                public final void onInitialized(InitResult initResult) {
                    this.f36396a.lambda$initSDK$5(initResult);
                }
            });
        }
    }

    private boolean isBannerSizeSupported(ISBannerSize iSBannerSize) {
        if (iSBannerSize == null) {
            IronLog.INTERNAL.error("bannerSize is null");
            return false;
        }
        String description = iSBannerSize.getDescription();
        description.hashCode();
        switch (description) {
        }
        return false;
    }

    private boolean isInterstitialPropertyIdExist(String str) {
        Iterator<HyprMXAdapter> it = mInterstitialAds.getAdapters().iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getInterstitialPropertyId())) {
                return true;
            }
        }
        return false;
    }

    private boolean isRewardedPropertyIdExist(String str) {
        Iterator<HyprMXAdapter> it = mRewardedVideoAds.getAdapters().iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getRewardedPropertyId())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$destroyBanner$4(String str) {
        HyprMXBannerView hyprMXBannerView = this.mPropertyIdToBannerAdView.get(str);
        if (hyprMXBannerView != null) {
            hyprMXBannerView.destroy();
            this.mPropertyIdToBannerAdView.remove(str);
            this.mPropertyIdToBannerSmashListener.remove(str);
            this.mPropertyIdToBannerSize.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSDK$5(InitResult initResult) {
        if (initResult.isSuccess()) {
            IronLog.ADAPTER_CALLBACK.verbose();
            setInitState(EInitState.INIT_SUCCESS);
            Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
            while (it.hasNext()) {
                it.next().onNetworkInitCallbackSuccess();
            }
            initCallbackListeners.clear();
            return;
        }
        IronLog.ADAPTER_CALLBACK.verbose();
        setInitState(EInitState.INIT_FAIL);
        Iterator<INetworkInitCallbackListener> it2 = initCallbackListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onNetworkInitCallbackFailed("HyprMX SDK failed to initiate");
        }
        initCallbackListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadBannerInternal$2(String str, ISBannerSize iSBannerSize, BannerSmashListener bannerSmashListener, HyprMXBannerView hyprMXBannerView, boolean z10) {
        if (!z10) {
            bannerSmashListener.onBannerAdLoadFailed(new IronSourceError(606, "Ad is not available"));
            return;
        }
        ISBannerSize iSBannerSize2 = this.mPropertyIdToBannerSize.get(str);
        if (iSBannerSize2 == null || iSBannerSize == null) {
            IronLog.INTERNAL.error("banner size is null");
        } else {
            bannerSmashListener.onBannerAdLoaded(hyprMXBannerView, getBannerLayoutParams(iSBannerSize2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadBannerInternal$3(final ISBannerSize iSBannerSize, final BannerSmashListener bannerSmashListener, final String str, String str2) {
        if (!isBannerSizeSupported(iSBannerSize)) {
            IronLog.INTERNAL.error("loadBanner - size not supported, size = " + iSBannerSize.getDescription());
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getProviderName()));
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("creating HyprMXBannerView");
        HyprMXBannerSize bannerSize = getBannerSize(iSBannerSize);
        final HyprMXBannerView hyprMXBannerView = new HyprMXBannerView(ContextProvider.getInstance().getApplicationContext(), null);
        hyprMXBannerView.setPlacementName(str);
        hyprMXBannerView.setAdSize(bannerSize);
        hyprMXBannerView.setListener(new HyprMxBannerListener(bannerSmashListener, str));
        this.mPropertyIdToBannerAdView.put(str, hyprMXBannerView);
        ironLog.verbose("loadAd");
        HyprMXLoadAdListener hyprMXLoadAdListener = new HyprMXLoadAdListener() { // from class: com.ironsource.adapters.hyprmx.c
            @Override // com.hyprmx.android.sdk.placement.HyprMXLoadAdListener
            public final void onAdLoaded(boolean z10) {
                this.f36397a.lambda$loadBannerInternal$2(str, iSBannerSize, bannerSmashListener, hyprMXBannerView, z10);
            }
        };
        if (str2 == null) {
            hyprMXBannerView.loadAd(hyprMXLoadAdListener);
        } else {
            hyprMXBannerView.loadAd(str2, hyprMXLoadAdListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadInterstitialInternal$1(InterstitialSmashListener interstitialSmashListener, boolean z10) {
        if (z10) {
            interstitialSmashListener.onInterstitialAdReady();
        } else {
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Interstitial onAdNotAvailable"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadRewardedVideoInternal$0(RewardedVideoSmashListener rewardedVideoSmashListener, boolean z10) {
        if (z10) {
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(true);
        } else {
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            rewardedVideoSmashListener.onRewardedVideoLoadFailed(ErrorBuilder.buildLoadFailedError("Rewarded Video onAdNotAvailable"));
        }
    }

    private void loadBannerInternal(JSONObject jSONObject, final ISBannerSize iSBannerSize, final String str, final BannerSmashListener bannerSmashListener) {
        final String strOptString = jSONObject.optString("propertyId");
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("null propertyId");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("Banner", getProviderName(), "null propertyId"));
            return;
        }
        if (iSBannerSize == null) {
            IronLog.INTERNAL.error("banner size is null");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("Banner", getProviderName(), "banner size is null"));
            return;
        }
        if (!isBannerSizeSupported(iSBannerSize)) {
            IronLog.INTERNAL.error("loadBanner - size not supported, size = " + iSBannerSize.getDescription());
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getProviderName()));
            return;
        }
        IronLog.ADAPTER_API.verbose("propertyId = " + strOptString);
        this.mPropertyIdToBannerSize.put(strOptString, iSBannerSize);
        this.mPropertyIdToBannerSmashListener.put(strOptString, bannerSmashListener);
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.hyprmx.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f36404a.lambda$loadBannerInternal$3(iSBannerSize, bannerSmashListener, strOptString, str);
            }
        });
    }

    private void loadInterstitialInternal(String str, String str2, final InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.verbose("propertyId = " + str);
        if (isInterstitialPropertyIdExist(str)) {
            String str3 = "HyprMX can't load multiple interstitial ads for the same propertyId - " + str + ", skipping load attempt since there is a loaded interstitial ad for this propertyId";
            IronLog.INTERNAL.info(str3);
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError(str3));
            return;
        }
        this.mInterstitialPropertyId = str;
        Placement placement = HyprMX.INSTANCE.getPlacement(str);
        HyprMXAdHolder<Placement> hyprMXAdHolder = mInterstitialAds;
        hyprMXAdHolder.storeAd(this, placement);
        HyprMXLoadAdListener hyprMXLoadAdListener = new HyprMXLoadAdListener() { // from class: com.ironsource.adapters.hyprmx.f
            @Override // com.hyprmx.android.sdk.placement.HyprMXLoadAdListener
            public final void onAdLoaded(boolean z10) {
                HyprMXAdapter.lambda$loadInterstitialInternal$1(interstitialSmashListener, z10);
            }
        };
        if (str2 == null) {
            placement.loadAd(hyprMXLoadAdListener);
        } else {
            placement.loadAd(str2, hyprMXLoadAdListener);
        }
        this.mInterstitialPropertyId = str;
        hyprMXAdHolder.storeAd(this, placement);
    }

    private void setAgeRestrictionValue(boolean z10) {
        IronLog.ADAPTER_API.verbose("ageRestricted = " + z10);
        HyprMX.INSTANCE.setAgeRestrictedUser(z10);
    }

    private void setInitState(EInitState eInitState) {
        IronLog.INTERNAL.verbose(":init state changed from " + mInitState + " to " + eInitState + ")");
        mInitState = eInitState;
    }

    public static HyprMXAdapter startAdapter(String str) {
        return new HyprMXAdapter(str);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void collectBannerBiddingData(JSONObject jSONObject, JSONObject jSONObject2, @NonNull BiddingDataCallback biddingDataCallback) {
        collectBiddingData(biddingDataCallback);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void collectInterstitialBiddingData(JSONObject jSONObject, JSONObject jSONObject2, @NonNull BiddingDataCallback biddingDataCallback) {
        collectBiddingData(biddingDataCallback);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void collectRewardedVideoBiddingData(JSONObject jSONObject, JSONObject jSONObject2, @NonNull BiddingDataCallback biddingDataCallback) {
        collectBiddingData(biddingDataCallback);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void destroyBanner(JSONObject jSONObject) {
        final String strOptString = jSONObject.optString("propertyId");
        IronLog.ADAPTER_API.verbose("propertyId = " + strOptString);
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.hyprmx.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f36402a.lambda$destroyBanner$4(strOptString);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void destroyInterstitialAd(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("propertyId") : "";
        IronLog.ADAPTER_API.verbose("Dispose interstitial ad of " + getProviderName() + ", propertyId = " + strOptString);
        mInterstitialAds.removeAd(this);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void destroyRewardedVideoAd(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("propertyId") : "";
        IronLog.ADAPTER_API.verbose("Dispose rewarded video ad of " + getProviderName() + ", propertyId = " + strOptString);
        mRewardedVideoAds.removeAd(this);
    }

    protected FrameLayout.LayoutParams getBannerLayoutParams(ISBannerSize iSBannerSize) {
        FrameLayout.LayoutParams layoutParams;
        Context applicationContext;
        layoutParams = new FrameLayout.LayoutParams(0, 0);
        applicationContext = ContextProvider.getInstance().getApplicationContext();
        String description = iSBannerSize.getDescription();
        description.hashCode();
        switch (description) {
            case "RECTANGLE":
                layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(applicationContext, 300), AdapterUtils.dpToPixels(applicationContext, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
                break;
            case "SMART":
                if (!AdapterUtils.isLargeScreen(applicationContext)) {
                    layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(applicationContext, 320), AdapterUtils.dpToPixels(applicationContext, 50));
                    break;
                } else {
                    layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(applicationContext, JavaUtils.Constants.TABLET_WIDTH_DP), AdapterUtils.dpToPixels(applicationContext, 90));
                    break;
                }
                break;
            case "BANNER":
                layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(applicationContext, 320), AdapterUtils.dpToPixels(applicationContext, 50));
                break;
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return getAdapterSDKVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        return "5.0.0";
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void initAndLoadRewardedVideo(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        String strOptString = jSONObject.optString("distributorId");
        String strOptString2 = jSONObject.optString("propertyId");
        if (TextUtils.isEmpty(strOptString)) {
            ironLog.error("null distributorId");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            ironLog.error("null propertyId");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        this.mPropertyIdToRewardedVideoSmashListener.put(strOptString2, rewardedVideoSmashListener);
        int i10 = AnonymousClass1.$SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState[mInitState.ordinal()];
        if (i10 == 1 || i10 == 2) {
            initSDK(strOptString);
        } else if (i10 == 3) {
            loadRewardedVideoInternal(strOptString2, null, rewardedVideoSmashListener);
        } else {
            if (i10 != 4) {
                return;
            }
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void initBannerForBidding(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.verbose();
        initBannersInternal(jSONObject, bannerSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void initBanners(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.verbose();
        initBannersInternal(jSONObject, bannerSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitial(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.verbose();
        initInterstitialInternal(jSONObject, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitialForBidding(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.verbose();
        initInterstitialInternal(jSONObject, interstitialSmashListener);
    }

    public void initInterstitialInternal(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String strOptString = jSONObject.optString("distributorId");
        String strOptString2 = jSONObject.optString("propertyId");
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("null distributorId");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("missing credentials - distributorId", "Interstitial"));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error("null propertyId");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("missing credentials - propertyId", "Interstitial"));
            return;
        }
        this.mPropertyIdToInterstitialSmashListener.put(strOptString2, interstitialSmashListener);
        int i10 = AnonymousClass1.$SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState[mInitState.ordinal()];
        if (i10 == 1 || i10 == 2) {
            initSDK(strOptString);
        } else if (i10 == 3) {
            interstitialSmashListener.onInterstitialInitSuccess();
        } else {
            if (i10 != 4) {
                return;
            }
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("HyprMX SDK failed to initiate", "Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void initRewardedVideoWithCallback(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        String strOptString = jSONObject.optString("distributorId");
        String strOptString2 = jSONObject.optString("propertyId");
        if (TextUtils.isEmpty(strOptString)) {
            ironLog.error("null distributorId");
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("missing credentials - distributorId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            ironLog.error("null propertyId");
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("missing credentials - propertyId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        this.mPropertyIdToRewardedVideoSmashListener.put(strOptString2, rewardedVideoSmashListener);
        this.mRewardedVideoPropertiesForInitCallbacks.add(strOptString2);
        int i10 = AnonymousClass1.$SwitchMap$com$ironsource$adapters$hyprmx$HyprMXAdapter$EInitState[mInitState.ordinal()];
        if (i10 == 1 || i10 == 2) {
            initSDK(strOptString);
        } else if (i10 == 3) {
            rewardedVideoSmashListener.onRewardedVideoInitSuccess();
        } else {
            if (i10 != 4) {
                return;
            }
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("HyprMX SDK failed to initiate", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public boolean isInterstitialReady(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("propertyId");
        Placement placementRetrieveAd = mInterstitialAds.retrieveAd(this);
        return placementRetrieveAd != null && placementRetrieveAd.isAdAvailable() && isInterstitialPropertyIdExist(strOptString);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("propertyId");
        Placement placementRetrieveAd = mRewardedVideoAds.retrieveAd(this);
        return placementRetrieveAd != null && placementRetrieveAd.isAdAvailable() && isRewardedPropertyIdExist(strOptString);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public boolean isUsingActivityBeforeImpression(@NotNull LevelPlay.AdFormat adFormat) {
        return false;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void loadBanner(JSONObject jSONObject, JSONObject jSONObject2, ISBannerSize iSBannerSize, BannerSmashListener bannerSmashListener) {
        loadBannerInternal(jSONObject, iSBannerSize, null, bannerSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(JSONObject jSONObject, JSONObject jSONObject2, String str, ISBannerSize iSBannerSize, BannerSmashListener bannerSmashListener) {
        loadBannerInternal(jSONObject, iSBannerSize, str, bannerSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitial(JSONObject jSONObject, JSONObject jSONObject2, InterstitialSmashListener interstitialSmashListener) {
        loadInterstitialInternal(jSONObject.optString("propertyId"), null, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitialForBidding(JSONObject jSONObject, JSONObject jSONObject2, String str, InterstitialSmashListener interstitialSmashListener) {
        loadInterstitialInternal(jSONObject.optString("propertyId"), str, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void loadRewardedVideo(JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        loadRewardedVideoInternal(jSONObject.optString("propertyId"), null, rewardedVideoSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void loadRewardedVideoForBidding(JSONObject jSONObject, JSONObject jSONObject2, String str, RewardedVideoSmashListener rewardedVideoSmashListener) {
        loadRewardedVideoInternal(jSONObject.optString("propertyId"), str, rewardedVideoSmashListener);
    }

    public void loadRewardedVideoInternal(String str, String str2, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.verbose("propertyId = " + str);
        if (isRewardedPropertyIdExist(str)) {
            String str3 = "HyprMX can't load multiple rewarded video ads for the same propertyId - " + str + ", skipping load attempt since there is a loaded rewarded video ad for this propertyId";
            IronLog.INTERNAL.info(str3);
            rewardedVideoSmashListener.onRewardedVideoLoadFailed(ErrorBuilder.buildLoadFailedError(str3));
            return;
        }
        Placement placement = HyprMX.INSTANCE.getPlacement(str);
        this.mPropertyIdToRewardedVideoAd.put(str, placement);
        HyprMXLoadAdListener hyprMXLoadAdListener = new HyprMXLoadAdListener() { // from class: com.ironsource.adapters.hyprmx.a
            @Override // com.hyprmx.android.sdk.placement.HyprMXLoadAdListener
            public final void onAdLoaded(boolean z10) {
                HyprMXAdapter.lambda$loadRewardedVideoInternal$0(rewardedVideoSmashListener, z10);
            }
        };
        if (str2 == null) {
            placement.loadAd(hyprMXLoadAdListener);
        } else {
            placement.loadAd(str2, hyprMXLoadAdListener);
        }
        this.mRewardedVideoPropertyId = str;
        mRewardedVideoAds.storeAd(this, placement);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void onBannerViewBound(@NotNull JSONObject jSONObject) {
        String strOptString = jSONObject.optString("propertyId");
        IronLog.ADAPTER_API.verbose("propertyId = " + strOptString);
        BannerSmashListener bannerSmashListener = this.mPropertyIdToBannerSmashListener.get(strOptString);
        if (bannerSmashListener == null) {
            IronLog.INTERNAL.verbose("listener is null");
        } else {
            bannerSmashListener.onBannerAdShown();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(String str) {
        for (String str2 : this.mPropertyIdToRewardedVideoSmashListener.keySet()) {
            RewardedVideoSmashListener rewardedVideoSmashListener = this.mPropertyIdToRewardedVideoSmashListener.get(str2);
            if (this.mRewardedVideoPropertiesForInitCallbacks.contains(str2)) {
                rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError(str, IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        }
        Iterator<InterstitialSmashListener> it = this.mPropertyIdToInterstitialSmashListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(str, "Interstitial"));
        }
        Iterator<BannerSmashListener> it2 = this.mPropertyIdToBannerSmashListener.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitFailed(ErrorBuilder.buildInitFailedError(str, "Banner"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        for (String str : this.mPropertyIdToRewardedVideoSmashListener.keySet()) {
            RewardedVideoSmashListener rewardedVideoSmashListener = this.mPropertyIdToRewardedVideoSmashListener.get(str);
            if (this.mRewardedVideoPropertiesForInitCallbacks.contains(str)) {
                rewardedVideoSmashListener.onRewardedVideoInitSuccess();
            } else {
                loadRewardedVideoInternal(str, null, rewardedVideoSmashListener);
            }
        }
        Iterator<InterstitialSmashListener> it = this.mPropertyIdToInterstitialSmashListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitSuccess();
        }
        Iterator<BannerSmashListener> it2 = this.mPropertyIdToBannerSmashListener.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitSuccess();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z10) {
        IronLog.ADAPTER_API.verbose("consent = " + z10);
        HyprMX.INSTANCE.setConsentStatus(z10 ? ConsentStatus.CONSENT_GIVEN : ConsentStatus.CONSENT_DECLINED);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMetaData(String str, List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        String str2 = list.get(0);
        IronLog.ADAPTER_API.verbose("key = " + str + ", value = " + str2);
        String valueForType = MetaDataUtils.formatValueForType(str2, MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN);
        if (MetaDataUtils.isValidMetaData(str, META_DATA_HYPRMX_AGE_RESTRICTION_KEY, valueForType)) {
            setAgeRestrictionValue(MetaDataUtils.getMetaDataBooleanValue(valueForType));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void showInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String strOptString = jSONObject.optString("propertyId");
        Placement placementRetrieveAd = mInterstitialAds.retrieveAd(this);
        if (!isInterstitialReady(jSONObject)) {
            IronLog.INTERNAL.error("interstitial is not available");
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
            return;
        }
        IronLog.ADAPTER_API.verbose("propertyId = " + strOptString);
        HyprMxInterstitialListener hyprMxInterstitialListener = new HyprMxInterstitialListener(this, interstitialSmashListener, strOptString);
        if (placementRetrieveAd != null) {
            placementRetrieveAd.showAd(hyprMxInterstitialListener);
        } else {
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String strOptString = jSONObject.optString("propertyId");
        Placement placementRetrieveAd = mRewardedVideoAds.retrieveAd(this);
        if (!isRewardedVideoAvailable(jSONObject)) {
            IronLog.INTERNAL.error("video is not available");
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        IronLog.ADAPTER_API.verbose("propertyId = " + strOptString);
        HyprMxRewardedVideoListener hyprMxRewardedVideoListener = new HyprMxRewardedVideoListener(this, rewardedVideoSmashListener, strOptString);
        if (placementRetrieveAd != null) {
            placementRetrieveAd.showAd(hyprMxRewardedVideoListener);
        } else {
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
    }
}
