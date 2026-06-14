package com.ironsource.adapters.moloco.banner;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import com.ironsource.adapters.moloco.MolocoAdapter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.adapter.AbstractBannerAdapter;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class MolocoBannerAdapter extends AbstractBannerAdapter<MolocoAdapter> {

    @Nullable
    private MolocoBannerAdLoadListener mAdLoadListener;

    @Nullable
    private MolocoBannerAdShowListener mAdShowListener;

    @Nullable
    private Banner mAdView;

    @Nullable
    private BannerSmashListener mListener;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MolocoAdapter.Companion.InitState.values().length];
            try {
                iArr[MolocoAdapter.Companion.InitState.INIT_STATE_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MolocoAdapter.Companion.InitState.INIT_STATE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MolocoAdapter.Companion.InitState.INIT_STATE_NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MolocoAdapter.Companion.InitState.INIT_STATE_IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MolocoBannerAdapter(@NotNull MolocoAdapter adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final FrameLayout.LayoutParams createBannerLayoutParams(Context context, ISBannerSize iSBannerSize) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        String description = iSBannerSize.getDescription();
        if (description != null) {
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(l.f38100c)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 300), AdapterUtils.dpToPixels(context, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
                    }
                    break;
                case 79011241:
                    if (description.equals(l.f38102e)) {
                        layoutParams = AdapterUtils.isLargeScreen(context) ? new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, JavaUtils.Constants.TABLET_WIDTH_DP), AdapterUtils.dpToPixels(context, 90)) : new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 50));
                    }
                    break;
                case 446888797:
                    if (description.equals(l.f38101d)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, JavaUtils.Constants.TABLET_WIDTH_DP), AdapterUtils.dpToPixels(context, 90));
                    }
                    break;
                case 1951953708:
                    if (description.equals(l.f38098a)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 50));
                    }
                    break;
            }
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void createBannerWithSize(ISBannerSize iSBannerSize, MediationInfo mediationInfo, String str, BannerSmashListener bannerSmashListener, FrameLayout.LayoutParams layoutParams, String str2, p pVar) {
        String description = iSBannerSize.getDescription();
        if (description != null) {
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(l.f38100c)) {
                        Moloco.createMREC(mediationInfo, str, null, pVar);
                        return;
                    }
                    break;
                case 79011241:
                    if (description.equals(l.f38102e)) {
                        if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
                            Moloco.createBannerTablet(mediationInfo, str, null, pVar);
                            return;
                        } else {
                            Moloco.createBanner(mediationInfo, str, null, pVar);
                            return;
                        }
                    }
                    break;
                case 446888797:
                    if (description.equals(l.f38101d)) {
                        Moloco.createBannerTablet(mediationInfo, str, null, pVar);
                        return;
                    }
                    break;
                case 1951953708:
                    if (description.equals(l.f38098a)) {
                        Moloco.createBanner(mediationInfo, str, null, pVar);
                        return;
                    }
                    break;
            }
        }
        Moloco.createBanner(mediationInfo, str, null, pVar);
    }

    static /* synthetic */ void createBannerWithSize$default(final MolocoBannerAdapter molocoBannerAdapter, ISBannerSize iSBannerSize, MediationInfo mediationInfo, String str, final BannerSmashListener bannerSmashListener, final FrameLayout.LayoutParams layoutParams, final String str2, p pVar, int i10, Object obj) {
        molocoBannerAdapter.createBannerWithSize(iSBannerSize, mediationInfo, str, bannerSmashListener, layoutParams, str2, (i10 & 64) != 0 ? new p() { // from class: com.ironsource.adapters.moloco.banner.b
            @Override // oc.p
            public final Object invoke(Object obj2, Object obj3) {
                return MolocoBannerAdapter.createBannerWithSize$lambda$4(bannerSmashListener, molocoBannerAdapter, layoutParams, str2, (Banner) obj2, (MolocoAdError.AdCreateError) obj3);
            }
        } : pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m createBannerWithSize$lambda$4(BannerSmashListener bannerSmashListener, MolocoBannerAdapter molocoBannerAdapter, FrameLayout.LayoutParams layoutParams, String str, Banner banner, MolocoAdError.AdCreateError adCreateError) {
        if (adCreateError != null) {
            IronSourceError ironSourceErrorBuildShowFailedError = ErrorBuilder.buildShowFailedError(String.valueOf(adCreateError.getErrorCode()), adCreateError.getDescription());
            Intrinsics.checkNotNullExpressionValue(ironSourceErrorBuildShowFailedError, "buildShowFailedError(...)");
            bannerSmashListener.onBannerAdLoadFailed(ironSourceErrorBuildShowFailedError);
        } else {
            molocoBannerAdapter.handleBannerCreation(banner, bannerSmashListener, layoutParams, str);
        }
        return m.f77947a;
    }

    private final void destroyBannerViewAd() {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.moloco.banner.a
            @Override // java.lang.Runnable
            public final void run() {
                MolocoBannerAdapter.destroyBannerViewAd$lambda$0(this.f36414a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroyBannerViewAd$lambda$0(MolocoBannerAdapter molocoBannerAdapter) {
        Banner banner = molocoBannerAdapter.mAdView;
        if (banner != null) {
            banner.destroy();
        }
        molocoBannerAdapter.mAdView = null;
    }

    private final void handleBannerCreation(Banner banner, BannerSmashListener bannerSmashListener, FrameLayout.LayoutParams layoutParams, String str) {
        if (banner != null) {
            this.mAdView = banner;
            this.mAdLoadListener = new MolocoBannerAdLoadListener(bannerSmashListener, layoutParams, banner);
            MolocoBannerAdShowListener molocoBannerAdShowListener = new MolocoBannerAdShowListener(bannerSmashListener);
            this.mAdShowListener = molocoBannerAdShowListener;
            Banner banner2 = this.mAdView;
            if (banner2 != null) {
                banner2.setAdShowListener(molocoBannerAdShowListener);
                banner2.load(str, this.mAdLoadListener);
            } else {
                banner2 = null;
            }
            if (banner2 != null) {
                return;
            }
        }
        bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(MolocoAdapter.INVALID_CONFIGURATION));
        m mVar = m.f77947a;
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractBannerAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void collectBannerBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        getAdapter().collectBiddingData(biddingDataCallback);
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
        IronLog ironLog = IronLog.ADAPTER_API;
        ironLog.verbose();
        MolocoAdapter.Companion companion = MolocoAdapter.Companion;
        String configStringValueFromKey = getConfigStringValueFromKey(config, companion.getAdUnitIdKey());
        String configStringValueFromKey2 = getConfigStringValueFromKey(config, companion.getAppKey());
        if (configStringValueFromKey.length() == 0) {
            IronLog.INTERNAL.error(getAdUnitIdMissingErrorString(configStringValueFromKey));
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(configStringValueFromKey), "Banner"));
            return;
        }
        if (configStringValueFromKey2.length() == 0) {
            IronLog.INTERNAL.error(getAdUnitIdMissingErrorString(configStringValueFromKey2));
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(configStringValueFromKey2), "Banner"));
            return;
        }
        ironLog.verbose("adUnitId = " + configStringValueFromKey + ", appKey = " + configStringValueFromKey2);
        this.mListener = listener;
        int i10 = WhenMappings.$EnumSwitchMapping$0[getAdapter().getInitState().ordinal()];
        if (i10 == 1) {
            listener.onBannerInitSuccess();
            return;
        }
        if (i10 == 2) {
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Moloco sdk init failed", "Banner"));
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            getAdapter().initSdk(configStringValueFromKey2);
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractBannerAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable String str, @Nullable ISBannerSize iSBannerSize, @NotNull BannerSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        if (iSBannerSize == null) {
            IronLog.INTERNAL.error("banner size is null");
            listener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getAdapter().getProviderName()));
            return;
        }
        if (str == null || str.length() == 0) {
            IronLog.INTERNAL.error("serverData is empty");
            listener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("serverData is empty"));
            return;
        }
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        FrameLayout.LayoutParams layoutParamsCreateBannerLayoutParams = createBannerLayoutParams(applicationContext, iSBannerSize);
        MolocoAdapter.Companion companion = MolocoAdapter.Companion;
        createBannerWithSize$default(this, iSBannerSize, companion.getMediationInfo(), getConfigStringValueFromKey(config, companion.getAdUnitIdKey()), listener, layoutParamsCreateBannerLayoutParams, str, null, 64, null);
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractAdUnitAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(@Nullable String str) {
        BannerSmashListener bannerSmashListener = this.mListener;
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError(str, "Banner"));
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractAdUnitAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        BannerSmashListener bannerSmashListener = this.mListener;
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerInitSuccess();
        }
    }
}
