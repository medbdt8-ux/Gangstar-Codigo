package com.audiomob.sdk.data.responses;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdAvailability {

    @Nullable
    private final Boolean adsAvailable;

    @Nullable
    private final Float estimatedCpm;

    @Nullable
    private final Float estimatedRevenue;

    @Nullable
    private final String geo;

    public AdAvailability() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AdAvailability copy$default(AdAvailability adAvailability, Boolean bool, Float f10, String str, Float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = adAvailability.adsAvailable;
        }
        if ((i10 & 2) != 0) {
            f10 = adAvailability.estimatedCpm;
        }
        if ((i10 & 4) != 0) {
            str = adAvailability.geo;
        }
        if ((i10 & 8) != 0) {
            f11 = adAvailability.estimatedRevenue;
        }
        return adAvailability.copy(bool, f10, str, f11);
    }

    @Nullable
    public final Boolean component1() {
        return this.adsAvailable;
    }

    @Nullable
    public final Float component2() {
        return this.estimatedCpm;
    }

    @Nullable
    public final String component3() {
        return this.geo;
    }

    @Nullable
    public final Float component4() {
        return this.estimatedRevenue;
    }

    @NotNull
    public final AdAvailability copy(@Nullable Boolean bool, @Nullable Float f10, @Nullable String str, @Nullable Float f11) {
        return new AdAvailability(bool, f10, str, f11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdAvailability)) {
            return false;
        }
        AdAvailability adAvailability = (AdAvailability) obj;
        return Intrinsics.areEqual(this.adsAvailable, adAvailability.adsAvailable) && Intrinsics.areEqual((Object) this.estimatedCpm, (Object) adAvailability.estimatedCpm) && Intrinsics.areEqual(this.geo, adAvailability.geo) && Intrinsics.areEqual((Object) this.estimatedRevenue, (Object) adAvailability.estimatedRevenue);
    }

    @Nullable
    public final Boolean getAdsAvailable() {
        return this.adsAvailable;
    }

    @Nullable
    public final Float getEstimatedCpm() {
        return this.estimatedCpm;
    }

    @Nullable
    public final Float getEstimatedRevenue() {
        return this.estimatedRevenue;
    }

    @Nullable
    public final String getGeo() {
        return this.geo;
    }

    public int hashCode() {
        Boolean bool = this.adsAvailable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Float f10 = this.estimatedCpm;
        int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
        String str = this.geo;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Float f11 = this.estimatedRevenue;
        return iHashCode3 + (f11 != null ? f11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdAvailability(adsAvailable=" + this.adsAvailable + ", estimatedCpm=" + this.estimatedCpm + ", geo=" + this.geo + ", estimatedRevenue=" + this.estimatedRevenue + ')';
    }

    public AdAvailability(@Nullable Boolean bool, @Nullable Float f10, @Nullable String str, @Nullable Float f11) {
        this.adsAvailable = bool;
        this.estimatedCpm = f10;
        this.geo = str;
        this.estimatedRevenue = f11;
    }

    public /* synthetic */ AdAvailability(Boolean bool, Float f10, String str, Float f11, int i10, l lVar) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? Float.valueOf(0.0f) : f10, (i10 & 4) != 0 ? "UNKNOWN" : str, (i10 & 8) != 0 ? Float.valueOf(0.0f) : f11);
    }
}
