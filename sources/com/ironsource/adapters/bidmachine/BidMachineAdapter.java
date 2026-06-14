package com.ironsource.adapters.bidmachine;

import android.content.Context;
import com.ironsource.adapters.bidmachine.banner.BidMachineBannerAdapter;
import com.ironsource.adapters.bidmachine.interstitial.BidMachineInterstitialAdapter;
import com.ironsource.adapters.bidmachine.rewardedvideo.BidMachineRewardedVideoAdapter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.unity3d.mediation.LevelPlay;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.BidMachine;
import io.bidmachine.BidTokenCallback;
import io.bidmachine.InitializationCallback;
import io.bidmachine.utils.BMError;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class BidMachineAdapter extends AbstractAdapter implements INetworkInitCallbackListener {

    @NotNull
    public static final String CREATIVE_ID_KEY = "creativeId";

    @NotNull
    private static final String GitHash = "e26d363";

    @NotNull
    private static final String META_DATA_BIDMACHINE_CCPA_CONSENT_VALUE = "1YN-";

    @NotNull
    private static final String META_DATA_BIDMACHINE_CCPA_NO_CONSENT_VALUE = "1YY-";

    @NotNull
    private static final String META_DATA_BIDMACHINE_COPPA_KEY = "BidMachine_COPPA";

    @NotNull
    private static final String PLACEMENT_ID_KEY = "placementId";

    @NotNull
    private static final String SOURCE_ID_KEY = "sourceId";

    @NotNull
    private static final String VERSION = "5.1.0";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final AtomicBoolean mWasInitCalled = new AtomicBoolean(false);

    @NotNull
    private static Companion.InitState mInitState = Companion.InitState.INIT_STATE_NONE;

    @NotNull
    private static final HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    public static final class Companion {

        public enum InitState {
            INIT_STATE_NONE,
            INIT_STATE_IN_PROGRESS,
            INIT_STATE_SUCCESS
        }

        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String getAdapterSDKVersion() {
            return "3.5.0";
        }

        @NotNull
        public final IntegrationData getIntegrationData(@Nullable Context context) {
            return new IntegrationData(BidMachine.NAME, "5.1.0");
        }

        @NotNull
        public final IronSourceError getLoadErrorAndCheckNoFill(@NotNull BMError error, int i10) {
            Intrinsics.checkNotNullParameter(error, "error");
            return error.getCode() == 103 ? new IronSourceError(i10, error.getMessage()) : new IronSourceError(error.getCode(), error.getMessage());
        }

        @NotNull
        public final String getPlacementIdKey() {
            return "placementId";
        }

        @NotNull
        public final String getSourceIdKey() {
            return BidMachineAdapter.SOURCE_ID_KEY;
        }

        @NotNull
        public final BidMachineAdapter startAdapter(@NotNull String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            return new BidMachineAdapter(providerName);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BidMachineAdapter(@NotNull String providerName) {
        super(providerName);
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        setRewardedVideoAdapter(new BidMachineRewardedVideoAdapter(this));
        setInterstitialAdapter(new BidMachineInterstitialAdapter(this));
        setBannerAdapter(new BidMachineBannerAdapter(this));
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void collectBiddingData$lambda$1(BiddingDataCallback biddingDataCallback, String token) {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "$biddingDataCallback");
        Intrinsics.checkNotNullParameter(token, "token");
        if (token.length() == 0) {
            IronLog.INTERNAL.verbose("failed to receive token - returned null/empty token");
            biddingDataCallback.onFailure("failed to receive token - returned null/empty token - BidMachine");
            return;
        }
        IronLog.ADAPTER_API.verbose("token = " + token);
        HashMap map = new HashMap();
        map.put("token", token);
        biddingDataCallback.onSuccess(map);
    }

    @NotNull
    public static final String getAdapterSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    @NotNull
    public static final IntegrationData getIntegrationData(@Nullable Context context) {
        return Companion.getIntegrationData(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSdk$lambda$0(BidMachineAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.initializationSuccess();
    }

    private final void initializationSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose();
        mInitState = Companion.InitState.INIT_STATE_SUCCESS;
        for (INetworkInitCallbackListener initCallbackListeners2 : initCallbackListeners) {
            Intrinsics.checkNotNullExpressionValue(initCallbackListeners2, "initCallbackListeners");
            initCallbackListeners2.onNetworkInitCallbackSuccess();
        }
        initCallbackListeners.clear();
    }

    private final void setCCPAValue(boolean z10) {
        String str = z10 ? META_DATA_BIDMACHINE_CCPA_NO_CONSENT_VALUE : META_DATA_BIDMACHINE_CCPA_CONSENT_VALUE;
        IronLog.ADAPTER_API.verbose("value = " + str);
        BidMachine.setUSPrivacyString(str);
    }

    private final void setCOPPAValue(boolean z10) {
        IronLog.ADAPTER_API.verbose("isCoppa = " + z10);
        BidMachine.setCoppa(Boolean.valueOf(z10));
    }

    @NotNull
    public static final BidMachineAdapter startAdapter(@NotNull String str) {
        return Companion.startAdapter(str);
    }

    public final void collectBiddingData(@NotNull final BiddingDataCallback biddingDataCallback, @NotNull AdPlacementConfig adPlacementConfig) {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        Intrinsics.checkNotNullParameter(adPlacementConfig, "adPlacementConfig");
        if (mInitState == Companion.InitState.INIT_STATE_SUCCESS) {
            BidMachine.getBidToken(ContextProvider.getInstance().getApplicationContext(), adPlacementConfig, new BidTokenCallback() { // from class: com.ironsource.adapters.bidmachine.b
                @Override // io.bidmachine.BidTokenCallback
                public final void onCollected(String str) {
                    BidMachineAdapter.collectBiddingData$lambda$1(biddingDataCallback, str);
                }
            });
            return;
        }
        IronLog.INTERNAL.verbose("returning null as token since init isn't completed");
        biddingDataCallback.onFailure("returning null as token since init isn't completed - BidMachine");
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
        return "5.1.0";
    }

    public final void initSdk(@NotNull String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        if (mInitState == Companion.InitState.INIT_STATE_NONE || mInitState == Companion.InitState.INIT_STATE_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (mWasInitCalled.compareAndSet(false, true)) {
            mInitState = Companion.InitState.INIT_STATE_IN_PROGRESS;
            IronLog.ADAPTER_API.verbose("sourceId = " + sourceId);
            BidMachine.setLoggingEnabled(isAdaptersDebugEnabled());
            BidMachine.initialize(ContextProvider.getInstance().getApplicationContext(), sourceId, new InitializationCallback() { // from class: com.ironsource.adapters.bidmachine.a
                @Override // io.bidmachine.InitializationCallback
                public final void onInitialized() {
                    BidMachineAdapter.initSdk$lambda$0(this.f36389a);
                }
            });
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public boolean isUsingActivityBeforeImpression(@NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return false;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z10) {
        IronLog.ADAPTER_API.verbose("consent = " + z10);
        BidMachine.setSubjectToGDPR(Boolean.TRUE);
        BidMachine.setConsentConfig(z10, null);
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
        } else if (MetaDataUtils.isValidMetaData(key, META_DATA_BIDMACHINE_COPPA_KEY, valueForType)) {
            setCOPPAValue(MetaDataUtils.getMetaDataBooleanValue(valueForType));
        }
    }
}
