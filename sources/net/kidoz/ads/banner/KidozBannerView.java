package net.kidoz.ads.banner;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.ads.banner.BannerAdCallback;
import com.kpadplayer.sdk.ads.banner.KPBannerView;
import com.kpadplayer.sdk.rtb.KPBid;
import com.kpadplayer.sdk.rtb.KPBidRequestCallback;
import com.kpadplayer.sdk.server.APIManager;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import net.kidoz.rtb.KidozBid;
import net.kidoz.rtb.KidozBidCallback;
import net.kidoz.rtb.KidozBidLoader;
import net.kidoz.sdk.Kidoz;
import net.kidoz.sdk.KidozError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozBannerView extends KPBannerView {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String defaultInstanceId = "KidozBannerDefaultInstanceId";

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
            String lowerCase = AdType.Banner.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            return apiManager.getSignalData(lowerCase);
        }

        public final void requestBid(@NotNull Activity activity, @NotNull final KidozBidCallback callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            KidozBidLoader.Companion.getInstance().requestBid(activity, KidozBannerView.defaultInstanceId, AdType.Banner, new KPBidRequestCallback() { // from class: net.kidoz.ads.banner.KidozBannerView$Companion$requestBid$1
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
    }

    public enum Position {
        CENTER,
        TOP_LEFT,
        TOP_CENTER,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        BOTTOM_CENTER
    }

    public KidozBannerView(@Nullable Context context) {
        super(context);
        setApiManager(Kidoz.Companion.getApiManager());
    }

    @Nullable
    public static final String getSignal() {
        return Companion.getSignal();
    }

    public static final void requestBid(@NotNull Activity activity, @NotNull KidozBidCallback kidozBidCallback) {
        Companion.requestBid(activity, kidozBidCallback);
    }

    public final void setBannerCallback(@NotNull final KidozBannerAdCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        setBannerAdCallback(new BannerAdCallback() { // from class: net.kidoz.ads.banner.KidozBannerView.setBannerCallback.1
            @Override // com.kpadplayer.sdk.ads.banner.BannerAdCallback
            public void onAdClosed() {
                callback.onAdClosed();
            }

            @Override // com.kpadplayer.sdk.ads.banner.BannerAdCallback
            public void onAdFailedToLoad(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onAdFailedToLoad(new KidozError(error.getCode(), error.getMessage()));
            }

            @Override // com.kpadplayer.sdk.ads.banner.BannerAdCallback
            public void onAdFailedToShow(@NotNull KPError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onAdFailedToShow(new KidozError(error.getCode(), error.getMessage()));
            }

            @Override // com.kpadplayer.sdk.ads.banner.BannerAdCallback
            public void onAdImpression() {
                callback.onAdImpression();
            }

            @Override // com.kpadplayer.sdk.ads.banner.BannerAdCallback
            public void onAdLoaded() {
                callback.onAdLoaded();
            }

            @Override // com.kpadplayer.sdk.ads.banner.BannerAdCallback
            public void onAdShown() {
                callback.onAdShown();
            }
        });
    }

    public final void setBannerPosition(@Nullable Position position) {
        setBannerPosition(KPBannerView.Position.values()[position != null ? position.ordinal() : 0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KidozBannerView(@Nullable Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setApiManager(Kidoz.Companion.getApiManager());
    }

    public KidozBannerView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setApiManager(Kidoz.Companion.getApiManager());
    }

    public KidozBannerView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setApiManager(Kidoz.Companion.getApiManager());
    }
}
