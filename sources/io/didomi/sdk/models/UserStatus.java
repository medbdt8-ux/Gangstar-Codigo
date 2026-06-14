package io.didomi.sdk.models;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.ironsource.C3411b4;
import com.ironsource.X1;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.Regulation;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class UserStatus {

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

    @SerializedName("purposes")
    @NotNull
    private final Purposes purposes;

    @Nullable
    private final transient Regulation regulation;

    @SerializedName("regulation")
    @NotNull
    private final String regulationString;

    @SerializedName("updated")
    @NotNull
    private final String updated;

    @SerializedName("user_id")
    @NotNull
    private final String userId;

    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final Vendors vendors;

    @Keep
    public static final class Ids {

        @SerializedName(X1.f36027e)
        @NotNull
        private final Set<String> disabled;

        @SerializedName("enabled")
        @NotNull
        private final Set<String> enabled;

        /* JADX WARN: Multi-variable type inference failed */
        public Ids() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Ids copy$default(Ids ids, Set set, Set set2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                set = ids.disabled;
            }
            if ((i10 & 2) != 0) {
                set2 = ids.enabled;
            }
            return ids.copy(set, set2);
        }

        @NotNull
        public final Set<String> component1() {
            return this.disabled;
        }

        @NotNull
        public final Set<String> component2() {
            return this.enabled;
        }

        @NotNull
        public final Ids copy(@NotNull Set<String> disabled, @NotNull Set<String> enabled) {
            Intrinsics.checkNotNullParameter(disabled, "disabled");
            Intrinsics.checkNotNullParameter(enabled, "enabled");
            return new Ids(disabled, enabled);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ids)) {
                return false;
            }
            Ids ids = (Ids) obj;
            return Intrinsics.areEqual(this.disabled, ids.disabled) && Intrinsics.areEqual(this.enabled, ids.enabled);
        }

        @NotNull
        public final Set<String> getDisabled() {
            return this.disabled;
        }

        @NotNull
        public final Set<String> getEnabled() {
            return this.enabled;
        }

        public int hashCode() {
            return (this.disabled.hashCode() * 31) + this.enabled.hashCode();
        }

        @NotNull
        public String toString() {
            return "Ids(disabled=" + this.disabled + ", enabled=" + this.enabled + ")";
        }

        public Ids(@NotNull Set<String> disabled, @NotNull Set<String> enabled) {
            Intrinsics.checkNotNullParameter(disabled, "disabled");
            Intrinsics.checkNotNullParameter(enabled, "enabled");
            this.disabled = disabled;
            this.enabled = enabled;
        }

        public /* synthetic */ Ids(Set set, Set set2, int i10, l lVar) {
            this((i10 & 1) != 0 ? s0.emptySet() : set, (i10 & 2) != 0 ? s0.emptySet() : set2);
        }
    }

    @Keep
    public static final class Purposes {

        @SerializedName(C3411b4.j.f36697b0)
        @NotNull
        private final Ids consent;

        @SerializedName("essential")
        @NotNull
        private final Set<String> essential;

        @SerializedName("global")
        @NotNull
        private final Ids global;

        @SerializedName("legitimate_interest")
        @NotNull
        private final Ids legitimateInterest;

        public Purposes() {
            this(null, null, null, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Purposes copy$default(Purposes purposes, Ids ids, Ids ids2, Ids ids3, Set set, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ids = purposes.global;
            }
            if ((i10 & 2) != 0) {
                ids2 = purposes.consent;
            }
            if ((i10 & 4) != 0) {
                ids3 = purposes.legitimateInterest;
            }
            if ((i10 & 8) != 0) {
                set = purposes.essential;
            }
            return purposes.copy(ids, ids2, ids3, set);
        }

        @NotNull
        public final Ids component1() {
            return this.global;
        }

        @NotNull
        public final Ids component2() {
            return this.consent;
        }

        @NotNull
        public final Ids component3() {
            return this.legitimateInterest;
        }

        @NotNull
        public final Set<String> component4() {
            return this.essential;
        }

        @NotNull
        public final Purposes copy(@NotNull Ids global, @NotNull Ids consent, @NotNull Ids legitimateInterest, @NotNull Set<String> essential) {
            Intrinsics.checkNotNullParameter(global, "global");
            Intrinsics.checkNotNullParameter(consent, "consent");
            Intrinsics.checkNotNullParameter(legitimateInterest, "legitimateInterest");
            Intrinsics.checkNotNullParameter(essential, "essential");
            return new Purposes(global, consent, legitimateInterest, essential);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Purposes)) {
                return false;
            }
            Purposes purposes = (Purposes) obj;
            return Intrinsics.areEqual(this.global, purposes.global) && Intrinsics.areEqual(this.consent, purposes.consent) && Intrinsics.areEqual(this.legitimateInterest, purposes.legitimateInterest) && Intrinsics.areEqual(this.essential, purposes.essential);
        }

        @NotNull
        public final Ids getConsent() {
            return this.consent;
        }

        @NotNull
        public final Set<String> getEssential() {
            return this.essential;
        }

        @NotNull
        public final Ids getGlobal() {
            return this.global;
        }

        @NotNull
        public final Ids getLegitimateInterest() {
            return this.legitimateInterest;
        }

        public int hashCode() {
            return (((((this.global.hashCode() * 31) + this.consent.hashCode()) * 31) + this.legitimateInterest.hashCode()) * 31) + this.essential.hashCode();
        }

        @NotNull
        public String toString() {
            return "Purposes(global=" + this.global + ", consent=" + this.consent + ", legitimateInterest=" + this.legitimateInterest + ", essential=" + this.essential + ")";
        }

        public Purposes(@NotNull Ids global, @NotNull Ids consent, @NotNull Ids legitimateInterest, @NotNull Set<String> essential) {
            Intrinsics.checkNotNullParameter(global, "global");
            Intrinsics.checkNotNullParameter(consent, "consent");
            Intrinsics.checkNotNullParameter(legitimateInterest, "legitimateInterest");
            Intrinsics.checkNotNullParameter(essential, "essential");
            this.global = global;
            this.consent = consent;
            this.legitimateInterest = legitimateInterest;
            this.essential = essential;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Purposes(Ids ids, Ids ids2, Ids ids3, Set set, int i10, l lVar) {
            int i11 = 2;
            this((i10 & 1) != 0 ? new Ids(s0.emptySet(), null, i11, 0 == true ? 1 : 0) : ids, (i10 & 2) != 0 ? new Ids(s0.emptySet(), 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : ids2, (i10 & 4) != 0 ? new Ids(s0.emptySet(), 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : ids3, (i10 & 8) != 0 ? s0.emptySet() : set);
        }
    }

    @Keep
    public static final class Vendors {

        @SerializedName(C3411b4.j.f36697b0)
        @NotNull
        private final Ids consent;

        @SerializedName("global")
        @NotNull
        private final Ids global;

        @SerializedName("global_consent")
        @NotNull
        private final Ids globalConsent;

        @SerializedName("global_li")
        @NotNull
        private final Ids globalLegitimateInterest;

        @SerializedName("legitimate_interest")
        @NotNull
        private final Ids legitimateInterest;

        public Vendors() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ Vendors copy$default(Vendors vendors, Ids ids, Ids ids2, Ids ids3, Ids ids4, Ids ids5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ids = vendors.global;
            }
            if ((i10 & 2) != 0) {
                ids2 = vendors.globalConsent;
            }
            Ids ids6 = ids2;
            if ((i10 & 4) != 0) {
                ids3 = vendors.globalLegitimateInterest;
            }
            Ids ids7 = ids3;
            if ((i10 & 8) != 0) {
                ids4 = vendors.consent;
            }
            Ids ids8 = ids4;
            if ((i10 & 16) != 0) {
                ids5 = vendors.legitimateInterest;
            }
            return vendors.copy(ids, ids6, ids7, ids8, ids5);
        }

        @NotNull
        public final Ids component1() {
            return this.global;
        }

        @NotNull
        public final Ids component2() {
            return this.globalConsent;
        }

        @NotNull
        public final Ids component3() {
            return this.globalLegitimateInterest;
        }

        @NotNull
        public final Ids component4() {
            return this.consent;
        }

        @NotNull
        public final Ids component5() {
            return this.legitimateInterest;
        }

        @NotNull
        public final Vendors copy(@NotNull Ids global, @NotNull Ids globalConsent, @NotNull Ids globalLegitimateInterest, @NotNull Ids consent, @NotNull Ids legitimateInterest) {
            Intrinsics.checkNotNullParameter(global, "global");
            Intrinsics.checkNotNullParameter(globalConsent, "globalConsent");
            Intrinsics.checkNotNullParameter(globalLegitimateInterest, "globalLegitimateInterest");
            Intrinsics.checkNotNullParameter(consent, "consent");
            Intrinsics.checkNotNullParameter(legitimateInterest, "legitimateInterest");
            return new Vendors(global, globalConsent, globalLegitimateInterest, consent, legitimateInterest);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Vendors)) {
                return false;
            }
            Vendors vendors = (Vendors) obj;
            return Intrinsics.areEqual(this.global, vendors.global) && Intrinsics.areEqual(this.globalConsent, vendors.globalConsent) && Intrinsics.areEqual(this.globalLegitimateInterest, vendors.globalLegitimateInterest) && Intrinsics.areEqual(this.consent, vendors.consent) && Intrinsics.areEqual(this.legitimateInterest, vendors.legitimateInterest);
        }

        @NotNull
        public final Ids getConsent() {
            return this.consent;
        }

        @NotNull
        public final Ids getGlobal() {
            return this.global;
        }

        @NotNull
        public final Ids getGlobalConsent() {
            return this.globalConsent;
        }

        @NotNull
        public final Ids getGlobalLegitimateInterest() {
            return this.globalLegitimateInterest;
        }

        @NotNull
        public final Ids getLegitimateInterest() {
            return this.legitimateInterest;
        }

        public int hashCode() {
            return (((((((this.global.hashCode() * 31) + this.globalConsent.hashCode()) * 31) + this.globalLegitimateInterest.hashCode()) * 31) + this.consent.hashCode()) * 31) + this.legitimateInterest.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vendors(global=" + this.global + ", globalConsent=" + this.globalConsent + ", globalLegitimateInterest=" + this.globalLegitimateInterest + ", consent=" + this.consent + ", legitimateInterest=" + this.legitimateInterest + ")";
        }

        public Vendors(@NotNull Ids global, @NotNull Ids globalConsent, @NotNull Ids globalLegitimateInterest, @NotNull Ids consent, @NotNull Ids legitimateInterest) {
            Intrinsics.checkNotNullParameter(global, "global");
            Intrinsics.checkNotNullParameter(globalConsent, "globalConsent");
            Intrinsics.checkNotNullParameter(globalLegitimateInterest, "globalLegitimateInterest");
            Intrinsics.checkNotNullParameter(consent, "consent");
            Intrinsics.checkNotNullParameter(legitimateInterest, "legitimateInterest");
            this.global = global;
            this.globalConsent = globalConsent;
            this.globalLegitimateInterest = globalLegitimateInterest;
            this.consent = consent;
            this.legitimateInterest = legitimateInterest;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Vendors(Ids ids, Ids ids2, Ids ids3, Ids ids4, Ids ids5, int i10, l lVar) {
            int i11 = 3;
            this((i10 & 1) != 0 ? new Ids(null, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : ids, (i10 & 2) != 0 ? new Ids(0 == true ? 1 : 0, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : ids2, (i10 & 4) != 0 ? new Ids(0 == true ? 1 : 0, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : ids3, (i10 & 8) != 0 ? new Ids(0 == true ? 1 : 0, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : ids4, (i10 & 16) != 0 ? new Ids(0 == true ? 1 : 0, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : ids5);
        }
    }

    public UserStatus() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    private final String component9() {
        return this.regulationString;
    }

    @NotNull
    public final Purposes component1() {
        return this.purposes;
    }

    @NotNull
    public final Vendors component2() {
        return this.vendors;
    }

    @NotNull
    public final String component3() {
        return this.userId;
    }

    @NotNull
    public final String component4() {
        return this.created;
    }

    @NotNull
    public final String component5() {
        return this.updated;
    }

    @NotNull
    public final String component6() {
        return this.consentString;
    }

    @NotNull
    public final String component7() {
        return this.additionalConsent;
    }

    @NotNull
    public final String component8() {
        return this.didomiDcs;
    }

    @NotNull
    public final UserStatus copy(@NotNull Purposes purposes, @NotNull Vendors vendors, @NotNull String userId, @NotNull String created, @NotNull String updated, @NotNull String consentString, @NotNull String additionalConsent, @NotNull String didomiDcs, @NotNull String regulationString) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(consentString, "consentString");
        Intrinsics.checkNotNullParameter(additionalConsent, "additionalConsent");
        Intrinsics.checkNotNullParameter(didomiDcs, "didomiDcs");
        Intrinsics.checkNotNullParameter(regulationString, "regulationString");
        return new UserStatus(purposes, vendors, userId, created, updated, consentString, additionalConsent, didomiDcs, regulationString);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserStatus)) {
            return false;
        }
        UserStatus userStatus = (UserStatus) obj;
        return Intrinsics.areEqual(this.purposes, userStatus.purposes) && Intrinsics.areEqual(this.vendors, userStatus.vendors) && Intrinsics.areEqual(this.userId, userStatus.userId) && Intrinsics.areEqual(this.created, userStatus.created) && Intrinsics.areEqual(this.updated, userStatus.updated) && Intrinsics.areEqual(this.consentString, userStatus.consentString) && Intrinsics.areEqual(this.additionalConsent, userStatus.additionalConsent) && Intrinsics.areEqual(this.didomiDcs, userStatus.didomiDcs) && Intrinsics.areEqual(this.regulationString, userStatus.regulationString);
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

    @NotNull
    public final Purposes getPurposes() {
        return this.purposes;
    }

    @Nullable
    public final Regulation getRegulation() {
        return this.regulation;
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
    public final Vendors getVendors() {
        return this.vendors;
    }

    public int hashCode() {
        return (((((((((((((((this.purposes.hashCode() * 31) + this.vendors.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.created.hashCode()) * 31) + this.updated.hashCode()) * 31) + this.consentString.hashCode()) * 31) + this.additionalConsent.hashCode()) * 31) + this.didomiDcs.hashCode()) * 31) + this.regulationString.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserStatus(purposes=" + this.purposes + ", vendors=" + this.vendors + ", userId=" + this.userId + ", created=" + this.created + ", updated=" + this.updated + ", consentString=" + this.consentString + ", additionalConsent=" + this.additionalConsent + ", didomiDcs=" + this.didomiDcs + ", regulationString=" + this.regulationString + ")";
    }

    public UserStatus(@NotNull Purposes purposes, @NotNull Vendors vendors, @NotNull String userId, @NotNull String created, @NotNull String updated, @NotNull String consentString, @NotNull String additionalConsent, @NotNull String didomiDcs, @NotNull String regulationString) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(consentString, "consentString");
        Intrinsics.checkNotNullParameter(additionalConsent, "additionalConsent");
        Intrinsics.checkNotNullParameter(didomiDcs, "didomiDcs");
        Intrinsics.checkNotNullParameter(regulationString, "regulationString");
        this.purposes = purposes;
        this.vendors = vendors;
        this.userId = userId;
        this.created = created;
        this.updated = updated;
        this.consentString = consentString;
        this.additionalConsent = additionalConsent;
        this.didomiDcs = didomiDcs;
        this.regulationString = regulationString;
        this.regulation = Regulation.Companion.a(regulationString);
    }

    public /* synthetic */ UserStatus(Purposes purposes, Vendors vendors, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, l lVar) {
        this((i10 & 1) != 0 ? new Purposes(null, null, null, null, 15, null) : purposes, (i10 & 2) != 0 ? new Vendors(null, null, null, null, null, 31, null) : vendors, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? "" : str5, (i10 & 128) == 0 ? str6 : "", (i10 & 256) != 0 ? Regulation.GDPR.getValue() : str7);
    }
}
