package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.didomi.sdk.consent.model.DcsUser;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class User {

    @SerializedName(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)
    @Nullable
    private final String additionalConsent;

    @SerializedName("agent")
    @NotNull
    private final String agent;

    @SerializedName("country")
    @Nullable
    private final String country;

    @SerializedName("dcs")
    @Nullable
    private final String dcs;

    @SerializedName("dcs_user")
    @Nullable
    private final DcsUser dcsUser;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Nullable
    private final String f65245id;

    @SerializedName("id_type")
    @NotNull
    private final String idType;

    @SerializedName("organization_user_id")
    @Nullable
    private final String organizationUserId;

    @SerializedName("organization_user_id_algorithm")
    @Nullable
    private final String organizationUserIdAlgorithm;

    @SerializedName("organization_user_id_digest")
    @Nullable
    private final String organizationUserIdDigest;

    @SerializedName("organization_user_id_exp")
    @Nullable
    private final Long organizationUserIdExp;

    @SerializedName("organization_user_id_iv")
    @Nullable
    private final String organizationUserIdIv;

    @SerializedName("organization_user_id_salt")
    @Nullable
    private final String organizationUserIdSalt;

    @SerializedName("organization_user_id_sid")
    @Nullable
    private final String organizationUserIdSid;

    @SerializedName("regs")
    @NotNull
    private final Set<String> regs;

    @SerializedName("tcfcs")
    @Nullable
    private final String tcfConsentString;

    @SerializedName("tcfv")
    @Nullable
    private final Integer tcfVersion;

    @SerializedName("token")
    @NotNull
    private final Token token;

    public User(@Nullable String str, @NotNull String idType, @Nullable String str2, @NotNull String agent, @NotNull Token token, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Long l10, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable String str10, @NotNull Set<String> regs, @Nullable String str11, @Nullable DcsUser dcsUser) {
        Intrinsics.checkNotNullParameter(idType, "idType");
        Intrinsics.checkNotNullParameter(agent, "agent");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(regs, "regs");
        this.f65245id = str;
        this.idType = idType;
        this.country = str2;
        this.agent = agent;
        this.token = token;
        this.organizationUserId = str3;
        this.organizationUserIdAlgorithm = str4;
        this.organizationUserIdSid = str5;
        this.organizationUserIdSalt = str6;
        this.organizationUserIdDigest = str7;
        this.organizationUserIdExp = l10;
        this.organizationUserIdIv = str8;
        this.tcfConsentString = str9;
        this.tcfVersion = num;
        this.additionalConsent = str10;
        this.regs = regs;
        this.dcs = str11;
        this.dcsUser = dcsUser;
    }

    @Nullable
    public final String component1() {
        return this.f65245id;
    }

    @Nullable
    public final String component10() {
        return this.organizationUserIdDigest;
    }

    @Nullable
    public final Long component11() {
        return this.organizationUserIdExp;
    }

    @Nullable
    public final String component12() {
        return this.organizationUserIdIv;
    }

    @Nullable
    public final String component13() {
        return this.tcfConsentString;
    }

    @Nullable
    public final Integer component14() {
        return this.tcfVersion;
    }

    @Nullable
    public final String component15() {
        return this.additionalConsent;
    }

    @NotNull
    public final Set<String> component16() {
        return this.regs;
    }

    @Nullable
    public final String component17() {
        return this.dcs;
    }

    @Nullable
    public final DcsUser component18() {
        return this.dcsUser;
    }

    @NotNull
    public final String component2() {
        return this.idType;
    }

    @Nullable
    public final String component3() {
        return this.country;
    }

    @NotNull
    public final String component4() {
        return this.agent;
    }

    @NotNull
    public final Token component5() {
        return this.token;
    }

    @Nullable
    public final String component6() {
        return this.organizationUserId;
    }

    @Nullable
    public final String component7() {
        return this.organizationUserIdAlgorithm;
    }

    @Nullable
    public final String component8() {
        return this.organizationUserIdSid;
    }

    @Nullable
    public final String component9() {
        return this.organizationUserIdSalt;
    }

    @NotNull
    public final User copy(@Nullable String str, @NotNull String idType, @Nullable String str2, @NotNull String agent, @NotNull Token token, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Long l10, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable String str10, @NotNull Set<String> regs, @Nullable String str11, @Nullable DcsUser dcsUser) {
        Intrinsics.checkNotNullParameter(idType, "idType");
        Intrinsics.checkNotNullParameter(agent, "agent");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(regs, "regs");
        return new User(str, idType, str2, agent, token, str3, str4, str5, str6, str7, l10, str8, str9, num, str10, regs, str11, dcsUser);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User user = (User) obj;
        return Intrinsics.areEqual(this.f65245id, user.f65245id) && Intrinsics.areEqual(this.idType, user.idType) && Intrinsics.areEqual(this.country, user.country) && Intrinsics.areEqual(this.agent, user.agent) && Intrinsics.areEqual(this.token, user.token) && Intrinsics.areEqual(this.organizationUserId, user.organizationUserId) && Intrinsics.areEqual(this.organizationUserIdAlgorithm, user.organizationUserIdAlgorithm) && Intrinsics.areEqual(this.organizationUserIdSid, user.organizationUserIdSid) && Intrinsics.areEqual(this.organizationUserIdSalt, user.organizationUserIdSalt) && Intrinsics.areEqual(this.organizationUserIdDigest, user.organizationUserIdDigest) && Intrinsics.areEqual(this.organizationUserIdExp, user.organizationUserIdExp) && Intrinsics.areEqual(this.organizationUserIdIv, user.organizationUserIdIv) && Intrinsics.areEqual(this.tcfConsentString, user.tcfConsentString) && Intrinsics.areEqual(this.tcfVersion, user.tcfVersion) && Intrinsics.areEqual(this.additionalConsent, user.additionalConsent) && Intrinsics.areEqual(this.regs, user.regs) && Intrinsics.areEqual(this.dcs, user.dcs) && Intrinsics.areEqual(this.dcsUser, user.dcsUser);
    }

    @Nullable
    public final String getAdditionalConsent() {
        return this.additionalConsent;
    }

    @NotNull
    public final String getAgent() {
        return this.agent;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getDcs() {
        return this.dcs;
    }

    @Nullable
    public final DcsUser getDcsUser() {
        return this.dcsUser;
    }

    @Nullable
    public final String getId() {
        return this.f65245id;
    }

    @NotNull
    public final String getIdType() {
        return this.idType;
    }

    @Nullable
    public final String getOrganizationUserId() {
        return this.organizationUserId;
    }

    @Nullable
    public final String getOrganizationUserIdAlgorithm() {
        return this.organizationUserIdAlgorithm;
    }

    @Nullable
    public final String getOrganizationUserIdDigest() {
        return this.organizationUserIdDigest;
    }

    @Nullable
    public final Long getOrganizationUserIdExp() {
        return this.organizationUserIdExp;
    }

    @Nullable
    public final String getOrganizationUserIdIv() {
        return this.organizationUserIdIv;
    }

    @Nullable
    public final String getOrganizationUserIdSalt() {
        return this.organizationUserIdSalt;
    }

    @Nullable
    public final String getOrganizationUserIdSid() {
        return this.organizationUserIdSid;
    }

    @NotNull
    public final Set<String> getRegs() {
        return this.regs;
    }

    @Nullable
    public final String getTcfConsentString() {
        return this.tcfConsentString;
    }

    @Nullable
    public final Integer getTcfVersion() {
        return this.tcfVersion;
    }

    @NotNull
    public final Token getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.f65245id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.idType.hashCode()) * 31;
        String str2 = this.country;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.agent.hashCode()) * 31) + this.token.hashCode()) * 31;
        String str3 = this.organizationUserId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.organizationUserIdAlgorithm;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.organizationUserIdSid;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.organizationUserIdSalt;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.organizationUserIdDigest;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l10 = this.organizationUserIdExp;
        int iHashCode8 = (iHashCode7 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str8 = this.organizationUserIdIv;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.tcfConsentString;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.tcfVersion;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.additionalConsent;
        int iHashCode12 = (((iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.regs.hashCode()) * 31;
        String str11 = this.dcs;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        DcsUser dcsUser = this.dcsUser;
        return iHashCode13 + (dcsUser != null ? dcsUser.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "User(id=" + this.f65245id + ", idType=" + this.idType + ", country=" + this.country + ", agent=" + this.agent + ", token=" + this.token + ", organizationUserId=" + this.organizationUserId + ", organizationUserIdAlgorithm=" + this.organizationUserIdAlgorithm + ", organizationUserIdSid=" + this.organizationUserIdSid + ", organizationUserIdSalt=" + this.organizationUserIdSalt + ", organizationUserIdDigest=" + this.organizationUserIdDigest + ", organizationUserIdExp=" + this.organizationUserIdExp + ", organizationUserIdIv=" + this.organizationUserIdIv + ", tcfConsentString=" + this.tcfConsentString + ", tcfVersion=" + this.tcfVersion + ", additionalConsent=" + this.additionalConsent + ", regs=" + this.regs + ", dcs=" + this.dcs + ", dcsUser=" + this.dcsUser + ")";
    }
}
