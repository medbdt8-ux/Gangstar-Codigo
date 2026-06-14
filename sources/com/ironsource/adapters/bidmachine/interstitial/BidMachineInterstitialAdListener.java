package com.ironsource.adapters.bidmachine.interstitial;

import com.ironsource.adapters.bidmachine.BidMachineAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import io.bidmachine.utils.BMError;
import java.lang.ref.WeakReference;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import m7.a;
import m7.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class BidMachineInterstitialAdListener implements c {

    @NotNull
    private final WeakReference<BidMachineInterstitialAdapter> mAdapter;

    @NotNull
    private final InterstitialSmashListener mListener;

    public BidMachineInterstitialAdListener(@NotNull WeakReference<BidMachineInterstitialAdapter> mAdapter, @NotNull InterstitialSmashListener mListener) {
        Intrinsics.checkNotNullParameter(mAdapter, "mAdapter");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.mAdapter = mAdapter;
        this.mListener = mListener;
    }

    @Override // io.bidmachine.AdListener
    public void onAdClicked(@NotNull a interstitialAd) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onInterstitialAdClicked();
    }

    @Override // io.bidmachine.AdFullScreenListener
    public void onAdClosed(@NotNull a interstitialAd, boolean z10) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onInterstitialAdClosed();
        BidMachineInterstitialAdapter bidMachineInterstitialAdapter = this.mAdapter.get();
        if (bidMachineInterstitialAdapter != null) {
            bidMachineInterstitialAdapter.destroyInterstitialAd$bidmachineadapter_release();
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdExpired(@NotNull a interstitialAd) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        IronLog.ADAPTER_CALLBACK.verbose();
    }

    @Override // io.bidmachine.AdListener
    public void onAdImpression(@NotNull a interstitialAd) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onInterstitialAdOpened();
        this.mListener.onInterstitialAdShowSucceeded();
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoadFailed(@NotNull a interstitialAd, @NotNull BMError bmError) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        Intrinsics.checkNotNullParameter(bmError, "bmError");
        IronLog.ADAPTER_CALLBACK.verbose("Failed to load, errorCode = " + bmError.getCode() + ", errorMessage = " + bmError.getMessage());
        BidMachineInterstitialAdapter bidMachineInterstitialAdapter = this.mAdapter.get();
        if (bidMachineInterstitialAdapter != null) {
            bidMachineInterstitialAdapter.setInterstitialAdAvailability$bidmachineadapter_release(false);
        }
        this.mListener.onInterstitialAdLoadFailed(BidMachineAdapter.Companion.getLoadErrorAndCheckNoFill(bmError, 1158));
        BidMachineInterstitialAdapter bidMachineInterstitialAdapter2 = this.mAdapter.get();
        if (bidMachineInterstitialAdapter2 != null) {
            bidMachineInterstitialAdapter2.destroyInterstitialAd$bidmachineadapter_release();
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoaded(@NotNull a interstitialAd) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        b9.c auctionResult = interstitialAd.getAuctionResult();
        String creativeId = auctionResult != null ? auctionResult.getCreativeId() : null;
        IronLog.ADAPTER_CALLBACK.verbose("creativeId = " + creativeId);
        BidMachineInterstitialAdapter bidMachineInterstitialAdapter = this.mAdapter.get();
        if (bidMachineInterstitialAdapter != null) {
            bidMachineInterstitialAdapter.setInterstitialAd$bidmachineadapter_release(interstitialAd);
        }
        BidMachineInterstitialAdapter bidMachineInterstitialAdapter2 = this.mAdapter.get();
        if (bidMachineInterstitialAdapter2 != null) {
            bidMachineInterstitialAdapter2.setInterstitialAdAvailability$bidmachineadapter_release(true);
        }
        if (creativeId == null || creativeId.length() == 0) {
            this.mListener.onInterstitialAdReady();
        } else {
            this.mListener.onInterstitialAdReady(o0.mapOf(TuplesKt.to("creativeId", creativeId)));
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdShowFailed(@NotNull a interstitialAd, @NotNull BMError bmError) {
        Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
        Intrinsics.checkNotNullParameter(bmError, "bmError");
        IronLog.ADAPTER_CALLBACK.verbose("Failed to load, errorCode = " + bmError.getCode() + ", errorMessage = " + bmError.getMessage());
        this.mListener.onInterstitialAdShowFailed(ErrorBuilder.buildShowFailedError("Interstitial", bmError.getMessage()));
    }
}
