package io.odeeo.sdk.callbackData;

import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ImpressionData {

    @NotNull
    private final String country;

    @NotNull
    private final String customTag;
    private final double eCPM;
    private final double payableAmount;

    @NotNull
    private final String placementID;

    @NotNull
    private final AdUnit.PlacementType placementType;

    @NotNull
    private final String sessionID;

    @NotNull
    private final String transactionID;

    public ImpressionData(@NotNull AdUnit.PlacementType placementType, @NotNull String placementID, @NotNull String sessionID, @NotNull String country, @NotNull String transactionID, double d10, double d11, @NotNull String customTag) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(transactionID, "transactionID");
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        this.placementType = placementType;
        this.placementID = placementID;
        this.sessionID = sessionID;
        this.country = country;
        this.transactionID = transactionID;
        this.payableAmount = d10;
        this.eCPM = d11;
        this.customTag = customTag;
    }

    @NotNull
    public final AdUnit.PlacementType component1() {
        return this.placementType;
    }

    @NotNull
    public final String component2() {
        return this.placementID;
    }

    @NotNull
    public final String component3() {
        return this.sessionID;
    }

    @NotNull
    public final String component4() {
        return this.country;
    }

    @NotNull
    public final String component5() {
        return this.transactionID;
    }

    public final double component6() {
        return this.payableAmount;
    }

    public final double component7() {
        return this.eCPM;
    }

    @NotNull
    public final String component8() {
        return this.customTag;
    }

    @NotNull
    public final ImpressionData copy(@NotNull AdUnit.PlacementType placementType, @NotNull String placementID, @NotNull String sessionID, @NotNull String country, @NotNull String transactionID, double d10, double d11, @NotNull String customTag) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(transactionID, "transactionID");
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        return new ImpressionData(placementType, placementID, sessionID, country, transactionID, d10, d11, customTag);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImpressionData)) {
            return false;
        }
        ImpressionData impressionData = (ImpressionData) obj;
        return this.placementType == impressionData.placementType && Intrinsics.areEqual(this.placementID, impressionData.placementID) && Intrinsics.areEqual(this.sessionID, impressionData.sessionID) && Intrinsics.areEqual(this.country, impressionData.country) && Intrinsics.areEqual(this.transactionID, impressionData.transactionID) && Intrinsics.areEqual((Object) Double.valueOf(this.payableAmount), (Object) Double.valueOf(impressionData.payableAmount)) && Intrinsics.areEqual((Object) Double.valueOf(this.eCPM), (Object) Double.valueOf(impressionData.eCPM)) && Intrinsics.areEqual(this.customTag, impressionData.customTag);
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

    public final double getPayableAmount() {
        return this.payableAmount;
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
        return (((((((((((((this.placementType.hashCode() * 31) + this.placementID.hashCode()) * 31) + this.sessionID.hashCode()) * 31) + this.country.hashCode()) * 31) + this.transactionID.hashCode()) * 31) + Double.hashCode(this.payableAmount)) * 31) + Double.hashCode(this.eCPM)) * 31) + this.customTag.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImpressionData(placementType=" + this.placementType + ", placementID=" + this.placementID + ", sessionID=" + this.sessionID + ", country=" + this.country + ", transactionID=" + this.transactionID + ", payableAmount=" + this.payableAmount + ", eCPM=" + this.eCPM + ", customTag=" + this.customTag + ')';
    }

    public /* synthetic */ ImpressionData(AdUnit.PlacementType placementType, String str, String str2, String str3, String str4, double d10, double d11, String str5, int i10, l lVar) {
        this(placementType, str, str2, str3, str4, d10, d11, (i10 & 128) != 0 ? "" : str5);
    }
}
