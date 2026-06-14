package io.bidmachine;

import aa.b;
import aa.c;
import aa.d;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b9.b;
import io.bidmachine.AdRequest;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AdObjectImpl<AdRequestType extends AdRequest<AdRequestType, ?, UnifiedAdRequestParamsType>, AdObjectParamsType extends b9.b, UnifiedAdType extends aa.b, UnifiedAdCallbackType extends aa.c, UnifiedAdRequestParamsType extends aa.d> implements b9.a {

    @NonNull
    private final AdObjectParamsType adObjectParams;

    @NonNull
    private final AdRequestType adRequest;

    @NonNull
    private final ContextProvider contextProvider;

    @NonNull
    private final AdProcessCallback processCallback;

    @NonNull
    private final UnifiedAdType unifiedAd;

    @NonNull
    private final UnifiedAdCallbackType unifiedAdCallback;

    /* JADX INFO: Access modifiers changed from: protected */
    public static class BaseUnifiedAdCallback implements aa.c {

        @NonNull
        protected final AdProcessCallback processCallback;

        public BaseUnifiedAdCallback(@NonNull AdProcessCallback adProcessCallback) {
            this.processCallback = adProcessCallback;
        }

        @Override // aa.c
        public void onAdClicked() {
            this.processCallback.processClicked();
        }

        @Override // aa.c
        public void onAdExpired() {
            this.processCallback.processExpired();
        }

        @Override // aa.c
        public void onAdLoadFailed(@NonNull BMError bMError) {
            this.processCallback.processLoadFail(bMError);
        }

        @Override // aa.c
        public void onAdShowFailed(@NonNull BMError bMError) {
            this.processCallback.processShowFail(bMError);
        }

        @Override // aa.c
        public void onAdShown() {
            this.processCallback.processShown();
        }

        @Override // aa.c
        public void onBrokenCreativeEvent(@Nullable Map<String, Object> map) {
            this.processCallback.onBrokenCreativeEvent(map);
        }

        @Override // aa.c
        public void setVisibilitySource(@NonNull VisibilitySource visibilitySource) {
            this.processCallback.setVisibilitySource(visibilitySource);
        }
    }

    public AdObjectImpl(@NonNull ContextProvider contextProvider, @NonNull AdProcessCallback adProcessCallback, @NonNull AdRequestType adrequesttype, @NonNull AdObjectParamsType adobjectparamstype, @NonNull UnifiedAdType unifiedadtype) {
        this.contextProvider = contextProvider;
        this.processCallback = adProcessCallback;
        this.adRequest = adrequesttype;
        this.adObjectParams = adobjectparamstype;
        this.unifiedAd = unifiedadtype;
        this.unifiedAdCallback = (UnifiedAdCallbackType) createUnifiedCallback(adProcessCallback);
    }

    @Override // b9.a
    @NonNull
    public abstract /* synthetic */ aa.c createUnifiedCallback(@NonNull AdProcessCallback adProcessCallback);

    @Nullable
    public Activity getActivity() {
        return this.contextProvider.getActivity();
    }

    @NonNull
    public AdRequestType getAdRequest() {
        return this.adRequest;
    }

    @NonNull
    public Context getApplicationContext() {
        return this.contextProvider.getApplicationContext();
    }

    @Override // b9.a
    @Nullable
    public Map<String, Object> getCustomParams() {
        return getUnifiedAd().getCustomParams();
    }

    @Override // b9.a
    @NonNull
    public AdObjectParamsType getParams() {
        return this.adObjectParams;
    }

    @NonNull
    public AdProcessCallback getProcessCallback() {
        return this.processCallback;
    }

    @NonNull
    public UnifiedAdType getUnifiedAd() {
        return this.unifiedAd;
    }

    @NonNull
    public UnifiedAdCallbackType getUnifiedAdCallback() {
        return this.unifiedAdCallback;
    }

    @Override // b9.a
    public void hide() {
    }

    @Override // b9.a
    public void load(@NonNull ContextProvider contextProvider, @NonNull UnifiedAdRequestParamsType unifiedadrequestparamstype, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        this.unifiedAd.load(contextProvider, this.unifiedAdCallback, unifiedadrequestparamstype, this.adObjectParams.getMediationParams(), networkAdUnit);
    }

    @Override // b9.a
    @CallSuper
    public void onClicked() {
        getUnifiedAd().onClicked();
    }

    @Override // b9.a
    @CallSuper
    public void onClosed(boolean z10) {
        aa.b unifiedAd = getUnifiedAd();
        if (unifiedAd instanceof aa.h) {
            ((aa.h) unifiedAd).onClosed(z10);
        }
    }

    @Override // b9.a
    @CallSuper
    public void onDestroy() {
        getUnifiedAd().onDestroy();
    }

    @Override // b9.a
    public void onExpired() {
        getUnifiedAd().onExpired();
    }

    @Override // b9.a
    @CallSuper
    public void onFinished() {
        aa.b unifiedAd = getUnifiedAd();
        if (unifiedAd instanceof aa.h) {
            ((aa.h) unifiedAd).onFinished();
        }
    }

    @Override // b9.a
    @CallSuper
    public void onImpression() {
        getUnifiedAd().onImpression();
    }

    @Override // b9.a
    @CallSuper
    public void onShowFailed() {
        getUnifiedAd().onShowFailed();
    }

    @Override // b9.a
    @CallSuper
    public void onShown() {
        getUnifiedAd().onShown();
    }
}
