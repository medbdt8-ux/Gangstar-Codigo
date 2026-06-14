package io.odeeo.sdk;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.domain.PlacementId;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class l extends AdUnitBase<q> {

    @NotNull
    public final e A;

    @NotNull
    public final io.odeeo.internal.l2.e B;

    @NotNull
    public final io.odeeo.internal.c2.e C;

    @NotNull
    public final oc.a D;

    @NotNull
    public final kotlin.f E;

    @NotNull
    public final kotlin.f F;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c1.f f76791z;

    public static final class a extends Lambda implements oc.a {
        public a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(io.odeeo.internal.k2.r.f72921a.densityPixelsToPixels(l.this.getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), ((q) l.this.getAdView$odeeoSdk_release().getPlacementData$odeeoSdk_release()).getX()));
        }
    }

    public static final class b extends Lambda implements oc.a {
        public b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(io.odeeo.internal.k2.r.f72921a.densityPixelsToPixels(l.this.getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), ((q) l.this.getAdView$odeeoSdk_release().getPlacementData$odeeoSdk_release()).getY()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull io.odeeo.internal.c1.f viewModel, @NotNull e audioAd, @NotNull io.odeeo.internal.l2.e iconAdView, @Nullable n nVar, @NotNull View rootView, @NotNull String placementId, @NotNull String transactionId, @NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull io.odeeo.internal.h1.h odeeoSDKParameters, @NotNull oc.a onPageLoaded) {
        super(viewModel, audioAd, iconAdView, nVar, rootView, PlacementId.m8222constructorimpl(placementId), transactionId, null, eventTrackingManager, odeeoSDKParameters, null, 1152, null);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(audioAd, "audioAd");
        Intrinsics.checkNotNullParameter(iconAdView, "iconAdView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
        Intrinsics.checkNotNullParameter(odeeoSDKParameters, "odeeoSDKParameters");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        this.f76791z = viewModel;
        this.A = audioAd;
        this.B = iconAdView;
        this.C = eventTrackingManager;
        this.D = onPageLoaded;
        this.E = kotlin.g.lazy(new a());
        this.F = kotlin.g.lazy(new b());
    }

    public final void a(io.odeeo.internal.v1.b bVar) {
        io.odeeo.internal.w1.b.f76269a.i(Intrinsics.stringPlus("prepareIcon iconAdType: ", bVar));
        boolean z10 = !e().getConfigManager().getAppConfig().getAllowUnsafeZone() || getAdView$odeeoSdk_release().getRewardedData().getPopupType() == AdUnit.PopUpType.BannerPopUp;
        FrameLayout frameLayoutM8199buildIconViewI42uRZk = this.B.m8199buildIconViewI42uRZk(this.f76791z.getAdInfo(), this, bVar, e.isVolumeLowerThanMinimum$odeeoSdk_release$default(this.A, 0.0f, 1, null), f(), this.D);
        io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
        PopupWindow popupWindow = new PopupWindow(frameLayoutM8199buildIconViewI42uRZk, rVar.densityPixelsToPixels(getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), this.B.getSize()), rVar.densityPixelsToPixels(getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), this.B.getSize()));
        popupWindow.getContentView().setSystemUiVisibility(((q) getAdView$odeeoSdk_release().getPlacementData$odeeoSdk_release()).getWindowFlags());
        popupWindow.setTouchable(true);
        popupWindow.setClippingEnabled(z10);
        setPopupWindow$odeeoSdk_release(popupWindow);
        rVar.setPopUpWindowLayoutType(getPopupWindow$odeeoSdk_release(), 1002);
    }

    @Override // io.odeeo.sdk.AdUnitBase
    public int d() {
        return this.B.getSize();
    }

    @Override // io.odeeo.sdk.AdUnitBase
    @NotNull
    public io.odeeo.internal.v1.b getAdUnitType() {
        return io.odeeo.internal.v1.b.AudioIconAd;
    }

    @NotNull
    public final io.odeeo.internal.l2.e getIconAdView$odeeoSdk_release() {
        return this.B;
    }

    @NotNull
    public final oc.a getOnPageLoaded() {
        return this.D;
    }

    public final int k() {
        return ((Number) this.E.getValue()).intValue();
    }

    public final int l() {
        return ((Number) this.F.getValue()).intValue();
    }

    @Override // io.odeeo.sdk.AdUnitBase
    public void play() {
        super.play();
        a(this instanceof m ? io.odeeo.internal.v1.b.RewardedAudioIconAd : io.odeeo.internal.v1.b.AudioIconAd);
        PopupWindow popupWindow$odeeoSdk_release = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release == null || popupWindow$odeeoSdk_release.isShowing()) {
            return;
        }
        boolean allowUnsafeZone = e().getConfigManager().getAppConfig().getAllowUnsafeZone();
        io.odeeo.internal.l2.o.checkForUnsafeZones(k(), l(), d(), io.odeeo.internal.l2.o.getSafeAreaInsets$default(getRootView$odeeoSdk_release(), null, 1, null), getRootView$odeeoSdk_release().getWidth(), getRootView$odeeoSdk_release().getHeight());
        int width = getRootView$odeeoSdk_release().getWidth();
        int height = getRootView$odeeoSdk_release().getHeight();
        io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
        Pair<Integer, Integer> pairPositionByAdPosition = io.odeeo.internal.k2.c0.positionByAdPosition(width, height, rVar.densityPixelsToPixels(getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), this.B.getSize()), rVar.densityPixelsToPixels(getAdView$odeeoSdk_release().getDensityPixelsToPixelScale$odeeoSdk_release(), this.B.getSize()), getAdView$odeeoSdk_release().getAdPosition$odeeoSdk_release(), k(), l(), ViewCompat.getRootWindowInsets(getRootView$odeeoSdk_release()), allowUnsafeZone);
        int iIntValue = pairPositionByAdPosition.component1().intValue();
        int iIntValue2 = pairPositionByAdPosition.component2().intValue();
        PopupWindow popupWindow$odeeoSdk_release2 = getPopupWindow$odeeoSdk_release();
        if (popupWindow$odeeoSdk_release2 == null) {
            return;
        }
        popupWindow$odeeoSdk_release2.showAtLocation(getRootView$odeeoSdk_release(), 0, iIntValue, iIntValue2);
    }
}
