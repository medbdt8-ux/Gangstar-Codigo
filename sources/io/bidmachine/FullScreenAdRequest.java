package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.AdRequest;
import io.bidmachine.FullScreenAdRequest;

/* JADX INFO: loaded from: classes9.dex */
public abstract class FullScreenAdRequest<SelfType extends FullScreenAdRequest<SelfType>> extends AdRequest<SelfType, FullScreenAdRequestParameters, aa.j> {

    /* JADX INFO: Access modifiers changed from: protected */
    public static abstract class FullScreenRequestBuilder<SelfType extends FullScreenRequestBuilder<SelfType, ReturnType>, ReturnType extends FullScreenAdRequest<ReturnType>> extends AdRequest.AdRequestBuilderImpl<SelfType, ReturnType, FullScreenAdRequestParameters> {
        protected FullScreenRequestBuilder(@NonNull AdPlacementConfig adPlacementConfig) {
            super(adPlacementConfig);
        }

        protected SelfType setAdContentType(@NonNull AdContentType adContentType) {
            return this;
        }
    }

    private static class b extends UnifiedAdRequestParamsImpl implements aa.j {
        @Override // io.bidmachine.UnifiedAdRequestParamsImpl, aa.d, aa.g
        @NonNull
        public /* bridge */ /* synthetic */ FullScreenAdRequestParameters getAdRequestParameters() {
            return (FullScreenAdRequestParameters) super.getAdRequestParameters();
        }

        private b(FullScreenAdRequestParameters fullScreenAdRequestParameters, TargetingParams targetingParams, b9.d dVar) {
            super(fullScreenAdRequestParameters, targetingParams, dVar);
        }
    }

    protected FullScreenAdRequest(@NonNull FullScreenAdRequestParameters fullScreenAdRequestParameters) {
        super(fullScreenAdRequestParameters);
    }

    @NonNull
    public AdContentType getAdContentType() {
        return getAdRequestParameters().getAdContentType();
    }

    @Override // io.bidmachine.AdRequest
    boolean isPlacementBuilderMatch(@NonNull b7.o oVar) {
        return super.isPlacementBuilderMatch(oVar) && getAdRequestParameters().isContentTypeMatch(oVar.getAdContentType());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.AdRequest
    @NonNull
    public aa.j createUnifiedAdRequestParams(@NonNull FullScreenAdRequestParameters fullScreenAdRequestParameters, @NonNull TargetingParams targetingParams, @NonNull b9.d dVar) {
        return new b(fullScreenAdRequestParameters, targetingParams, dVar);
    }
}
