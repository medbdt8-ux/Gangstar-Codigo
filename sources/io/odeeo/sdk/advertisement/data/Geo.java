package io.odeeo.sdk.advertisement.data;

import com.google.gson.annotations.SerializedName;
import com.singular.sdk.internal.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Geo {

    @NotNull
    private final String country;
    private final double lat;

    @SerializedName(Constants.LONG)
    private final double longitude;

    public Geo(@NotNull String country, double d10, double d11) {
        Intrinsics.checkNotNullParameter(country, "country");
        this.country = country;
        this.lat = d10;
        this.longitude = d11;
    }

    public static /* synthetic */ Geo copy$default(Geo geo, String str, double d10, double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = geo.country;
        }
        if ((i10 & 2) != 0) {
            d10 = geo.lat;
        }
        double d12 = d10;
        if ((i10 & 4) != 0) {
            d11 = geo.longitude;
        }
        return geo.copy(str, d12, d11);
    }

    @NotNull
    public final String component1() {
        return this.country;
    }

    public final double component2() {
        return this.lat;
    }

    public final double component3() {
        return this.longitude;
    }

    @NotNull
    public final Geo copy(@NotNull String country, double d10, double d11) {
        Intrinsics.checkNotNullParameter(country, "country");
        return new Geo(country, d10, d11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Geo)) {
            return false;
        }
        Geo geo = (Geo) obj;
        return Intrinsics.areEqual(this.country, geo.country) && Intrinsics.areEqual((Object) Double.valueOf(this.lat), (Object) Double.valueOf(geo.lat)) && Intrinsics.areEqual((Object) Double.valueOf(this.longitude), (Object) Double.valueOf(geo.longitude));
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return (((this.country.hashCode() * 31) + Double.hashCode(this.lat)) * 31) + Double.hashCode(this.longitude);
    }

    @NotNull
    public String toString() {
        return "Geo(country=" + this.country + ", lat=" + this.lat + ", longitude=" + this.longitude + ')';
    }
}
