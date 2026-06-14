package io.bidmachine.ads.networks.adaptiverendering;

import android.content.Context;
import io.bidmachine.core.Utils;
import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.utils.BMError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements d9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aa.i f55485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f55486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f55487c;

    public d(@NotNull Context context, @NotNull aa.i callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f55485a = callback;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f55486b = applicationContext;
    }

    @Override // d9.l, c9.a
    public void onAdAppeared(@NotNull FullScreenAd fullScreenAd) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
    }

    @Override // d9.l, c9.a
    public void onAdDisappeared(@NotNull FullScreenAd fullScreenAd) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
    }

    @Override // d9.l, c9.a
    public void onAdClicked(@NotNull FullScreenAd fullScreenAd) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        this.f55485a.onAdClicked();
    }

    @Override // d9.l, c9.a
    public void onAdExpired(@NotNull FullScreenAd fullScreenAd) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        this.f55485a.onAdExpired();
    }

    @Override // d9.l, c9.a
    public void onAdFailToLoad(@NotNull FullScreenAd fullScreenAd, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        Intrinsics.checkNotNullParameter(error, "error");
        aa.i iVar = this.f55485a;
        BMError NoFill = BMError.f65023q;
        Intrinsics.checkNotNullExpressionValue(NoFill, "NoFill");
        iVar.onAdLoadFailed(AdaptiveRenderingAdapterKt.toBMError(error, NoFill));
    }

    @Override // d9.l, c9.a
    public void onAdFailToShow(@NotNull FullScreenAd fullScreenAd, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        Intrinsics.checkNotNullParameter(error, "error");
        aa.i iVar = this.f55485a;
        BMError InternalUnknownError = BMError.f65024r;
        Intrinsics.checkNotNullExpressionValue(InternalUnknownError, "InternalUnknownError");
        iVar.onAdShowFailed(AdaptiveRenderingAdapterKt.toBMError(error, InternalUnknownError));
    }

    @Override // d9.l, c9.a
    public void onAdFinished(@NotNull FullScreenAd fullScreenAd) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        if (this.f55487c) {
            this.f55485a.onAdFinished();
        }
        this.f55485a.onAdClosed();
    }

    @Override // d9.l, c9.a
    public void onAdLoaded(@NotNull FullScreenAd fullScreenAd) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        this.f55485a.onAdLoaded();
    }

    @Override // d9.l, c9.a
    public void onAdShown(@NotNull FullScreenAd fullScreenAd) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        this.f55487c = true;
        this.f55485a.onAdShown();
    }

    @Override // d9.l, c9.a
    public void onBrokenCreativeEvent(@NotNull FullScreenAd fullScreenAd, @NotNull BrokenCreativeEvent brokenCreativeEvent) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        Intrinsics.checkNotNullParameter(brokenCreativeEvent, "brokenCreativeEvent");
        this.f55485a.onBrokenCreativeEvent(AdaptiveRenderingAdapterKt.toEventParams(brokenCreativeEvent));
    }

    @Override // d9.l, c9.a
    public void onOpenPrivacySheet(@NotNull FullScreenAd fullScreenAd, @NotNull PrivacySheetParams privacySheetParams) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "fullScreenAd");
        Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
        PrivacySheetDialog.d dVar = PrivacySheetDialog.f64715c;
        Context contextFindDialogContext = Utils.findDialogContext(this.f55486b);
        Intrinsics.checkNotNullExpressionValue(contextFindDialogContext, "findDialogContext(applicationContext)");
        dVar.show(contextFindDialogContext, privacySheetParams);
    }
}
