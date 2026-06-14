package io.odeeo.sdk.callbackData;

import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AdData {

    @NotNull
    private final String country;

    @NotNull
    private final String customTag;
    private final double eCPM;

    @NotNull
    private final String placementID;

    @NotNull
    private final AdUnit.PlacementType placementType;

    @NotNull
    private final String sessionID;

    @NotNull
    private final String transactionID;

    public AdData(@NotNull AdUnit.PlacementType placementType, @NotNull String sessionID, @NotNull String placementID, @NotNull String country, double d10, @NotNull String transactionID, @NotNull String customTag) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(transactionID, "transactionID");
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        this.placementType = placementType;
        this.sessionID = sessionID;
        this.placementID = placementID;
        this.country = country;
        this.eCPM = d10;
        this.transactionID = transactionID;
        this.customTag = customTag;
    }

    @NotNull
    public final AdUnit.PlacementType component1() {
        return this.placementType;
    }

    @NotNull
    public final String component2() {
        return this.sessionID;
    }

    @NotNull
    public final String component3() {
        return this.placementID;
    }

    @NotNull
    public final String component4() {
        return this.country;
    }

    public final double component5() {
        return this.eCPM;
    }

    @NotNull
    public final String component6() {
        return this.transactionID;
    }

    @NotNull
    public final String component7() {
        return this.customTag;
    }

    @NotNull
    public final AdData copy(@NotNull AdUnit.PlacementType placementType, @NotNull String sessionID, @NotNull String placementID, @NotNull String country, double d10, @NotNull String transactionID, @NotNull String customTag) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(transactionID, "transactionID");
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        return new AdData(placementType, sessionID, placementID, country, d10, transactionID, customTag);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdData)) {
            return false;
        }
        AdData adData = (AdData) obj;
        return this.placementType == adData.placementType && Intrinsics.areEqual(this.sessionID, adData.sessionID) && Intrinsics.areEqual(this.placementID, adData.placementID) && Intrinsics.areEqual(this.country, adData.country) && Intrinsics.areEqual((Object) Double.valueOf(this.eCPM), (Object) Double.valueOf(adData.eCPM)) && Intrinsics.areEqual(this.transactionID, adData.transactionID) && Intrinsics.areEqual(this.customTag, adData.customTag);
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getCustomTag() {
        return this.customTag;
    }

    public final double getECPM() {
        return this.eCPM;
    }

    @NotNull
    public final String getPlacementID() {
        return this.placementID;
    }

    @NotNull
    public final AdUnit.PlacementType getPlacementType() {
        return this.placementType;
    }

    @NotNull
    public final String getSessionID() {
        return this.sessionID;
    }

    @NotNull
    public final String getTransactionID() {
        return this.transactionID;
    }

    public int hashCode() {
        return (((((((((((this.placementType.hashCode() * 31) + this.sessionID.hashCode()) * 31) + this.placementID.hashCode()) * 31) + this.country.hashCode()) * 31) + Double.hashCode(this.eCPM)) * 31) + this.transactionID.hashCode()) * 31) + this.customTag.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdData(placementType=" + this.placementType + ", sessionID=" + this.sessionID + ", placementID=" + this.placementID + ", country=" + this.country + ", eCPM=" + this.eCPM + ", transactionID=" + this.transactionID + ", customTag=" + this.customTag + ')';
    }

    public /* synthetic */ AdData(AdUnit.PlacementType placementType, String str, String str2, String str3, double d10, String str4, String str5, int i10, l lVar) {
        this(placementType, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? 0.0d : d10, (i10 & 32) != 0 ? "" : str4, (i10 & 64) == 0 ? str5 : "");
    }
}
