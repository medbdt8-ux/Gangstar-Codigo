package com.ironsource.adapters.bidmachine.rewardedvideo;

import com.ironsource.adapters.bidmachine.BidMachineAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import io.bidmachine.utils.BMError;
import java.lang.ref.WeakReference;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y9.a;
import y9.c;

/* JADX INFO: loaded from: classes7.dex */
public final class BidMachineRewardedVideoAdListener implements c {

    @NotNull
    private final WeakReference<BidMachineRewardedVideoAdapter> mAdapter;

    @NotNull
    private final RewardedVideoSmashListener mListener;

    public BidMachineRewardedVideoAdListener(@NotNull RewardedVideoSmashListener mListener, @NotNull WeakReference<BidMachineRewardedVideoAdapter> mAdapter) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mAdapter, "mAdapter");
        this.mListener = mListener;
        this.mAdapter = mAdapter;
    }

    @Override // io.bidmachine.AdListener
    public void onAdClicked(@NotNull a ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onRewardedVideoAdClicked();
    }

    @Override // io.bidmachine.AdFullScreenListener
    public void onAdClosed(@NotNull a ad2, boolean z10) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onRewardedVideoAdEnded();
        this.mListener.onRewardedVideoAdClosed();
        BidMachineRewardedVideoAdapter bidMachineRewardedVideoAdapter = this.mAdapter.get();
        if (bidMachineRewardedVideoAdapter != null) {
            bidMachineRewardedVideoAdapter.destroyRewardedVideoAd$bidmachineadapter_release();
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdExpired(@NotNull a ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onRewardedVideoLoadFailed(new IronSourceError(IronSourceError.ERROR_RV_EXPIRED_ADS, "ads are expired"));
    }

    @Override // io.bidmachine.AdListener
    public void onAdImpression(@NotNull a ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onRewardedVideoAdOpened();
        this.mListener.onRewardedVideoAdStarted();
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoadFailed(@NotNull a ad2, @NotNull BMError error) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(error, "error");
        IronLog.ADAPTER_CALLBACK.verbose("Failed to load, errorCode = " + error.getCode() + ", errorMessage = " + error.getMessage());
        BidMachineRewardedVideoAdapter bidMachineRewardedVideoAdapter = this.mAdapter.get();
        if (bidMachineRewardedVideoAdapter != null) {
            bidMachineRewardedVideoAdapter.setRewardedVideoAdAvailability$bidmachineadapter_release(false);
        }
        this.mListener.onRewardedVideoLoadFailed(BidMachineAdapter.Companion.getLoadErrorAndCheckNoFill(error, 1058));
        BidMachineRewardedVideoAdapter bidMachineRewardedVideoAdapter2 = this.mAdapter.get();
        if (bidMachineRewardedVideoAdapter2 != null) {
            bidMachineRewardedVideoAdapter2.destroyRewardedVideoAd$bidmachineadapter_release();
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoaded(@NotNull a ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        b9.c auctionResult = ad2.getAuctionResult();
        String creativeId = auctionResult != null ? auctionResult.getCreativeId() : null;
        IronLog.ADAPTER_CALLBACK.verbose("creativeId = " + creativeId);
        BidMachineRewardedVideoAdapter bidMachineRewardedVideoAdapter = this.mAdapter.get();
        if (bidMachineRewardedVideoAdapter != null) {
            bidMachineRewardedVideoAdapter.setRewardedVideoAd$bidmachineadapter_release(ad2);
        }
        BidMachineRewardedVideoAdapter bidMachineRewardedVideoAdapter2 = this.mAdapter.get();
        if (bidMachineRewardedVideoAdapter2 != null) {
            bidMachineRewardedVideoAdapter2.setRewardedVideoAdAvailability$bidmachineadapter_release(true);
        }
        if (creativeId == null || creativeId.length() == 0) {
            this.mListener.onRewardedVideoAvailabilityChanged(true);
        } else {
            this.mListener.onRewardedVideoAvailabilityChanged(true, o0.mapOf(TuplesKt.to("creativeId", creativeId)));
        }
    }

    @Override // io.bidmachine.AdRewardedListener
    public void onAdRewarded(@NotNull a ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onRewardedVideoAdRewarded();
    }

    @Override // io.bidmachine.AdListener
    public void onAdShowFailed(@NotNull a ad2, @NotNull BMError error) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(error, "error");
        IronLog.ADAPTER_CALLBACK.verbose("Failed to show, errorCode = " + error.getCode() + " , errorMessage = " + error.getMessage());
        IronSourceError ironSourceErrorBuildShowFailedError = ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, error.getMessage());
        Intrinsics.checkNotNullExpressionValue(ironSourceErrorBuildShowFailedError, "buildShowFailedError(\n  …  error.message\n        )");
        this.mListener.onRewardedVideoAdShowFailed(ironSourceErrorBuildShowFailedError);
    }
}
