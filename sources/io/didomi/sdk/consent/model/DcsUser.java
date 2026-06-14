package io.didomi.sdk.consent.model;

import androidx.annotation.Keep;
import com.facebook.AuthenticationTokenClaims;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DcsUser {

    @SerializedName("algorithm")
    @NotNull
    private final String algorithm;

    @SerializedName("digest")
    @Nullable
    private final String digest;

    @SerializedName(AuthenticationTokenClaims.JSON_KEY_EXP)
    @Nullable
    private final Long expiration;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f65501id;

    @SerializedName("iv")
    @Nullable
    private final String initializationVector;

    @SerializedName("salt")
    @Nullable
    private final String salt;

    @SerializedName("sid")
    @NotNull
    private final String secretId;

    public DcsUser(@NotNull String id2, @NotNull String algorithm, @NotNull String secretId, @Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        this.f65501id = id2;
        this.algorithm = algorithm;
        this.secretId = secretId;
        this.digest = str;
        this.salt = str2;
        this.expiration = l10;
        this.initializationVector = str3;
    }

    public static /* synthetic */ DcsUser copy$default(DcsUser dcsUser, String str, String str2, String str3, String str4, String str5, Long l10, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dcsUser.f65501id;
        }
        if ((i10 & 2) != 0) {
            str2 = dcsUser.algorithm;
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            str3 = dcsUser.secretId;
        }
        String str8 = str3;
        if ((i10 & 8) != 0) {
            str4 = dcsUser.digest;
        }
        String str9 = str4;
        if ((i10 & 16) != 0) {
            str5 = dcsUser.salt;
        }
        String str10 = str5;
        if ((i10 & 32) != 0) {
            l10 = dcsUser.expiration;
        }
        Long l11 = l10;
        if ((i10 & 64) != 0) {
            str6 = dcsUser.initializationVector;
        }
        return dcsUser.copy(str, str7, str8, str9, str10, l11, str6);
    }

    @NotNull
    public final String component1() {
        return this.f65501id;
    }

    @NotNull
    public final String component2() {
        return this.algorithm;
    }

    @NotNull
    public final String component3() {
        return this.secretId;
    }

    @Nullable
    public final String component4() {
        return this.digest;
    }

    @Nullable
    public final String component5() {
        return this.salt;
    }

    @Nullable
    public final Long component6() {
        return this.expiration;
    }

    @Nullable
    public final String component7() {
        return this.initializationVector;
    }

    @NotNull
    public final DcsUser copy(@NotNull String id2, @NotNull String algorithm, @NotNull String secretId, @Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        return new DcsUser(id2, algorithm, secretId, str, str2, l10, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcsUser)) {
            return false;
        }
        DcsUser dcsUser = (DcsUser) obj;
        return Intrinsics.areEqual(this.f65501id, dcsUser.f65501id) && Intrinsics.areEqual(this.algorithm, dcsUser.algorithm) && Intrinsics.areEqual(this.secretId, dcsUser.secretId) && Intrinsics.areEqual(this.digest, dcsUser.digest) && Intrinsics.areEqual(this.salt, dcsUser.salt) && Intrinsics.areEqual(this.expiration, dcsUser.expiration) && Intrinsics.areEqual(this.initializationVector, dcsUser.initializationVector);
    }

    @NotNull
    public final String getAlgorithm() {
        return this.algorithm;
    }

    @Nullable
    public final String getDigest() {
        return this.digest;
    }

    @Nullable
    public final Long getExpiration() {
        return this.expiration;
    }

    @NotNull
    public final String getId() {
        return this.f65501id;
    }

    @Nullable
    public final String getInitializationVector() {
        return this.initializationVector;
    }

    @Nullable
    public final String getSalt() {
        return this.salt;
    }

    @NotNull
    public final String getSecretId() {
        return this.secretId;
    }

    public int hashCode() {
        int iHashCode = ((((this.f65501id.hashCode() * 31) + this.algorithm.hashCode()) * 31) + this.secretId.hashCode()) * 31;
        String str = this.digest;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.salt;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.expiration;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.initializationVector;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DcsUser(id=" + this.f65501id + ", algorithm=" + this.algorithm + ", secretId=" + this.secretId + ", digest=" + this.digest + ", salt=" + this.salt + ", expiration=" + this.expiration + ", initializationVector=" + this.initializationVector + ")";
    }
}
