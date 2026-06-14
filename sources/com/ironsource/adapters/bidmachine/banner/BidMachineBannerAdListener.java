package com.ironsource.adapters.bidmachine.banner;

import a7.c;
import a7.e;
import android.widget.FrameLayout;
import com.ironsource.adapters.bidmachine.BidMachineAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import io.bidmachine.utils.BMError;
import java.lang.ref.WeakReference;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class BidMachineBannerAdListener implements c {

    @NotNull
    private final WeakReference<BidMachineBannerAdapter> mAdapter;

    @NotNull
    private final FrameLayout.LayoutParams mLayoutParams;

    @NotNull
    private final BannerSmashListener mListener;

    public BidMachineBannerAdListener(@NotNull BannerSmashListener mListener, @NotNull WeakReference<BidMachineBannerAdapter> mAdapter, @NotNull FrameLayout.LayoutParams mLayoutParams) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mAdapter, "mAdapter");
        Intrinsics.checkNotNullParameter(mLayoutParams, "mLayoutParams");
        this.mListener = mListener;
        this.mAdapter = mAdapter;
        this.mLayoutParams = mLayoutParams;
    }

    @Override // io.bidmachine.AdListener
    public void onAdClicked(@NotNull e ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onBannerAdClicked();
    }

    @Override // io.bidmachine.AdListener
    public void onAdExpired(@NotNull e ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
    }

    @Override // io.bidmachine.AdListener
    public void onAdImpression(@NotNull e ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onBannerAdShown();
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoadFailed(@NotNull e ad2, @NotNull BMError error) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(error, "error");
        IronLog.ADAPTER_CALLBACK.verbose("Failed to load, errorCode = " + error.getCode() + ", errorMessage = " + error.getMessage());
        this.mListener.onBannerAdLoadFailed(BidMachineAdapter.Companion.getLoadErrorAndCheckNoFill(error, 606));
    }

    @Override // io.bidmachine.AdListener
    public void onAdLoaded(@NotNull e ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        b9.c auctionResult = ad2.getAuctionResult();
        String creativeId = auctionResult != null ? auctionResult.getCreativeId() : null;
        IronLog.ADAPTER_CALLBACK.verbose("creativeId = " + creativeId);
        BidMachineBannerAdapter bidMachineBannerAdapter = this.mAdapter.get();
        if (bidMachineBannerAdapter != null) {
            bidMachineBannerAdapter.setBannerView$bidmachineadapter_release(ad2);
        }
        if (creativeId == null || creativeId.length() == 0) {
            this.mListener.onBannerAdLoaded(ad2, this.mLayoutParams);
        } else {
            this.mListener.onBannerAdLoaded(ad2, this.mLayoutParams, o0.mapOf(TuplesKt.to("creativeId", creativeId)));
        }
    }

    @Override // io.bidmachine.AdListener
    public void onAdShowFailed(@NotNull e ad2, @NotNull BMError error) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(error, "error");
        IronLog.ADAPTER_CALLBACK.verbose("Failed to show, errorCode = " + error.getCode() + ", errorMessage = " + error.getMessage());
    }
}
