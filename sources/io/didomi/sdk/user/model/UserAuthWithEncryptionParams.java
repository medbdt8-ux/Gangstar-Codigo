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
public final class UserAuthWithEncryptionParams implements UserAuthParams {

    @NotNull
    public static final Parcelable.Creator<UserAuthWithEncryptionParams> CREATOR = new a();

    @NotNull
    private final String algorithm;

    @Nullable
    private final Long expiration;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f68124id;

    @NotNull
    private final String initializationVector;

    @NotNull
    private final String secretId;

    public static final class a implements Parcelable.Creator<UserAuthWithEncryptionParams> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserAuthWithEncryptionParams createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserAuthWithEncryptionParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserAuthWithEncryptionParams[] newArray(int i10) {
            return new UserAuthWithEncryptionParams[i10];
        }
    }

    public UserAuthWithEncryptionParams(@NotNull String id2, @NotNull String algorithm, @NotNull String secretId, @NotNull String initializationVector, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        this.f68124id = id2;
        this.algorithm = algorithm;
        this.secretId = secretId;
        this.initializationVector = initializationVector;
        this.expiration = l10;
    }

    public static /* synthetic */ UserAuthWithEncryptionParams copy$default(UserAuthWithEncryptionParams userAuthWithEncryptionParams, String str, String str2, String str3, String str4, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userAuthWithEncryptionParams.f68124id;
        }
        if ((i10 & 2) != 0) {
            str2 = userAuthWithEncryptionParams.algorithm;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = userAuthWithEncryptionParams.secretId;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = userAuthWithEncryptionParams.initializationVector;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            l10 = userAuthWithEncryptionParams.expiration;
        }
        return userAuthWithEncryptionParams.copy(str, str5, str6, str7, l10);
    }

    @NotNull
    public final String component1() {
        return this.f68124id;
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
        return this.initializationVector;
    }

    @Nullable
    public final Long component5() {
        return this.expiration;
    }

    @NotNull
    public final UserAuthWithEncryptionParams copy(@NotNull String id2, @NotNull String algorithm, @NotNull String secretId, @NotNull String initializationVector, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        return new UserAuthWithEncryptionParams(id2, algorithm, secretId, initializationVector, l10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserAuthWithEncryptionParams)) {
            return false;
        }
        UserAuthWithEncryptionParams userAuthWithEncryptionParams = (UserAuthWithEncryptionParams) obj;
        return Intrinsics.areEqual(this.f68124id, userAuthWithEncryptionParams.f68124id) && Intrinsics.areEqual(this.algorithm, userAuthWithEncryptionParams.algorithm) && Intrinsics.areEqual(this.secretId, userAuthWithEncryptionParams.secretId) && Intrinsics.areEqual(this.initializationVector, userAuthWithEncryptionParams.initializationVector) && Intrinsics.areEqual(this.expiration, userAuthWithEncryptionParams.expiration);
    }

    @Override // io.didomi.sdk.user.model.UserAuthParams
    @NotNull
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // io.didomi.sdk.user.model.UserAuthParams
    @Nullable
    public Long getExpiration() {
        return this.expiration;
    }

    @Override // io.didomi.sdk.user.model.UserAuth
    @NotNull
    public String getId() {
        return this.f68124id;
    }

    @NotNull
    public final String getInitializationVector() {
        return this.initializationVector;
    }

    @Override // io.didomi.sdk.user.model.UserAuthParams
    @NotNull
    public String getSecretId() {
        return this.secretId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f68124id.hashCode() * 31) + this.algorithm.hashCode()) * 31) + this.secretId.hashCode()) * 31) + this.initializationVector.hashCode()) * 31;
        Long l10 = this.expiration;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    @NotNull
    public String toString() {
        return "UserAuthWithEncryptionParams(id=" + this.f68124id + ", algorithm=" + this.algorithm + ", secretId=" + this.secretId + ", initializationVector=" + this.initializationVector + ", expiration=" + this.expiration + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f68124id);
        out.writeString(this.algorithm);
        out.writeString(this.secretId);
        out.writeString(this.initializationVector);
        Long l10 = this.expiration;
        if (l10 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeLong(l10.longValue());
        }
    }

    public /* synthetic */ UserAuthWithEncryptionParams(String str, String str2, String str3, String str4, Long l10, int i10, l lVar) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : l10);
    }
}
