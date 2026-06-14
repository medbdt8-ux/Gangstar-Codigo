package com.ironsource.adapters.unityads;

import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.N6;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.ads.metadata.PlayerMetaData;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class UnityAdsAdapter extends AbstractAdapter implements IUnityAdsInitializationListener, INetworkInitCallbackListener {

    @NotNull
    private static final String ADAPTER_VERSION_KEY = "adapter_version";

    @NotNull
    private static final String CONSENT_CCPA = "privacy.consent";

    @NotNull
    private static final String CONSENT_GDPR = "gdpr.consent";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String GAME_DESIGNATION = "mode";

    @NotNull
    private static final String GAME_ID = "sourceId";

    @NotNull
    private static final String GitHash = "a394c60";

    @NotNull
    private static final String LWS_SUPPORT_STATE = "isSupportedLWS";

    @NotNull
    private static final String MEDIATION_NAME = "ironSource";

    @NotNull
    private static final String MIXED_AUDIENCE = "mixed";

    @NotNull
    private static final String PLACEMENT_ID = "zoneId";

    @NotNull
    private static final String UADS_INIT_BLOB = "uads_init_blob";

    @NotNull
    private static final String UADS_TRAITS = "traits";

    @NotNull
    private static final String UNITYADS_COPPA = "user.nonBehavioral";

    @NotNull
    private static final String UNITYADS_METADATA_COPPA_KEY = "unityads_coppa";

    @NotNull
    private static final String VERSION = "5.3.0";

    @NotNull
    private final HashSet<INetworkInitCallbackListener> initCallbackListeners;

    @NotNull
    private final ConcurrentHashMap<String, String> interstitialPlacementIdToLoadedAdObjectId;

    @NotNull
    private final ConcurrentHashMap<String, BannerView> placementIdToBannerAd;

    @NotNull
    private final ConcurrentHashMap<String, UnityAdsBannerAdListener> placementIdToBannerAdListener;

    @NotNull
    private final ConcurrentHashMap<String, Boolean> placementIdToInterstitialAdAvailability;

    @NotNull
    private final ConcurrentHashMap<String, UnityAdsInterstitialAdListener> placementIdToInterstitialAdListener;

    @NotNull
    private final ConcurrentHashMap<String, Boolean> placementIdToRewardedVideoAdAvailability;

    @NotNull
    private final ConcurrentHashMap<String, UnityAdsRewardedVideoAdListener> placementIdToRewardedVideoAdListener;

    @NotNull
    private final ConcurrentHashMap<String, String> rewardedVideoPlacementIdToLoadedAdObjectId;

    @NotNull
    private final Object unityAdsStorageLock;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String getAdapterSDKVersion() {
            return UnityAds.getVersion();
        }

        @NotNull
        public final IntegrationData getIntegrationData(@Nullable Context context) {
            return new IntegrationData(N6.H1, "5.3.0");
        }

        @NotNull
        public final UnityAdsAdapter startAdapter(@NotNull String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            return new UnityAdsAdapter(providerName);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsAdapter(@NotNull String providerName) {
        super(providerName);
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        this.placementIdToRewardedVideoAdListener = new ConcurrentHashMap<>();
        this.rewardedVideoPlacementIdToLoadedAdObjectId = new ConcurrentHashMap<>();
        this.placementIdToRewardedVideoAdAvailability = new ConcurrentHashMap<>();
        this.placementIdToInterstitialAdListener = new ConcurrentHashMap<>();
        this.interstitialPlacementIdToLoadedAdObjectId = new ConcurrentHashMap<>();
        this.placementIdToInterstitialAdAvailability = new ConcurrentHashMap<>();
        this.placementIdToBannerAdListener = new ConcurrentHashMap<>();
        this.placementIdToBannerAd = new ConcurrentHashMap<>();
        this.initCallbackListeners = new HashSet<>();
        this.unityAdsStorageLock = new Object();
    }

    private final void collectBiddingData(AdFormat adFormat, JSONObject jSONObject, final BiddingDataCallback biddingDataCallback) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        UnityAds.getToken(new TokenConfiguration(adFormat, null, 2, null), new IUnityAdsTokenListener() { // from class: com.ironsource.adapters.unityads.a
            @Override // com.unity3d.ads.IUnityAdsTokenListener
            public final void onUnityAdsTokenReady(String str) {
                UnityAdsAdapter.collectBiddingData$lambda$7(biddingDataCallback, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void collectBiddingData$lambda$7(BiddingDataCallback biddingDataCallback, String bidToken) {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "$biddingDataCallback");
        if (bidToken == null || bidToken.length() == 0) {
            biddingDataCallback.onFailure("Failed to receive token - UnityAds");
            return;
        }
        IronLog.ADAPTER_API.verbose("token = " + bidToken);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullExpressionValue(bidToken, "bidToken");
        linkedHashMap.put("token", bidToken);
        biddingDataCallback.onSuccess(linkedHashMap);
    }

    @NotNull
    public static final String getAdapterSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r4.equals(com.ironsource.mediationsdk.l.f38099b) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return new com.unity3d.services.banners.UnityBannerSize(320, 50);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r4.equals(com.ironsource.mediationsdk.l.f38098a) == false) goto L25;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.unity3d.services.banners.UnityBannerSize getBannerSize(com.ironsource.mediationsdk.ISBannerSize r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r4 = r4.getDescription()
            if (r4 == 0) goto L56
            int r0 = r4.hashCode()
            r1 = 50
            r2 = 320(0x140, float:4.48E-43)
            switch(r0) {
                case -387072689: goto L43;
                case 72205083: goto L34;
                case 79011241: goto L1b;
                case 1951953708: goto L12;
                default: goto L11;
            }
        L11:
            goto L56
        L12:
            java.lang.String r5 = "BANNER"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3d
            goto L56
        L1b:
            java.lang.String r0 = "SMART"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L24
            goto L56
        L24:
            com.unity3d.services.banners.UnityBannerSize r4 = new com.unity3d.services.banners.UnityBannerSize
            if (r5 == 0) goto L30
            r5 = 728(0x2d8, float:1.02E-42)
            r0 = 90
            r4.<init>(r5, r0)
            goto L57
        L30:
            r4.<init>(r2, r1)
            goto L57
        L34:
            java.lang.String r5 = "LARGE"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3d
            goto L56
        L3d:
            com.unity3d.services.banners.UnityBannerSize r4 = new com.unity3d.services.banners.UnityBannerSize
            r4.<init>(r2, r1)
            goto L57
        L43:
            java.lang.String r5 = "RECTANGLE"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4c
            goto L56
        L4c:
            com.unity3d.services.banners.UnityBannerSize r4 = new com.unity3d.services.banners.UnityBannerSize
            r5 = 300(0x12c, float:4.2E-43)
            r0 = 250(0xfa, float:3.5E-43)
            r4.<init>(r5, r0)
            goto L57
        L56:
            r4 = 0
        L57:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adapters.unityads.UnityAdsAdapter.getBannerSize(com.ironsource.mediationsdk.ISBannerSize, boolean):com.unity3d.services.banners.UnityBannerSize");
    }

    private final BannerView getBannerView(ISBannerSize iSBannerSize, String str, BannerSmashListener bannerSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (this.placementIdToBannerAd.get(str) != null) {
            BannerView bannerView = this.placementIdToBannerAd.get(str);
            if (bannerView != null) {
                bannerView.destroy();
            }
            this.placementIdToBannerAd.remove(str);
        }
        BannerView bannerView2 = new BannerView(ContextProvider.getInstance().getCurrentActiveActivity(), str, getBannerSize(iSBannerSize, AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())));
        UnityAdsBannerAdListener unityAdsBannerAdListener = new UnityAdsBannerAdListener(bannerSmashListener, new WeakReference(this), str);
        this.placementIdToBannerAdListener.put(str, unityAdsBannerAdListener);
        bannerView2.setListener(unityAdsBannerAdListener);
        this.placementIdToBannerAd.put(str, bannerView2);
        return bannerView2;
    }

    @NotNull
    public static final IntegrationData getIntegrationData(@Nullable Context context) {
        return Companion.getIntegrationData(context);
    }

    private final int getUnityAdsInitializationErrorCode(UnityAds.UnityAdsInitializationError unityAdsInitializationError) {
        if (unityAdsInitializationError == null) {
            return 510;
        }
        for (UnityAds.UnityAdsInitializationError unityAdsInitializationError2 : UnityAds.UnityAdsInitializationError.values()) {
            if (j.equals(unityAdsInitializationError2.name(), unityAdsInitializationError.toString(), true)) {
                return UnityAds.UnityAdsInitializationError.valueOf(unityAdsInitializationError.toString()).ordinal();
            }
        }
        return 510;
    }

    private final void initSDK(JSONObject jSONObject) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject.optString(GAME_ID);
        IronLog.ADAPTER_API.verbose("gameId = " + strOptString);
        if (!UnityAds.isInitialized()) {
            this.initCallbackListeners.add(this);
        }
        synchronized (this.unityAdsStorageLock) {
            try {
                MediationMetaData mediationMetaData = new MediationMetaData(ContextProvider.getInstance().getApplicationContext());
                mediationMetaData.setName(MEDIATION_NAME);
                mediationMetaData.setVersion(LevelPlay.getSdkVersion());
                mediationMetaData.set(ADAPTER_VERSION_KEY, "5.3.0");
                if (jSONObject.has(UADS_INIT_BLOB)) {
                    mediationMetaData.set(UADS_INIT_BLOB, jSONObject.optString(UADS_INIT_BLOB));
                }
                if (jSONObject.has("traits")) {
                    mediationMetaData.set("traits", jSONObject.optJSONObject("traits"));
                }
                mediationMetaData.commit();
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        UnityAds.setDebugMode(isAdaptersDebugEnabled());
        UnityAds.initialize(ContextProvider.getInstance().getApplicationContext(), strOptString, false, this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isBannerSizeSupported(com.ironsource.mediationsdk.ISBannerSize r2) {
        /*
            r1 = this;
            java.lang.String r2 = r2.getDescription()
            if (r2 == 0) goto L34
            int r0 = r2.hashCode()
            switch(r0) {
                case -387072689: goto L29;
                case 72205083: goto L20;
                case 79011241: goto L17;
                case 1951953708: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L34
        Le:
            java.lang.String r0 = "BANNER"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L32
            goto L34
        L17:
            java.lang.String r0 = "SMART"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L34
            goto L32
        L20:
            java.lang.String r0 = "LARGE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L32
            goto L34
        L29:
            java.lang.String r0 = "RECTANGLE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L32
            goto L34
        L32:
            r2 = 1
            goto L35
        L34:
            r2 = 0
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adapters.unityads.UnityAdsAdapter.isBannerSizeSupported(com.ironsource.mediationsdk.ISBannerSize):boolean");
    }

    private final void setCCPAValue(boolean z10) {
        IronLog.ADAPTER_API.verbose("value = " + z10);
        setUnityAdsMetaData(CONSENT_CCPA, z10 ^ true);
    }

    private final void setCOPPAValue(boolean z10) {
        IronLog.ADAPTER_API.verbose("value = " + z10);
        setUnityAdsMetaData("user.nonBehavioral", z10);
    }

    private final void setUnityAdsMetaData(String str, boolean z10) {
        IronLog.INTERNAL.verbose("key = " + str + ", value = " + z10);
        synchronized (this.unityAdsStorageLock) {
            try {
                MetaData metaData = new MetaData(ContextProvider.getInstance().getApplicationContext());
                metaData.set(str, Boolean.valueOf(z10));
                if (Intrinsics.areEqual(str, "user.nonBehavioral")) {
                    metaData.set("mode", MIXED_AUDIENCE);
                }
                metaData.commit();
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public static final UnityAdsAdapter startAdapter(@NotNull String str) {
        return Companion.startAdapter(str);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void collectBannerBiddingData(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NotNull BiddingDataCallback biddingDataCallback) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        collectBiddingData(AdFormat.BANNER, jSONObject, biddingDataCallback);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void collectInterstitialBiddingData(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NotNull BiddingDataCallback biddingDataCallback) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        collectBiddingData(AdFormat.INTERSTITIAL, jSONObject, biddingDataCallback);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void collectRewardedVideoBiddingData(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NotNull BiddingDataCallback biddingDataCallback) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        collectBiddingData(AdFormat.REWARDED, jSONObject, biddingDataCallback);
    }

    @NotNull
    public final FrameLayout.LayoutParams createLayoutParams(@NotNull UnityBannerSize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(ContextProvider.getInstance().getApplicationContext(), size.getWidth()), -2, 17);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void destroyBanner(@Nullable JSONObject jSONObject) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (this.placementIdToBannerAd.get(strOptString) != null) {
            BannerView bannerView = this.placementIdToBannerAd.get(strOptString);
            if (bannerView != null) {
                bannerView.destroy();
            }
            TypeIntrinsics.asMutableMap(this.placementIdToBannerAd).remove(strOptString);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getCoreSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public LoadWhileShowSupportState getLoadWhileShowSupportState(@NotNull JSONObject mAdUnitSettings) {
        Intrinsics.checkNotNullParameter(mAdUnitSettings, "mAdUnitSettings");
        return !mAdUnitSettings.optBoolean(LWS_SUPPORT_STATE, true) ? LoadWhileShowSupportState.NONE : LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    public final int getUnityAdsLoadErrorCode(@NotNull UnityAds.UnityAdsLoadError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        for (UnityAds.UnityAdsLoadError unityAdsLoadError : UnityAds.UnityAdsLoadError.values()) {
            if (j.equals(unityAdsLoadError.name(), error.toString(), true)) {
                return UnityAds.UnityAdsLoadError.valueOf(error.toString()).ordinal();
            }
        }
        return 510;
    }

    public final int getUnityAdsShowErrorCode(@NotNull UnityAds.UnityAdsShowError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        for (UnityAds.UnityAdsShowError unityAdsShowError : UnityAds.UnityAdsShowError.values()) {
            if (j.equals(unityAdsShowError.name(), error.toString(), true)) {
                return UnityAds.UnityAdsShowError.valueOf(error.toString()).ordinal();
            }
        }
        return 510;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getVersion() {
        return "5.3.0";
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void initBannerForBidding(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable BannerSmashListener bannerSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString(GAME_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params - zoneId", "Banner"));
                return;
            }
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - sourceId");
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params - sourceId", "Banner"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (!UnityAds.isInitialized()) {
            initSDK(jSONObject);
        }
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerInitSuccess();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitialForBidding(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable InterstitialSmashListener interstitialSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString(GAME_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params - zoneId", "Interstitial"));
                return;
            }
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - sourceId");
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params - sourceId", "Interstitial"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (!UnityAds.isInitialized()) {
            initSDK(jSONObject);
        }
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialInitSuccess();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void initRewardedVideoWithCallback(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable RewardedVideoSmashListener rewardedVideoSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString(GAME_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params - zoneId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - sourceId");
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params - sourceId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (!UnityAds.isInitialized()) {
            initSDK(jSONObject);
        }
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoInitSuccess();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public boolean isInterstitialReady(@Nullable JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        return strOptString != null && strOptString.length() != 0 && this.placementIdToInterstitialAdAvailability.containsKey(strOptString) && Intrinsics.areEqual(this.placementIdToInterstitialAdAvailability.get(strOptString), Boolean.TRUE);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public boolean isRewardedVideoAvailable(@Nullable JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        return strOptString != null && strOptString.length() != 0 && this.placementIdToRewardedVideoAdAvailability.containsKey(strOptString) && Intrinsics.areEqual(this.placementIdToRewardedVideoAdAvailability.get(strOptString), Boolean.TRUE);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public boolean isUsingActivityBeforeImpression(@NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return false;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable String str, @Nullable ISBannerSize iSBannerSize, @Nullable BannerSmashListener bannerSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("Banner", getProviderName(), "Missing params - zoneId"));
                return;
            }
            return;
        }
        if (iSBannerSize == null || !isBannerSizeSupported(iSBannerSize)) {
            IronLog.ADAPTER_API.error("size not supported, size = " + (iSBannerSize != null ? iSBannerSize.getDescription() : null));
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getProviderName()));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        BannerView bannerView = getBannerView(iSBannerSize, strOptString, bannerSmashListener);
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        unityAdsLoadOptions.setObjectId(string);
        if (str != null && str.length() != 0) {
            unityAdsLoadOptions.setAdMarkup(str);
        }
        bannerView.load(unityAdsLoadOptions);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitialForBidding(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable String str, @Nullable InterstitialSmashListener interstitialSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Interstitial", getProviderName(), "Missing params - zoneId"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        setInterstitialAdAvailability$unityadsadapter_release(strOptString, false);
        UnityAdsInterstitialAdListener unityAdsInterstitialAdListener = new UnityAdsInterstitialAdListener(interstitialSmashListener, new WeakReference(this), strOptString);
        this.placementIdToInterstitialAdListener.put(strOptString, unityAdsInterstitialAdListener);
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        unityAdsLoadOptions.setObjectId(string);
        if (str != null && str.length() != 0) {
            unityAdsLoadOptions.setAdMarkup(str);
        }
        this.interstitialPlacementIdToLoadedAdObjectId.put(strOptString, string);
        UnityAds.load(strOptString, unityAdsLoadOptions, unityAdsInterstitialAdListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void loadRewardedVideoForBidding(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable String str, @Nullable RewardedVideoSmashListener rewardedVideoSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(ErrorBuilder.buildLoadFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, getProviderName(), "Missing params - zoneId"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        setRewardedVideoAdAvailability$unityadsadapter_release(strOptString, false);
        UnityAdsRewardedVideoAdListener unityAdsRewardedVideoAdListener = new UnityAdsRewardedVideoAdListener(rewardedVideoSmashListener, new WeakReference(this), strOptString);
        this.placementIdToRewardedVideoAdListener.put(strOptString, unityAdsRewardedVideoAdListener);
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        unityAdsLoadOptions.setObjectId(string);
        if (str != null && str.length() != 0) {
            unityAdsLoadOptions.setAdMarkup(str);
        }
        this.rewardedVideoPlacementIdToLoadedAdObjectId.put(strOptString, string);
        UnityAds.load(strOptString, unityAdsLoadOptions, unityAdsRewardedVideoAdListener);
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public void onInitializationComplete() {
        IronLog.ADAPTER_CALLBACK.verbose();
        Iterator<T> it = this.initCallbackListeners.iterator();
        while (it.hasNext()) {
            ((INetworkInitCallbackListener) it.next()).onNetworkInitCallbackSuccess();
        }
        this.initCallbackListeners.clear();
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public void onInitializationFailed(@Nullable UnityAds.UnityAdsInitializationError unityAdsInitializationError, @Nullable String str) {
        String str2 = getUnityAdsInitializationErrorCode(unityAdsInitializationError) + str;
        IronLog.ADAPTER_CALLBACK.verbose("initError = " + str2);
        Iterator<T> it = this.initCallbackListeners.iterator();
        while (it.hasNext()) {
            ((INetworkInitCallbackListener) it.next()).onNetworkInitCallbackFailed(str2);
        }
        this.initCallbackListeners.clear();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        IronLog.ADAPTER_CALLBACK.verbose();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z10) {
        IronLog.ADAPTER_API.verbose("setConsent = " + z10);
        setUnityAdsMetaData(CONSENT_GDPR, z10);
    }

    public final void setInterstitialAdAvailability$unityadsadapter_release(@NotNull String placementId, boolean z10) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        this.placementIdToInterstitialAdAvailability.put(placementId, Boolean.valueOf(z10));
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMetaData(@NotNull String key, @NotNull List<String> values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.isEmpty()) {
            return;
        }
        String str = values.get(0);
        IronLog.ADAPTER_API.verbose("key = " + key + ", value = " + str);
        if (MetaDataUtils.isValidCCPAMetaData(key, str)) {
            setCCPAValue(MetaDataUtils.getMetaDataBooleanValue(str));
            return;
        }
        String valueForType = MetaDataUtils.formatValueForType(str, MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN);
        if (MetaDataUtils.isValidMetaData(key, UNITYADS_METADATA_COPPA_KEY, valueForType)) {
            setCOPPAValue(MetaDataUtils.getMetaDataBooleanValue(valueForType));
        }
    }

    public final void setRewardedVideoAdAvailability$unityadsadapter_release(@NotNull String placementId, boolean z10) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        this.placementIdToRewardedVideoAdAvailability.put(placementId, Boolean.valueOf(z10));
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void showInterstitial(@Nullable JSONObject jSONObject, @Nullable InterstitialSmashListener interstitialSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildShowFailedError("Interstitial", "Missing params - zoneId"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (isInterstitialReady(jSONObject)) {
            UnityAdsInterstitialAdListener unityAdsInterstitialAdListener = this.placementIdToInterstitialAdListener.get(strOptString);
            String str = this.interstitialPlacementIdToLoadedAdObjectId.get(strOptString);
            UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
            unityAdsShowOptions.setObjectId(str);
            UnityAds.show(ContextProvider.getInstance().getCurrentActiveActivity(), strOptString, unityAdsShowOptions, unityAdsInterstitialAdListener);
        } else if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
        setInterstitialAdAvailability$unityadsadapter_release(strOptString, false);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void showRewardedVideo(@Nullable JSONObject jSONObject, @Nullable RewardedVideoSmashListener rewardedVideoSmashListener) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String strOptString = jSONObject != null ? jSONObject.optString(PLACEMENT_ID) : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.ADAPTER_API.error("Missing param - zoneId");
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, "Missing params - zoneId"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (isRewardedVideoAvailable(jSONObject)) {
            String dynamicUserId = getDynamicUserId();
            if (dynamicUserId != null && dynamicUserId.length() != 0) {
                synchronized (this.unityAdsStorageLock) {
                    PlayerMetaData playerMetaData = new PlayerMetaData(ContextProvider.getInstance().getApplicationContext());
                    playerMetaData.setServerId(getDynamicUserId());
                    playerMetaData.commit();
                    m mVar = m.f77947a;
                }
            }
            UnityAdsRewardedVideoAdListener unityAdsRewardedVideoAdListener = this.placementIdToRewardedVideoAdListener.get(strOptString);
            String str = this.rewardedVideoPlacementIdToLoadedAdObjectId.get(strOptString);
            UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
            unityAdsShowOptions.setObjectId(str);
            UnityAds.show(ContextProvider.getInstance().getCurrentActiveActivity(), strOptString, unityAdsShowOptions, unityAdsRewardedVideoAdListener);
        } else if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        setRewardedVideoAdAvailability$unityadsadapter_release(strOptString, false);
    }
}
