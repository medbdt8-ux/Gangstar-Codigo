package net.kidoz.ads.fullscreen.interstial;

import android.app.Activity;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.ads.fullscreen.KPFullScreenAd;
import com.kpadplayer.sdk.omid.OMService;
import com.kpadplayer.sdk.rtb.KPBid;
import com.kpadplayer.sdk.rtb.KPBidRequestCallback;
import com.kpadplayer.sdk.server.APIManager;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import net.kidoz.omid.KidozOMService;
import net.kidoz.rtb.KidozBid;
import net.kidoz.rtb.KidozBidCallback;
import net.kidoz.rtb.KidozBidLoader;
import net.kidoz.sdk.Kidoz;
import net.kidoz.sdk.KidozError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozInterstitialAd extends KPFullScreenAd {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String defaultInstanceId = "KidozInterstitialDefaultInstanceId";

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Nullable
        public final String getSignal() {
            Kidoz.Companion companion = Kidoz.Companion;
            if (!companion.isInitialized()) {
                KPLogger.e("Failed to get Signal. Kidoz SDK not initialized");
                return null;
            }
            APIManager apiManager = companion.getApiManager();
            String lowerCase = AdType.Interstitial.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            return apiManager.getSignalData(lowerCase);
        }

        public final void load(@NotNull Activity activity, @NotNull KidozInterstitialAdCallback callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            KidozInterstitialAdLoader.loadAd$kidoz_sdk_androidNativeRelease$default(KidozInterstitialAdLoader.Companion.getInstance(), activity, KidozInterstitialAd.defaultInstanceId, null, callback, 4, null);
        }

        public final void requestBid(@NotNull Activity activity, @NotNull final KidozBidCallback callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            KidozBidLoader.Companion.getInstance().requestBid(activity, KidozInterstitialAd.defaultInstanceId, AdType.Interstitial, new KPBidRequestCallback() { // from class: net.kidoz.ads.fullscreen.interstial.KidozInterstitialAd$Companion$requestBid$1
                @Override // com.kpadplayer.sdk.rtb.KPBidRequestCallback
                public void onBidResponse(@NotNull KPBid bid) {
                    Intrinsics.checkNotNullParameter(bid, "bid");
                    callback.onBidResponse((KidozBid) bid);
                }

                @Override // com.kpadplayer.sdk.rtb.KPBidRequestCallback
                public void onError(@NotNull KPError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    callback.onError(new KidozError(error.getCode(), error.getMessage()));
                }
            });
        }

        private Companion() {
        }

        public final void load(@NotNull Activity activity, @NotNull KidozBid bid, @NotNull KidozInterstitialAdCallback callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bid, "bid");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Object objM7740processLoadFromBidd1pmJ48 = bid.m7740processLoadFromBidd1pmJ48();
            if (Result.m8237isSuccessimpl(objM7740processLoadFromBidd1pmJ48)) {
                KidozInterstitialAdLoader.Companion.getInstance().loadAd$kidoz_sdk_androidNativeRelease(activity, bid.getId(), bid.getRtbResponse(), callback);
                return;
            }
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM7740processLoadFromBidd1pmJ48);
            if (thM8234exceptionOrNullimpl instanceof KPError) {
                KPError kPError = (KPError) thM8234exceptionOrNullimpl;
                callback.onAdFailedToLoad(new KidozError(kPError.getCode(), kPError.getMessage()));
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KidozInterstitialAd(@NotNull Activity activity, @NotNull String instanceId, @NotNull String rtbResponse) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(rtbResponse, "rtbResponse");
        APIManager apiManager = Kidoz.Companion.getApiManager();
        OMService instance = KidozOMService.instance;
        Intrinsics.checkNotNullExpressionValue(instance, "instance");
        super(activity, instanceId, rtbResponse, apiManager, instance, AdType.Interstitial);
    }

    @Nullable
    public static final String getSignal() {
        return Companion.getSignal();
    }

    public static final void load(@NotNull Activity activity, @NotNull KidozInterstitialAdCallback kidozInterstitialAdCallback) {
        Companion.load(activity, kidozInterstitialAdCallback);
    }

    public static final void requestBid(@NotNull Activity activity, @NotNull KidozBidCallback kidozBidCallback) {
        Companion.requestBid(activity, kidozBidCallback);
    }

    public static final void load(@NotNull Activity activity, @NotNull KidozBid kidozBid, @NotNull KidozInterstitialAdCallback kidozInterstitialAdCallback) {
        Companion.load(activity, kidozBid, kidozInterstitialAdCallback);
    }
}
