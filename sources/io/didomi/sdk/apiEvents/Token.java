package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.consent.model.ConsentChoices;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class Token {

    @SerializedName("created")
    @Nullable
    private final String created;

    @SerializedName("issuer")
    @NotNull
    private final String issuer;

    @SerializedName("purposes_li")
    @NotNull
    private final ConsentChoices legitimatePurposes;

    @SerializedName("purposes")
    @NotNull
    private final ConsentChoices purposes;

    @SerializedName("updated")
    @Nullable
    private final String updated;

    @SerializedName("user_id")
    @Nullable
    private final String userId;

    @SerializedName("user_id_type")
    @NotNull
    private final String userIdType;

    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final ConsentChoices vendors;

    @SerializedName("vendors_li")
    @NotNull
    private final ConsentChoices vendorsLegInt;

    public Token(@Nullable String str, @NotNull String userIdType, @Nullable String str2, @Nullable String str3, @NotNull String issuer, @NotNull ConsentChoices purposes, @NotNull ConsentChoices legitimatePurposes, @NotNull ConsentChoices vendors, @NotNull ConsentChoices vendorsLegInt) {
        Intrinsics.checkNotNullParameter(userIdType, "userIdType");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(legitimatePurposes, "legitimatePurposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(vendorsLegInt, "vendorsLegInt");
        this.userId = str;
        this.userIdType = userIdType;
        this.created = str2;
        this.updated = str3;
        this.issuer = issuer;
        this.purposes = purposes;
        this.legitimatePurposes = legitimatePurposes;
        this.vendors = vendors;
        this.vendorsLegInt = vendorsLegInt;
    }

    @Nullable
    public final String component1() {
        return this.userId;
    }

    @NotNull
    public final String component2() {
        return this.userIdType;
    }

    @Nullable
    public final String component3() {
        return this.created;
    }

    @Nullable
    public final String component4() {
        return this.updated;
    }

    @NotNull
    public final String component5() {
        return this.issuer;
    }

    @NotNull
    public final ConsentChoices component6() {
        return this.purposes;
    }

    @NotNull
    public final ConsentChoices component7() {
        return this.legitimatePurposes;
    }

    @NotNull
    public final ConsentChoices component8() {
        return this.vendors;
    }

    @NotNull
    public final ConsentChoices component9() {
        return this.vendorsLegInt;
    }

    @NotNull
    public final Token copy(@Nullable String str, @NotNull String userIdType, @Nullable String str2, @Nullable String str3, @NotNull String issuer, @NotNull ConsentChoices purposes, @NotNull ConsentChoices legitimatePurposes, @NotNull ConsentChoices vendors, @NotNull ConsentChoices vendorsLegInt) {
        Intrinsics.checkNotNullParameter(userIdType, "userIdType");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(legitimatePurposes, "legitimatePurposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(vendorsLegInt, "vendorsLegInt");
        return new Token(str, userIdType, str2, str3, issuer, purposes, legitimatePurposes, vendors, vendorsLegInt);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Token)) {
            return false;
        }
        Token token = (Token) obj;
        return Intrinsics.areEqual(this.userId, token.userId) && Intrinsics.areEqual(this.userIdType, token.userIdType) && Intrinsics.areEqual(this.created, token.created) && Intrinsics.areEqual(this.updated, token.updated) && Intrinsics.areEqual(this.issuer, token.issuer) && Intrinsics.areEqual(this.purposes, token.purposes) && Intrinsics.areEqual(this.legitimatePurposes, token.legitimatePurposes) && Intrinsics.areEqual(this.vendors, token.vendors) && Intrinsics.areEqual(this.vendorsLegInt, token.vendorsLegInt);
    }

    @Nullable
    public final String getCreated() {
        return this.created;
    }

    @NotNull
    public final String getIssuer() {
        return this.issuer;
    }

    @NotNull
    public final ConsentChoices getLegitimatePurposes() {
        return this.legitimatePurposes;
    }

    @NotNull
    public final ConsentChoices getPurposes() {
        return this.purposes;
    }

    @Nullable
    public final String getUpdated() {
        return this.updated;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    public final String getUserIdType() {
        return this.userIdType;
    }

    @NotNull
    public final ConsentChoices getVendors() {
        return this.vendors;
    }

    @NotNull
    public final ConsentChoices getVendorsLegInt() {
        return this.vendorsLegInt;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.userIdType.hashCode()) * 31;
        String str2 = this.created;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.updated;
        return ((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.issuer.hashCode()) * 31) + this.purposes.hashCode()) * 31) + this.legitimatePurposes.hashCode()) * 31) + this.vendors.hashCode()) * 31) + this.vendorsLegInt.hashCode();
    }

    @NotNull
    public String toString() {
        return "Token(userId=" + this.userId + ", userIdType=" + this.userIdType + ", created=" + this.created + ", updated=" + this.updated + ", issuer=" + this.issuer + ", purposes=" + this.purposes + ", legitimatePurposes=" + this.legitimatePurposes + ", vendors=" + this.vendors + ", vendorsLegInt=" + this.vendorsLegInt + ")";
    }

    public /* synthetic */ Token(String str, String str2, String str3, String str4, String str5, ConsentChoices consentChoices, ConsentChoices consentChoices2, ConsentChoices consentChoices3, ConsentChoices consentChoices4, int i10, l lVar) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? "didomi" : str5, consentChoices, consentChoices2, consentChoices3, consentChoices4);
    }
}
