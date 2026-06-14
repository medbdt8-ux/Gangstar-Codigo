package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import com.ironsource.N6;
import com.singular.sdk.internal.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Location {

    @SerializedName(N6.f35433s)
    @Nullable
    private final Double lat;

    /* JADX INFO: renamed from: long, reason: not valid java name */
    @SerializedName(Constants.LONG)
    @Nullable
    private final Double f23long;

    public Location(@Nullable Double d10, @Nullable Double d11) {
        this.lat = d10;
        this.f23long = d11;
    }

    public static /* synthetic */ Location copy$default(Location location, Double d10, Double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = location.lat;
        }
        if ((i10 & 2) != 0) {
            d11 = location.f23long;
        }
        return location.copy(d10, d11);
    }

    @Nullable
    public final Double component1() {
        return this.lat;
    }

    @Nullable
    public final Double component2() {
        return this.f23long;
    }

    @NotNull
    public final Location copy(@Nullable Double d10, @Nullable Double d11) {
        return new Location(d10, d11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Location)) {
            return false;
        }
        Location location = (Location) obj;
        return Intrinsics.areEqual((Object) this.lat, (Object) location.lat) && Intrinsics.areEqual((Object) this.f23long, (Object) location.f23long);
    }

    @Nullable
    public final Double getLat() {
        return this.lat;
    }

    @Nullable
    public final Double getLong() {
        return this.f23long;
    }

    public int hashCode() {
        Double d10 = this.lat;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.f23long;
        return iHashCode + (d11 != null ? d11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Location(lat=" + this.lat + ", long=" + this.f23long + ')';
    }
}
