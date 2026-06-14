package io.odeeo.sdk;

import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public f f76770a = new f(null, null, 0, 0, null, null, 0, 0, null, 511, null);

    public static final class a extends Lambda implements oc.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AdPosition.IconPosition f76772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AdUnitBase<?> f76773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f76774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f76775e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ View f76776f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AdPosition.IconPosition iconPosition, AdUnitBase<?> adUnitBase, int i10, int i11, View view) {
            super(2);
            this.f76772b = iconPosition;
            this.f76773c = adUnitBase;
            this.f76774d = i10;
            this.f76775e = i11;
            this.f76776f = view;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((View) obj, (WindowInsetsCompat) obj2);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull View noName_0, @NotNull WindowInsetsCompat insets) {
            Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
            Intrinsics.checkNotNullParameter(insets, "insets");
            this.f76773c.updateIconPosition(this.f76772b, g.this.getPositionData$odeeoSdk_release().getRewardedIconPopupPosition() != null ? g.this.getPositionData$odeeoSdk_release().getRewardedIconPopupPosition() : this.f76772b, this.f76774d, this.f76775e, this.f76776f.getWidth(), this.f76776f.getHeight(), insets);
        }
    }

    public static /* synthetic */ void setIconActionButtonPosition$default(g gVar, AdUnit adUnit, AdUnit.ActionButtonPosition actionButtonPosition, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        gVar.setIconActionButtonPosition(adUnit, actionButtonPosition, z10);
    }

    public final void applyIconPosition(@NotNull AdUnit adUnit, @NotNull AdPosition.IconPosition pos, int i10, int i11) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.f76770a.setIconPosition(pos);
        this.f76770a.setIconXOffset(i10);
        this.f76770a.setIconYOffset(i11);
        AdUnitBase<?> adUnit$odeeoSdk_release = adUnit.getAdUnit$odeeoSdk_release();
        if (adUnit$odeeoSdk_release == null) {
            return;
        }
        View rootView$odeeoSdk_release = adUnit$odeeoSdk_release.getRootView$odeeoSdk_release();
        io.odeeo.internal.k2.k.doOnApplyWindowInsets(rootView$odeeoSdk_release, new a(pos, adUnit$odeeoSdk_release, i10, i11, rootView$odeeoSdk_release));
    }

    @NotNull
    public final io.odeeo.internal.l2.b createBannerView(@NotNull Activity activity, int i10, @NotNull AdUnit.ActionButtonType actionButtonType, float f10, int i11, @NotNull x rewardedData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(actionButtonType, "actionButtonType");
        Intrinsics.checkNotNullParameter(rewardedData, "rewardedData");
        return new io.odeeo.internal.l2.b(activity, new o(this.f76770a.getBannerPosition(), 0, 0, 0, i10, actionButtonType, f10, i11, true), rewardedData, null, 8, null);
    }

    @NotNull
    public final io.odeeo.internal.l2.e createIconView(@NotNull Activity activity, int i10, int i11, @NotNull AdUnit.ActionButtonType actionButtonType, float f10, int i12, @NotNull AdUnit.ActionButtonPosition actionButtonPosition, @NotNull x rewardedData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(actionButtonType, "actionButtonType");
        Intrinsics.checkNotNullParameter(actionButtonPosition, "actionButtonPosition");
        Intrinsics.checkNotNullParameter(rewardedData, "rewardedData");
        return new io.odeeo.internal.l2.e(activity, new q(this.f76770a.getIconPosition(), this.f76770a.getIconXOffset(), this.f76770a.getIconYOffset(), i10, i11, actionButtonType, f10, i12, actionButtonPosition, false), rewardedData, null, 8, null);
    }

    @NotNull
    public final AdUnit.ActionButtonPosition getEffectiveActionButtonPosition(@NotNull oc.a defaultSupplier) {
        Intrinsics.checkNotNullParameter(defaultSupplier, "defaultSupplier");
        AdUnit.ActionButtonPosition value = this.f76770a.getIconActionButtonPosition().getValue();
        return value == null ? (AdUnit.ActionButtonPosition) defaultSupplier.invoke() : value;
    }

    @Nullable
    public final AdPosition getPopupPosition(@Nullable AdUnit.PopUpType popUpType) {
        return popUpType == AdUnit.PopUpType.BannerPopUp ? this.f76770a.getRewardedBannerPopupPosition() : this.f76770a.getRewardedIconPopupPosition();
    }

    @NotNull
    public final f getPositionData$odeeoSdk_release() {
        return this.f76770a;
    }

    public final void setBannerPosition(@NotNull AdPosition.BannerPosition pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.f76770a.setBannerPosition(pos);
    }

    public final void setIconActionButtonPosition(@NotNull AdUnit adUnit, @Nullable AdUnit.ActionButtonPosition actionButtonPosition, boolean z10) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f76770a.setIconActionButtonPosition(z10 ? new io.odeeo.internal.h1.l<>(actionButtonPosition) : new io.odeeo.internal.h1.d<>(actionButtonPosition));
        if (!adUnit.getAdRequestType$odeeoSdk_release().isIconAd() || adUnit.getAdRequestType$odeeoSdk_release().isRewardedAd() || actionButtonPosition == null) {
            return;
        }
        AdUnitBase<?> adUnit$odeeoSdk_release = adUnit.getAdUnit$odeeoSdk_release();
        ViewParent adView$odeeoSdk_release = adUnit$odeeoSdk_release == null ? null : adUnit$odeeoSdk_release.getAdView$odeeoSdk_release();
        io.odeeo.internal.l2.e eVar = adView$odeeoSdk_release instanceof io.odeeo.internal.l2.e ? (io.odeeo.internal.l2.e) adView$odeeoSdk_release : null;
        if (eVar == null) {
            return;
        }
        eVar.setActionButtonPosition(actionButtonPosition);
    }

    public final void setPositionData$odeeoSdk_release(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.f76770a = fVar;
    }

    public final void setRewardedPopupBannerPosition(@NotNull AdUnit adUnit, @NotNull AdPosition.BannerPosition pos) {
        PopupWindow popUp$odeeoSdk_release;
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.f76770a.setRewardedBannerPopupPosition(pos);
        if (adUnit.getAdRequestType$odeeoSdk_release() == io.odeeo.internal.v1.b.RewardedAudioBannerAd) {
            AdUnitBase<?> adUnit$odeeoSdk_release = adUnit.getAdUnit$odeeoSdk_release();
            if (adUnit$odeeoSdk_release != null && (popUp$odeeoSdk_release = adUnit$odeeoSdk_release.getLowVolumePopup$odeeoSdk_release().getPopUp$odeeoSdk_release()) != null) {
                io.odeeo.internal.k2.c0.reposition(popUp$odeeoSdk_release, adUnit$odeeoSdk_release.getRootView$odeeoSdk_release().getWidth(), adUnit$odeeoSdk_release.getRootView$odeeoSdk_release().getHeight(), pos, 0, 0, ViewCompat.getRootWindowInsets(adUnit$odeeoSdk_release.getRootView$odeeoSdk_release()), false);
            }
            adUnit.getRewardedData$odeeoSdk_release().setRewardedPopupPosition(pos);
        }
    }

    public final void setRewardedPopupIconPosition(@NotNull AdUnit adUnit, @NotNull AdPosition.IconPosition pos, int i10, int i11, boolean z10) {
        PopupWindow popUp$odeeoSdk_release;
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.f76770a.setRewardedIconPopupPosition(pos);
        this.f76770a.setRewardedPopupXOffset(i10);
        this.f76770a.setRewardedPopupYOffset(i11);
        if (adUnit.getAdRequestType$odeeoSdk_release() == io.odeeo.internal.v1.b.RewardedAudioIconAd) {
            AdUnitBase<?> adUnit$odeeoSdk_release = adUnit.getAdUnit$odeeoSdk_release();
            if (adUnit$odeeoSdk_release != null && (popUp$odeeoSdk_release = adUnit$odeeoSdk_release.getLowVolumePopup$odeeoSdk_release().getPopUp$odeeoSdk_release()) != null) {
                io.odeeo.internal.k2.c0.reposition(popUp$odeeoSdk_release, adUnit$odeeoSdk_release.getRootView$odeeoSdk_release().getWidth(), adUnit$odeeoSdk_release.getRootView$odeeoSdk_release().getHeight(), pos, i10, i11, ViewCompat.getRootWindowInsets(adUnit$odeeoSdk_release.getRootView$odeeoSdk_release()), z10);
            }
            adUnit.getRewardedData$odeeoSdk_release().setRewardedPopupPosition(pos);
        }
    }
}
