package com.ironsource.adapters.bidmachine.banner;

import a7.d;
import a7.e;
import android.content.Context;
import android.widget.FrameLayout;
import b9.n;
import com.ironsource.adapters.bidmachine.BidMachineAdapter;
import com.ironsource.adapters.bidmachine.banner.BidMachineBannerAdapter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.adapter.AbstractBannerAdapter;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.BannerAdSize;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class BidMachineBannerAdapter extends AbstractBannerAdapter<BidMachineAdapter> {

    @NotNull
    private static final String BANNER_SIZE_IS_NULL_ERROR_MSG = "banner size is null, banner has been destroyed";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private BidMachineBannerAdListener mBannerAdListener;

    @Nullable
    private BannerSmashListener mBannerListener;

    @Nullable
    private d mBannerRequest;

    @Nullable
    private e mBannerViewAd;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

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
    public BidMachineBannerAdapter(@NotNull BidMachineAdapter adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    private final AdPlacementConfig createBannerPlacementConfig(JSONObject jSONObject, BannerAdSize bannerAdSize) {
        String strOptString = jSONObject.optString(BidMachineAdapter.Companion.getPlacementIdKey());
        AdPlacementConfig.Builder builderBannerBuilder = AdPlacementConfig.Companion.bannerBuilder(bannerAdSize);
        if (strOptString != null && strOptString.length() != 0) {
            builderBannerBuilder.withPlacementId(strOptString);
        }
        return builderBannerBuilder.build();
    }

    private final void destroyBannerViewAd() {
        postOnUIThread(new Runnable() { // from class: c5.b
            @Override // java.lang.Runnable
            public final void run() {
                BidMachineBannerAdapter.destroyBannerViewAd$lambda$1(this.f5065a);
            }
        });
        this.mBannerViewAd = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroyBannerViewAd$lambda$1(BidMachineBannerAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        e eVar = this$0.mBannerViewAd;
        if (eVar != null) {
        }
        e eVar2 = this$0.mBannerViewAd;
        if (eVar2 != null) {
            eVar2.destroy();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final BannerAdSize getBannerSize(ISBannerSize iSBannerSize) {
        if (iSBannerSize == null) {
            IronLog.INTERNAL.verbose("Banner size is null");
            return null;
        }
        String description = iSBannerSize.getDescription();
        if (description == null) {
            return null;
        }
        switch (description.hashCode()) {
            case -387072689:
                if (description.equals(com.ironsource.mediationsdk.l.f38100c)) {
                    return BannerAdSize.MediumRectangle;
                }
                return null;
            case 79011241:
                if (description.equals(com.ironsource.mediationsdk.l.f38102e)) {
                    return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? BannerAdSize.Leaderboard : BannerAdSize.Banner;
                }
                return null;
            case 446888797:
                if (description.equals(com.ironsource.mediationsdk.l.f38101d)) {
                    return BannerAdSize.Leaderboard;
                }
                return null;
            case 1951953708:
                if (description.equals(com.ironsource.mediationsdk.l.f38098a)) {
                    return BannerAdSize.Banner;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBannerForBidding$lambda$0(ISBannerSize iSBannerSize, BannerSmashListener listener, e bannerView, BidMachineBannerAdapter this$0) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(bannerView, "$bannerView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (iSBannerSize != null) {
            bannerView.load(this$0.mBannerRequest);
        } else {
            IronLog.INTERNAL.error(BANNER_SIZE_IS_NULL_ERROR_MSG);
            listener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(BANNER_SIZE_IS_NULL_ERROR_MSG));
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractBannerAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void collectBannerBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        Object objOpt = jSONObject != null ? jSONObject.opt("bannerSize") : null;
        if (!(objOpt instanceof ISBannerSize)) {
            IronLog.INTERNAL.verbose("Banner size is invalid or not of type ISBannerSize");
            biddingDataCallback.onFailure("Banner size is invalid or not of type ISBannerSize - BidMachine");
            return;
        }
        BannerAdSize bannerSize = getBannerSize((ISBannerSize) objOpt);
        if (bannerSize != null) {
            getAdapter().collectBiddingData(biddingDataCallback, createBannerPlacementConfig(config, bannerSize));
            return;
        }
        IronLog.INTERNAL.verbose("Unsupported or null banner size");
        biddingDataCallback.onFailure("Unsupported or null banner size - BidMachine");
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractBannerAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void destroyBanner(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IronLog.ADAPTER_API.verbose();
        destroyBannerViewAd();
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractBannerAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void initBannerForBidding(@Nullable String str, @Nullable String str2, @NotNull JSONObject config, @NotNull BannerSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        String sourceIdKey = BidMachineAdapter.Companion.getSourceIdKey();
        String sourceId = config.optString(sourceIdKey);
        if (sourceId == null || sourceId.length() == 0) {
            IronLog.INTERNAL.error(getAdUnitIdMissingErrorString(sourceIdKey));
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(sourceIdKey), "Banner"));
            return;
        }
        this.mBannerListener = listener;
        int i10 = WhenMappings.$EnumSwitchMapping$0[getAdapter().getInitState().ordinal()];
        if (i10 == 1) {
            listener.onBannerInitSuccess();
        } else if (i10 == 2 || i10 == 3) {
            BidMachineAdapter adapter = getAdapter();
            Intrinsics.checkNotNullExpressionValue(sourceId, "sourceId");
            adapter.initSdk(sourceId);
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractBannerAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @Nullable final ISBannerSize iSBannerSize, @NotNull final BannerSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        if (iSBannerSize == null) {
            IronLog.INTERNAL.error(BANNER_SIZE_IS_NULL_ERROR_MSG);
            listener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(BANNER_SIZE_IS_NULL_ERROR_MSG));
            return;
        }
        BannerAdSize bannerSize = getBannerSize(iSBannerSize);
        if (bannerSize == null) {
            listener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getAdapter().getProviderName()));
            return;
        }
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        BidMachineBannerAdListener bidMachineBannerAdListener = new BidMachineBannerAdListener(listener, new WeakReference(this), new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(applicationContext, bannerSize.getWidth()), AdapterUtils.dpToPixels(applicationContext, bannerSize.getHeight()), 17));
        this.mBannerAdListener = bidMachineBannerAdListener;
        final e eVar = new e(ContextProvider.getInstance().getApplicationContext());
        eVar.setListener(bidMachineBannerAdListener);
        n bidPayload = new d.c(createBannerPlacementConfig(config, bannerSize)).setBidPayload(str);
        Intrinsics.checkNotNullExpressionValue(bidPayload, "Builder(adPlacementConfi…setBidPayload(serverData)");
        this.mBannerRequest = (d) ((d.c) bidPayload).build();
        postOnUIThread(new Runnable() { // from class: c5.a
            @Override // java.lang.Runnable
            public final void run() {
                BidMachineBannerAdapter.loadBannerForBidding$lambda$0(iSBannerSize, listener, eVar, this);
            }
        });
    }

    public final void setBannerView$bidmachineadapter_release(@NotNull e ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        this.mBannerViewAd = ad2;
    }
}
