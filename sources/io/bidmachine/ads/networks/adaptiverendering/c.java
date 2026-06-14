package io.bidmachine.ads.networks.adaptiverendering;

import android.content.Context;
import android.graphics.drawable.Drawable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.utils.BMError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends aa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FullScreenAd f55483a;

    @Override // aa.b
    public void onDestroy() {
        FullScreenAd fullScreenAd = this.f55483a;
        if (fullScreenAd != null) {
            fullScreenAd.destroy();
        }
        this.f55483a = null;
    }

    @Override // aa.h
    public void show(@NotNull ContextProvider contextProvider, @NotNull aa.i callback, @Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FullScreenAd fullScreenAd = this.f55483a;
        if (fullScreenAd == null) {
            callback.onAdShowFailed(BMError.internal("AdaptiveRendering fullscreen object is null"));
            return;
        }
        if (!fullScreenAd.isLoaded()) {
            callback.onAdShowFailed(BMError.internal("AdaptiveRendering fullscreen object not loaded"));
            return;
        }
        if (fullScreenAd.isFinished()) {
            callback.onAdShowFailed(BMError.internal("AdaptiveRendering fullscreen object already is finished"));
            return;
        }
        if (rendererConfiguration != null) {
            Context applicationContext = contextProvider.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "contextProvider.applicationContext");
            Drawable watermarkDrawable = rendererConfiguration.getWatermarkDrawable(applicationContext);
            if (watermarkDrawable != null) {
                fullScreenAd.setWatermark(watermarkDrawable);
            }
        }
        Context applicationContext2 = contextProvider.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "contextProvider.getApplicationContext()");
        fullScreenAd.show(applicationContext2);
    }

    @Override // aa.b
    public void load(@NotNull ContextProvider contextProvider, @NotNull aa.i callback, @NotNull aa.j requestParams, @NotNull aa.k unifiedMediationParams, @NotNull NetworkAdUnit networkAdUnit) throws Throwable {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(unifiedMediationParams, "unifiedMediationParams");
        Intrinsics.checkNotNullParameter(networkAdUnit, "networkAdUnit");
        Context applicationContext = contextProvider.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "contextProvider.getApplicationContext()");
        w wVar = new w(unifiedMediationParams);
        if (wVar.isValid(callback)) {
            if (wVar.getAdParams() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            FullScreenAd fullScreenAd = new FullScreenAd(applicationContext, wVar.getAdParams());
            fullScreenAd.setFullScreenAdListener(new d(applicationContext, callback));
            this.f55483a = fullScreenAd;
            fullScreenAd.load();
        }
    }
}
