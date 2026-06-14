package com.ironsource.adapters.bidmachine.interstitial;

import android.text.TextUtils;
import b9.n;
import com.ironsource.adapters.bidmachine.BidMachineAdapter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import io.bidmachine.AdPlacementConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import m7.a;
import m7.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class BidMachineInterstitialAdapter extends AbstractInterstitialAdapter<BidMachineAdapter> {
    private boolean isInterstitialAdAvailable;

    @Nullable
    private a mInterstitialAd;

    @Nullable
    private BidMachineInterstitialAdListener mInterstitialAdListener;

    @Nullable
    private InterstitialSmashListener mInterstitialListener;

    @Nullable
    private d mInterstitialRequest;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BidMachineAdapter.Companion.InitState.values().length];
            try {
                iArr[BidMachineAdapter.Companion.InitState.INIT_STATE_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BidMachineAdapter.Companion.InitState.INIT_STATE_NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BidMachineAdapter.Companion.InitState.INIT_STATE_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BidMachineInterstitialAdapter(@NotNull BidMachineAdapter adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    private final AdPlacementConfig createInterstitialPlacementConfig(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(BidMachineAdapter.Companion.getPlacementIdKey());
        AdPlacementConfig.Builder builderInterstitialBuilder$default = AdPlacementConfig.Companion.interstitialBuilder$default(AdPlacementConfig.Companion, null, 1, null);
        if (strOptString != null && strOptString.length() != 0) {
            builderInterstitialBuilder$default.withPlacementId(strOptString);
        }
        return builderInterstitialBuilder$default.build();
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void collectInterstitialBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        getAdapter().collectBiddingData(biddingDataCallback, createInterstitialPlacementConfig(config));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void destroyInterstitialAd$bidmachineadapter_release() {
        a aVar = this.mInterstitialAd;
        if (aVar != null) {
        }
        a aVar2 = this.mInterstitialAd;
        if (aVar2 != null) {
            aVar2.destroy();
        }
        this.mInterstitialAd = null;
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitialForBidding(@Nullable String str, @Nullable String str2, @NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        String sourceId = config.optString(BidMachineAdapter.Companion.getSourceIdKey());
        if (TextUtils.isEmpty(sourceId)) {
            IronLog ironLog = IronLog.INTERNAL;
            Intrinsics.checkNotNullExpressionValue(sourceId, "sourceId");
            ironLog.error(getAdUnitIdMissingErrorString(sourceId));
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(sourceId), "Interstitial"));
            return;
        }
        this.mInterstitialListener = listener;
        int i10 = WhenMappings.$EnumSwitchMapping$0[getAdapter().getInitState().ordinal()];
        if (i10 == 1) {
            listener.onInterstitialInitSuccess();
        } else if (i10 == 2 || i10 == 3) {
            BidMachineAdapter adapter = getAdapter();
            Intrinsics.checkNotNullExpressionValue(sourceId, "sourceId");
            adapter.initSdk(sourceId);
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public boolean isInterstitialReady(@NotNull JSONObject config) {
        a aVar;
        Intrinsics.checkNotNullParameter(config, "config");
        return this.isInterstitialAdAvailable && (aVar = this.mInterstitialAd) != null && aVar.canShow() && !aVar.isExpired();
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitialForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        setInterstitialAdAvailability$bidmachineadapter_release(false);
        a aVar = new a(ContextProvider.getInstance().getApplicationContext());
        BidMachineInterstitialAdListener bidMachineInterstitialAdListener = new BidMachineInterstitialAdListener(new WeakReference(this), listener);
        aVar.setListener(bidMachineInterstitialAdListener);
        this.mInterstitialAdListener = bidMachineInterstitialAdListener;
        n bidPayload = new d.b(createInterstitialPlacementConfig(config)).setBidPayload(str);
        Intrinsics.checkNotNullExpressionValue(bidPayload, "Builder(adPlacementConfi…setBidPayload(serverData)");
        d dVar = (d) ((d.b) bidPayload).build();
        this.mInterstitialRequest = dVar;
        aVar.load(dVar);
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractAdUnitAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        InterstitialSmashListener interstitialSmashListener = this.mInterstitialListener;
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialInitSuccess();
        }
    }

    public final void setInterstitialAd$bidmachineadapter_release(@NotNull a interstitialAd) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        this.mInterstitialAd = interstitialAd;
    }

    public final void setInterstitialAdAvailability$bidmachineadapter_release(boolean z10) {
        this.isInterstitialAdAvailable = z10;
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void showInterstitial(@NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        if (isInterstitialReady(config)) {
            a aVar = this.mInterstitialAd;
            if (aVar != null) {
                aVar.show();
            }
        } else {
            listener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
        setInterstitialAdAvailability$bidmachineadapter_release(false);
    }
}
