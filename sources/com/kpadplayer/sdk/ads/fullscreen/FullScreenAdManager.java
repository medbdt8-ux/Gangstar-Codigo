package com.kpadplayer.sdk.ads.fullscreen;

import android.app.Activity;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.ads.fullscreen.internal.IntrstWrapper;
import com.kpadplayer.sdk.ads.internal.uniqueplacement.UniquePlacementHelper;
import com.kpadplayer.sdk.omid.OMService;
import com.kpadplayer.sdk.server.APIManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FullScreenAdManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static String TAG;

    @Nullable
    private IntrstWrapper mInterstitialView;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public interface IOnInterstitialEventListener {
        void onAdFailedToShow(@NotNull KPError kPError);

        void onAdImpression();

        void onAdLoaded();

        void onAdShown();

        void onClosed();

        void onErrorReceived(@NotNull KPError kPError);

        void onFailedToLoad(@NotNull KPError kPError);
    }

    public interface IOnInterstitialRewardedEventListener {
        void onRewardReceived();
    }

    static {
        String simpleName = FullScreenAdManager.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "FullScreenAdManager::class.java.simpleName");
        TAG = simpleName;
    }

    public FullScreenAdManager(@NotNull Activity activity, @NotNull String instanceId, @NotNull String rtbResponse, @NotNull APIManager apiManager, @NotNull OMService omidService, @NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(rtbResponse, "rtbResponse");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(omidService, "omidService");
        Intrinsics.checkNotNullParameter(adType, "adType");
        IntrstWrapper intrstWrapper = new IntrstWrapper(activity, instanceId, rtbResponse, apiManager, omidService);
        this.mInterstitialView = intrstWrapper;
        Intrinsics.checkNotNull(intrstWrapper);
        intrstWrapper.setAdType(adType);
        IntrstWrapper intrstWrapper2 = this.mInterstitialView;
        Intrinsics.checkNotNull(intrstWrapper2);
        intrstWrapper2.setIsLocalRequest(false);
    }

    public final void destroy() {
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper != null) {
            intrstWrapper.destroy();
        }
        this.mInterstitialView = null;
    }

    public final boolean isClosed() {
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper != null) {
            return intrstWrapper.isInterstitialClosed();
        }
        return false;
    }

    public final boolean isLoaded() {
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper != null) {
            return intrstWrapper.isInterstitialLoaded();
        }
        return false;
    }

    public final boolean isLoading() {
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper != null) {
            return intrstWrapper.isInterstitialLoading();
        }
        return false;
    }

    public final boolean isShowRequested() {
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper != null) {
            return intrstWrapper.isInterstitialShowRequested();
        }
        return false;
    }

    public final boolean isShowing() {
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper != null) {
            return intrstWrapper.isInterstitialShowing();
        }
        return false;
    }

    public final synchronized void loadAd() {
        try {
            IntrstWrapper intrstWrapper = this.mInterstitialView;
            if (intrstWrapper != null) {
                intrstWrapper.setIsLocalRequest(false);
            }
            IntrstWrapper intrstWrapper2 = this.mInterstitialView;
            if (intrstWrapper2 != null) {
                intrstWrapper2.load(intrstWrapper2 != null ? intrstWrapper2.getAdType() : null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final List<IOnInterstitialEventListener> setOnInterstitialEventListener(@Nullable IOnInterstitialEventListener iOnInterstitialEventListener, boolean z10) {
        UniquePlacementHelper placementHelper;
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper == null || (placementHelper = intrstWrapper.getPlacementHelper()) == null) {
            return null;
        }
        return placementHelper.setExternalInterstitialListener(iOnInterstitialEventListener, z10);
    }

    public final void setOnInterstitialRewardedEventListener(@Nullable IOnInterstitialRewardedEventListener iOnInterstitialRewardedEventListener) {
        UniquePlacementHelper placementHelper;
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper == null || (placementHelper = intrstWrapper.getPlacementHelper()) == null) {
            return;
        }
        placementHelper.setExternalRewardedListener(iOnInterstitialRewardedEventListener);
    }

    public final synchronized void show() {
        IntrstWrapper intrstWrapper = this.mInterstitialView;
        if (intrstWrapper != null) {
            intrstWrapper.show();
        }
    }
}
