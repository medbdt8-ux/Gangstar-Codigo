package com.ironsource.adapters.pangle;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlay;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class PangleAdapter extends AbstractAdapter implements INetworkInitCallbackListener {

    @NotNull
    private static final String ADAPTER_VERSION_KEY = "adapter_version";

    @NotNull
    private static final String APP_ID_KEY = "appID";

    @NotNull
    private static final String BANNER_SIZE_IS_NULL_ERROR_MSG = "banner size is null, banner has been destroyed";

    @NotNull
    private static final String GitHash = "f18efe2";

    @NotNull
    private static final String LEVELPLAY_ADXID = "33";

    @NotNull
    private static final String MEDIATION_NAME = "Ironsource";

    @NotNull
    private static final String MEDIATION_NAME_KEY = "mediation";

    @NotNull
    private static final String META_DATA_PANGLE_COPPA_KEY = "Pangle_COPPA";

    @NotNull
    private static final String NAME_KEY = "name";
    private static final int PANGLE_CHILD_DIRECTED_TYPE_CHILD = 1;
    private static final int PANGLE_CHILD_DIRECTED_TYPE_DEFAULT = -1;
    private static final int PANGLE_CHILD_DIRECTED_TYPE_NON_CHILD = 0;
    public static final int PANGLE_NOT_ALLOW_CHILD_ERROR_CODE = 20002;

    @NotNull
    public static final String PANGLE_NOT_ALLOW_CHILD_ERROR_MSG = "Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users.";
    public static final int PANGLE_NO_FILL_ERROR_CODE = 20001;

    @NotNull
    private static final String SLOT_ID_KEY = "slotID";

    @NotNull
    private static final String VALUE_KEY = "value";

    @NotNull
    private static final String VERSION = "5.3.0";

    @NotNull
    private final CopyOnWriteArraySet<String> mRewardedVideoSlotIdsForInitCallbacks;

    @NotNull
    private ConcurrentHashMap<String, PangleBannerAdListener> mSlotIdToBannerAdListener;

    @NotNull
    private ConcurrentHashMap<String, BannerSmashListener> mSlotIdToBannerListener;

    @NotNull
    private ConcurrentHashMap<String, PAGBannerAd> mSlotIdToBannerView;

    @NotNull
    private ConcurrentHashMap<String, PAGInterstitialAd> mSlotIdToInterstitialAd;

    @NotNull
    private final ConcurrentHashMap<String, Boolean> mSlotIdToInterstitialAdAvailability;

    @NotNull
    private ConcurrentHashMap<String, PangleInterstitialAdListener> mSlotIdToInterstitialAdListener;

    @NotNull
    private ConcurrentHashMap<String, InterstitialSmashListener> mSlotIdToInterstitialListener;

    @NotNull
    private ConcurrentHashMap<String, PAGRewardedAd> mSlotIdToRewardedVideoAd;

    @NotNull
    private final ConcurrentHashMap<String, Boolean> mSlotIdToRewardedVideoAdAvailability;

    @NotNull
    private ConcurrentHashMap<String, PangleRewardedVideoAdListener> mSlotIdToRewardedVideoAdListener;

    @NotNull
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mSlotIdToRewardedVideoListener;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static int mChildDirected = -1;

    @NotNull
    private static final PAGConfig.Builder mPAGConfigBuilder = new PAGConfig.Builder();

    @NotNull
    private static final AtomicBoolean mWasInitCalled = new AtomicBoolean(false);

    @NotNull
    private static Companion.InitState mInitState = Companion.InitState.INIT_STATE_NONE;

    @NotNull
    private static final HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    public static final class Companion {

        private enum InitState {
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
            String sDKVersion = PAGSdk.getSDKVersion();
            Intrinsics.checkNotNullExpressionValue(sDKVersion, "getSDKVersion()");
            return sDKVersion;
        }

        @NotNull
        public final IntegrationData getIntegrationData(@Nullable Context context) {
            return new IntegrationData("Pangle", "5.3.0");
        }

        @NotNull
        public final PangleAdapter startAdapter(@NotNull String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            return new PangleAdapter(providerName);
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Companion.InitState.values().length];
            try {
                iArr[Companion.InitState.INIT_STATE_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.InitState.INIT_STATE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleAdapter(@NotNull String providerName) {
        super(providerName);
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        this.mSlotIdToRewardedVideoListener = new ConcurrentHashMap<>();
        this.mSlotIdToRewardedVideoAdListener = new ConcurrentHashMap<>();
        this.mSlotIdToRewardedVideoAd = new ConcurrentHashMap<>();
        this.mSlotIdToRewardedVideoAdAvailability = new ConcurrentHashMap<>();
        this.mRewardedVideoSlotIdsForInitCallbacks = new CopyOnWriteArraySet<>();
        this.mSlotIdToInterstitialListener = new ConcurrentHashMap<>();
        this.mSlotIdToInterstitialAdListener = new ConcurrentHashMap<>();
        this.mSlotIdToInterstitialAd = new ConcurrentHashMap<>();
        this.mSlotIdToInterstitialAdAvailability = new ConcurrentHashMap<>();
        this.mSlotIdToBannerListener = new ConcurrentHashMap<>();
        this.mSlotIdToBannerAdListener = new ConcurrentHashMap<>();
        this.mSlotIdToBannerView = new ConcurrentHashMap<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    private final void collectBiddingData(final BiddingDataCallback biddingDataCallback, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(SLOT_ID_KEY);
        if (mInitState == Companion.InitState.INIT_STATE_FAILED) {
            IronLog.INTERNAL.verbose("returning null as token since init is not successful");
            biddingDataCallback.onFailure("returning null as token since init is not successful - Pangle");
            return;
        }
        if (isCoppaChildUser()) {
            IronLog.INTERNAL.verbose(PANGLE_NOT_ALLOW_CHILD_ERROR_MSG);
            biddingDataCallback.onFailure("Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users. - Pangle");
        } else {
            PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
            pAGBiddingRequest.setSlotId(strOptString);
            pAGBiddingRequest.setAdxId(LEVELPLAY_ADXID);
            PAGSdk.getBiddingToken(ContextProvider.getInstance().getApplicationContext(), pAGBiddingRequest, new BiddingTokenCallback() { // from class: com.ironsource.adapters.pangle.a
                @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
                public final void onBiddingTokenCollected(String str) {
                    PangleAdapter.collectBiddingData$lambda$18(biddingDataCallback, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void collectBiddingData$lambda$18(BiddingDataCallback biddingDataCallback, String bidToken) {
        Intrinsics.checkNotNullParameter(biddingDataCallback, "$biddingDataCallback");
        if (bidToken == null || bidToken.length() == 0) {
            biddingDataCallback.onFailure("Failed to receive token - Pangle");
            return;
        }
        IronLog.ADAPTER_API.verbose("token = " + bidToken);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullExpressionValue(bidToken, "bidToken");
        linkedHashMap.put("token", bidToken);
        biddingDataCallback.onSuccess(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroyBanner$lambda$14(PangleAdapter this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PAGBannerAd pAGBannerAd = this$0.mSlotIdToBannerView.get(str);
        if (pAGBannerAd != null) {
            pAGBannerAd.setAdInteractionListener(null);
        }
        PAGBannerAd pAGBannerAd2 = this$0.mSlotIdToBannerView.get(str);
        if (pAGBannerAd2 != null) {
            pAGBannerAd2.destroy();
        }
        this$0.mSlotIdToBannerView.remove(str);
    }

    @NotNull
    public static final String getAdapterSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.widget.FrameLayout.LayoutParams getBannerLayoutParams(com.ironsource.mediationsdk.ISBannerSize r6) {
        /*
            r5 = this;
            com.ironsource.environment.ContextProvider r0 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r6 = r6.getDescription()
            if (r6 == 0) goto L87
            int r1 = r6.hashCode()
            r2 = -387072689(0xffffffffe8edbd4f, float:-8.981544E24)
            if (r1 == r2) goto L6c
            r2 = 79011241(0x4b59da9, float:4.2697683E-36)
            r3 = 50
            r4 = 320(0x140, float:4.48E-43)
            if (r1 == r2) goto L3d
            r2 = 1951953708(0x7458732c, float:6.859571E31)
            if (r1 == r2) goto L26
            goto L87
        L26:
            java.lang.String r1 = "BANNER"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L2f
            goto L87
        L2f:
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            int r1 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r4)
            int r0 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r3)
            r6.<init>(r1, r0)
            goto L8d
        L3d:
            java.lang.String r1 = "SMART"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L46
            goto L87
        L46:
            boolean r6 = com.ironsource.mediationsdk.AdapterUtils.isLargeScreen(r0)
            if (r6 == 0) goto L5e
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r1 = 728(0x2d8, float:1.02E-42)
            int r1 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r1)
            r2 = 90
            int r0 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r2)
            r6.<init>(r1, r0)
            goto L8d
        L5e:
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            int r1 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r4)
            int r0 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r3)
            r6.<init>(r1, r0)
            goto L8d
        L6c:
            java.lang.String r1 = "RECTANGLE"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L75
            goto L87
        L75:
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r1 = 300(0x12c, float:4.2E-43)
            int r1 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r1)
            r2 = 250(0xfa, float:3.5E-43)
            int r0 = com.ironsource.mediationsdk.AdapterUtils.dpToPixels(r0, r2)
            r6.<init>(r1, r0)
            goto L8d
        L87:
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r0 = 0
            r6.<init>(r0, r0)
        L8d:
            r0 = 17
            r6.gravity = r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adapters.pangle.PangleAdapter.getBannerLayoutParams(com.ironsource.mediationsdk.ISBannerSize):android.widget.FrameLayout$LayoutParams");
    }

    private final PAGBannerSize getBannerSize(ISBannerSize iSBannerSize) {
        String description = iSBannerSize.getDescription();
        if (description != null) {
            int iHashCode = description.hashCode();
            if (iHashCode != -387072689) {
                if (iHashCode != 79011241) {
                    if (iHashCode == 1951953708 && description.equals(com.ironsource.mediationsdk.l.f38098a)) {
                        PAGBannerSize BANNER_W_320_H_50 = PAGBannerSize.BANNER_W_320_H_50;
                        Intrinsics.checkNotNullExpressionValue(BANNER_W_320_H_50, "BANNER_W_320_H_50");
                        return BANNER_W_320_H_50;
                    }
                } else if (description.equals(com.ironsource.mediationsdk.l.f38102e)) {
                    PAGBannerSize pAGBannerSize = AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? PAGBannerSize.BANNER_W_728_H_90 : PAGBannerSize.BANNER_W_320_H_50;
                    Intrinsics.checkNotNullExpressionValue(pAGBannerSize, "if (AdapterUtils.isLarge…20_H_50\n                }");
                    return pAGBannerSize;
                }
            } else if (description.equals(com.ironsource.mediationsdk.l.f38100c)) {
                PAGBannerSize BANNER_W_300_H_250 = PAGBannerSize.BANNER_W_300_H_250;
                Intrinsics.checkNotNullExpressionValue(BANNER_W_300_H_250, "BANNER_W_300_H_250");
                return BANNER_W_300_H_250;
            }
        }
        return new PAGBannerSize(0, 0);
    }

    @NotNull
    public static final IntegrationData getIntegrationData(@Nullable Context context) {
        return Companion.getIntegrationData(context);
    }

    private final String getMediationInfo() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", MEDIATION_NAME_KEY);
            jSONObject.put("value", MEDIATION_NAME);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", ADAPTER_VERSION_KEY);
            jSONObject2.put("value", "5.3.0");
            jSONArray.put(jSONObject2);
            IronLog.INTERNAL.verbose("mediationInfo = " + jSONArray);
        } catch (JSONException e10) {
            IronLog.INTERNAL.error("Error while creating mediation info object - " + e10);
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "mediationInfo.toString()");
        return string;
    }

    private final void initSdk(String str) {
        if (mInitState == Companion.InitState.INIT_STATE_NONE || mInitState == Companion.InitState.INIT_STATE_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (mWasInitCalled.compareAndSet(false, true)) {
            mInitState = Companion.InitState.INIT_STATE_IN_PROGRESS;
            IronLog.ADAPTER_API.verbose("appId = " + str);
            if (isCoppaChildUser()) {
                initializationFailure(PANGLE_NOT_ALLOW_CHILD_ERROR_CODE, PANGLE_NOT_ALLOW_CHILD_ERROR_MSG);
                return;
            }
            final Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            final PAGConfig pAGConfigBuild = mPAGConfigBuilder.appId(str).setAdxId(LEVELPLAY_ADXID).setUserData(getMediationInfo()).debugLog(isAdaptersDebugEnabled()).supportMultiProcess(false).build();
            AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.b
                @Override // java.lang.Runnable
                public final void run() {
                    PangleAdapter.initSdk$lambda$0(applicationContext, pAGConfigBuild, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSdk$lambda$0(Context context, PAGConfig pAGConfig, final PangleAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PAGSdk.init(context, pAGConfig, new PAGSdk.PAGInitCallback() { // from class: com.ironsource.adapters.pangle.PangleAdapter$initSdk$1$1
            @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
            public void fail(int i10, @NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.this$0.initializationFailure(i10, message);
            }

            @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
            public void success() {
                this.this$0.initializationSuccess();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializationFailure(int i10, String str) {
        IronLog.ADAPTER_CALLBACK.verbose("error code = " + i10 + ", message = " + str);
        mInitState = Companion.InitState.INIT_STATE_FAILED;
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onNetworkInitCallbackFailed(str);
        }
        initCallbackListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializationSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose();
        mInitState = Companion.InitState.INIT_STATE_SUCCESS;
        for (INetworkInitCallbackListener initCallbackListeners2 : initCallbackListeners) {
            Intrinsics.checkNotNullExpressionValue(initCallbackListeners2, "initCallbackListeners");
            initCallbackListeners2.onNetworkInitCallbackSuccess();
        }
        initCallbackListeners.clear();
    }

    private final boolean isCoppaChildUser() {
        return mChildDirected == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBannerForBidding$lambda$13(ISBannerSize iSBannerSize, BannerSmashListener listener, String str, PAGBannerRequest bannerRequest, PangleBannerAdListener bannerAdListener) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(bannerRequest, "$bannerRequest");
        Intrinsics.checkNotNullParameter(bannerAdListener, "$bannerAdListener");
        if (iSBannerSize != null) {
            PAGBannerAd.loadAd(str, bannerRequest, bannerAdListener);
        } else {
            IronLog.INTERNAL.error(BANNER_SIZE_IS_NULL_ERROR_MSG);
            listener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(BANNER_SIZE_IS_NULL_ERROR_MSG));
        }
    }

    private final void loadInterstitialInternal(final String str, String str2, InterstitialSmashListener interstitialSmashListener) {
        setInterstitialAdAvailability$pangleadapter_release(str, false);
        if (isCoppaChildUser()) {
            IronLog.INTERNAL.error("Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            interstitialSmashListener.onInterstitialAdLoadFailed(new IronSourceError(PANGLE_NOT_ALLOW_CHILD_ERROR_CODE, "Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users."));
            return;
        }
        final PangleInterstitialAdListener pangleInterstitialAdListener = new PangleInterstitialAdListener(interstitialSmashListener, new WeakReference(this), str);
        this.mSlotIdToInterstitialAdListener.put(str, pangleInterstitialAdListener);
        final PAGInterstitialRequest pAGInterstitialRequest = new PAGInterstitialRequest();
        if (str2 != null) {
            pAGInterstitialRequest.setAdString(str2);
        }
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.c
            @Override // java.lang.Runnable
            public final void run() {
                PangleAdapter.loadInterstitialInternal$lambda$10(str, pAGInterstitialRequest, pangleInterstitialAdListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInterstitialInternal$lambda$10(String slotId, PAGInterstitialRequest request, PangleInterstitialAdListener interstitialAdListener) {
        Intrinsics.checkNotNullParameter(slotId, "$slotId");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(interstitialAdListener, "$interstitialAdListener");
        PAGInterstitialAd.loadAd(slotId, request, interstitialAdListener);
    }

    private final void loadRewardedVideoInternal(final String str, String str2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.verbose("slotId = " + str);
        setRewardedVideoAdAvailability$pangleadapter_release(str, false);
        if (isCoppaChildUser()) {
            IronLog.INTERNAL.error("Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(PANGLE_NOT_ALLOW_CHILD_ERROR_CODE, "Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users."));
        } else {
            final PangleRewardedVideoAdListener pangleRewardedVideoAdListener = new PangleRewardedVideoAdListener(rewardedVideoSmashListener, new WeakReference(this), str);
            this.mSlotIdToRewardedVideoAdListener.put(str, pangleRewardedVideoAdListener);
            final PAGRewardedRequest pAGRewardedRequest = new PAGRewardedRequest();
            if (str2 != null) {
                pAGRewardedRequest.setAdString(str2);
            }
            AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.f
                @Override // java.lang.Runnable
                public final void run() {
                    PangleAdapter.loadRewardedVideoInternal$lambda$7(str, pAGRewardedRequest, pangleRewardedVideoAdListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadRewardedVideoInternal$lambda$7(String slotId, PAGRewardedRequest request, PangleRewardedVideoAdListener rewardedVideoAdListener) {
        Intrinsics.checkNotNullParameter(slotId, "$slotId");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(rewardedVideoAdListener, "$rewardedVideoAdListener");
        PAGRewardedAd.loadAd(slotId, request, rewardedVideoAdListener);
    }

    private final void setCCPAValue(boolean z10) {
        int i10;
        String str;
        if (z10) {
            i10 = 0;
            str = "PAG_PA_CONSENT_TYPE_NO_CONSENT";
        } else {
            i10 = 1;
            str = "PAG_PA_CONSENT_TYPE_CONSENT";
        }
        IronLog.ADAPTER_API.verbose("ccpaValue = " + str);
        mPAGConfigBuilder.setPAConsent(i10);
    }

    private final void setCOPPAValue(String str) {
        String str2;
        Integer intOrNull = j.toIntOrNull(str);
        if (intOrNull != null && intOrNull.intValue() == 1) {
            mChildDirected = 1;
            str2 = "PANGLE_CHILD_DIRECTED_TYPE_CHILD";
        } else if (intOrNull != null && intOrNull.intValue() == 0) {
            mChildDirected = 0;
            str2 = "PANGLE_CHILD_DIRECTED_TYPE_NON_CHILD";
        } else {
            mChildDirected = -1;
            str2 = "PANGLE_CHILD_DIRECTED_TYPE_DEFAULT";
        }
        IronLog.ADAPTER_API.verbose("coppaValue = " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInterstitial$lambda$12$lambda$11(PAGInterstitialAd interstitialAd, Activity activity) {
        Intrinsics.checkNotNullParameter(interstitialAd, "$interstitialAd");
        interstitialAd.show(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRewardedVideo$lambda$9$lambda$8(PAGRewardedAd rewardedVideoAd, Activity activity) {
        Intrinsics.checkNotNullParameter(rewardedVideoAd, "$rewardedVideoAd");
        rewardedVideoAd.show(activity);
    }

    @NotNull
    public static final PangleAdapter startAdapter(@NotNull String str) {
        return Companion.startAdapter(str);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void collectBannerBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        collectBiddingData(biddingDataCallback, config);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void collectInterstitialBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        collectBiddingData(biddingDataCallback, config);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void collectRewardedVideoBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        collectBiddingData(biddingDataCallback, config);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void destroyBanner(@Nullable JSONObject jSONObject) {
        final String strOptString = jSONObject != null ? jSONObject.optString(SLOT_ID_KEY) : null;
        IronLog ironLog = IronLog.ADAPTER_API;
        ironLog.verbose("slotId = " + strOptString);
        if (!this.mSlotIdToBannerView.containsKey(strOptString)) {
            ironLog.verbose("Banner is already destroyed");
        } else {
            if (strOptString == null || strOptString.length() == 0) {
                return;
            }
            AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.g
                @Override // java.lang.Runnable
                public final void run() {
                    PangleAdapter.destroyBanner$lambda$14(this.f36433a, strOptString);
                }
            });
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getCoreSDKVersion() {
        return Companion.getAdapterSDKVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    @NotNull
    public String getVersion() {
        return "5.3.0";
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void initAndLoadRewardedVideo(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strOptString = jSONObject != null ? jSONObject.optString(SLOT_ID_KEY) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("appID") : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing param - slotID");
            listener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            IronLog.INTERNAL.error("Missing param - appID");
            listener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        IronLog.ADAPTER_API.verbose("slotId = " + strOptString);
        this.mSlotIdToRewardedVideoListener.put(strOptString, listener);
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 1) {
            loadRewardedVideoInternal(strOptString, null, listener);
            return;
        }
        if (i10 != 2) {
            initSdk(strOptString2);
            return;
        }
        IronLog.INTERNAL.verbose("init failed - slotId = " + strOptString);
        listener.onRewardedVideoAvailabilityChanged(false);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void initBannerForBidding(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @NotNull BannerSmashListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strOptString = jSONObject != null ? jSONObject.optString(SLOT_ID_KEY) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("appID") : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing param - slotID");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params - slotID", "Banner"));
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            IronLog.INTERNAL.error("Missing param - appID");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params - appID", "Banner"));
            return;
        }
        IronLog.ADAPTER_API.verbose("slotId = " + strOptString);
        this.mSlotIdToBannerListener.put(strOptString, listener);
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 1) {
            listener.onBannerInitSuccess();
            return;
        }
        if (i10 != 2) {
            initSdk(strOptString2);
            return;
        }
        IronLog.INTERNAL.verbose("init failed - slotId = " + strOptString);
        listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Pangle SDK init failed", "Banner"));
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitial(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strOptString = jSONObject != null ? jSONObject.optString(SLOT_ID_KEY) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("appID") : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing param - slotID");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params - slotID", "Interstitial"));
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            IronLog.INTERNAL.error("Missing param - appID");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params - appID", "Interstitial"));
            return;
        }
        IronLog.ADAPTER_API.verbose("slotId = " + strOptString);
        this.mSlotIdToInterstitialListener.put(strOptString, listener);
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 1) {
            listener.onInterstitialInitSuccess();
            return;
        }
        if (i10 != 2) {
            initSdk(strOptString2);
            return;
        }
        IronLog.INTERNAL.verbose("init failed - slotId = " + strOptString);
        listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Pangle SDK init failed", "Interstitial"));
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitialForBidding(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.INTERNAL.verbose();
        initInterstitial(str, str2, jSONObject, listener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void initRewardedVideoWithCallback(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strOptString = jSONObject != null ? jSONObject.optString(SLOT_ID_KEY) : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("appID") : null;
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing param - slotID");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params - slotID", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            IronLog.INTERNAL.error("Missing param - appID");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params - appID", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        IronLog.ADAPTER_API.verbose("slotId = " + strOptString);
        this.mSlotIdToRewardedVideoListener.put(strOptString, listener);
        this.mRewardedVideoSlotIdsForInitCallbacks.add(strOptString);
        int i10 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i10 == 1) {
            listener.onRewardedVideoInitSuccess();
            return;
        }
        if (i10 != 2) {
            initSdk(strOptString2);
            return;
        }
        IronLog.INTERNAL.verbose("init failed - slotId = " + strOptString);
        listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Pangle SDK init failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public boolean isInterstitialReady(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String strOptString = config.optString(SLOT_ID_KEY);
        return strOptString != null && strOptString.length() != 0 && this.mSlotIdToInterstitialAd.containsKey(strOptString) && this.mSlotIdToInterstitialAdAvailability.containsKey(strOptString) && Intrinsics.areEqual(this.mSlotIdToInterstitialAdAvailability.get(strOptString), Boolean.TRUE);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public boolean isRewardedVideoAvailable(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String strOptString = config.optString(SLOT_ID_KEY);
        return strOptString != null && strOptString.length() != 0 && this.mSlotIdToRewardedVideoAd.containsKey(strOptString) && this.mSlotIdToRewardedVideoAdAvailability.containsKey(strOptString) && Intrinsics.areEqual(this.mSlotIdToRewardedVideoAdAvailability.get(strOptString), Boolean.TRUE);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public boolean isUsingActivityBeforeImpression(@NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return false;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @Nullable final ISBannerSize iSBannerSize, @NotNull final BannerSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final String slotId = config.optString(SLOT_ID_KEY);
        IronLog.ADAPTER_API.verbose("slotId = " + slotId);
        if (iSBannerSize == null) {
            IronLog.INTERNAL.error(BANNER_SIZE_IS_NULL_ERROR_MSG);
            listener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(BANNER_SIZE_IS_NULL_ERROR_MSG));
            return;
        }
        if (isCoppaChildUser()) {
            IronLog.INTERNAL.error("Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            listener.onBannerAdLoadFailed(new IronSourceError(PANGLE_NOT_ALLOW_CHILD_ERROR_CODE, "Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users."));
            return;
        }
        FrameLayout.LayoutParams bannerLayoutParams = getBannerLayoutParams(iSBannerSize);
        WeakReference weakReference = new WeakReference(this);
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        final PangleBannerAdListener pangleBannerAdListener = new PangleBannerAdListener(listener, weakReference, slotId, bannerLayoutParams);
        this.mSlotIdToBannerAdListener.put(slotId, pangleBannerAdListener);
        final PAGBannerRequest pAGBannerRequest = new PAGBannerRequest(getBannerSize(iSBannerSize));
        pAGBannerRequest.setAdString(str);
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.h
            @Override // java.lang.Runnable
            public final void run() {
                PangleAdapter.loadBannerForBidding$lambda$13(iSBannerSize, listener, slotId, pAGBannerRequest, pangleBannerAdListener);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitial(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String slotId = config.optString(SLOT_ID_KEY);
        IronLog.ADAPTER_API.verbose("slotId = " + slotId);
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        loadInterstitialInternal(slotId, null, listener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitialForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String slotId = config.optString(SLOT_ID_KEY);
        IronLog.ADAPTER_API.verbose("slotId = " + slotId);
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        loadInterstitialInternal(slotId, str, listener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void loadRewardedVideo(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String slotId = config.optString(SLOT_ID_KEY);
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        loadRewardedVideoInternal(slotId, null, listener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void loadRewardedVideoForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String slotId = config.optString(SLOT_ID_KEY);
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        loadRewardedVideoInternal(slotId, str, listener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mSlotIdToRewardedVideoListener.entrySet()) {
            String key = entry.getKey();
            RewardedVideoSmashListener value = entry.getValue();
            if (this.mRewardedVideoSlotIdsForInitCallbacks.contains(key)) {
                value.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError(error, IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else {
                value.onRewardedVideoAvailabilityChanged(false);
            }
        }
        Iterator<Map.Entry<String, InterstitialSmashListener>> it = this.mSlotIdToInterstitialListener.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(error, "Interstitial"));
        }
        Iterator<Map.Entry<String, BannerSmashListener>> it2 = this.mSlotIdToBannerListener.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().onBannerInitFailed(ErrorBuilder.buildInitFailedError(error, "Banner"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mSlotIdToRewardedVideoListener.entrySet()) {
            String key = entry.getKey();
            RewardedVideoSmashListener value = entry.getValue();
            if (this.mRewardedVideoSlotIdsForInitCallbacks.contains(key)) {
                value.onRewardedVideoInitSuccess();
            } else {
                loadRewardedVideoInternal(key, null, value);
            }
        }
        Iterator<Map.Entry<String, InterstitialSmashListener>> it = this.mSlotIdToInterstitialListener.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onInterstitialInitSuccess();
        }
        Iterator<Map.Entry<String, BannerSmashListener>> it2 = this.mSlotIdToBannerListener.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().onBannerInitSuccess();
        }
    }

    public final void setBannerAd$pangleadapter_release(@NotNull String slotId, @Nullable PAGBannerAd pAGBannerAd) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        if (pAGBannerAd != null) {
            this.mSlotIdToBannerView.put(slotId, pAGBannerAd);
            pAGBannerAd.setAdInteractionListener(this.mSlotIdToBannerAdListener.get(slotId));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z10) {
        int i10;
        String str;
        if (z10) {
            i10 = 1;
            str = "PAG_GDPR_CONSENT_TYPE_CONSENT";
        } else {
            i10 = 0;
            str = "PAG_GDPR_CONSENT_TYPE_NO_CONSENT";
        }
        IronLog.ADAPTER_API.verbose("consent = " + str);
        mPAGConfigBuilder.setGDPRConsent(i10);
    }

    public final void setInterstitialAd$pangleadapter_release(@NotNull String slotId, @Nullable PAGInterstitialAd pAGInterstitialAd) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        if (pAGInterstitialAd != null) {
            this.mSlotIdToInterstitialAd.put(slotId, pAGInterstitialAd);
        }
    }

    public final void setInterstitialAdAvailability$pangleadapter_release(@NotNull String slotId, boolean z10) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        this.mSlotIdToInterstitialAdAvailability.put(slotId, Boolean.valueOf(z10));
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
        } else if (MetaDataUtils.isValidMetaData(key, META_DATA_PANGLE_COPPA_KEY, str)) {
            setCOPPAValue(str);
        }
    }

    public final void setRewardedVideoAd$pangleadapter_release(@NotNull String slotId, @Nullable PAGRewardedAd pAGRewardedAd) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        if (pAGRewardedAd != null) {
            this.mSlotIdToRewardedVideoAd.put(slotId, pAGRewardedAd);
        }
    }

    public final void setRewardedVideoAdAvailability$pangleadapter_release(@NotNull String slotId, boolean z10) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        this.mSlotIdToRewardedVideoAdAvailability.put(slotId, Boolean.valueOf(z10));
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void showInterstitial(@NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String slotId = config.optString(SLOT_ID_KEY);
        IronLog.ADAPTER_API.verbose("slotId = " + slotId);
        if (isCoppaChildUser()) {
            IronLog.INTERNAL.error("Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            listener.onInterstitialAdShowFailed(new IronSourceError(PANGLE_NOT_ALLOW_CHILD_ERROR_CODE, "Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users."));
            return;
        }
        if (isInterstitialReady(config)) {
            final Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            final PAGInterstitialAd pAGInterstitialAd = this.mSlotIdToInterstitialAd.get(slotId);
            if (pAGInterstitialAd != null) {
                pAGInterstitialAd.setAdInteractionListener(this.mSlotIdToInterstitialAdListener.get(slotId));
                AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        PangleAdapter.showInterstitial$lambda$12$lambda$11(pAGInterstitialAd, currentActiveActivity);
                    }
                });
            }
        } else {
            listener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        setInterstitialAdAvailability$pangleadapter_release(slotId, false);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void showRewardedVideo(@NotNull JSONObject config, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String slotId = config.optString(SLOT_ID_KEY);
        IronLog.ADAPTER_API.verbose("slotId = " + slotId);
        if (isCoppaChildUser()) {
            IronLog.INTERNAL.error("Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            listener.onRewardedVideoAdShowFailed(new IronSourceError(PANGLE_NOT_ALLOW_CHILD_ERROR_CODE, "Child user - Pangle_COPPA indicates the user is a child. Pangle SDK V71 or higher does not support child users."));
            return;
        }
        if (isRewardedVideoAvailable(config)) {
            final Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            final PAGRewardedAd pAGRewardedAd = this.mSlotIdToRewardedVideoAd.get(slotId);
            if (pAGRewardedAd != null) {
                pAGRewardedAd.setAdInteractionListener(this.mSlotIdToRewardedVideoAdListener.get(slotId));
                AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        PangleAdapter.showRewardedVideo$lambda$9$lambda$8(pAGRewardedAd, currentActiveActivity);
                    }
                });
            }
        } else {
            listener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
        setRewardedVideoAdAvailability$pangleadapter_release(slotId, false);
    }
}
