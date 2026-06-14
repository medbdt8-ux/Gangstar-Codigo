package io.bidmachine.nativead;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.CustomParams;
import io.bidmachine.MediaAssetType;
import io.bidmachine.NetworkConfig;
import io.bidmachine.PriceFloorParams;
import io.bidmachine.SessionAdParams;
import io.bidmachine.TargetingParams;
import io.bidmachine.UnifiedAdRequestParamsImpl;
import io.bidmachine.protobuf.ResponsePayload;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class p extends AdRequest {

    public static final class b extends AdRequest.AdRequestBuilderImpl implements b9.i {
        @Deprecated(since = "3.5.0")
        public b() {
            this(AdPlacementConfig.nativeBuilder().build());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p build(g gVar) {
            return new p(gVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g createAdRequestParameters() {
            return new g(this.adPlacementConfig);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ AdRequest build() {
            return super.build();
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ b9.n setBidPayload(@Nullable String str) {
            return super.setBidPayload(str);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        @Deprecated(since = "3.5.0")
        public /* bridge */ /* synthetic */ b9.n setCustomParams(@Nullable CustomParams customParams) {
            return super.setCustomParams(customParams);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ b9.n setListener(@Nullable AdRequest.AdRequestListener adRequestListener) {
            return super.setListener(adRequestListener);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ b9.n setLoadingTimeOut(@Nullable Integer num) {
            return super.setLoadingTimeOut(num);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ b9.n setNetworks(@Nullable String str) {
            return super.setNetworks(str);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        @Deprecated(since = "3.5.0")
        public /* bridge */ /* synthetic */ b9.n setPlacementId(@Nullable String str) {
            return super.setPlacementId(str);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ b9.n setPriceFloorParams(@Nullable PriceFloorParams priceFloorParams) {
            return super.setPriceFloorParams(priceFloorParams);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        @Deprecated
        public /* bridge */ /* synthetic */ b9.n setSessionAdParams(@Nullable SessionAdParams sessionAdParams) {
            return super.setSessionAdParams(sessionAdParams);
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ b9.n setTargetingParams(@Nullable TargetingParams targetingParams) {
            return super.setTargetingParams(targetingParams);
        }

        public b(@NonNull AdPlacementConfig adPlacementConfig) {
            super(adPlacementConfig);
        }

        @Override // b9.i
        @Deprecated(since = "3.5.0")
        public b setMediaAssetTypes(@NonNull MediaAssetType... mediaAssetTypeArr) {
            if (mediaAssetTypeArr.length == 0) {
                return this;
            }
            this.adPlacementConfig = this.adPlacementConfig.newBuilder(AdFormat.createNative(Arrays.asList(mediaAssetTypeArr))).build();
            return this;
        }

        @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl, b9.n
        @NonNull
        public /* bridge */ /* synthetic */ b9.n setNetworks(@Nullable List list) {
            return super.setNetworks((List<NetworkConfig>) list);
        }
    }

    private static class c extends UnifiedAdRequestParamsImpl implements aa.n {
        @Override // io.bidmachine.UnifiedAdRequestParamsImpl, aa.d, aa.g
        @NonNull
        public /* bridge */ /* synthetic */ g getAdRequestParameters() {
            return (g) super.getAdRequestParameters();
        }

        private c(g gVar, TargetingParams targetingParams, b9.d dVar) {
            super(gVar, targetingParams, dVar);
        }
    }

    public boolean containsAssetType(@NonNull MediaAssetType mediaAssetType) {
        return ((g) getAdRequestParameters()).containsAssetType(mediaAssetType);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.AdRequest
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public aa.n createUnifiedAdRequestParams(g gVar, TargetingParams targetingParams, b9.d dVar) {
        return new c(gVar, targetingParams, dVar);
    }

    @Override // io.bidmachine.AdRequest
    protected void processBidPayload(ResponsePayload responsePayload) {
        ((g) getAdRequestParameters()).b(false);
        super.processBidPayload(responsePayload);
    }

    private p(g gVar) {
        super(gVar);
    }
}
