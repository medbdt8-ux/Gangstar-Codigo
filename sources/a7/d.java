package a7;

import aa.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b9.f;
import b9.n;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.BannerAdSize;
import io.bidmachine.CustomParams;
import io.bidmachine.NetworkConfig;
import io.bidmachine.PriceFloorParams;
import io.bidmachine.SessionAdParams;
import io.bidmachine.TargetingParams;
import io.bidmachine.UnifiedAdRequestParamsImpl;
import io.bidmachine.banner.BannerSize;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends AdRequest {

    private static class b extends UnifiedAdRequestParamsImpl implements g {
        @Override // io.bidmachine.UnifiedAdRequestParamsImpl, aa.d, aa.g
        @NonNull
        public /* bridge */ /* synthetic */ a7.b getAdRequestParameters() {
            return (a7.b) super.getAdRequestParameters();
        }

        private b(a7.b bVar, TargetingParams targetingParams, b9.d dVar) {
            super(bVar, targetingParams, dVar);
        }
    }

    public static final class c extends AdRequest.AdRequestBuilderImpl implements f {
        @Deprecated(since = "3.5.0")
        public c() {
            super(AdPlacementConfig.bannerBuilder().build());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d build(a7.b bVar) {
            return new d(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a7.b createAdRequestParameters() {
            return new a7.b(this.adPlacementConfig);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ AdRequest build() {
            return super.build();
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setBidPayload(@Nullable String str) {
            return super.setBidPayload(str);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        @Deprecated(since = "3.5.0")
        public /* bridge */ /* synthetic */ n setCustomParams(@Nullable CustomParams customParams) {
            return super.setCustomParams(customParams);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setListener(@Nullable AdRequest.AdRequestListener adRequestListener) {
            return super.setListener(adRequestListener);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setLoadingTimeOut(@Nullable Integer num) {
            return super.setLoadingTimeOut(num);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setNetworks(@Nullable String str) {
            return super.setNetworks(str);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        @Deprecated(since = "3.5.0")
        public /* bridge */ /* synthetic */ n setPlacementId(@Nullable String str) {
            return super.setPlacementId(str);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setPriceFloorParams(@Nullable PriceFloorParams priceFloorParams) {
            return super.setPriceFloorParams(priceFloorParams);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        @Deprecated
        public /* bridge */ /* synthetic */ n setSessionAdParams(@Nullable SessionAdParams sessionAdParams) {
            return super.setSessionAdParams(sessionAdParams);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setTargetingParams(@Nullable TargetingParams targetingParams) {
            return super.setTargetingParams(targetingParams);
        }

        public c(@NonNull AdPlacementConfig adPlacementConfig) {
            super(adPlacementConfig);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setNetworks(@Nullable List list) {
            return super.setNetworks((List<NetworkConfig>) list);
        }

        @Override // b9.f
        @Deprecated(since = "3.5.0")
        public c setSize(@NonNull BannerSize bannerSize) {
            this.adPlacementConfig = this.adPlacementConfig.newBuilder(AdFormat.createBanner(BannerSize.toBannerAdSize(bannerSize))).build();
            return this;
        }
    }

    @NonNull
    public BannerAdSize getBannerAdSize() {
        return ((a7.b) getAdRequestParameters()).getBannerAdSize();
    }

    @Deprecated(since = "3.5.0")
    public BannerSize getSize() {
        return BannerSize.fromBannerAdSize(getBannerAdSize());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.AdRequest
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public g createUnifiedAdRequestParams(a7.b bVar, TargetingParams targetingParams, b9.d dVar) {
        return new b(bVar, targetingParams, dVar);
    }

    private d(a7.b bVar) {
        super(bVar);
    }
}
