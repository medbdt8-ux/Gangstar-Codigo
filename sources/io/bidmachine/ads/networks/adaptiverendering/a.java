package io.bidmachine.ads.networks.adaptiverendering;

import android.content.Context;
import android.graphics.drawable.Drawable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.model.CacheType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends aa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AdView f55479a;

    @Override // aa.b
    public void onDestroy() {
        AdView adView = this.f55479a;
        if (adView != null) {
            adView.destroy();
        }
        this.f55479a = null;
    }

    @Override // aa.p
    public void prepareToShow(@Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        super.prepareToShow(rendererConfiguration);
        AdView adView = this.f55479a;
        if (adView == null || rendererConfiguration == null) {
            return;
        }
        Context context = adView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "adView.context");
        Drawable watermarkDrawable = rendererConfiguration.getWatermarkDrawable(context);
        if (watermarkDrawable != null) {
            adView.setWatermark(watermarkDrawable);
        }
    }

    @Override // aa.b
    public void load(@NotNull ContextProvider contextProvider, @NotNull aa.f callback, @NotNull aa.g requestParams, @NotNull aa.k unifiedMediationParams, @NotNull NetworkAdUnit networkAdUnit) throws Throwable {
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
            callback.setVisibilitySource(wVar.getAdParams().getCacheType() == CacheType.FullLoad ? VisibilitySource.BidMachine : VisibilitySource.All);
            AdView adView = new AdView(applicationContext, wVar.getAdParams());
            adView.setAdViewListener(new b(callback));
            this.f55479a = adView;
            adView.load();
        }
    }
}
