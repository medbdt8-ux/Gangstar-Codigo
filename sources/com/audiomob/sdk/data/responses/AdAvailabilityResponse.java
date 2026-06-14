package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdAvailabilityResponse {

    @SerializedName("fill")
    private boolean adsAvailable;

    @SerializedName("estimation")
    @NotNull
    private Estimation estimation;

    @SerializedName("geo")
    @NotNull
    private String geo;

    public AdAvailabilityResponse(boolean z10, @NotNull String geo, @NotNull Estimation estimation) {
        Intrinsics.checkNotNullParameter(geo, "geo");
        Intrinsics.checkNotNullParameter(estimation, "estimation");
        this.adsAvailable = z10;
        this.geo = geo;
        this.estimation = estimation;
    }

    public static /* synthetic */ AdAvailabilityResponse copy$default(AdAvailabilityResponse adAvailabilityResponse, boolean z10, String str, Estimation estimation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = adAvailabilityResponse.adsAvailable;
        }
        if ((i10 & 2) != 0) {
            str = adAvailabilityResponse.geo;
        }
        if ((i10 & 4) != 0) {
            estimation = adAvailabilityResponse.estimation;
        }
        return adAvailabilityResponse.copy(z10, str, estimation);
    }

    public final boolean component1() {
        return this.adsAvailable;
    }

    @NotNull
    public final String component2() {
        return this.geo;
    }

    @NotNull
    public final Estimation component3() {
        return this.estimation;
    }

    @NotNull
    public final AdAvailabilityResponse copy(boolean z10, @NotNull String geo, @NotNull Estimation estimation) {
        Intrinsics.checkNotNullParameter(geo, "geo");
        Intrinsics.checkNotNullParameter(estimation, "estimation");
        return new AdAvailabilityResponse(z10, geo, estimation);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdAvailabilityResponse)) {
            return false;
        }
        AdAvailabilityResponse adAvailabilityResponse = (AdAvailabilityResponse) obj;
        return this.adsAvailable == adAvailabilityResponse.adsAvailable && Intrinsics.areEqual(this.geo, adAvailabilityResponse.geo) && Intrinsics.areEqual(this.estimation, adAvailabilityResponse.estimation);
    }

    public final boolean getAdsAvailable() {
        return this.adsAvailable;
    }

    @NotNull
    public final Estimation getEstimation() {
        return this.estimation;
    }

    @NotNull
    public final String getGeo() {
        return this.geo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z10 = this.adsAvailable;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        return (((r02 * 31) + this.geo.hashCode()) * 31) + this.estimation.hashCode();
    }

    public final void setAdsAvailable(boolean z10) {
        this.adsAvailable = z10;
    }

    public final void setEstimation(@NotNull Estimation estimation) {
        Intrinsics.checkNotNullParameter(estimation, "<set-?>");
        this.estimation = estimation;
    }

    public final void setGeo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.geo = str;
    }

    @NotNull
    public String toString() {
        return "AdAvailabilityResponse(adsAvailable=" + this.adsAvailable + ", geo=" + this.geo + ", estimation=" + this.estimation + ')';
    }
}
