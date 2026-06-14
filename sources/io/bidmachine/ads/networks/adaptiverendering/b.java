package io.bidmachine.ads.networks.adaptiverendering;

import android.content.Context;
import io.bidmachine.core.Utils;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.utils.BMError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements e9.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aa.f f55481a;

    public b(@NotNull aa.f callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f55481a = callback;
    }

    @Override // e9.r, c9.a
    public void onAdAppeared(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
    }

    @Override // e9.r, c9.a
    public void onAdDisappeared(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
    }

    @Override // e9.r, c9.a
    public void onAdFinished(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
    }

    @Override // e9.r, c9.a
    public void onAdClicked(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        this.f55481a.onAdClicked();
    }

    @Override // e9.r, c9.a
    public void onAdExpired(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        this.f55481a.onAdExpired();
    }

    @Override // e9.r, c9.a
    public void onAdFailToLoad(@NotNull AdView adView, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(error, "error");
        aa.f fVar = this.f55481a;
        BMError NoFill = BMError.f65023q;
        Intrinsics.checkNotNullExpressionValue(NoFill, "NoFill");
        fVar.onAdLoadFailed(AdaptiveRenderingAdapterKt.toBMError(error, NoFill));
    }

    @Override // e9.r, c9.a
    public void onAdFailToShow(@NotNull AdView adView, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(error, "error");
        aa.f fVar = this.f55481a;
        BMError InternalUnknownError = BMError.f65024r;
        Intrinsics.checkNotNullExpressionValue(InternalUnknownError, "InternalUnknownError");
        fVar.onAdShowFailed(AdaptiveRenderingAdapterKt.toBMError(error, InternalUnknownError));
    }

    @Override // e9.r, c9.a
    public void onAdLoaded(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        this.f55481a.onAdLoaded(adView);
    }

    @Override // e9.r, c9.a
    public void onAdShown(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        this.f55481a.onAdShown();
    }

    @Override // e9.r, c9.a
    public void onBrokenCreativeEvent(@NotNull AdView adView, @NotNull BrokenCreativeEvent brokenCreativeEvent) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(brokenCreativeEvent, "brokenCreativeEvent");
        this.f55481a.onBrokenCreativeEvent(AdaptiveRenderingAdapterKt.toEventParams(brokenCreativeEvent));
    }

    @Override // e9.r, c9.a
    public void onOpenPrivacySheet(@NotNull AdView adView, @NotNull PrivacySheetParams privacySheetParams) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
        PrivacySheetDialog.d dVar = PrivacySheetDialog.f64715c;
        Context contextFindDialogContext = Utils.findDialogContext(adView.getContext(), adView);
        Intrinsics.checkNotNullExpressionValue(contextFindDialogContext, "findDialogContext(adView.context, adView)");
        dVar.show(contextFindDialogContext, privacySheetParams);
    }
}
