package io.didomi.sdk.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.w1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DataCategory implements w1 {

    @NotNull
    public static final Parcelable.Creator<DataCategory> CREATOR = new a();

    @SerializedName("description")
    @NotNull
    private String description;

    @Nullable
    private String descriptionLegal;

    @Nullable
    private final String iabId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f66654id;

    @Nullable
    private List<String> illustrations;

    @SerializedName("name")
    @NotNull
    private String name;

    public static final class a implements Parcelable.Creator<DataCategory> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DataCategory createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DataCategory(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DataCategory[] newArray(int i10) {
            return new DataCategory[i10];
        }
    }

    public DataCategory(@NotNull String id2, @NotNull String name, @NotNull String description) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f66654id = id2;
        this.name = name;
        this.description = description;
    }

    public static /* synthetic */ DataCategory copy$default(DataCategory dataCategory, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dataCategory.f66654id;
        }
        if ((i10 & 2) != 0) {
            str2 = dataCategory.name;
        }
        if ((i10 & 4) != 0) {
            str3 = dataCategory.description;
        }
        return dataCategory.copy(str, str2, str3);
    }

    public static /* synthetic */ void getDescriptionLegal$annotations() {
    }

    public static /* synthetic */ void getIabId$annotations() {
    }

    public static /* synthetic */ void getIllustrations$annotations() {
    }

    @NotNull
    public final String component1() {
        return this.f66654id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.description;
    }

    @NotNull
    public final DataCategory copy(@NotNull String id2, @NotNull String name, @NotNull String description) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        return new DataCategory(id2, name, description);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataCategory)) {
            return false;
        }
        DataCategory dataCategory = (DataCategory) obj;
        return Intrinsics.areEqual(this.f66654id, dataCategory.f66654id) && Intrinsics.areEqual(this.name, dataCategory.name) && Intrinsics.areEqual(this.description, dataCategory.description);
    }

    @Override // io.didomi.sdk.w1
    @NotNull
    public String getDescription() {
        return this.description;
    }

    @Override // io.didomi.sdk.w1
    @Nullable
    public String getDescriptionLegal() {
        return this.descriptionLegal;
    }

    @Override // io.didomi.sdk.w1
    @Nullable
    public String getIabId() {
        return this.iabId;
    }

    @Override // io.didomi.sdk.w1
    @NotNull
    public String getId() {
        return this.f66654id;
    }

    @Override // io.didomi.sdk.w1
    @Nullable
    public List<String> getIllustrations() {
        return this.illustrations;
    }

    @Override // io.didomi.sdk.w1
    @NotNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.f66654id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode();
    }

    @Override // io.didomi.sdk.w1
    public void setDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    @Override // io.didomi.sdk.w1
    public void setDescriptionLegal(@Nullable String str) {
        this.descriptionLegal = str;
    }

    @Override // io.didomi.sdk.w1
    public void setIllustrations(@Nullable List<String> list) {
        this.illustrations = list;
    }

    @Override // io.didomi.sdk.w1
    public void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @NotNull
    public String toString() {
        return "DataCategory(id=" + this.f66654id + ", name=" + this.name + ", description=" + this.description + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f66654id);
        out.writeString(this.name);
        out.writeString(this.description);
    }

    public /* synthetic */ DataCategory(String str, String str2, String str3, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3);
    }
}
