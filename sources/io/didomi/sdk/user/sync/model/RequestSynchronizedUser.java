package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class RequestSynchronizedUser {

    @SerializedName("organization_user_id")
    @NotNull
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

    public RequestSynchronizedUser(@NotNull String organizationUserId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(organizationUserId, "organizationUserId");
        this.organizationUserId = organizationUserId;
        this.organizationUserIdAlgorithm = str;
        this.organizationUserIdSid = str2;
        this.organizationUserIdSalt = str3;
        this.organizationUserIdDigest = str4;
        this.organizationUserIdExp = l10;
        this.organizationUserIdIv = str5;
    }

    public static /* synthetic */ RequestSynchronizedUser copy$default(RequestSynchronizedUser requestSynchronizedUser, String str, String str2, String str3, String str4, String str5, Long l10, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = requestSynchronizedUser.organizationUserId;
        }
        if ((i10 & 2) != 0) {
            str2 = requestSynchronizedUser.organizationUserIdAlgorithm;
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            str3 = requestSynchronizedUser.organizationUserIdSid;
        }
        String str8 = str3;
        if ((i10 & 8) != 0) {
            str4 = requestSynchronizedUser.organizationUserIdSalt;
        }
        String str9 = str4;
        if ((i10 & 16) != 0) {
            str5 = requestSynchronizedUser.organizationUserIdDigest;
        }
        String str10 = str5;
        if ((i10 & 32) != 0) {
            l10 = requestSynchronizedUser.organizationUserIdExp;
        }
        Long l11 = l10;
        if ((i10 & 64) != 0) {
            str6 = requestSynchronizedUser.organizationUserIdIv;
        }
        return requestSynchronizedUser.copy(str, str7, str8, str9, str10, l11, str6);
    }

    @NotNull
    public final String component1() {
        return this.organizationUserId;
    }

    @Nullable
    public final String component2() {
        return this.organizationUserIdAlgorithm;
    }

    @Nullable
    public final String component3() {
        return this.organizationUserIdSid;
    }

    @Nullable
    public final String component4() {
        return this.organizationUserIdSalt;
    }

    @Nullable
    public final String component5() {
        return this.organizationUserIdDigest;
    }

    @Nullable
    public final Long component6() {
        return this.organizationUserIdExp;
    }

    @Nullable
    public final String component7() {
        return this.organizationUserIdIv;
    }

    @NotNull
    public final RequestSynchronizedUser copy(@NotNull String organizationUserId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l10, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(organizationUserId, "organizationUserId");
        return new RequestSynchronizedUser(organizationUserId, str, str2, str3, str4, l10, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestSynchronizedUser)) {
            return false;
        }
        RequestSynchronizedUser requestSynchronizedUser = (RequestSynchronizedUser) obj;
        return Intrinsics.areEqual(this.organizationUserId, requestSynchronizedUser.organizationUserId) && Intrinsics.areEqual(this.organizationUserIdAlgorithm, requestSynchronizedUser.organizationUserIdAlgorithm) && Intrinsics.areEqual(this.organizationUserIdSid, requestSynchronizedUser.organizationUserIdSid) && Intrinsics.areEqual(this.organizationUserIdSalt, requestSynchronizedUser.organizationUserIdSalt) && Intrinsics.areEqual(this.organizationUserIdDigest, requestSynchronizedUser.organizationUserIdDigest) && Intrinsics.areEqual(this.organizationUserIdExp, requestSynchronizedUser.organizationUserIdExp) && Intrinsics.areEqual(this.organizationUserIdIv, requestSynchronizedUser.organizationUserIdIv);
    }

    @NotNull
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

    public int hashCode() {
        int iHashCode = this.organizationUserId.hashCode() * 31;
        String str = this.organizationUserIdAlgorithm;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.organizationUserIdSid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.organizationUserIdSalt;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.organizationUserIdDigest;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l10 = this.organizationUserIdExp;
        int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str5 = this.organizationUserIdIv;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RequestSynchronizedUser(organizationUserId=" + this.organizationUserId + ", organizationUserIdAlgorithm=" + this.organizationUserIdAlgorithm + ", organizationUserIdSid=" + this.organizationUserIdSid + ", organizationUserIdSalt=" + this.organizationUserIdSalt + ", organizationUserIdDigest=" + this.organizationUserIdDigest + ", organizationUserIdExp=" + this.organizationUserIdExp + ", organizationUserIdIv=" + this.organizationUserIdIv + ")";
    }
}
