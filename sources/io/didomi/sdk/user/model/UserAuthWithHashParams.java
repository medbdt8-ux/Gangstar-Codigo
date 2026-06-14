package io.didomi.sdk.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class UserAuthWithHashParams implements UserAuthParams {

    @NotNull
    public static final Parcelable.Creator<UserAuthWithHashParams> CREATOR = new a();

    @NotNull
    private final String algorithm;

    @NotNull
    private final String digest;

    @Nullable
    private final Long expiration;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f68125id;

    @Nullable
    private final String salt;

    @NotNull
    private final String secretId;

    public static final class a implements Parcelable.Creator<UserAuthWithHashParams> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserAuthWithHashParams createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserAuthWithHashParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserAuthWithHashParams[] newArray(int i10) {
            return new UserAuthWithHashParams[i10];
        }
    }

    public UserAuthWithHashParams(@NotNull String id2, @NotNull String algorithm, @NotNull String secretId, @NotNull String digest, @Nullable String str, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(digest, "digest");
        this.f68125id = id2;
        this.algorithm = algorithm;
        this.secretId = secretId;
        this.digest = digest;
        this.salt = str;
        this.expiration = l10;
    }

    public static /* synthetic */ UserAuthWithHashParams copy$default(UserAuthWithHashParams userAuthWithHashParams, String str, String str2, String str3, String str4, String str5, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userAuthWithHashParams.f68125id;
        }
        if ((i10 & 2) != 0) {
            str2 = userAuthWithHashParams.algorithm;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = userAuthWithHashParams.secretId;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = userAuthWithHashParams.digest;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = userAuthWithHashParams.salt;
        }
        String str9 = str5;
        if ((i10 & 32) != 0) {
            l10 = userAuthWithHashParams.expiration;
        }
        return userAuthWithHashParams.copy(str, str6, str7, str8, str9, l10);
    }

    @NotNull
    public final String component1() {
        return this.f68125id;
    }

    @NotNull
    public final String component2() {
        return this.algorithm;
    }

    @NotNull
    public final String component3() {
        return this.secretId;
    }

    @NotNull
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

    @NotNull
    public final UserAuthWithHashParams copy(@NotNull String id2, @NotNull String algorithm, @NotNull String secretId, @NotNull String digest, @Nullable String str, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(digest, "digest");
        return new UserAuthWithHashParams(id2, algorithm, secretId, digest, str, l10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserAuthWithHashParams)) {
            return false;
        }
        UserAuthWithHashParams userAuthWithHashParams = (UserAuthWithHashParams) obj;
        return Intrinsics.areEqual(this.f68125id, userAuthWithHashParams.f68125id) && Intrinsics.areEqual(this.algorithm, userAuthWithHashParams.algorithm) && Intrinsics.areEqual(this.secretId, userAuthWithHashParams.secretId) && Intrinsics.areEqual(this.digest, userAuthWithHashParams.digest) && Intrinsics.areEqual(this.salt, userAuthWithHashParams.salt) && Intrinsics.areEqual(this.expiration, userAuthWithHashParams.expiration);
    }

    @Override // io.didomi.sdk.user.model.UserAuthParams
    @NotNull
    public String getAlgorithm() {
        return this.algorithm;
    }

    @NotNull
    public final String getDigest() {
        return this.digest;
    }

    @Override // io.didomi.sdk.user.model.UserAuthParams
    @Nullable
    public Long getExpiration() {
        return this.expiration;
    }

    @Override // io.didomi.sdk.user.model.UserAuth
    @NotNull
    public String getId() {
        return this.f68125id;
    }

    @Nullable
    public final String getSalt() {
        return this.salt;
    }

    @Override // io.didomi.sdk.user.model.UserAuthParams
    @NotNull
    public String getSecretId() {
        return this.secretId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f68125id.hashCode() * 31) + this.algorithm.hashCode()) * 31) + this.secretId.hashCode()) * 31) + this.digest.hashCode()) * 31;
        String str = this.salt;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.expiration;
        return iHashCode2 + (l10 != null ? l10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserAuthWithHashParams(id=" + this.f68125id + ", algorithm=" + this.algorithm + ", secretId=" + this.secretId + ", digest=" + this.digest + ", salt=" + this.salt + ", expiration=" + this.expiration + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f68125id);
        out.writeString(this.algorithm);
        out.writeString(this.secretId);
        out.writeString(this.digest);
        out.writeString(this.salt);
        Long l10 = this.expiration;
        if (l10 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeLong(l10.longValue());
        }
    }

    public /* synthetic */ UserAuthWithHashParams(String str, String str2, String str3, String str4, String str5, Long l10, int i10, l lVar) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : l10);
    }
}
