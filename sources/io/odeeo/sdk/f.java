package io.odeeo.sdk;

import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public AdPosition.BannerPosition f76760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public AdPosition.IconPosition f76761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public AdPosition.BannerPosition f76764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public AdPosition.IconPosition f76765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f76766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f76767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.h1.k<AdUnit.ActionButtonPosition> f76768i;

    public f() {
        this(null, null, 0, 0, null, null, 0, 0, null, 511, null);
    }

    @NotNull
    public final AdPosition.BannerPosition component1() {
        return this.f76760a;
    }

    @NotNull
    public final AdPosition.IconPosition component2() {
        return this.f76761b;
    }

    public final int component3() {
        return this.f76762c;
    }

    public final int component4() {
        return this.f76763d;
    }

    @Nullable
    public final AdPosition.BannerPosition component5() {
        return this.f76764e;
    }

    @Nullable
    public final AdPosition.IconPosition component6() {
        return this.f76765f;
    }

    public final int component7() {
        return this.f76766g;
    }

    public final int component8() {
        return this.f76767h;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<AdUnit.ActionButtonPosition> component9() {
        return this.f76768i;
    }

    @NotNull
    public final f copy(@NotNull AdPosition.BannerPosition bannerPosition, @NotNull AdPosition.IconPosition iconPosition, int i10, int i11, @Nullable AdPosition.BannerPosition bannerPosition2, @Nullable AdPosition.IconPosition iconPosition2, int i12, int i13, @NotNull io.odeeo.internal.h1.k<AdUnit.ActionButtonPosition> iconActionButtonPosition) {
        Intrinsics.checkNotNullParameter(bannerPosition, "bannerPosition");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        Intrinsics.checkNotNullParameter(iconActionButtonPosition, "iconActionButtonPosition");
        return new f(bannerPosition, iconPosition, i10, i11, bannerPosition2, iconPosition2, i12, i13, iconActionButtonPosition);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f76760a == fVar.f76760a && this.f76761b == fVar.f76761b && this.f76762c == fVar.f76762c && this.f76763d == fVar.f76763d && this.f76764e == fVar.f76764e && this.f76765f == fVar.f76765f && this.f76766g == fVar.f76766g && this.f76767h == fVar.f76767h && Intrinsics.areEqual(this.f76768i, fVar.f76768i);
    }

    @NotNull
    public final AdPosition.BannerPosition getBannerPosition() {
        return this.f76760a;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<AdUnit.ActionButtonPosition> getIconActionButtonPosition() {
        return this.f76768i;
    }

    @NotNull
    public final AdPosition.IconPosition getIconPosition() {
        return this.f76761b;
    }

    public final int getIconXOffset() {
        return this.f76762c;
    }

    public final int getIconYOffset() {
        return this.f76763d;
    }

    @Nullable
    public final AdPosition.BannerPosition getRewardedBannerPopupPosition() {
        return this.f76764e;
    }

    @Nullable
    public final AdPosition.IconPosition getRewardedIconPopupPosition() {
        return this.f76765f;
    }

    public final int getRewardedPopupXOffset() {
        return this.f76766g;
    }

    public final int getRewardedPopupYOffset() {
        return this.f76767h;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f76760a.hashCode() * 31) + this.f76761b.hashCode()) * 31) + Integer.hashCode(this.f76762c)) * 31) + Integer.hashCode(this.f76763d)) * 31;
        AdPosition.BannerPosition bannerPosition = this.f76764e;
        int iHashCode2 = (iHashCode + (bannerPosition == null ? 0 : bannerPosition.hashCode())) * 31;
        AdPosition.IconPosition iconPosition = this.f76765f;
        return ((((((iHashCode2 + (iconPosition != null ? iconPosition.hashCode() : 0)) * 31) + Integer.hashCode(this.f76766g)) * 31) + Integer.hashCode(this.f76767h)) * 31) + this.f76768i.hashCode();
    }

    public final void setBannerPosition(@NotNull AdPosition.BannerPosition bannerPosition) {
        Intrinsics.checkNotNullParameter(bannerPosition, "<set-?>");
        this.f76760a = bannerPosition;
    }

    public final void setIconActionButtonPosition(@NotNull io.odeeo.internal.h1.k<AdUnit.ActionButtonPosition> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.f76768i = kVar;
    }

    public final void setIconPosition(@NotNull AdPosition.IconPosition iconPosition) {
        Intrinsics.checkNotNullParameter(iconPosition, "<set-?>");
        this.f76761b = iconPosition;
    }

    public final void setIconXOffset(int i10) {
        this.f76762c = i10;
    }

    public final void setIconYOffset(int i10) {
        this.f76763d = i10;
    }

    public final void setRewardedBannerPopupPosition(@Nullable AdPosition.BannerPosition bannerPosition) {
        this.f76764e = bannerPosition;
    }

    public final void setRewardedIconPopupPosition(@Nullable AdPosition.IconPosition iconPosition) {
        this.f76765f = iconPosition;
    }

    public final void setRewardedPopupXOffset(int i10) {
        this.f76766g = i10;
    }

    public final void setRewardedPopupYOffset(int i10) {
        this.f76767h = i10;
    }

    @NotNull
    public String toString() {
        return "AudioAdPositionData(bannerPosition=" + this.f76760a + ", iconPosition=" + this.f76761b + ", iconXOffset=" + this.f76762c + ", iconYOffset=" + this.f76763d + ", rewardedBannerPopupPosition=" + this.f76764e + ", rewardedIconPopupPosition=" + this.f76765f + ", rewardedPopupXOffset=" + this.f76766g + ", rewardedPopupYOffset=" + this.f76767h + ", iconActionButtonPosition=" + this.f76768i + ')';
    }

    public f(@NotNull AdPosition.BannerPosition bannerPosition, @NotNull AdPosition.IconPosition iconPosition, int i10, int i11, @Nullable AdPosition.BannerPosition bannerPosition2, @Nullable AdPosition.IconPosition iconPosition2, int i12, int i13, @NotNull io.odeeo.internal.h1.k<AdUnit.ActionButtonPosition> iconActionButtonPosition) {
        Intrinsics.checkNotNullParameter(bannerPosition, "bannerPosition");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        Intrinsics.checkNotNullParameter(iconActionButtonPosition, "iconActionButtonPosition");
        this.f76760a = bannerPosition;
        this.f76761b = iconPosition;
        this.f76762c = i10;
        this.f76763d = i11;
        this.f76764e = bannerPosition2;
        this.f76765f = iconPosition2;
        this.f76766g = i12;
        this.f76767h = i13;
        this.f76768i = iconActionButtonPosition;
    }

    public /* synthetic */ f(AdPosition.BannerPosition bannerPosition, AdPosition.IconPosition iconPosition, int i10, int i11, AdPosition.BannerPosition bannerPosition2, AdPosition.IconPosition iconPosition2, int i12, int i13, io.odeeo.internal.h1.k kVar, int i14, kotlin.jvm.internal.l lVar) {
        this((i14 & 1) != 0 ? AdPosition.BannerPosition.BottomCenter : bannerPosition, (i14 & 2) != 0 ? AdPosition.IconPosition.BottomRight : iconPosition, (i14 & 4) != 0 ? 10 : i10, (i14 & 8) == 0 ? i11 : 10, (i14 & 16) != 0 ? null : bannerPosition2, (i14 & 32) != 0 ? null : iconPosition2, (i14 & 64) != 0 ? 0 : i12, (i14 & 128) == 0 ? i13 : 0, (i14 & 256) != 0 ? new io.odeeo.internal.h1.d(null) : kVar);
    }
}
