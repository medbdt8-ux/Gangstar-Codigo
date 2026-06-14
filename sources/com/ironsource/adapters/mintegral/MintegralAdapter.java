package com.ironsource.adapters.mintegral;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.unity3d.mediation.LevelPlay;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class MintegralAdapter extends AbstractAdapter implements INetworkInitCallbackListener, SDKInitStatusListener {

    @NotNull
    private static final String APP_ID_KEY = "appId";

    @NotNull
    private static final String APP_KEY = "appKey";

    @NotNull
    public static final String CREATIVE_ID_KEY = "creativeId";

    @NotNull
    private static final String GitHash = "2bd1ff5";

    @NotNull
    private static final String META_DATA_MINTEGRAL_COPPA_KEY = "Mintegral_COPPA";
    public static final int MINTEGRAL_NO_FILL_ERROR_CODE = 708;

    @NotNull
    private static final String NETWORK_NAME = "Mintegral";

    @NotNull
    private static final String PLACEMENT_ID_KEY = "placementId";

    @NotNull
    private static final String UNIT_ID_KEY = "unitId";

    @NotNull
    private static final String VERSION = "5.3.0";

    @Nullable
    private Boolean consentCollectingUserData;

    @Nullable
    private Boolean coppaUserData;

    @Nullable
    private Boolean doNotSellCollectingUserData;

    @NotNull
    private final ConcurrentHashMap<String, MintegralBannerListener> mBannerPlacementIdToAdListener;

    @NotNull
    private final ConcurrentHashMap<String, MBBannerView> mBannerPlacementIdToAdView;

    @NotNull
    private final ConcurrentHashMap<String, FrameLayout.LayoutParams> mBannerPlacementIdToLayout;

    @NotNull
    private ConcurrentHashMap<String, BannerSmashListener> mBannerPlacementIdToSmashListener;

    @Nullable
    private String mInterstitialPlacementId;

    @NotNull
    private final ConcurrentHashMap<String, MintegralInterstitialListener> mInterstitialPlacementIdToAdListener;

    @NotNull
    private ConcurrentHashMap<String, InterstitialSmashListener> mInterstitialPlacementIdToSmashListener;

    @Nullable
    private MBBidRewardVideoHandler mRewardedVideoAd;

    @NotNull
    private final ConcurrentHashMap<String, MintegralRewardedVideoListener> mRewardedVideoPlacementIdToAdListener;

    @NotNull
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mRewardedVideoPlacementIdToSmashListener;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final AtomicBoolean mDidCallInit = new AtomicBoolean(false);

    @NotNull
    private static Companion.EInitState mInitState = Companion.EInitState.NOT_INIT;

    @NotNull
    private static final HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    @NotNull
    private static MintegralAdHolder<MBBidNewInterstitialHandler> mInterstitialAds = new MintegralAdHolder<>();

    public static final class Companion {

        private enum EInitState {
            NOT_INIT,
            INIT_IN_PROGRESS,
            INIT_SUCCESS,
            INIT_FAIL
        }

        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String getAdapterSDKVersion() {
            return MBConfiguration.SDK_VERSION;
        }

        @NotNull
        public final IntegrationData getIntegrationData(@Nullable Context context) {
            return new IntegrationData(MintegralAdapter.NETWORK_NAME, "5.3.0");
        }

        @NotNull
        public final MintegralAdapter startAdapter(@NotNull String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            return new MintegralAdapter(providerName);
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Companion.EInitState.values().length];
            try {
                iArr[Companion.EInitState.INIT_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.EInitState.INIT_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Companion.EInitState.NOT_INIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Companion.EInitState.INIT_IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr2[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MintegralAdapter(@NotNull String providerName) {
        super(providerName);
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        this.mRewardedVideoPlacementIdToSmashListener = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementIdToAdListener = new ConcurrentHashMap<>();
        this.mInterstitialPlacementIdToSmashListener = new ConcurrentHashMap<>();
        this.mInterstitialPlacementIdToAdListener = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToSmashListener = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToAdListener = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToAdView = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToLayout = new ConcurrentHashMap<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final FrameLayout.LayoutParams createBannerLayoutParams(Context context, ISBannerSize iSBannerSize) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        String description = iSBannerSize.getDescription();
        if (description != null) {
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(com.ironsource.mediationsdk.l.f38100c)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 300), AdapterUtils.dpToPixels(context, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
                    }
                    break;
                case 72205083:
                    if (description.equals(com.ironsource.mediationsdk.l.f38099b)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 90));
                    }
                    break;
                case 79011241:
                    if (description.equals(com.ironsource.mediationsdk.l.f38102e)) {
                        layoutParams = AdapterUtils.isLargeScreen(context) ? new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, JavaUtils.Constants.TABLET_WIDTH_DP), AdapterUtils.dpToPixels(context, 90)) : new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 50));
                    }
                    break;
                case 1951953708:
                    if (description.equals(com.ironsource.mediationsdk.l.f38098a)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 50));
                    }
                    break;
                case 1999208305:
                    if (description.equals("CUSTOM")) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, iSBannerSize.getWidth()), AdapterUtils.dpToPixels(context, iSBannerSize.getHeight()));
                    }
                    break;
            }
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final BannerSize createBannerSize(Context context, ISBannerSize iSBannerSize) {
        String description = iSBannerSize.getDescription();
        if (description != null) {
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(com.ironsource.mediationsdk.l.f38100c)) {
                        return new BannerSize(2, 300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                    }
                    break;
                case 72205083:
                    if (description.equals(com.ironsource.mediationsdk.l.f38099b)) {
                        return new BannerSize(1, 320, 90);
                    }
                    break;
                case 79011241:
                    if (description.equals(com.ironsource.mediationsdk.l.f38102e)) {
                        return AdapterUtils.isLargeScreen(context) ? new BannerSize(3, JavaUtils.Constants.TABLET_WIDTH_DP, 90) : new BannerSize(4, 320, 50);
                    }
                    break;
                case 1951953708:
                    if (description.equals(com.ironsource.mediationsdk.l.f38098a)) {
                        return new BannerSize(4, 320, 50);
                    }
                    break;
                case 1999208305:
                    if (description.equals("CUSTOM")) {
                        return new BannerSize(5, iSBannerSize.getWidth(), iSBannerSize.getHeight());
                    }
                    break;
            }
        }
        return new BannerSize(5, iSBannerSize.getWidth(), iSBannerSize.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroyBanner$lambda$6(String str, MintegralAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.ADAPTER_API.verbose("release banner placementId = " + str);
        MBBannerView mBBannerView = this$0.mBannerPlacementIdToAdView.get(str);
        if (mBBannerView != null) {
            mBBannerView.release();
        }
        this$0.mBannerPlacementIdToAdView.remove(str);
    }

    @NotNull
    public static final String getAdapterSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    private final Map<String, Object> getBiddingData(JSONObject jSONObject, String str) {
        if (mInitState != Companion.EInitState.INIT_SUCCESS) {
            IronLog.INTERNAL.verbose("returning null as token since init is not successful");
            return null;
        }
        HashMap map = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String BID_FILTER_KEY_PLACEMENT_ID = BidConstants.BID_FILTER_KEY_PLACEMENT_ID;
        Intrinsics.checkNotNullExpressionValue(BID_FILTER_KEY_PLACEMENT_ID, "BID_FILTER_KEY_PLACEMENT_ID");
        String strOptString = jSONObject.optString("placementId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "config.optString(PLACEMENT_ID_KEY)");
        linkedHashMap.put(BID_FILTER_KEY_PLACEMENT_ID, strOptString);
        String BID_FILTER_KEY_UNIT_ID = BidConstants.BID_FILTER_KEY_UNIT_ID;
        Intrinsics.checkNotNullExpressionValue(BID_FILTER_KEY_UNIT_ID, "BID_FILTER_KEY_UNIT_ID");
        String strOptString2 = jSONObject.optString("unitId");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "config.optString(UNIT_ID_KEY)");
        linkedHashMap.put(BID_FILTER_KEY_UNIT_ID, strOptString2);
        String BID_FILTER_KEY_AD_TYPE = BidConstants.BID_FILTER_KEY_AD_TYPE;
        Intrinsics.checkNotNullExpressionValue(BID_FILTER_KEY_AD_TYPE, "BID_FILTER_KEY_AD_TYPE");
        linkedHashMap.put(BID_FILTER_KEY_AD_TYPE, str);
        String buyerUid = BidManager.getBuyerUid(ContextProvider.getInstance().getApplicationContext(), linkedHashMap);
        if (buyerUid == null) {
            buyerUid = "";
        }
        IronLog.ADAPTER_API.verbose("token = " + buyerUid);
        map.put("token", buyerUid);
        return map;
    }

    @NotNull
    public static final IntegrationData getIntegrationData(@Nullable Context context) {
        return Companion.getIntegrationData(context);
    }

    private final void initSdk(String str, String str2) {
        m mVar;
        Application application;
        if (mInitState == Companion.EInitState.NOT_INIT || mInitState == Companion.EInitState.INIT_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (mDidCallInit.compareAndSet(false, true)) {
            mInitState = Companion.EInitState.INIT_IN_PROGRESS;
            if (isAdaptersDebugEnabled()) {
                MBridgeConstans.DEBUG = true;
            }
            MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
            Intrinsics.checkNotNullExpressionValue(mBridgeSDK, "getMBridgeSDK()");
            Map<String, String> mBConfigurationMap = mBridgeSDK.getMBConfigurationMap(str, str2);
            setChannelCode();
            Boolean bool = this.consentCollectingUserData;
            if (bool != null) {
                setConsent(bool.booleanValue());
            }
            Boolean bool2 = this.doNotSellCollectingUserData;
            if (bool2 != null) {
                setCCPAValue(bool2.booleanValue());
            }
            IronLog.ADAPTER_API.verbose(getProviderName() + " initSDK with appId=" + str + " and appKey=" + str2);
            Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            if (currentActiveActivity == null || (application = currentActiveActivity.getApplication()) == null) {
                mVar = null;
            } else {
                mBridgeSDK.init(mBConfigurationMap, application, (SDKInitStatusListener) this);
                mVar = m.f77947a;
            }
            if (mVar == null) {
                mBridgeSDK.init(mBConfigurationMap, ContextProvider.getInstance().getApplicationContext(), this);
            }
        }
    }

    private final boolean isCOPPAMetaData(String str, String str2) {
        return j.equals(str, META_DATA_MINTEGRAL_COPPA_KEY, true) && str2.length() > 0;
    }

    private final boolean isInterstitialPlacementIdExist(String str) {
        Set<MintegralAdapter> adapters = mInterstitialAds.getAdapters();
        if ((adapters instanceof Collection) && adapters.isEmpty()) {
            return false;
        }
        Iterator<T> it = adapters.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((MintegralAdapter) it.next()).mInterstitialPlacementId, str)) {
                return true;
            }
        }
        return false;
    }

    private final String mapToMintegralType(LevelPlay.AdFormat adFormat) {
        int i10 = WhenMappings.$EnumSwitchMapping$1[adFormat.ordinal()];
        if (i10 == 1) {
            String BID_FILTER_VALUE_AD_TYPE_REWARD_VIDEO = BidConstants.BID_FILTER_VALUE_AD_TYPE_REWARD_VIDEO;
            Intrinsics.checkNotNullExpressionValue(BID_FILTER_VALUE_AD_TYPE_REWARD_VIDEO, "BID_FILTER_VALUE_AD_TYPE_REWARD_VIDEO");
            return BID_FILTER_VALUE_AD_TYPE_REWARD_VIDEO;
        }
        if (i10 == 2) {
            String BID_FILTER_VALUE_AD_TYPE_INTERSTITIAL_VIDEO = BidConstants.BID_FILTER_VALUE_AD_TYPE_INTERSTITIAL_VIDEO;
            Intrinsics.checkNotNullExpressionValue(BID_FILTER_VALUE_AD_TYPE_INTERSTITIAL_VIDEO, "BID_FILTER_VALUE_AD_TYPE_INTERSTITIAL_VIDEO");
            return BID_FILTER_VALUE_AD_TYPE_INTERSTITIAL_VIDEO;
        }
        if (i10 != 3) {
            return "-1";
        }
        String BID_FILTER_VALUE_AD_TYPE_BANNER = BidConstants.BID_FILTER_VALUE_AD_TYPE_BANNER;
        Intrinsics.checkNotNullExpressionValue(BID_FILTER_VALUE_AD_TYPE_BANNER, "BID_FILTER_VALUE_AD_TYPE_BANNER");
        return BID_FILTER_VALUE_AD_TYPE_BANNER;
    }

    private final void setCCPAValue(boolean z10) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 3) {
            this.doNotSellCollectingUserData = Boolean.valueOf(z10);
            return;
        }
        if (i10 != 4) {
            return;
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        Intrinsics.checkNotNullExpressionValue(mBridgeSDK, "getMBridgeSDK()");
        IronLog.ADAPTER_API.verbose("setDoNotTrackStatus with ccpa = " + z10);
        mBridgeSDK.setDoNotTrackStatus(ContextProvider.getInstance().getApplicationContext(), z10);
    }

    private final void setCOPPAValue(boolean z10) {
        IronLog ironLog = IronLog.ADAPTER_API;
        ironLog.verbose("value = " + z10);
        if (WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()] != 1) {
            this.coppaUserData = Boolean.valueOf(z10);
            return;
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        Intrinsics.checkNotNullExpressionValue(mBridgeSDK, "getMBridgeSDK()");
        ironLog.verbose("set coppa value = " + z10);
        mBridgeSDK.setCoppaStatus(ContextProvider.getInstance().getApplicationContext(), z10);
    }

    private final void setChannelCode() {
        try {
            Method declaredMethod = Aa.class.getDeclaredMethod(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(Aa.class, "Y+H6DFttYrPQYcIb+F2F+F5/Hv==");
        } catch (Throwable th) {
            th.printStackTrace();
            IronLog.INTERNAL.error("Error setting channel code " + th);
        }
    }

    @NotNull
    public static final MintegralAdapter startAdapter(@NotNull String str) {
        return Companion.startAdapter(str);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void destroyBanner(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        final String strOptString = config.optString("placementId");
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.a
            @Override // java.lang.Runnable
            public final void run() {
                MintegralAdapter.destroyBanner$lambda$6(strOptString, this);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void destroyInterstitialAd(@Nullable JSONObject jSONObject) {
        IronLog.ADAPTER_API.verbose("Dispose interstitial ad of " + getProviderName() + ", placementId = " + (jSONObject != null ? jSONObject.optString("placementId") : null));
        mInterstitialAds.removeAd(this);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void destroyRewardedVideoAd(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String strOptString = config.optString("placementId");
        IronLog.ADAPTER_API.verbose("Destroy rewarded video ad of " + getProviderName() + ", placementId = " + strOptString);
        this.mRewardedVideoPlacementIdToSmashListener.clear();
        this.mRewardedVideoPlacementIdToAdListener.clear();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    @Nullable
    public Map<String, Object> getBannerBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(config, "config");
        return getBiddingData(config, mapToMintegralType(LevelPlay.AdFormat.BANNER));
    }

    @Nullable
    public final FrameLayout.LayoutParams getBannerLayoutParams(@NotNull String placementId) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        return this.mBannerPlacementIdToLayout.get(placementId);
    }

    @Nullable
    public final MBBannerView getBannerView(@NotNull String placementId) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        return this.mBannerPlacementIdToAdView.get(placementId);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getCoreSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    @Nullable
    public Map<String, Object> getInterstitialBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(config, "config");
        return getBiddingData(config, mapToMintegralType(LevelPlay.AdFormat.INTERSTITIAL));
    }

    @Nullable
    public final MBBidNewInterstitialHandler getInterstitialHandler() {
        return mInterstitialAds.retrieveAd(this);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    @Nullable
    public Map<String, Object> getRewardedVideoBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(config, "config");
        return getBiddingData(config, mapToMintegralType(LevelPlay.AdFormat.REWARDED));
    }

    @Nullable
    public final MBBidRewardVideoHandler getRewardedVideoHandler() {
        return this.mRewardedVideoAd;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getVersion() {
        return "5.3.0";
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void initBannerForBidding(@Nullable String str, @Nullable String str2, @NotNull JSONObject config, @NotNull BannerSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String appId = config.optString(APP_ID_KEY);
        String appKey = config.optString("appKey");
        String placementId = config.optString("placementId");
        if (appId == null || appId.length() == 0) {
            IronLog.INTERNAL.error("Missing appId");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appId", "Banner"));
            return;
        }
        if (appKey == null || appKey.length() == 0) {
            IronLog.INTERNAL.error("Missing appKey");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appKey", "Banner"));
            return;
        }
        if (placementId == null || placementId.length() == 0) {
            IronLog.INTERNAL.error("Missing placementId");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params: placementId", "Banner"));
            return;
        }
        ConcurrentHashMap<String, BannerSmashListener> concurrentHashMap = this.mBannerPlacementIdToSmashListener;
        Intrinsics.checkNotNullExpressionValue(placementId, "placementId");
        concurrentHashMap.put(placementId, listener);
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 1) {
            listener.onBannerInitSuccess();
        } else {
            if (i10 == 2) {
                listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("SDK failed to init.", "Banner"));
                return;
            }
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            Intrinsics.checkNotNullExpressionValue(appKey, "appKey");
            initSdk(appId, appKey);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitialForBidding(@Nullable String str, @Nullable String str2, @NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String appId = config.optString(APP_ID_KEY);
        String appKey = config.optString("appKey");
        String placementId = config.optString("placementId");
        if (appId == null || appId.length() == 0) {
            IronLog.INTERNAL.error("Missing appId");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appId", "Interstitial"));
            return;
        }
        if (appKey == null || appKey.length() == 0) {
            IronLog.INTERNAL.error("Missing appKey");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appKey", "Interstitial"));
            return;
        }
        if (placementId == null || placementId.length() == 0) {
            IronLog.INTERNAL.error("Missing placementId");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params: placementId", "Interstitial"));
            return;
        }
        ConcurrentHashMap<String, InterstitialSmashListener> concurrentHashMap = this.mInterstitialPlacementIdToSmashListener;
        Intrinsics.checkNotNullExpressionValue(placementId, "placementId");
        concurrentHashMap.put(placementId, listener);
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 1) {
            listener.onInterstitialInitSuccess();
        } else {
            if (i10 == 2) {
                listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("SDK failed to init.", "Interstitial"));
                return;
            }
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            Intrinsics.checkNotNullExpressionValue(appKey, "appKey");
            initSdk(appId, appKey);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void initRewardedVideoWithCallback(@Nullable String str, @Nullable String str2, @NotNull JSONObject config, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String appId = config.optString(APP_ID_KEY);
        String appKey = config.optString("appKey");
        String placementId = config.optString("placementId");
        if (appId == null || appId.length() == 0) {
            IronLog.INTERNAL.error("Missing appId");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (appKey == null || appKey.length() == 0) {
            IronLog.INTERNAL.error("Missing appKey");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appKey", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (placementId == null || placementId.length() == 0) {
            IronLog.INTERNAL.error("Missing placementId");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params: placementId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        ConcurrentHashMap<String, RewardedVideoSmashListener> concurrentHashMap = this.mRewardedVideoPlacementIdToSmashListener;
        Intrinsics.checkNotNullExpressionValue(placementId, "placementId");
        concurrentHashMap.put(placementId, listener);
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 1) {
            listener.onRewardedVideoInitSuccess();
        } else {
            if (i10 == 2) {
                listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("SDK failed to init.", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            Intrinsics.checkNotNullExpressionValue(appKey, "appKey");
            initSdk(appId, appKey);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public boolean isInterstitialReady(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String placementId = config.optString("placementId");
        MBBidNewInterstitialHandler mBBidNewInterstitialHandlerRetrieveAd = mInterstitialAds.retrieveAd(this);
        if (mBBidNewInterstitialHandlerRetrieveAd != null && mBBidNewInterstitialHandlerRetrieveAd.isBidReady()) {
            Intrinsics.checkNotNullExpressionValue(placementId, "placementId");
            if (isInterstitialPlacementIdExist(placementId)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public boolean isRewardedVideoAvailable(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.mRewardedVideoAd;
        return mBBidRewardVideoHandler != null && mBBidRewardVideoHandler.isBidReady();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public boolean isUsingActivityBeforeImpression(@NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return false;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @Nullable ISBannerSize iSBannerSize, @NotNull BannerSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String placementId = config.optString("placementId");
        String strOptString = config.optString("unitId");
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing unitId");
            listener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("Missing params: unitId"));
            return;
        }
        if (iSBannerSize == null) {
            IronLog.INTERNAL.error("banner size is null");
            listener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("banner size is null"));
            return;
        }
        Context context = ContextProvider.getInstance().getApplicationContext();
        MBBannerView mBBannerView = new MBBannerView(ContextProvider.getInstance().getApplicationContext());
        ConcurrentHashMap<String, MBBannerView> concurrentHashMap = this.mBannerPlacementIdToAdView;
        Intrinsics.checkNotNullExpressionValue(placementId, "placementId");
        concurrentHashMap.put(placementId, mBBannerView);
        ConcurrentHashMap<String, FrameLayout.LayoutParams> concurrentHashMap2 = this.mBannerPlacementIdToLayout;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        concurrentHashMap2.put(placementId, createBannerLayoutParams(context, iSBannerSize));
        mBBannerView.init(createBannerSize(context, iSBannerSize), placementId, strOptString);
        mBBannerView.setRefreshTime(0);
        mBBannerView.setAllowShowCloseBtn(false);
        MintegralBannerListener mintegralBannerListener = new MintegralBannerListener(placementId, new WeakReference(listener), new WeakReference(this));
        this.mBannerPlacementIdToAdListener.put(placementId, mintegralBannerListener);
        mBBannerView.setBannerAdListener(mintegralBannerListener);
        IronLog.ADAPTER_API.verbose("load banner with size " + iSBannerSize.getWidth() + "X" + iSBannerSize.getHeight() + " placementId=" + placementId + " unitId=" + strOptString + " serverData=" + str);
        mBBannerView.loadFromBid(str);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitialForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String placementId = config.optString("placementId");
        String strOptString = config.optString("unitId");
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing unitId");
            listener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Missing params: unitId"));
            return;
        }
        Intrinsics.checkNotNullExpressionValue(placementId, "placementId");
        if (isInterstitialPlacementIdExist(placementId)) {
            IronLog.INTERNAL.info("Interstitial load request skipped. An interstitial ad with the same configuration is currently in use.");
            listener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Interstitial load request skipped. An interstitial ad with the same configuration is currently in use."));
            return;
        }
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = new MBBidNewInterstitialHandler(ContextProvider.getInstance().getApplicationContext(), placementId, strOptString);
        MintegralInterstitialListener mintegralInterstitialListener = new MintegralInterstitialListener(placementId, new WeakReference(listener), new WeakReference(this));
        this.mInterstitialPlacementIdToAdListener.put(placementId, mintegralInterstitialListener);
        mBBidNewInterstitialHandler.setInterstitialVideoListener(mintegralInterstitialListener);
        this.mInterstitialPlacementId = placementId;
        mInterstitialAds.storeAd(this, mBBidNewInterstitialHandler);
        IronLog.ADAPTER_API.verbose("load interstitial with placementId=" + placementId + " unitId=" + strOptString + " serverData=" + str);
        mBBidNewInterstitialHandler.loadFromBid(str);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void loadRewardedVideoForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String placementId = config.optString("placementId");
        String strOptString = config.optString("unitId");
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing unitId");
            listener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        MBBidRewardVideoHandler mBBidRewardVideoHandler = new MBBidRewardVideoHandler(ContextProvider.getInstance().getApplicationContext(), placementId, strOptString);
        Intrinsics.checkNotNullExpressionValue(placementId, "placementId");
        MintegralRewardedVideoListener mintegralRewardedVideoListener = new MintegralRewardedVideoListener(placementId, new WeakReference(listener), new WeakReference(this));
        this.mRewardedVideoPlacementIdToAdListener.put(placementId, mintegralRewardedVideoListener);
        mBBidRewardVideoHandler.setRewardVideoListener(mintegralRewardedVideoListener);
        this.mRewardedVideoAd = mBBidRewardVideoHandler;
        IronLog.ADAPTER_API.verbose("load rewarded video with placementId=" + placementId + " unitId=" + strOptString + " serverData=" + str);
        mBBidRewardVideoHandler.loadFromBid(str);
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitFail(@NotNull String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        IronLog.ADAPTER_CALLBACK.verbose("error= " + errorMsg);
        mInitState = Companion.EInitState.INIT_FAIL;
        for (INetworkInitCallbackListener initCallbackListeners2 : initCallbackListeners) {
            Intrinsics.checkNotNullExpressionValue(initCallbackListeners2, "initCallbackListeners");
            initCallbackListeners2.onNetworkInitCallbackFailed("SDK failed to init.");
        }
        initCallbackListeners.clear();
    }

    @Override // com.mbridge.msdk.out.SDKInitStatusListener
    public void onInitSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose();
        mInitState = Companion.EInitState.INIT_SUCCESS;
        Boolean bool = this.coppaUserData;
        if (bool != null) {
            setCOPPAValue(bool.booleanValue());
        }
        for (INetworkInitCallbackListener initCallbackListeners2 : initCallbackListeners) {
            Intrinsics.checkNotNullExpressionValue(initCallbackListeners2, "initCallbackListeners");
            initCallbackListeners2.onNetworkInitCallbackSuccess();
        }
        initCallbackListeners.clear();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(@Nullable String str) {
        for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mRewardedVideoPlacementIdToSmashListener.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "mRewardedVideoPlacementIdToSmashListener.entries");
            entry.getValue().onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("failed to init: " + str, IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        for (Map.Entry<String, InterstitialSmashListener> entry2 : this.mInterstitialPlacementIdToSmashListener.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry2, "mInterstitialPlacementIdToSmashListener.entries");
            entry2.getValue().onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("failed to init: " + str, "Interstitial"));
        }
        for (Map.Entry<String, BannerSmashListener> entry3 : this.mBannerPlacementIdToSmashListener.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry3, "mBannerPlacementIdToSmashListener.entries");
            entry3.getValue().onBannerInitFailed(ErrorBuilder.buildInitFailedError("failed to init: " + str, "Banner"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mRewardedVideoPlacementIdToSmashListener.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "mRewardedVideoPlacementIdToSmashListener.entries");
            entry.getValue().onRewardedVideoInitSuccess();
        }
        for (Map.Entry<String, InterstitialSmashListener> entry2 : this.mInterstitialPlacementIdToSmashListener.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry2, "mInterstitialPlacementIdToSmashListener.entries");
            entry2.getValue().onInterstitialInitSuccess();
        }
        for (Map.Entry<String, BannerSmashListener> entry3 : this.mBannerPlacementIdToSmashListener.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry3, "mBannerPlacementIdToSmashListener.entries");
            entry3.getValue().onBannerInitSuccess();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z10) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 3) {
            this.consentCollectingUserData = Boolean.valueOf(z10);
            return;
        }
        if (i10 != 4) {
            return;
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        Intrinsics.checkNotNullExpressionValue(mBridgeSDK, "getMBridgeSDK()");
        IronLog.ADAPTER_API.verbose("setConsentStatus consentStatus = " + (z10 ? 1 : 0));
        mBridgeSDK.setConsentStatus(ContextProvider.getInstance().getApplicationContext(), z10 ? 1 : 0);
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
        Intrinsics.checkNotNullExpressionValue(valueForType, "formatValueForType(value….META_DATA_VALUE_BOOLEAN)");
        if (isCOPPAMetaData(key, valueForType)) {
            setCOPPAValue(MetaDataUtils.getMetaDataBooleanValue(valueForType));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void showInterstitial(@NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strOptString = config.optString("placementId");
        if (!isInterstitialReady(config)) {
            listener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
            return;
        }
        IronLog.ADAPTER_API.verbose("show interstitial with placementId = " + strOptString);
        MBBidNewInterstitialHandler mBBidNewInterstitialHandlerRetrieveAd = mInterstitialAds.retrieveAd(this);
        if (mBBidNewInterstitialHandlerRetrieveAd != null) {
            mBBidNewInterstitialHandlerRetrieveAd.showFromBid();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void showRewardedVideo(@NotNull JSONObject config, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strOptString = config.optString("placementId");
        if (!isRewardedVideoAvailable(config)) {
            listener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        IronLog.ADAPTER_API.verbose("show rewarded video with placementId = " + strOptString);
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.mRewardedVideoAd;
        if (mBBidRewardVideoHandler != null) {
            mBBidRewardVideoHandler.showFromBid();
        }
    }
}
