package io.didomi.sdk.user.sync.model;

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
public final class ResponseConsents {

    @SerializedName("purposes")
    @Nullable
    private final ConsentChoices consentPurposes;

    @SerializedName(Didomi.VIEW_VENDORS)
    @Nullable
    private final ConsentChoices consentVendors;

    @SerializedName("purposes_li")
    @Nullable
    private final ConsentChoices liPurposes;

    @SerializedName("vendors_li")
    @Nullable
    private final ConsentChoices liVendors;

    public ResponseConsents() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ResponseConsents copy$default(ResponseConsents responseConsents, ConsentChoices consentChoices, ConsentChoices consentChoices2, ConsentChoices consentChoices3, ConsentChoices consentChoices4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            consentChoices = responseConsents.consentPurposes;
        }
        if ((i10 & 2) != 0) {
            consentChoices2 = responseConsents.liPurposes;
        }
        if ((i10 & 4) != 0) {
            consentChoices3 = responseConsents.consentVendors;
        }
        if ((i10 & 8) != 0) {
            consentChoices4 = responseConsents.liVendors;
        }
        return responseConsents.copy(consentChoices, consentChoices2, consentChoices3, consentChoices4);
    }

    @Nullable
    public final ConsentChoices component1() {
        return this.consentPurposes;
    }

    @Nullable
    public final ConsentChoices component2() {
        return this.liPurposes;
    }

    @Nullable
    public final ConsentChoices component3() {
        return this.consentVendors;
    }

    @Nullable
    public final ConsentChoices component4() {
        return this.liVendors;
    }

    @NotNull
    public final ResponseConsents copy(@Nullable ConsentChoices consentChoices, @Nullable ConsentChoices consentChoices2, @Nullable ConsentChoices consentChoices3, @Nullable ConsentChoices consentChoices4) {
        return new ResponseConsents(consentChoices, consentChoices2, consentChoices3, consentChoices4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseConsents)) {
            return false;
        }
        ResponseConsents responseConsents = (ResponseConsents) obj;
        return Intrinsics.areEqual(this.consentPurposes, responseConsents.consentPurposes) && Intrinsics.areEqual(this.liPurposes, responseConsents.liPurposes) && Intrinsics.areEqual(this.consentVendors, responseConsents.consentVendors) && Intrinsics.areEqual(this.liVendors, responseConsents.liVendors);
    }

    @Nullable
    public final ConsentChoices getConsentPurposes() {
        return this.consentPurposes;
    }

    @Nullable
    public final ConsentChoices getConsentVendors() {
        return this.consentVendors;
    }

    @Nullable
    public final ConsentChoices getLiPurposes() {
        return this.liPurposes;
    }

    @Nullable
    public final ConsentChoices getLiVendors() {
        return this.liVendors;
    }

    public int hashCode() {
        ConsentChoices consentChoices = this.consentPurposes;
        int iHashCode = (consentChoices == null ? 0 : consentChoices.hashCode()) * 31;
        ConsentChoices consentChoices2 = this.liPurposes;
        int iHashCode2 = (iHashCode + (consentChoices2 == null ? 0 : consentChoices2.hashCode())) * 31;
        ConsentChoices consentChoices3 = this.consentVendors;
        int iHashCode3 = (iHashCode2 + (consentChoices3 == null ? 0 : consentChoices3.hashCode())) * 31;
        ConsentChoices consentChoices4 = this.liVendors;
        return iHashCode3 + (consentChoices4 != null ? consentChoices4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ResponseConsents(consentPurposes=" + this.consentPurposes + ", liPurposes=" + this.liPurposes + ", consentVendors=" + this.consentVendors + ", liVendors=" + this.liVendors + ")";
    }

    public ResponseConsents(@Nullable ConsentChoices consentChoices, @Nullable ConsentChoices consentChoices2, @Nullable ConsentChoices consentChoices3, @Nullable ConsentChoices consentChoices4) {
        this.consentPurposes = consentChoices;
        this.liPurposes = consentChoices2;
        this.consentVendors = consentChoices3;
        this.liVendors = consentChoices4;
    }

    public /* synthetic */ ResponseConsents(ConsentChoices consentChoices, ConsentChoices consentChoices2, ConsentChoices consentChoices3, ConsentChoices consentChoices4, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : consentChoices, (i10 & 2) != 0 ? null : consentChoices2, (i10 & 4) != 0 ? null : consentChoices3, (i10 & 8) != 0 ? null : consentChoices4);
    }
}
