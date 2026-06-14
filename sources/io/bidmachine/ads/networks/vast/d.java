package io.bidmachine.ads.networks.vast;

import aa.i;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.activity.VastActivity;
import io.bidmachine.measurer.MraidOMSDKAdMeasurer;
import io.bidmachine.measurer.VastOMSDKAdMeasurer;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.util.m;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: loaded from: classes9.dex */
class d implements f7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f55815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VastOMSDKAdMeasurer f55816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MraidOMSDKAdMeasurer f55817c;

    d(i iVar, VastOMSDKAdMeasurer vastOMSDKAdMeasurer, MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer) {
        this.f55815a = iVar;
        this.f55816b = vastOMSDKAdMeasurer;
        this.f55817c = mraidOMSDKAdMeasurer;
    }

    @Override // f7.a
    public void onVastClick(@NonNull VastActivity vastActivity, @NonNull VastRequest vastRequest, @NonNull final e7.d dVar, @Nullable String str) {
        this.f55815a.onAdClicked();
        if (str != null) {
            UrlHandler.openUrl(vastActivity, str, new m() { // from class: io.bidmachine.ads.networks.vast.c
                @Override // io.bidmachine.util.m
                public final void onExecute(Object obj) {
                    dVar.clickHandled();
                }
            });
        } else {
            dVar.clickHandleCanceled();
        }
    }

    @Override // f7.a
    public void onVastComplete(@NonNull VastActivity vastActivity, @NonNull VastRequest vastRequest) {
        VastOMSDKAdMeasurer vastOMSDKAdMeasurer = this.f55816b;
        if (vastOMSDKAdMeasurer != null) {
            vastOMSDKAdMeasurer.destroy();
        }
        this.f55815a.onAdFinished();
    }

    @Override // f7.a
    public void onVastDismiss(@NonNull VastActivity vastActivity, @Nullable VastRequest vastRequest, boolean z10) {
        MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = this.f55817c;
        if (mraidOMSDKAdMeasurer != null) {
            mraidOMSDKAdMeasurer.destroy();
        }
        this.f55815a.onAdClosed();
    }

    @Override // f7.a
    public void onVastShowFailed(@Nullable VastRequest vastRequest, @NonNull IabError iabError) {
        this.f55815a.onAdShowFailed(IabUtils.mapError(iabError));
    }

    @Override // f7.a
    public void onVastShown(@NonNull VastActivity vastActivity, @NonNull VastRequest vastRequest) {
        this.f55815a.onAdShown();
    }
}
