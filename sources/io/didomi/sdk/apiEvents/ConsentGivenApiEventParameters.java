package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.ironsource.X1;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.k;
import java.util.Collection;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ConsentGivenApiEventParameters implements k {

    @SerializedName("action")
    @Nullable
    private final String action;

    @SerializedName("purposes_li")
    @NotNull
    private final ConsentStatus legitimatePurposes;

    @SerializedName("previous_purposes_li")
    @NotNull
    private final ConsentStatus previousLegitimatePurposes;

    @SerializedName("previous_purposes")
    @NotNull
    private final ConsentStatus previousPurposes;

    @SerializedName("previous_vendors")
    @NotNull
    private final ConsentStatus previousVendors;

    @SerializedName("previous_vendors_li")
    @NotNull
    private final ConsentStatus previousVendorsLegInt;

    @SerializedName("purposes")
    @NotNull
    private final ConsentStatus purposes;

    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final ConsentStatus vendors;

    @SerializedName("vendors_li")
    @NotNull
    private final ConsentStatus vendorsLegInt;

    @Keep
    public static final class ConsentStatus {

        @SerializedName(X1.f36027e)
        @NotNull
        private final Collection<String> disabled;

        @SerializedName("enabled")
        @NotNull
        private final Collection<String> enabled;

        /* JADX WARN: Multi-variable type inference failed */
        public ConsentStatus() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConsentStatus copy$default(ConsentStatus consentStatus, Collection collection, Collection collection2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                collection = consentStatus.disabled;
            }
            if ((i10 & 2) != 0) {
                collection2 = consentStatus.enabled;
            }
            return consentStatus.copy(collection, collection2);
        }

        @NotNull
        public final Collection<String> component1() {
            return this.disabled;
        }

        @NotNull
        public final Collection<String> component2() {
            return this.enabled;
        }

        @NotNull
        public final ConsentStatus copy(@NotNull Collection<String> disabled, @NotNull Collection<String> enabled) {
            Intrinsics.checkNotNullParameter(disabled, "disabled");
            Intrinsics.checkNotNullParameter(enabled, "enabled");
            return new ConsentStatus(disabled, enabled);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConsentStatus)) {
                return false;
            }
            ConsentStatus consentStatus = (ConsentStatus) obj;
            return Intrinsics.areEqual(this.disabled, consentStatus.disabled) && Intrinsics.areEqual(this.enabled, consentStatus.enabled);
        }

        @NotNull
        public final Collection<String> getDisabled() {
            return this.disabled;
        }

        @NotNull
        public final Collection<String> getEnabled() {
            return this.enabled;
        }

        public int hashCode() {
            return (this.disabled.hashCode() * 31) + this.enabled.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConsentStatus(disabled=" + this.disabled + ", enabled=" + this.enabled + ")";
        }

        public ConsentStatus(@NotNull Collection<String> disabled, @NotNull Collection<String> enabled) {
            Intrinsics.checkNotNullParameter(disabled, "disabled");
            Intrinsics.checkNotNullParameter(enabled, "enabled");
            this.disabled = disabled;
            this.enabled = enabled;
        }

        public /* synthetic */ ConsentStatus(Collection collection, Collection collection2, int i10, l lVar) {
            this((i10 & 1) != 0 ? b0.emptyList() : collection, (i10 & 2) != 0 ? b0.emptyList() : collection2);
        }
    }

    public ConsentGivenApiEventParameters() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    @NotNull
    public final ConsentStatus component1() {
        return this.purposes;
    }

    @NotNull
    public final ConsentStatus component2() {
        return this.legitimatePurposes;
    }

    @NotNull
    public final ConsentStatus component3() {
        return this.previousPurposes;
    }

    @NotNull
    public final ConsentStatus component4() {
        return this.previousLegitimatePurposes;
    }

    @NotNull
    public final ConsentStatus component5() {
        return this.vendors;
    }

    @NotNull
    public final ConsentStatus component6() {
        return this.vendorsLegInt;
    }

    @NotNull
    public final ConsentStatus component7() {
        return this.previousVendors;
    }

    @NotNull
    public final ConsentStatus component8() {
        return this.previousVendorsLegInt;
    }

    @Nullable
    public final String component9() {
        return this.action;
    }

    @NotNull
    public final ConsentGivenApiEventParameters copy(@NotNull ConsentStatus purposes, @NotNull ConsentStatus legitimatePurposes, @NotNull ConsentStatus previousPurposes, @NotNull ConsentStatus previousLegitimatePurposes, @NotNull ConsentStatus vendors, @NotNull ConsentStatus vendorsLegInt, @NotNull ConsentStatus previousVendors, @NotNull ConsentStatus previousVendorsLegInt, @Nullable String str) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(legitimatePurposes, "legitimatePurposes");
        Intrinsics.checkNotNullParameter(previousPurposes, "previousPurposes");
        Intrinsics.checkNotNullParameter(previousLegitimatePurposes, "previousLegitimatePurposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(vendorsLegInt, "vendorsLegInt");
        Intrinsics.checkNotNullParameter(previousVendors, "previousVendors");
        Intrinsics.checkNotNullParameter(previousVendorsLegInt, "previousVendorsLegInt");
        return new ConsentGivenApiEventParameters(purposes, legitimatePurposes, previousPurposes, previousLegitimatePurposes, vendors, vendorsLegInt, previousVendors, previousVendorsLegInt, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsentGivenApiEventParameters)) {
            return false;
        }
        ConsentGivenApiEventParameters consentGivenApiEventParameters = (ConsentGivenApiEventParameters) obj;
        return Intrinsics.areEqual(this.purposes, consentGivenApiEventParameters.purposes) && Intrinsics.areEqual(this.legitimatePurposes, consentGivenApiEventParameters.legitimatePurposes) && Intrinsics.areEqual(this.previousPurposes, consentGivenApiEventParameters.previousPurposes) && Intrinsics.areEqual(this.previousLegitimatePurposes, consentGivenApiEventParameters.previousLegitimatePurposes) && Intrinsics.areEqual(this.vendors, consentGivenApiEventParameters.vendors) && Intrinsics.areEqual(this.vendorsLegInt, consentGivenApiEventParameters.vendorsLegInt) && Intrinsics.areEqual(this.previousVendors, consentGivenApiEventParameters.previousVendors) && Intrinsics.areEqual(this.previousVendorsLegInt, consentGivenApiEventParameters.previousVendorsLegInt) && Intrinsics.areEqual(this.action, consentGivenApiEventParameters.action);
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @NotNull
    public final ConsentStatus getLegitimatePurposes() {
        return this.legitimatePurposes;
    }

    @NotNull
    public final ConsentStatus getPreviousLegitimatePurposes() {
        return this.previousLegitimatePurposes;
    }

    @NotNull
    public final ConsentStatus getPreviousPurposes() {
        return this.previousPurposes;
    }

    @NotNull
    public final ConsentStatus getPreviousVendors() {
        return this.previousVendors;
    }

    @NotNull
    public final ConsentStatus getPreviousVendorsLegInt() {
        return this.previousVendorsLegInt;
    }

    @NotNull
    public final ConsentStatus getPurposes() {
        return this.purposes;
    }

    @NotNull
    public final ConsentStatus getVendors() {
        return this.vendors;
    }

    @NotNull
    public final ConsentStatus getVendorsLegInt() {
        return this.vendorsLegInt;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.purposes.hashCode() * 31) + this.legitimatePurposes.hashCode()) * 31) + this.previousPurposes.hashCode()) * 31) + this.previousLegitimatePurposes.hashCode()) * 31) + this.vendors.hashCode()) * 31) + this.vendorsLegInt.hashCode()) * 31) + this.previousVendors.hashCode()) * 31) + this.previousVendorsLegInt.hashCode()) * 31;
        String str = this.action;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ConsentGivenApiEventParameters(purposes=" + this.purposes + ", legitimatePurposes=" + this.legitimatePurposes + ", previousPurposes=" + this.previousPurposes + ", previousLegitimatePurposes=" + this.previousLegitimatePurposes + ", vendors=" + this.vendors + ", vendorsLegInt=" + this.vendorsLegInt + ", previousVendors=" + this.previousVendors + ", previousVendorsLegInt=" + this.previousVendorsLegInt + ", action=" + this.action + ")";
    }

    public ConsentGivenApiEventParameters(@NotNull ConsentStatus purposes, @NotNull ConsentStatus legitimatePurposes, @NotNull ConsentStatus previousPurposes, @NotNull ConsentStatus previousLegitimatePurposes, @NotNull ConsentStatus vendors, @NotNull ConsentStatus vendorsLegInt, @NotNull ConsentStatus previousVendors, @NotNull ConsentStatus previousVendorsLegInt, @Nullable String str) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(legitimatePurposes, "legitimatePurposes");
        Intrinsics.checkNotNullParameter(previousPurposes, "previousPurposes");
        Intrinsics.checkNotNullParameter(previousLegitimatePurposes, "previousLegitimatePurposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(vendorsLegInt, "vendorsLegInt");
        Intrinsics.checkNotNullParameter(previousVendors, "previousVendors");
        Intrinsics.checkNotNullParameter(previousVendorsLegInt, "previousVendorsLegInt");
        this.purposes = purposes;
        this.legitimatePurposes = legitimatePurposes;
        this.previousPurposes = previousPurposes;
        this.previousLegitimatePurposes = previousLegitimatePurposes;
        this.vendors = vendors;
        this.vendorsLegInt = vendorsLegInt;
        this.previousVendors = previousVendors;
        this.previousVendorsLegInt = previousVendorsLegInt;
        this.action = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ConsentGivenApiEventParameters(ConsentStatus consentStatus, ConsentStatus consentStatus2, ConsentStatus consentStatus3, ConsentStatus consentStatus4, ConsentStatus consentStatus5, ConsentStatus consentStatus6, ConsentStatus consentStatus7, ConsentStatus consentStatus8, String str, int i10, l lVar) {
        ConsentStatus consentStatus9;
        ConsentStatus consentStatus10;
        ConsentStatus consentStatus11;
        ConsentStatus consentStatus12;
        ConsentStatus consentStatus13;
        ConsentStatus consentStatus14;
        ConsentStatus consentStatus15;
        ConsentStatus consentStatus16;
        int i11 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        Object[] objArr12 = 0;
        Object[] objArr13 = 0;
        Object[] objArr14 = 0;
        Object[] objArr15 = 0;
        Object[] objArr16 = 0;
        Object[] objArr17 = 0;
        Object[] objArr18 = 0;
        Object[] objArr19 = 0;
        Object[] objArr20 = 0;
        Object[] objArr21 = 0;
        Object[] objArr22 = 0;
        Object[] objArr23 = 0;
        Object[] objArr24 = 0;
        if ((i10 & 1) != 0) {
            consentStatus9 = new ConsentStatus(objArr24 == true ? 1 : 0, objArr23 == true ? 1 : 0, i11, objArr22 == true ? 1 : 0);
        } else {
            consentStatus9 = consentStatus;
        }
        if ((i10 & 2) != 0) {
            consentStatus10 = new ConsentStatus(objArr21 == true ? 1 : 0, objArr20 == true ? 1 : 0, i11, objArr19 == true ? 1 : 0);
        } else {
            consentStatus10 = consentStatus2;
        }
        if ((i10 & 4) != 0) {
            consentStatus11 = new ConsentStatus(objArr18 == true ? 1 : 0, objArr17 == true ? 1 : 0, i11, objArr16 == true ? 1 : 0);
        } else {
            consentStatus11 = consentStatus3;
        }
        if ((i10 & 8) != 0) {
            consentStatus12 = new ConsentStatus(objArr15 == true ? 1 : 0, objArr14 == true ? 1 : 0, i11, objArr13 == true ? 1 : 0);
        } else {
            consentStatus12 = consentStatus4;
        }
        if ((i10 & 16) != 0) {
            consentStatus13 = new ConsentStatus(objArr12 == true ? 1 : 0, objArr11 == true ? 1 : 0, i11, objArr10 == true ? 1 : 0);
        } else {
            consentStatus13 = consentStatus5;
        }
        if ((i10 & 32) != 0) {
            consentStatus14 = new ConsentStatus(objArr9 == true ? 1 : 0, objArr8 == true ? 1 : 0, i11, objArr7 == true ? 1 : 0);
        } else {
            consentStatus14 = consentStatus6;
        }
        if ((i10 & 64) != 0) {
            consentStatus15 = new ConsentStatus(objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, i11, objArr4 == true ? 1 : 0);
        } else {
            consentStatus15 = consentStatus7;
        }
        if ((i10 & 128) != 0) {
            consentStatus16 = new ConsentStatus(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, i11, objArr == true ? 1 : 0);
        } else {
            consentStatus16 = consentStatus8;
        }
        this(consentStatus9, consentStatus10, consentStatus11, consentStatus12, consentStatus13, consentStatus14, consentStatus15, consentStatus16, (i10 & 256) == 0 ? str : null);
    }
}
