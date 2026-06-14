package io.didomi.sdk.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.aa;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import io.didomi.sdk.w1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class InternalPurpose implements w1, aa {

    @NotNull
    public static final String PERSONAL_DATA_TYPE = "personalDataType";

    @Nullable
    private transient PurposeCategory category;

    @SerializedName("description")
    @NotNull
    private String description;

    @SerializedName("descriptionLegal")
    @Nullable
    private String descriptionLegal;
    private transient boolean iabConsentRequired;

    @SerializedName("iabId")
    @Nullable
    private final String iabId;
    private transient boolean iabLiRequired;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f66658id;

    @SerializedName("illustrations")
    @Nullable
    private List<String> illustrations;
    private transient boolean isConsent;
    private transient boolean isEssential;
    private transient boolean isFirstPartyConsent;
    private transient boolean isFirstPartyLi;
    private transient boolean isLegitimateInterest;
    private transient boolean isSpecialFeature;

    @SerializedName("name")
    @NotNull
    private String name;

    @SerializedName("namespaces")
    @Nullable
    private final DataProcessingNamespaces namespaces;

    @Nullable
    private final transient String type;

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final Parcelable.Creator<InternalPurpose> CREATOR = new b();

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements Parcelable.Creator<InternalPurpose> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InternalPurpose createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InternalPurpose(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : DataProcessingNamespaces.CREATOR.createFromParcel(parcel), false, false, false, false, 61440, null);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InternalPurpose[] newArray(int i10) {
            return new InternalPurpose[i10];
        }
    }

    public InternalPurpose(@NotNull String id2, @Nullable String str, @NotNull String name, @NotNull String description, @Nullable String str2, @Nullable List<String> list, boolean z10, boolean z11, boolean z12, boolean z13, @Nullable String str3, @Nullable DataProcessingNamespaces dataProcessingNamespaces, boolean z14, boolean z15, boolean z16, boolean z17) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f66658id = id2;
        this.iabId = str;
        this.name = name;
        this.description = description;
        this.descriptionLegal = str2;
        this.illustrations = list;
        this.isConsent = z10;
        this.isEssential = z11;
        this.isLegitimateInterest = z12;
        this.isSpecialFeature = z13;
        this.type = str3;
        this.namespaces = dataProcessingNamespaces;
        this.iabConsentRequired = z14;
        this.iabLiRequired = z15;
        this.isFirstPartyConsent = z16;
        this.isFirstPartyLi = z17;
    }

    public static /* synthetic */ void getCategory$annotations() {
    }

    public static /* synthetic */ void getIabConsentRequired$android_release$annotations() {
    }

    public static /* synthetic */ void getIabLiRequired$android_release$annotations() {
    }

    public static /* synthetic */ void isFirstPartyConsent$android_release$annotations() {
    }

    public static /* synthetic */ void isFirstPartyLi$android_release$annotations() {
    }

    @NotNull
    public final String component1() {
        return this.f66658id;
    }

    public final boolean component10() {
        return this.isSpecialFeature;
    }

    @Nullable
    public final String component11$android_release() {
        return this.type;
    }

    @Nullable
    public final DataProcessingNamespaces component12() {
        return this.namespaces;
    }

    public final boolean component13$android_release() {
        return this.iabConsentRequired;
    }

    public final boolean component14$android_release() {
        return this.iabLiRequired;
    }

    public final boolean component15$android_release() {
        return this.isFirstPartyConsent;
    }

    public final boolean component16$android_release() {
        return this.isFirstPartyLi;
    }

    @Nullable
    public final String component2() {
        return this.iabId;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final String component4() {
        return this.description;
    }

    @Nullable
    public final String component5() {
        return this.descriptionLegal;
    }

    @Nullable
    public final List<String> component6() {
        return this.illustrations;
    }

    public final boolean component7() {
        return this.isConsent;
    }

    public final boolean component8() {
        return this.isEssential;
    }

    public final boolean component9() {
        return this.isLegitimateInterest;
    }

    @NotNull
    public final InternalPurpose copy(@NotNull String id2, @Nullable String str, @NotNull String name, @NotNull String description, @Nullable String str2, @Nullable List<String> list, boolean z10, boolean z11, boolean z12, boolean z13, @Nullable String str3, @Nullable DataProcessingNamespaces dataProcessingNamespaces, boolean z14, boolean z15, boolean z16, boolean z17) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        return new InternalPurpose(id2, str, name, description, str2, list, z10, z11, z12, z13, str3, dataProcessingNamespaces, z14, z15, z16, z17);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalPurpose)) {
            return false;
        }
        InternalPurpose internalPurpose = (InternalPurpose) obj;
        return Intrinsics.areEqual(this.f66658id, internalPurpose.f66658id) && Intrinsics.areEqual(this.iabId, internalPurpose.iabId) && Intrinsics.areEqual(this.name, internalPurpose.name) && Intrinsics.areEqual(this.description, internalPurpose.description) && Intrinsics.areEqual(this.descriptionLegal, internalPurpose.descriptionLegal) && Intrinsics.areEqual(this.illustrations, internalPurpose.illustrations) && this.isConsent == internalPurpose.isConsent && this.isEssential == internalPurpose.isEssential && this.isLegitimateInterest == internalPurpose.isLegitimateInterest && this.isSpecialFeature == internalPurpose.isSpecialFeature && Intrinsics.areEqual(this.type, internalPurpose.type) && Intrinsics.areEqual(this.namespaces, internalPurpose.namespaces) && this.iabConsentRequired == internalPurpose.iabConsentRequired && this.iabLiRequired == internalPurpose.iabLiRequired && this.isFirstPartyConsent == internalPurpose.isFirstPartyConsent && this.isFirstPartyLi == internalPurpose.isFirstPartyLi;
    }

    @Nullable
    public final PurposeCategory getCategory() {
        return this.category;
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

    public final boolean getIabConsentRequired$android_release() {
        return this.iabConsentRequired;
    }

    @Override // io.didomi.sdk.w1
    @Nullable
    public String getIabId() {
        return this.iabId;
    }

    public final boolean getIabLiRequired$android_release() {
        return this.iabLiRequired;
    }

    @Override // io.didomi.sdk.w1
    @NotNull
    public String getId() {
        return this.f66658id;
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

    @Nullable
    public final String getType$android_release() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.f66658id.hashCode() * 31;
        String str = this.iabId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str2 = this.descriptionLegal;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.illustrations;
        int iHashCode4 = (((((((((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isConsent)) * 31) + Boolean.hashCode(this.isEssential)) * 31) + Boolean.hashCode(this.isLegitimateInterest)) * 31) + Boolean.hashCode(this.isSpecialFeature)) * 31;
        String str3 = this.type;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DataProcessingNamespaces dataProcessingNamespaces = this.namespaces;
        return ((((((((iHashCode5 + (dataProcessingNamespaces != null ? dataProcessingNamespaces.hashCode() : 0)) * 31) + Boolean.hashCode(this.iabConsentRequired)) * 31) + Boolean.hashCode(this.iabLiRequired)) * 31) + Boolean.hashCode(this.isFirstPartyConsent)) * 31) + Boolean.hashCode(this.isFirstPartyLi);
    }

    public final boolean isConsent() {
        return this.isConsent;
    }

    public final boolean isConsentNotEssential() {
        return this.isConsent && !this.isEssential;
    }

    public final boolean isEssential() {
        return this.isEssential;
    }

    public final boolean isFirstPartyConsent$android_release() {
        return this.isFirstPartyConsent;
    }

    public final boolean isFirstPartyLi$android_release() {
        return this.isFirstPartyLi;
    }

    public final boolean isLegitimateInterest() {
        return this.isLegitimateInterest;
    }

    public final boolean isLegitimateInterestNotEssential() {
        return this.isLegitimateInterest && !this.isEssential;
    }

    public final boolean isLegitimateInterestOnly() {
        return isLegitimateInterestNotEssential() && !this.isConsent;
    }

    public final boolean isSpecialFeature() {
        return this.isSpecialFeature;
    }

    public final void setCategory(@Nullable PurposeCategory purposeCategory) {
        this.category = purposeCategory;
    }

    public final void setConsent(boolean z10) {
        this.isConsent = z10;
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

    public final void setEssential(boolean z10) {
        this.isEssential = z10;
    }

    public final void setFirstPartyConsent$android_release(boolean z10) {
        this.isFirstPartyConsent = z10;
    }

    public final void setFirstPartyLi$android_release(boolean z10) {
        this.isFirstPartyLi = z10;
    }

    public final void setIabConsentRequired$android_release(boolean z10) {
        this.iabConsentRequired = z10;
    }

    public final void setIabLiRequired$android_release(boolean z10) {
        this.iabLiRequired = z10;
    }

    @Override // io.didomi.sdk.w1
    public void setIllustrations(@Nullable List<String> list) {
        this.illustrations = list;
    }

    public final void setLegitimateInterest(boolean z10) {
        this.isLegitimateInterest = z10;
    }

    @Override // io.didomi.sdk.w1
    public void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setSpecialFeature(boolean z10) {
        this.isSpecialFeature = z10;
    }

    @NotNull
    public String toString() {
        return "InternalPurpose(id=" + this.f66658id + ", iabId=" + this.iabId + ", name=" + this.name + ", description=" + this.description + ", descriptionLegal=" + this.descriptionLegal + ", illustrations=" + this.illustrations + ", isConsent=" + this.isConsent + ", isEssential=" + this.isEssential + ", isLegitimateInterest=" + this.isLegitimateInterest + ", isSpecialFeature=" + this.isSpecialFeature + ", type=" + this.type + ", namespaces=" + this.namespaces + ", iabConsentRequired=" + this.iabConsentRequired + ", iabLiRequired=" + this.iabLiRequired + ", isFirstPartyConsent=" + this.isFirstPartyConsent + ", isFirstPartyLi=" + this.isFirstPartyLi + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f66658id);
        out.writeString(this.iabId);
        out.writeString(this.name);
        out.writeString(this.description);
        out.writeString(this.descriptionLegal);
        out.writeStringList(this.illustrations);
        out.writeInt(this.isConsent ? 1 : 0);
        out.writeInt(this.isEssential ? 1 : 0);
        out.writeInt(this.isLegitimateInterest ? 1 : 0);
        out.writeInt(this.isSpecialFeature ? 1 : 0);
        out.writeString(this.type);
        DataProcessingNamespaces dataProcessingNamespaces = this.namespaces;
        if (dataProcessingNamespaces == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            dataProcessingNamespaces.writeToParcel(out, i10);
        }
    }

    @Override // io.didomi.sdk.aa
    @Nullable
    public DataProcessingNamespaces getNamespaces() {
        return this.namespaces;
    }

    public /* synthetic */ InternalPurpose(String str, String str2, String str3, String str4, String str5, List list, boolean z10, boolean z11, boolean z12, boolean z13, String str6, DataProcessingNamespaces dataProcessingNamespaces, boolean z14, boolean z15, boolean z16, boolean z17, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) == 0 ? str4 : "", (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : list, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? false : z11, (i10 & 256) != 0 ? false : z12, (i10 & 512) != 0 ? false : z13, (i10 & 1024) != 0 ? null : str6, (i10 & 2048) == 0 ? dataProcessingNamespaces : null, (i10 & 4096) != 0 ? false : z14, (i10 & 8192) != 0 ? false : z15, (i10 & 16384) != 0 ? false : z16, (i10 & 32768) == 0 ? z17 : false);
    }
}
