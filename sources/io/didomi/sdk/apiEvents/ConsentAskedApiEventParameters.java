package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.ironsource.C3411b4;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.k;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ConsentAskedApiEventParameters implements k {

    @SerializedName("purposes_li")
    @NotNull
    private final Set<String> legIntPurposeIds;

    @SerializedName(C3411b4.i.L)
    @NotNull
    private final String position;

    @SerializedName("purposes")
    @NotNull
    private final Set<String> purposeIds;

    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final Set<String> vendorIds;

    @SerializedName("vendors_li")
    @NotNull
    private final Set<String> vendorLegIntIds;

    public ConsentAskedApiEventParameters() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConsentAskedApiEventParameters copy$default(ConsentAskedApiEventParameters consentAskedApiEventParameters, Set set, Set set2, Set set3, Set set4, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            set = consentAskedApiEventParameters.purposeIds;
        }
        if ((i10 & 2) != 0) {
            set2 = consentAskedApiEventParameters.legIntPurposeIds;
        }
        Set set5 = set2;
        if ((i10 & 4) != 0) {
            set3 = consentAskedApiEventParameters.vendorIds;
        }
        Set set6 = set3;
        if ((i10 & 8) != 0) {
            set4 = consentAskedApiEventParameters.vendorLegIntIds;
        }
        Set set7 = set4;
        if ((i10 & 16) != 0) {
            str = consentAskedApiEventParameters.position;
        }
        return consentAskedApiEventParameters.copy(set, set5, set6, set7, str);
    }

    @NotNull
    public final Set<String> component1() {
        return this.purposeIds;
    }

    @NotNull
    public final Set<String> component2() {
        return this.legIntPurposeIds;
    }

    @NotNull
    public final Set<String> component3() {
        return this.vendorIds;
    }

    @NotNull
    public final Set<String> component4() {
        return this.vendorLegIntIds;
    }

    @NotNull
    public final String component5() {
        return this.position;
    }

    @NotNull
    public final ConsentAskedApiEventParameters copy(@NotNull Set<String> purposeIds, @NotNull Set<String> legIntPurposeIds, @NotNull Set<String> vendorIds, @NotNull Set<String> vendorLegIntIds, @NotNull String position) {
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(vendorIds, "vendorIds");
        Intrinsics.checkNotNullParameter(vendorLegIntIds, "vendorLegIntIds");
        Intrinsics.checkNotNullParameter(position, "position");
        return new ConsentAskedApiEventParameters(purposeIds, legIntPurposeIds, vendorIds, vendorLegIntIds, position);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsentAskedApiEventParameters)) {
            return false;
        }
        ConsentAskedApiEventParameters consentAskedApiEventParameters = (ConsentAskedApiEventParameters) obj;
        return Intrinsics.areEqual(this.purposeIds, consentAskedApiEventParameters.purposeIds) && Intrinsics.areEqual(this.legIntPurposeIds, consentAskedApiEventParameters.legIntPurposeIds) && Intrinsics.areEqual(this.vendorIds, consentAskedApiEventParameters.vendorIds) && Intrinsics.areEqual(this.vendorLegIntIds, consentAskedApiEventParameters.vendorLegIntIds) && Intrinsics.areEqual(this.position, consentAskedApiEventParameters.position);
    }

    @NotNull
    public final Set<String> getLegIntPurposeIds() {
        return this.legIntPurposeIds;
    }

    @NotNull
    public final String getPosition() {
        return this.position;
    }

    @NotNull
    public final Set<String> getPurposeIds() {
        return this.purposeIds;
    }

    @NotNull
    public final Set<String> getVendorIds() {
        return this.vendorIds;
    }

    @NotNull
    public final Set<String> getVendorLegIntIds() {
        return this.vendorLegIntIds;
    }

    public int hashCode() {
        return (((((((this.purposeIds.hashCode() * 31) + this.legIntPurposeIds.hashCode()) * 31) + this.vendorIds.hashCode()) * 31) + this.vendorLegIntIds.hashCode()) * 31) + this.position.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConsentAskedApiEventParameters(purposeIds=" + this.purposeIds + ", legIntPurposeIds=" + this.legIntPurposeIds + ", vendorIds=" + this.vendorIds + ", vendorLegIntIds=" + this.vendorLegIntIds + ", position=" + this.position + ")";
    }

    public ConsentAskedApiEventParameters(@NotNull Set<String> purposeIds, @NotNull Set<String> legIntPurposeIds, @NotNull Set<String> vendorIds, @NotNull Set<String> vendorLegIntIds, @NotNull String position) {
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(vendorIds, "vendorIds");
        Intrinsics.checkNotNullParameter(vendorLegIntIds, "vendorLegIntIds");
        Intrinsics.checkNotNullParameter(position, "position");
        this.purposeIds = purposeIds;
        this.legIntPurposeIds = legIntPurposeIds;
        this.vendorIds = vendorIds;
        this.vendorLegIntIds = vendorLegIntIds;
        this.position = position;
    }

    public /* synthetic */ ConsentAskedApiEventParameters(Set set, Set set2, Set set3, Set set4, String str, int i10, l lVar) {
        this((i10 & 1) != 0 ? s0.emptySet() : set, (i10 & 2) != 0 ? s0.emptySet() : set2, (i10 & 4) != 0 ? s0.emptySet() : set3, (i10 & 8) != 0 ? s0.emptySet() : set4, (i10 & 16) != 0 ? "" : str);
    }
}
