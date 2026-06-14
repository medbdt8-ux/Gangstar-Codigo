package com.kpadplayer.sdk.ads.fullscreen;

import android.app.Activity;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager;
import com.kpadplayer.sdk.omid.OMService;
import com.kpadplayer.sdk.server.APIManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class KPFullScreenAd {

    @NotNull
    private final AdType adType;
    private int contextId;

    @Nullable
    private FullScreenAdManager fullScreenAdManager;

    @NotNull
    private final String instanceId;

    public KPFullScreenAd(@NotNull Activity activity, @NotNull String instanceId, @NotNull String rtbResponse, @NotNull APIManager apiManager, @NotNull OMService omidService, @NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(rtbResponse, "rtbResponse");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(omidService, "omidService");
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.instanceId = instanceId;
        this.adType = adType;
        this.fullScreenAdManager = new FullScreenAdManager(activity, instanceId, rtbResponse, apiManager, omidService, adType);
        this.contextId = activity.hashCode();
    }

    public final void destroy$kpadplayer_sdk_androidNativeRelease() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager != null) {
            fullScreenAdManager.destroy();
        }
        this.fullScreenAdManager = null;
    }

    public final int getContextId$kpadplayer_sdk_androidNativeRelease() {
        return this.contextId;
    }

    @NotNull
    public final String getInstanceId() {
        return this.instanceId;
    }

    public final boolean isClosed$kpadplayer_sdk_androidNativeRelease() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager == null) {
            return true;
        }
        Intrinsics.checkNotNull(fullScreenAdManager);
        return fullScreenAdManager.isClosed();
    }

    public final boolean isLoaded() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager == null) {
            return false;
        }
        Intrinsics.checkNotNull(fullScreenAdManager);
        return fullScreenAdManager.isLoaded();
    }

    public final boolean isLoading$kpadplayer_sdk_androidNativeRelease() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager == null) {
            return false;
        }
        Intrinsics.checkNotNull(fullScreenAdManager);
        return fullScreenAdManager.isLoading();
    }

    public final boolean isRewarded() {
        return AdType.Rewarded == this.adType;
    }

    public final boolean isShowRequested$kpadplayer_sdk_androidNativeRelease() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager == null) {
            return false;
        }
        Intrinsics.checkNotNull(fullScreenAdManager);
        return fullScreenAdManager.isShowRequested();
    }

    public final boolean isShowing$kpadplayer_sdk_androidNativeRelease() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager == null) {
            return false;
        }
        Intrinsics.checkNotNull(fullScreenAdManager);
        return fullScreenAdManager.isShowing();
    }

    public final void load$kpadplayer_sdk_androidNativeRelease() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager != null) {
            fullScreenAdManager.loadAd();
        }
    }

    @Nullable
    public final List<FullScreenAdManager.IOnInterstitialEventListener> setInternalFullScreenEventListener$kpadplayer_sdk_androidNativeRelease(@Nullable FullScreenAdManager.IOnInterstitialEventListener iOnInterstitialEventListener, boolean z10) {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager != null) {
            return fullScreenAdManager.setOnInterstitialEventListener(iOnInterstitialEventListener, z10);
        }
        return null;
    }

    public final void setRewardedEventListener$kpadplayer_sdk_androidNativeRelease(@Nullable FullScreenAdManager.IOnInterstitialRewardedEventListener iOnInterstitialRewardedEventListener) {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager != null) {
            fullScreenAdManager.setOnInterstitialRewardedEventListener(iOnInterstitialRewardedEventListener);
        }
    }

    public final void show() {
        FullScreenAdManager fullScreenAdManager = this.fullScreenAdManager;
        if (fullScreenAdManager != null) {
            if (fullScreenAdManager != null) {
                fullScreenAdManager.show();
            }
        } else {
            KPLogger.e("Show called on a destroyed " + getClass().getSimpleName());
        }
    }
}
