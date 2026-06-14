package com.ironsource.adapters.moloco;

import android.content.Context;
import com.ironsource.adapters.moloco.banner.MolocoBannerAdapter;
import com.ironsource.adapters.moloco.interstitial.MolocoInterstitialAdapter;
import com.ironsource.adapters.moloco.rewardedvideo.MolocoRewardedVideoAdapter;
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
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoBidTokenListener;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import com.unity3d.mediation.LevelPlay;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MolocoAdapter extends AbstractAdapter implements INetworkInitCallbackListener {

    @NotNull
    private static final String AD_UNIT_ID = "adUnitId";

    @NotNull
    private static final String APP_KEY = "appKey";

    @NotNull
    private static final String GitHash = "67f0f1d";

    @NotNull
    public static final String INVALID_CONFIGURATION = "invalid configuration";

    @NotNull
    private static final String META_DATA_MOLOCO_COPPA_KEY = "Moloco_COPPA";

    @NotNull
    private static final String VERSION = "5.4.0";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final MediationInfo mediationInfo = new MediationInfo("LevelPlay");

    @NotNull
    private static final AtomicBoolean mWasInitCalled = new AtomicBoolean(false);

    @NotNull
    private static Companion.InitState mInitState = Companion.InitState.INIT_STATE_NONE;

    @NotNull
    private static final HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class InitState {
            private static final /* synthetic */ kc.a $ENTRIES;
            private static final /* synthetic */ InitState[] $VALUES;
            public static final InitState INIT_STATE_NONE = new InitState("INIT_STATE_NONE", 0);
            public static final InitState INIT_STATE_IN_PROGRESS = new InitState("INIT_STATE_IN_PROGRESS", 1);
            public static final InitState INIT_STATE_SUCCESS = new InitState("INIT_STATE_SUCCESS", 2);
            public static final InitState INIT_STATE_FAILED = new InitState("INIT_STATE_FAILED", 3);

            private static final /* synthetic */ InitState[] $values() {
                return new InitState[]{INIT_STATE_NONE, INIT_STATE_IN_PROGRESS, INIT_STATE_SUCCESS, INIT_STATE_FAILED};
            }

            static {
                InitState[] initStateArr$values = $values();
                $VALUES = initStateArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(initStateArr$values);
            }

            private InitState(String str, int i10) {
            }

            @NotNull
            public static kc.a getEntries() {
                return $ENTRIES;
            }

            public static InitState valueOf(String str) {
                return (InitState) Enum.valueOf(InitState.class, str);
            }

            public static InitState[] values() {
                return (InitState[]) $VALUES.clone();
            }
        }

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MolocoAdError.ErrorType.values().length];
                try {
                    iArr[MolocoAdError.ErrorType.AD_LOAD_FAILED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String getAdUnitIdKey() {
            return "adUnitId";
        }

        @NotNull
        public final String getAdapterSDKVersion() {
            return com.moloco.sdk.BuildConfig.SDK_VERSION_NAME;
        }

        @NotNull
        public final String getAppKey() {
            return "appKey";
        }

        @NotNull
        public final IntegrationData getIntegrationData(@Nullable Context context) {
            return new IntegrationData("Moloco", "5.4.0");
        }

        @NotNull
        public final IronSourceError getLoadErrorAndCheckNoFill(@NotNull MolocoAdError error, int i10) {
            Intrinsics.checkNotNullParameter(error, "error");
            return WhenMappings.$EnumSwitchMapping$0[error.getErrorType().ordinal()] == 1 ? new IronSourceError(i10, error.getDescription()) : new IronSourceError(MolocoAdError.ErrorType.AD_LOAD_FAILED.getErrorCode(), error.getDescription());
        }

        @NotNull
        public final MediationInfo getMediationInfo() {
            return MolocoAdapter.mediationInfo;
        }

        @NotNull
        public final MolocoAdapter startAdapter(@NotNull String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            return new MolocoAdapter(providerName);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MolocoAdapter(@NotNull String providerName) {
        super(providerName);
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        setRewardedVideoAdapter(new MolocoRewardedVideoAdapter(this));
        setBannerAdapter(new MolocoBannerAdapter(this));
        setInterstitialAdapter(new MolocoInterstitialAdapter(this));
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void collectBiddingData$lambda$1(BiddingDataCallback biddingDataCallback, String bidToken, MolocoAdError.ErrorType errorType) {
        Intrinsics.checkNotNullParameter(bidToken, "bidToken");
        if (errorType == null) {
            HashMap map = new HashMap();
            IronLog.ADAPTER_API.verbose("token = " + bidToken);
            map.put("token", bidToken);
            biddingDataCallback.onSuccess(map);
            return;
        }
        biddingDataCallback.onFailure("failed to receive token - Moloco, errorCode = " + errorType.getErrorCode() + ", error = " + errorType.getDescription());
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
    public static final void initSdk$lambda$0(MolocoAdapter molocoAdapter, MolocoInitStatus molocoInitStatus) {
        Intrinsics.checkNotNullParameter(molocoInitStatus, "molocoInitStatus");
        String description = molocoInitStatus.getDescription();
        if (molocoInitStatus.getInitialization() == Initialization.SUCCESS) {
            IronLog.ADAPTER_API.verbose("Initialization success " + description);
            molocoAdapter.initializationSuccess();
            return;
        }
        IronLog.ADAPTER_API.verbose("Initialization failed " + description);
        molocoAdapter.initializationFailure();
    }

    private final void initializationFailure() {
        IronLog.ADAPTER_CALLBACK.verbose();
        mInitState = Companion.InitState.INIT_STATE_FAILED;
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            INetworkInitCallbackListener next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.onNetworkInitCallbackFailed("Moloco sdk init failed");
        }
        initCallbackListeners.clear();
    }

    private final void initializationSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose();
        mInitState = Companion.InitState.INIT_STATE_SUCCESS;
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            INetworkInitCallbackListener next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.onNetworkInitCallbackSuccess();
        }
        initCallbackListeners.clear();
    }

    private final void setCCPAValue(boolean z10) {
        IronLog.ADAPTER_API.verbose("value = " + z10);
        MolocoPrivacy.setPrivacy(new MolocoPrivacy.PrivacySettings(null, null, Boolean.valueOf(z10)));
    }

    private final void setCOPPAValue(boolean z10) {
        IronLog.ADAPTER_API.verbose("isCoppa = " + z10);
        MolocoPrivacy.setPrivacy(new MolocoPrivacy.PrivacySettings(null, Boolean.valueOf(z10), null));
    }

    @NotNull
    public static final MolocoAdapter startAdapter(@NotNull String str) {
        return Companion.startAdapter(str);
    }

    public final void collectBiddingData(@NotNull final BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        if (mInitState == Companion.InitState.INIT_STATE_SUCCESS) {
            MediationInfo mediationInfo2 = mediationInfo;
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Moloco.getBidToken(mediationInfo2, applicationContext, new MolocoBidTokenListener() { // from class: com.ironsource.adapters.moloco.a
                @Override // com.moloco.sdk.publisher.MolocoBidTokenListener
                public final void onBidTokenResult(String str, MolocoAdError.ErrorType errorType) {
                    MolocoAdapter.collectBiddingData$lambda$1(biddingDataCallback, str, errorType);
                }
            });
            return;
        }
        IronLog.INTERNAL.verbose("returning null as token since init isn't completed");
        biddingDataCallback.onFailure("returning null as token since init isn't completed - Moloco");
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
        return "5.4.0";
    }

    public final void initSdk(@NotNull String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        if (mInitState == Companion.InitState.INIT_STATE_NONE || mInitState == Companion.InitState.INIT_STATE_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (mWasInitCalled.compareAndSet(false, true)) {
            mInitState = Companion.InitState.INIT_STATE_IN_PROGRESS;
            IronLog.ADAPTER_API.verbose("appKey: " + appKey);
            MolocoLogger.setLogEnabled(isAdaptersDebugEnabled());
            Context applicationContext = ContextProvider.getInstance().getCurrentActiveActivity().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            Moloco.initialize(new MolocoInitParams(applicationContext, appKey, mediationInfo), new MolocoInitializationListener() { // from class: com.ironsource.adapters.moloco.b
                @Override // com.moloco.sdk.publisher.MolocoInitializationListener
                public final void onMolocoInitializationStatus(MolocoInitStatus molocoInitStatus) {
                    MolocoAdapter.initSdk$lambda$0(this.f36413a, molocoInitStatus);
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
        MolocoPrivacy.setPrivacy(new MolocoPrivacy.PrivacySettings(Boolean.valueOf(z10), null, null));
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
        Intrinsics.checkNotNullExpressionValue(valueForType, "formatValueForType(...)");
        if (MetaDataUtils.isValidCCPAMetaData(key, str)) {
            setCCPAValue(MetaDataUtils.getMetaDataBooleanValue(str));
        } else if (MetaDataUtils.isValidMetaData(key, META_DATA_MOLOCO_COPPA_KEY, valueForType)) {
            setCOPPAValue(MetaDataUtils.getMetaDataBooleanValue(valueForType));
        }
    }
}
