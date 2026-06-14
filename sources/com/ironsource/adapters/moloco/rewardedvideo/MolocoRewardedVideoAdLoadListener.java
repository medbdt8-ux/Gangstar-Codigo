package com.ironsource.adapters.moloco.rewardedvideo;

import com.ironsource.adapters.moloco.MolocoAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class MolocoRewardedVideoAdLoadListener implements AdLoad.Listener {

    @NotNull
    private final WeakReference<MolocoRewardedVideoAdapter> mAdapter;

    @NotNull
    private final RewardedVideoSmashListener mListener;

    public MolocoRewardedVideoAdLoadListener(@NotNull RewardedVideoSmashListener mListener, @NotNull WeakReference<MolocoRewardedVideoAdapter> mAdapter) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mAdapter, "mAdapter");
        this.mListener = mListener;
        this.mAdapter = mAdapter;
    }

    @Override // com.moloco.sdk.publisher.AdLoad.Listener
    public void onAdLoadFailed(@NotNull MolocoAdError molocoAdError) {
        Intrinsics.checkNotNullParameter(molocoAdError, "molocoAdError");
        int errorCode = MolocoAdError.ErrorType.AD_LOAD_FAILED.getErrorCode();
        IronLog.ADAPTER_CALLBACK.verbose("Failed to load, errorCode = " + errorCode + ", errorMessage = " + molocoAdError.getDescription());
        this.mListener.onRewardedVideoAvailabilityChanged(false);
        this.mListener.onRewardedVideoLoadFailed(MolocoAdapter.Companion.getLoadErrorAndCheckNoFill(molocoAdError, 1058));
        MolocoRewardedVideoAdapter molocoRewardedVideoAdapter = this.mAdapter.get();
        if (molocoRewardedVideoAdapter != null) {
            molocoRewardedVideoAdapter.destroyRewardedVideoAd$molocoadapter_release();
        }
    }

    @Override // com.moloco.sdk.publisher.AdLoad.Listener
    public void onAdLoadSuccess(@NotNull MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        IronLog.ADAPTER_CALLBACK.verbose();
        this.mListener.onRewardedVideoAvailabilityChanged(true);
    }
}
