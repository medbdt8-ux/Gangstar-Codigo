package io.didomi.sdk.models;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.Regulation;
import io.didomi.sdk.d2;
import java.util.Date;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class CurrentUserStatus {

    @SerializedName("addtl_consent")
    @NotNull
    private final String additionalConsent;

    @SerializedName("consent_string")
    @NotNull
    private final String consentString;

    @SerializedName("created")
    @NotNull
    private final String created;

    @SerializedName("didomi_dcs")
    @NotNull
    private final String didomiDcs;
    private transient int expirationInDays;

    @SerializedName("gpp_string")
    @NotNull
    private final String gppString;

    @SerializedName("purposes")
    @NotNull
    private final Map<String, PurposeStatus> purposes;

    @NotNull
    private final transient Regulation regulation;

    @SerializedName("regulation")
    @NotNull
    private final String regulationString;

    @Nullable
    private transient Boolean shouldBeCollected;

    @SerializedName("updated")
    @NotNull
    private final String updated;

    @SerializedName("user_id")
    @NotNull
    private final String userId;

    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final Map<String, VendorStatus> vendors;

    public CurrentUserStatus() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Regulation) null, (Map) null, (Map) null, 1023, (l) null);
    }

    public static /* synthetic */ void getRegulationString$android_release$annotations() {
    }

    @NotNull
    public final String component1() {
        return this.userId;
    }

    @NotNull
    public final Map<String, VendorStatus> component10() {
        return this.vendors;
    }

    @NotNull
    public final String component2() {
        return this.created;
    }

    @NotNull
    public final String component3() {
        return this.updated;
    }

    @NotNull
    public final String component4() {
        return this.consentString;
    }

    @NotNull
    public final String component5() {
        return this.additionalConsent;
    }

    @NotNull
    public final String component6() {
        return this.didomiDcs;
    }

    @NotNull
    public final String component7() {
        return this.gppString;
    }

    @NotNull
    public final Regulation component8() {
        return this.regulation;
    }

    @NotNull
    public final Map<String, PurposeStatus> component9() {
        return this.purposes;
    }

    @NotNull
    public final CurrentUserStatus copy(@NotNull String userId, @NotNull String created, @NotNull String updated, @NotNull String consentString, @NotNull String additionalConsent, @NotNull String didomiDcs, @NotNull String gppString, @NotNull Regulation regulation, @NotNull Map<String, PurposeStatus> purposes, @NotNull Map<String, VendorStatus> vendors) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(consentString, "consentString");
        Intrinsics.checkNotNullParameter(additionalConsent, "additionalConsent");
        Intrinsics.checkNotNullParameter(didomiDcs, "didomiDcs");
        Intrinsics.checkNotNullParameter(gppString, "gppString");
        Intrinsics.checkNotNullParameter(regulation, "regulation");
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        return new CurrentUserStatus(userId, created, updated, consentString, additionalConsent, didomiDcs, gppString, regulation, purposes, vendors);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CurrentUserStatus)) {
            return false;
        }
        CurrentUserStatus currentUserStatus = (CurrentUserStatus) obj;
        return Intrinsics.areEqual(this.userId, currentUserStatus.userId) && Intrinsics.areEqual(this.created, currentUserStatus.created) && Intrinsics.areEqual(this.updated, currentUserStatus.updated) && Intrinsics.areEqual(this.consentString, currentUserStatus.consentString) && Intrinsics.areEqual(this.additionalConsent, currentUserStatus.additionalConsent) && Intrinsics.areEqual(this.didomiDcs, currentUserStatus.didomiDcs) && Intrinsics.areEqual(this.gppString, currentUserStatus.gppString) && this.regulation == currentUserStatus.regulation && Intrinsics.areEqual(this.purposes, currentUserStatus.purposes) && Intrinsics.areEqual(this.vendors, currentUserStatus.vendors);
    }

    @NotNull
    public final String getAdditionalConsent() {
        return this.additionalConsent;
    }

    @NotNull
    public final String getConsentString() {
        return this.consentString;
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    @NotNull
    public final String getDidomiDcs() {
        return this.didomiDcs;
    }

    public final int getExpirationInDays$android_release() {
        return this.expirationInDays;
    }

    @NotNull
    public final String getGppString() {
        return this.gppString;
    }

    @NotNull
    public final Map<String, PurposeStatus> getPurposes() {
        return this.purposes;
    }

    @NotNull
    public final Regulation getRegulation() {
        return this.regulation;
    }

    @NotNull
    public final String getRegulationString$android_release() {
        return this.regulationString;
    }

    @Nullable
    public final Boolean getShouldBeCollected$android_release() {
        return this.shouldBeCollected;
    }

    @NotNull
    public final String getUpdated() {
        return this.updated;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    public final Map<String, VendorStatus> getVendors() {
        return this.vendors;
    }

    public int hashCode() {
        return (((((((((((((((((this.userId.hashCode() * 31) + this.created.hashCode()) * 31) + this.updated.hashCode()) * 31) + this.consentString.hashCode()) * 31) + this.additionalConsent.hashCode()) * 31) + this.didomiDcs.hashCode()) * 31) + this.gppString.hashCode()) * 31) + this.regulation.hashCode()) * 31) + this.purposes.hashCode()) * 31) + this.vendors.hashCode();
    }

    public final void setExpirationInDays$android_release(int i10) {
        this.expirationInDays = i10;
    }

    public final void setShouldBeCollected$android_release(@Nullable Boolean bool) {
        this.shouldBeCollected = bool;
    }

    public final boolean shouldUserStatusBeCollected() {
        d2 d2Var;
        Date dateA;
        Boolean bool = this.shouldBeCollected;
        if (bool == null) {
            throw new IllegalStateException("`CurrentUserStatus.shouldUserStatusBeCollected()` is only available from objects created from the SDK");
        }
        if (this.regulation == Regulation.NONE) {
            return false;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE) || this.expirationInDays == 0 || (dateA = (d2Var = d2.f65521a).a(this.updated)) == null || d2Var.a(dateA) >= this.expirationInDays;
    }

    @NotNull
    public String toString() {
        return "CurrentUserStatus(userId=" + this.userId + ", created=" + this.created + ", updated=" + this.updated + ", consentString=" + this.consentString + ", additionalConsent=" + this.additionalConsent + ", didomiDcs=" + this.didomiDcs + ", gppString=" + this.gppString + ", regulation=" + this.regulation + ", purposes=" + this.purposes + ", vendors=" + this.vendors + ")";
    }

    public CurrentUserStatus(@NotNull String userId, @NotNull String created, @NotNull String updated, @NotNull String consentString, @NotNull String additionalConsent, @NotNull String didomiDcs, @NotNull String gppString, @NotNull Regulation regulation, @NotNull Map<String, PurposeStatus> purposes, @NotNull Map<String, VendorStatus> vendors) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(consentString, "consentString");
        Intrinsics.checkNotNullParameter(additionalConsent, "additionalConsent");
        Intrinsics.checkNotNullParameter(didomiDcs, "didomiDcs");
        Intrinsics.checkNotNullParameter(gppString, "gppString");
        Intrinsics.checkNotNullParameter(regulation, "regulation");
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        this.userId = userId;
        this.created = created;
        this.updated = updated;
        this.consentString = consentString;
        this.additionalConsent = additionalConsent;
        this.didomiDcs = didomiDcs;
        this.gppString = gppString;
        this.regulation = regulation;
        this.purposes = purposes;
        this.vendors = vendors;
        this.regulationString = regulation.getValue();
    }

    @Keep
    public static final class PurposeStatus {
        private boolean enabled;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @NotNull
        private final String f66652id;

        public PurposeStatus(@NotNull String id2, boolean z10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f66652id = id2;
            this.enabled = z10;
        }

        public static /* synthetic */ PurposeStatus copy$default(PurposeStatus purposeStatus, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = purposeStatus.f66652id;
            }
            if ((i10 & 2) != 0) {
                z10 = purposeStatus.enabled;
            }
            return purposeStatus.copy(str, z10);
        }

        @NotNull
        public final String component1() {
            return this.f66652id;
        }

        public final boolean component2() {
            return this.enabled;
        }

        @NotNull
        public final PurposeStatus copy(@NotNull String id2, boolean z10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new PurposeStatus(id2, z10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PurposeStatus)) {
                return false;
            }
            PurposeStatus purposeStatus = (PurposeStatus) obj;
            return Intrinsics.areEqual(this.f66652id, purposeStatus.f66652id) && this.enabled == purposeStatus.enabled;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        public final String getId() {
            return this.f66652id;
        }

        public int hashCode() {
            return (this.f66652id.hashCode() * 31) + Boolean.hashCode(this.enabled);
        }

        public final void setEnabled(boolean z10) {
            this.enabled = z10;
        }

        @NotNull
        public String toString() {
            return "PurposeStatus(id=" + this.f66652id + ", enabled=" + this.enabled + ")";
        }

        public /* synthetic */ PurposeStatus(String str, boolean z10, int i10, l lVar) {
            this(str, (i10 & 2) != 0 ? false : z10);
        }
    }

    @Keep
    public static final class VendorStatus {
        private boolean enabled;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @NotNull
        private final String f66653id;

        public VendorStatus(@NotNull String id2, boolean z10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f66653id = id2;
            this.enabled = z10;
        }

        public static /* synthetic */ VendorStatus copy$default(VendorStatus vendorStatus, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = vendorStatus.f66653id;
            }
            if ((i10 & 2) != 0) {
                z10 = vendorStatus.enabled;
            }
            return vendorStatus.copy(str, z10);
        }

        @NotNull
        public final String component1() {
            return this.f66653id;
        }

        public final boolean component2() {
            return this.enabled;
        }

        @NotNull
        public final VendorStatus copy(@NotNull String id2, boolean z10) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new VendorStatus(id2, z10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VendorStatus)) {
                return false;
            }
            VendorStatus vendorStatus = (VendorStatus) obj;
            return Intrinsics.areEqual(this.f66653id, vendorStatus.f66653id) && this.enabled == vendorStatus.enabled;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        public final String getId() {
            return this.f66653id;
        }

        public int hashCode() {
            return (this.f66653id.hashCode() * 31) + Boolean.hashCode(this.enabled);
        }

        public final void setEnabled(boolean z10) {
            this.enabled = z10;
        }

        @NotNull
        public String toString() {
            return "VendorStatus(id=" + this.f66653id + ", enabled=" + this.enabled + ")";
        }

        public /* synthetic */ VendorStatus(String str, boolean z10, int i10, l lVar) {
            this(str, (i10 & 2) != 0 ? false : z10);
        }
    }

    public /* synthetic */ CurrentUserStatus(String str, String str2, String str3, String str4, String str5, String str6, String str7, Regulation regulation, Map map, Map map2, int i10, l lVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) == 0 ? str7 : "", (i10 & 128) != 0 ? Regulation.NONE : regulation, (Map<String, PurposeStatus>) ((i10 & 256) != 0 ? o0.emptyMap() : map), (Map<String, VendorStatus>) ((i10 & 512) != 0 ? o0.emptyMap() : map2));
    }

    public /* synthetic */ CurrentUserStatus(Map map, Map map2, int i10, l lVar) {
        this((i10 & 1) != 0 ? o0.emptyMap() : map, (i10 & 2) != 0 ? o0.emptyMap() : map2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CurrentUserStatus(@NotNull Map<String, PurposeStatus> purposes, @NotNull Map<String, VendorStatus> vendors) {
        this("", "", "", "", "", "", "", Regulation.NONE, purposes, vendors);
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
    }

    public /* synthetic */ CurrentUserStatus(Map map, Map map2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, l lVar) {
        this((Map<String, PurposeStatus>) ((i10 & 1) != 0 ? o0.emptyMap() : map), (Map<String, VendorStatus>) ((i10 & 2) != 0 ? o0.emptyMap() : map2), (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? Regulation.GDPR.getValue() : str7, (i10 & 512) == 0 ? str8 : "");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CurrentUserStatus(@NotNull Map<String, PurposeStatus> purposes, @NotNull Map<String, VendorStatus> vendors, @NotNull String userId, @NotNull String created, @NotNull String updated, @NotNull String consentString, @NotNull String additionalConsent, @NotNull String didomiDcs, @NotNull String regulationString, @NotNull String gppString) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(consentString, "consentString");
        Intrinsics.checkNotNullParameter(additionalConsent, "additionalConsent");
        Intrinsics.checkNotNullParameter(didomiDcs, "didomiDcs");
        Intrinsics.checkNotNullParameter(regulationString, "regulationString");
        Intrinsics.checkNotNullParameter(gppString, "gppString");
        Regulation regulationA = Regulation.Companion.a(regulationString);
        this(userId, created, updated, consentString, additionalConsent, didomiDcs, gppString, regulationA == null ? Regulation.GDPR : regulationA, purposes, vendors);
    }
}
