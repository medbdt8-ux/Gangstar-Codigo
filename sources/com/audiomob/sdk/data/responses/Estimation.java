package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Estimation {

    @SerializedName("currency")
    @Nullable
    private String currency;

    @SerializedName("cpm")
    @Nullable
    private Float estimatedCpm;

    @SerializedName("revenue")
    @Nullable
    private Float estimatedRevenue;

    public Estimation() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Estimation copy$default(Estimation estimation, Float f10, Float f11, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = estimation.estimatedRevenue;
        }
        if ((i10 & 2) != 0) {
            f11 = estimation.estimatedCpm;
        }
        if ((i10 & 4) != 0) {
            str = estimation.currency;
        }
        return estimation.copy(f10, f11, str);
    }

    @Nullable
    public final Float component1() {
        return this.estimatedRevenue;
    }

    @Nullable
    public final Float component2() {
        return this.estimatedCpm;
    }

    @Nullable
    public final String component3() {
        return this.currency;
    }

    @NotNull
    public final Estimation copy(@Nullable Float f10, @Nullable Float f11, @Nullable String str) {
        return new Estimation(f10, f11, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Estimation)) {
            return false;
        }
        Estimation estimation = (Estimation) obj;
        return Intrinsics.areEqual((Object) this.estimatedRevenue, (Object) estimation.estimatedRevenue) && Intrinsics.areEqual((Object) this.estimatedCpm, (Object) estimation.estimatedCpm) && Intrinsics.areEqual(this.currency, estimation.currency);
    }

    @Nullable
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    public final Float getEstimatedCpm() {
        return this.estimatedCpm;
    }

    @Nullable
    public final Float getEstimatedRevenue() {
        return this.estimatedRevenue;
    }

    public int hashCode() {
        Float f10 = this.estimatedRevenue;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        Float f11 = this.estimatedCpm;
        int iHashCode2 = (iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31;
        String str = this.currency;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setCurrency(@Nullable String str) {
        this.currency = str;
    }

    public final void setEstimatedCpm(@Nullable Float f10) {
        this.estimatedCpm = f10;
    }

    public final void setEstimatedRevenue(@Nullable Float f10) {
        this.estimatedRevenue = f10;
    }

    @NotNull
    public String toString() {
        return "Estimation(estimatedRevenue=" + this.estimatedRevenue + ", estimatedCpm=" + this.estimatedCpm + ", currency=" + this.currency + ')';
    }

    public Estimation(@Nullable Float f10, @Nullable Float f11, @Nullable String str) {
        this.estimatedRevenue = f10;
        this.estimatedCpm = f11;
        this.currency = str;
    }

    public /* synthetic */ Estimation(Float f10, Float f11, String str, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : f10, (i10 & 2) != 0 ? null : f11, (i10 & 4) != 0 ? null : str);
    }
}
