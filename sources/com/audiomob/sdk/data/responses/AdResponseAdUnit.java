package com.audiomob.sdk.data.responses;

import com.audiomob.sdk.data.enums.BannerSize;
import com.audiomob.sdk.data.enums.Placement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdResponseAdUnit {

    @SerializedName("banner_size")
    @NotNull
    private final BannerSize bannerSize;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f10348id;

    @SerializedName("placement")
    @NotNull
    private final Placement placement;

    public AdResponseAdUnit(@NotNull String id2, @NotNull Placement placement, @NotNull BannerSize bannerSize) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(bannerSize, "bannerSize");
        this.f10348id = id2;
        this.placement = placement;
        this.bannerSize = bannerSize;
    }

    public static /* synthetic */ AdResponseAdUnit copy$default(AdResponseAdUnit adResponseAdUnit, String str, Placement placement, BannerSize bannerSize, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = adResponseAdUnit.f10348id;
        }
        if ((i10 & 2) != 0) {
            placement = adResponseAdUnit.placement;
        }
        if ((i10 & 4) != 0) {
            bannerSize = adResponseAdUnit.bannerSize;
        }
        return adResponseAdUnit.copy(str, placement, bannerSize);
    }

    @NotNull
    public final String component1() {
        return this.f10348id;
    }

    @NotNull
    public final Placement component2() {
        return this.placement;
    }

    @NotNull
    public final BannerSize component3() {
        return this.bannerSize;
    }

    @NotNull
    public final AdResponseAdUnit copy(@NotNull String id2, @NotNull Placement placement, @NotNull BannerSize bannerSize) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(bannerSize, "bannerSize");
        return new AdResponseAdUnit(id2, placement, bannerSize);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdResponseAdUnit)) {
            return false;
        }
        AdResponseAdUnit adResponseAdUnit = (AdResponseAdUnit) obj;
        return Intrinsics.areEqual(this.f10348id, adResponseAdUnit.f10348id) && this.placement == adResponseAdUnit.placement && this.bannerSize == adResponseAdUnit.bannerSize;
    }

    @NotNull
    public final BannerSize getBannerSize() {
        return this.bannerSize;
    }

    @NotNull
    public final String getId() {
        return this.f10348id;
    }

    @NotNull
    public final Placement getPlacement() {
        return this.placement;
    }

    public int hashCode() {
        return (((this.f10348id.hashCode() * 31) + this.placement.hashCode()) * 31) + this.bannerSize.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdResponseAdUnit(id=" + this.f10348id + ", placement=" + this.placement + ", bannerSize=" + this.bannerSize + ')';
    }
}
