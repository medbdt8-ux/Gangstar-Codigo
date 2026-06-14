package com.ironsource.adapters.moloco.interstitial;

import com.ironsource.adapters.moloco.MolocoAdapter;
import com.ironsource.adapters.moloco.interstitial.MolocoInterstitialAdapter;
import com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAdError;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class MolocoInterstitialAdapter extends AbstractInterstitialAdapter<MolocoAdapter> {

    @Nullable
    private InterstitialAd mAd;

    @Nullable
    private MolocoInterstitialAdLoadListener mAdLoadListener;

    @Nullable
    private MolocoInterstitialAdShowListener mAdShowListener;

    @Nullable
    private InterstitialSmashListener mListener;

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
    public MolocoInterstitialAdapter(@NotNull MolocoAdapter adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.m loadInterstitialForBidding$lambda$2(com.ironsource.adapters.moloco.interstitial.MolocoInterstitialAdapter r0, java.lang.String r1, com.ironsource.mediationsdk.sdk.InterstitialSmashListener r2, com.moloco.sdk.publisher.InterstitialAd r3, com.moloco.sdk.publisher.MolocoAdError.AdCreateError r4) {
        /*
            if (r4 == 0) goto L17
            com.ironsource.mediationsdk.sdk.InterstitialSmashListener r0 = r0.mListener
            if (r0 == 0) goto L2d
            com.ironsource.mediationsdk.logger.IronSourceError r1 = new com.ironsource.mediationsdk.logger.IronSourceError
            int r2 = r4.getErrorCode()
            java.lang.String r3 = r4.getDescription()
            r1.<init>(r2, r3)
            r0.onInterstitialAdLoadFailed(r1)
            goto L2d
        L17:
            if (r3 == 0) goto L24
            r0.mAd = r3
            com.ironsource.adapters.moloco.interstitial.MolocoInterstitialAdLoadListener r0 = r0.mAdLoadListener
            r3.load(r1, r0)
            kotlin.m r0 = kotlin.m.f77947a
            if (r0 != 0) goto L2d
        L24:
            java.lang.String r0 = "invalid configuration"
            com.ironsource.mediationsdk.logger.IronSourceError r0 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildLoadFailedError(r0)
            r2.onInterstitialAdLoadFailed(r0)
        L2d:
            kotlin.m r0 = kotlin.m.f77947a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adapters.moloco.interstitial.MolocoInterstitialAdapter.loadInterstitialForBidding$lambda$2(com.ironsource.adapters.moloco.interstitial.MolocoInterstitialAdapter, java.lang.String, com.ironsource.mediationsdk.sdk.InterstitialSmashListener, com.moloco.sdk.publisher.InterstitialAd, com.moloco.sdk.publisher.MolocoAdError$AdCreateError):kotlin.m");
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void collectInterstitialBiddingData(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(biddingDataCallback, "biddingDataCallback");
        getAdapter().collectBiddingData(biddingDataCallback);
    }

    public final void destroyInterstitialAd$molocoadapter_release() {
        InterstitialAd interstitialAd = this.mAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        this.mAd = null;
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitialForBidding(@Nullable String str, @Nullable String str2, @NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MolocoAdapter.Companion companion = MolocoAdapter.Companion;
        String configStringValueFromKey = getConfigStringValueFromKey(config, companion.getAdUnitIdKey());
        String configStringValueFromKey2 = getConfigStringValueFromKey(config, companion.getAppKey());
        if (configStringValueFromKey.length() == 0) {
            IronLog.INTERNAL.error(getAdUnitIdMissingErrorString(configStringValueFromKey));
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(configStringValueFromKey), "Interstitial"));
            return;
        }
        if (configStringValueFromKey2.length() == 0) {
            IronLog.INTERNAL.error(getAdUnitIdMissingErrorString(configStringValueFromKey2));
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(configStringValueFromKey2), "Interstitial"));
            return;
        }
        IronLog.ADAPTER_API.verbose("adUnitId = " + configStringValueFromKey + ", appKey = " + configStringValueFromKey2);
        this.mListener = listener;
        int i10 = WhenMappings.$EnumSwitchMapping$0[getAdapter().getInitState().ordinal()];
        if (i10 == 1) {
            listener.onInterstitialInitSuccess();
            return;
        }
        if (i10 == 2) {
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Moloco sdk init failed", "Interstitial"));
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            getAdapter().initSdk(configStringValueFromKey2);
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public boolean isInterstitialReady(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        InterstitialAd interstitialAd = this.mAd;
        return (interstitialAd == null || interstitialAd == null || !interstitialAd.isLoaded()) ? false : true;
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitialForBidding(@NotNull JSONObject config, @Nullable JSONObject jSONObject, @Nullable final String str, @NotNull final InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        if (str == null || str.length() == 0) {
            IronLog.INTERNAL.error("serverData is empty");
            listener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("serverData is empty"));
        } else {
            this.mAdLoadListener = new MolocoInterstitialAdLoadListener(listener, new WeakReference(this));
            MolocoAdapter.Companion companion = MolocoAdapter.Companion;
            Moloco.createInterstitial$default(companion.getMediationInfo(), getConfigStringValueFromKey(config, companion.getAdUnitIdKey()), null, new p() { // from class: e5.a
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return MolocoInterstitialAdapter.loadInterstitialForBidding$lambda$2(this.f54470a, str, listener, (InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
                }
            }, 4, null);
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractAdUnitAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(@Nullable String str) {
        InterstitialSmashListener interstitialSmashListener = this.mListener;
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(str, "Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractAdUnitAdapter, com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        InterstitialSmashListener interstitialSmashListener = this.mListener;
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialInitSuccess();
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractInterstitialAdapter, com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface
    public void showInterstitial(@NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog.ADAPTER_API.verbose();
        if (!isInterstitialReady(config)) {
            listener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
            return;
        }
        MolocoInterstitialAdShowListener molocoInterstitialAdShowListener = new MolocoInterstitialAdShowListener(listener, new WeakReference(this));
        this.mAdShowListener = molocoInterstitialAdShowListener;
        InterstitialAd interstitialAd = this.mAd;
        if (interstitialAd != null) {
            interstitialAd.show(molocoInterstitialAdShowListener);
        }
    }
}
