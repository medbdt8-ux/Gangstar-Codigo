package io.odeeo.sdk;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.PopupWindow;
import io.odeeo.sdk.domain.PlacementId;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class j extends AdUnitBase<o> {

    @NotNull
    public final e A;

    @NotNull
    public final io.odeeo.internal.l2.b B;

    @NotNull
    public final io.odeeo.internal.c2.e C;

    @NotNull
    public final oc.a D;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c1.f f76787z;

    public static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f76788a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8228invoke() {
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8228invoke();
            return kotlin.m.f77947a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull io.odeeo.internal.c1.f viewModel, @NotNull e audioAdEntity, @NotNull io.odeeo.internal.l2.b bannerAdView, @Nullable n nVar, @NotNull View rootView, @NotNull String placementId, @NotNull String transactionId, @NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull io.odeeo.internal.h1.h odeeoSDKParameters, @NotNull oc.a onPageLoaded) {
        super(viewModel, audioAdEntity, bannerAdView, nVar, rootView, PlacementId.m8222constructorimpl(placementId), transactionId, null, eventTrackingManager, odeeoSDKParameters, null, 1152, null);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(audioAdEntity, "audioAdEntity");
        Intrinsics.checkNotNullParameter(bannerAdView, "bannerAdView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
        Intrinsics.checkNotNullParameter(odeeoSDKParameters, "odeeoSDKParameters");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        this.f76787z = viewModel;
        this.A = audioAdEntity;
        this.B = bannerAdView;
        this.C = eventTrackingManager;
        this.D = onPageLoaded;
    }

    public final void a(oc.a aVar) {
        Context context = getAdView$odeeoSdk_release().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "adView.context");
        int iDpToPx = io.odeeo.internal.k2.s.dpToPx(320, context);
        Context context2 = getAdView$odeeoSdk_release().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "adView.context");
        int iDpToPx2 = io.odeeo.internal.k2.s.dpToPx(50, context2);
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.i("prepareBanner width: 320 height: 50 popUpWindowWidth: " + iDpToPx + " popUpWindowHeight: " + iDpToPx2);
        bVar.d("prepareBanner shouldUsePopup");
        setPopupWindow$odeeoSdk_release(new PopupWindow(this.B.m8194buildBannerI42uRZk(this.f76787z.getAdInfo(), this, getAdUnitType(), e.isVolumeLowerThanMinimum$odeeoSdk_release$default(this.A, 0.0f, 1, null), f(), aVar), iDpToPx, iDpToPx2));
        PopupWindow popupWindow$odeeoSdk_release = getPopupWindow$odeeoSdk_release();
        View contentView = popupWindow$odeeoSdk_release != null ? popupWindow$odeeoSdk_release.getContentView() : null;
        if (contentView != null) {
            contentView.setSystemUiVisibility(((o) getAdView$odeeoSdk_release().getPlacementData$odeeoSdk_release()).getWindowFlags());
        }
        PopupWindow popupWindow$odeeoSdk_release2 = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release2 != null) {
            popupWindow$odeeoSdk_release2.setClippingEnabled(false);
        }
        io.odeeo.internal.k2.r.f72921a.setPopUpWindowLayoutType(getPopupWindow$odeeoSdk_release(), 1002);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setAlpha(0);
        PopupWindow popupWindow$odeeoSdk_release3 = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release3 != null) {
            popupWindow$odeeoSdk_release3.setBackgroundDrawable(gradientDrawable);
        }
        PopupWindow popupWindow$odeeoSdk_release4 = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release4 != null) {
            popupWindow$odeeoSdk_release4.setTouchable(true);
        }
        PopupWindow popupWindow$odeeoSdk_release5 = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release5 != null) {
            popupWindow$odeeoSdk_release5.setClippingEnabled(true);
        }
        PopupWindow popupWindow$odeeoSdk_release6 = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release6 == null) {
            return;
        }
        popupWindow$odeeoSdk_release6.update();
    }

    @Override // io.odeeo.sdk.AdUnitBase
    @NotNull
    public io.odeeo.internal.v1.b getAdUnitType() {
        return io.odeeo.internal.v1.b.AudioBannerAd;
    }

    @NotNull
    public final io.odeeo.internal.l2.b getBannerAdView$odeeoSdk_release() {
        return this.B;
    }

    @Nullable
    public final View getBannerView() {
        return this.B.m8194buildBannerI42uRZk(this.f76787z.getAdInfo(), this, getAdUnitType(), e.isVolumeLowerThanMinimum$odeeoSdk_release$default(this.A, 0.0f, 1, null), f(), a.f76788a);
    }

    @Override // io.odeeo.sdk.AdUnitBase
    public void play() {
        super.play();
        a(this.D);
        PopupWindow popupWindow$odeeoSdk_release = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release == null || popupWindow$odeeoSdk_release.isShowing()) {
            return;
        }
        int width = getRootView$odeeoSdk_release().getWidth();
        int height = getRootView$odeeoSdk_release().getHeight();
        io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
        Pair pairPositionByAdPosition = io.odeeo.internal.k2.c0.positionByAdPosition(width, height, rVar.densityPixelsToPixels(getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), 320), rVar.densityPixelsToPixels(getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), 50), getAdView$odeeoSdk_release().getAdPosition$odeeoSdk_release(), (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? null : null, (480 & 256) != 0 ? false : false);
        int iIntValue = ((Number) pairPositionByAdPosition.component1()).intValue();
        int iIntValue2 = ((Number) pairPositionByAdPosition.component2()).intValue();
        PopupWindow popupWindow$odeeoSdk_release2 = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release2 == null) {
            return;
        }
        popupWindow$odeeoSdk_release2.showAtLocation(getRootView$odeeoSdk_release(), 0, iIntValue, iIntValue2);
    }
}
