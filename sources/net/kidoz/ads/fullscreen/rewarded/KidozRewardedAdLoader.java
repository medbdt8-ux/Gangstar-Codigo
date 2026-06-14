package net.kidoz.ads.fullscreen.rewarded;

import android.app.Activity;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAd;
import com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAdLoader;
import com.kpadplayer.sdk.ads.fullscreen.KPRewardedAdCallback;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import net.kidoz.sdk.KidozError;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozRewardedAdLoader extends KPFullScreenAdLoader {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final f instance$delegate = g.lazy(LazyThreadSafetyMode.f77504a, (a) new a() { // from class: net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdLoader$Companion$instance$2
        @Override // oc.a
        @NotNull
        public final KidozRewardedAdLoader invoke() {
            return new KidozRewardedAdLoader(null);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final KidozRewardedAdLoader getInstance() {
            return (KidozRewardedAdLoader) KidozRewardedAdLoader.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    public /* synthetic */ KidozRewardedAdLoader(l lVar) {
        this();
    }

    public static /* synthetic */ void loadAd$kidoz_sdk_androidNativeRelease$default(KidozRewardedAdLoader kidozRewardedAdLoader, Activity activity, String str, String str2, KidozRewardedAdCallback kidozRewardedAdCallback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        kidozRewardedAdLoader.loadAd$kidoz_sdk_androidNativeRelease(activity, str, str2, kidozRewardedAdCallback);
    }

    @Override // com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAdLoader
    @NotNull
    protected KPFullScreenAd getNewAdInstance(@NotNull Activity activity, @NotNull String instanceId, @NotNull String rtbResponse) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(rtbResponse, "rtbResponse");
        return new KidozRewardedAd(activity, instanceId, rtbResponse);
    }

    public final void loadAd$kidoz_sdk_androidNativeRelease(@NotNull Activity activity, @NotNull String instanceId, @NotNull String rtbResponse, @NotNull final KidozRewardedAdCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(rtbResponse, "rtbResponse");
        Intrinsics.checkNotNullParameter(callback, "callback");
        loadFullScreenAd(activity, instanceId, rtbResponse, new KPRewardedAdCallback<KPFullScreenAd>() { // from class: net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdLoader$loadAd$1
            @Override // com.kpadplayer.sdk.ads.KPAdCallback
            public void onAdFailedToLoad(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onAdFailedToLoad(new KidozError(error.getCode(), error.getMessage()));
            }

            @Override // com.kpadplayer.sdk.ads.KPAdCallback
            public void onAdClosed(@NotNull KPFullScreenAd ad2) {
                Intrinsics.checkNotNullParameter(ad2, "ad");
                callback.onAdClosed((KidozRewardedAd) ad2);
            }

            @Override // com.kpadplayer.sdk.ads.KPAdCallback
            public void onAdFailedToShow(@NotNull KPFullScreenAd ad2, @NotNull KPError error) {
                Intrinsics.checkNotNullParameter(ad2, "ad");
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onAdFailedToShow((KidozRewardedAd) ad2, new KidozError(error.getCode(), error.getMessage()));
            }

            @Override // com.kpadplayer.sdk.ads.KPAdCallback
            public void onAdImpression(@NotNull KPFullScreenAd ad2) {
                Intrinsics.checkNotNullParameter(ad2, "ad");
                callback.onAdImpression((KidozRewardedAd) ad2);
            }

            @Override // com.kpadplayer.sdk.ads.KPAdCallback
            public void onAdLoaded(@NotNull KPFullScreenAd ad2) {
                Intrinsics.checkNotNullParameter(ad2, "ad");
                callback.onAdLoaded((KidozRewardedAd) ad2);
            }

            @Override // com.kpadplayer.sdk.ads.KPAdCallback
            public void onAdShown(@NotNull KPFullScreenAd ad2) {
                Intrinsics.checkNotNullParameter(ad2, "ad");
                callback.onAdShown((KidozRewardedAd) ad2);
            }

            @Override // com.kpadplayer.sdk.ads.fullscreen.KPRewardedAdCallback
            public void onRewardReceived(@NotNull KPFullScreenAd ad2) {
                Intrinsics.checkNotNullParameter(ad2, "ad");
                callback.onRewardReceived((KidozRewardedAd) ad2);
            }
        });
    }

    private KidozRewardedAdLoader() {
    }
}
