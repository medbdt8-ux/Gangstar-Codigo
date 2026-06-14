package y9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b9.n;
import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdContentType;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.CustomParams;
import io.bidmachine.FullScreenAdRequest;
import io.bidmachine.FullScreenAdRequestParameters;
import io.bidmachine.NetworkConfig;
import io.bidmachine.PriceFloorParams;
import io.bidmachine.SessionAdParams;
import io.bidmachine.TargetingParams;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends FullScreenAdRequest {

    public static final class b extends FullScreenAdRequest.FullScreenRequestBuilder {
        @Deprecated(since = "3.5.0")
        public b() {
            this(AdPlacementConfig.rewardedBuilder().build());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d build(FullScreenAdRequestParameters fullScreenAdRequestParameters) {
            return new d(fullScreenAdRequestParameters);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FullScreenAdRequestParameters createAdRequestParameters() {
            return new y9.b(this.adPlacementConfig);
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

        public b(@NonNull AdPlacementConfig adPlacementConfig) {
            super(adPlacementConfig);
        }

        @Override // io.bidmachine.FullScreenAdRequest.FullScreenRequestBuilder
        @Deprecated(since = "3.5.0")
        public b setAdContentType(@NonNull AdContentType adContentType) {
            this.adPlacementConfig = this.adPlacementConfig.newBuilder(AdFormat.createRewarded(adContentType)).build();
            return this;
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ n setNetworks(@Nullable List list) {
            return super.setNetworks((List<NetworkConfig>) list);
        }
    }

    @Override // io.bidmachine.AdRequest
    protected void onBuildPlacement(Placement.Builder builder) {
        super.onBuildPlacement(builder);
        builder.setReward(true);
    }

    private d(FullScreenAdRequestParameters fullScreenAdRequestParameters) {
        super(fullScreenAdRequestParameters);
    }
}
