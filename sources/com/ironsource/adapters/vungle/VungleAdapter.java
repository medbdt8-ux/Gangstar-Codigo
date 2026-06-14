package com.ironsource.adapters.vungle;

import android.content.Context;
import com.ironsource.adapters.vungle.banner.VungleBannerAdapter;
import com.ironsource.adapters.vungle.interstitial.VungleInterstitialAdapter;
import com.ironsource.adapters.vungle.rewardedvideo.VungleRewardedVideoAdapter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.unity3d.mediation.LevelPlay;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VunglePrivacySettings;
import com.vungle.ads.VungleWrapperFramework;
import com.vungle.ads.g;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class VungleAdapter extends AbstractAdapter implements INetworkInitCallbackListener {

    @NotNull
    public static final String APP_ID = "AppID";

    @NotNull
    public static final String CREATIVE_ID_KEY = "creativeId";

    @NotNull
    private static final String GitHash = "c8e854e";

    @NotNull
    private static final String META_DATA_VUNGLE_CONSENT_MESSAGE_VERSION = "1.0.0";

    @NotNull
    private static final String META_DATA_VUNGLE_COPPA_KEY = "Vungle_COPPA";

    @NotNull
    public static final String PLACEMENT_ID = "PlacementId";

    @NotNull
    private static final String VERSION = "5.2.0";

    @NotNull
    private static final String VUNGLE_KEYWORD = "Vungle";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static AtomicBoolean isInitiated = new AtomicBoolean(false);

    @NotNull
    private static Companion.InitState mInitState = Companion.InitState.INIT_STATE_NONE;

    @NotNull
    private static final HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    public static final class Companion {

        public enum InitState {
            INIT_STATE_NONE,
            INIT_STATE_IN_PROGRESS,
            INIT_STATE_SUCCESS,
            INIT_STATE_FAILED
        }

        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String getAdapterSDKVersion() {
            return VungleAds.Companion.getSdkVersion();
        }

        @NotNull
        public final HashSet<INetworkInitCallbackListener> getInitCallbackListeners$vungleadapter_release() {
            return VungleAdapter.initCallbackListeners;
        }

        @NotNull
        public final IntegrationData getIntegrationData(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new IntegrationData("Vungle", "5.2.0");
        }

        @NotNull
        public final InitState getMInitState$vungleadapter_release() {
            return VungleAdapter.mInitState;
        }

        public final void setMInitState$vungleadapter_release(@NotNull InitState initState) {
            Intrinsics.checkNotNullParameter(initState, "<set-?>");
            VungleAdapter.mInitState = initState;
        }

        @NotNull
        public final VungleAdapter startAdapter(@NotNull String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            return new VungleAdapter(providerName);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VungleAdapter(@NotNull String providerName) {
        super(providerName);
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        setRewardedVideoAdapter(new VungleRewardedVideoAdapter(this));
        setInterstitialAdapter(new VungleInterstitialAdapter(this));
        setBannerAdapter(new VungleBannerAdapter(this));
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    @NotNull
    public static final String getAdapterSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    @NotNull
    public static final IntegrationData getIntegrationData(@NotNull Context context) {
        return Companion.getIntegrationData(context);
    }

    private final void setCCPAValue(boolean z10) {
        boolean z11 = !z10;
        IronLog.ADAPTER_API.verbose("ccpa = " + z11);
        VunglePrivacySettings.setCCPAStatus(z11);
    }

    private final void setCOPPAValue(boolean z10) {
        IronLog.ADAPTER_API.verbose("coppa = " + z10);
        VunglePrivacySettings.setCOPPAStatus(z10);
    }

    @NotNull
    public static final VungleAdapter startAdapter(@NotNull String str) {
        return Companion.startAdapter(str);
    }

    public final void collectBiddingData(@NotNull final BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        VungleAds.a aVar = VungleAds.Companion;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getInstance().applicationContext");
        aVar.getBiddingToken(applicationContext, new g() { // from class: com.ironsource.adapters.vungle.VungleAdapter.collectBiddingData.1
            @Override // com.vungle.ads.g
            public void onBidTokenCollected(@NotNull String bidToken) {
                Intrinsics.checkNotNullParameter(bidToken, "bidToken");
                HashMap map = new HashMap();
                String coreSDKVersion = VungleAdapter.this.getCoreSDKVersion();
                IronLog.ADAPTER_API.verbose("sdkVersion = " + coreSDKVersion + ", token = " + bidToken);
                map.put("sdkVersion", coreSDKVersion);
                map.put("token", bidToken);
                biddingDataCallback.onSuccess(map);
            }

            @Override // com.vungle.ads.g
            public void onBidTokenError(@NotNull String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                biddingDataCallback.onFailure("failed to receive token - Vungle , error = " + errorMessage);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getCoreSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    @NotNull
    public final Companion.InitState getInitState() {
        return mInitState;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getVersion() {
        return "5.2.0";
    }

    public final void initSDK(@NotNull Context context, @NotNull String appID) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appID, "appID");
        if (mInitState == Companion.InitState.INIT_STATE_NONE || mInitState == Companion.InitState.INIT_STATE_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (isInitiated.compareAndSet(false, true)) {
            IronLog.ADAPTER_API.verbose("appId = " + appID);
            mInitState = Companion.InitState.INIT_STATE_IN_PROGRESS;
            VungleAds.a aVar = VungleAds.Companion;
            aVar.setIntegrationName(VungleWrapperFramework.ironsource, "5.2.0");
            aVar.init(context, appID, new VungleInitListener());
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public boolean isUsingActivityBeforeImpression(@NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return false;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z10) {
        IronLog.ADAPTER_API.verbose("gdpr = " + z10);
        VunglePrivacySettings.setGDPRStatus(z10, META_DATA_VUNGLE_CONSENT_MESSAGE_VERSION);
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
        String valueForType = MetaDataUtils.formatValueForType(str, MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN);
        Intrinsics.checkNotNullExpressionValue(valueForType, "formatValueForType(\n    …A_VALUE_BOOLEAN\n        )");
        if (MetaDataUtils.isValidCCPAMetaData(key, str)) {
            setCCPAValue(MetaDataUtils.getMetaDataBooleanValue(str));
        } else if (MetaDataUtils.isValidMetaData(key, META_DATA_VUNGLE_COPPA_KEY, valueForType)) {
            setCOPPAValue(MetaDataUtils.getMetaDataBooleanValue(valueForType));
        }
    }
}
