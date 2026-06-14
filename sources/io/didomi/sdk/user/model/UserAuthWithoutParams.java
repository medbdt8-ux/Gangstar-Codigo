package io.didomi.sdk.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class UserAuthWithoutParams implements UserAuth {

    @NotNull
    public static final Parcelable.Creator<UserAuthWithoutParams> CREATOR = new a();

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f68126id;

    public static final class a implements Parcelable.Creator<UserAuthWithoutParams> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserAuthWithoutParams createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserAuthWithoutParams(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserAuthWithoutParams[] newArray(int i10) {
            return new UserAuthWithoutParams[i10];
        }
    }

    public UserAuthWithoutParams(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f68126id = id2;
    }

    public static /* synthetic */ UserAuthWithoutParams copy$default(UserAuthWithoutParams userAuthWithoutParams, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userAuthWithoutParams.f68126id;
        }
        return userAuthWithoutParams.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f68126id;
    }

    @NotNull
    public final UserAuthWithoutParams copy(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new UserAuthWithoutParams(id2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserAuthWithoutParams) && Intrinsics.areEqual(this.f68126id, ((UserAuthWithoutParams) obj).f68126id);
    }

    @Override // io.didomi.sdk.user.model.UserAuth
    @NotNull
    public String getId() {
        return this.f68126id;
    }

    public int hashCode() {
        return this.f68126id.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserAuthWithoutParams(id=" + this.f68126id + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f68126id);
    }
}
